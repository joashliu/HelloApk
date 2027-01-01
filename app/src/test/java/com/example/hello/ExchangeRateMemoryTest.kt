package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExchangeRateMemoryTest {

    private class InMemoryRateStore : ExchangeRateStore {
        val values = mutableMapOf<String, String>()

        override fun loadRate(pairKey: String): String? = values[pairKey]

        override fun saveRate(pairKey: String, rateText: String) {
            values[pairKey] = rateText
        }
    }

    private val store = InMemoryRateStore()
    private val memory = ExchangeRateMemory(store)

    @Test
    fun firstJpyHkdEntryUsesHardcodedDefaultButDoesNotPersistItAsManual() {
        assertNull(memory.lastManualRate(JPY_CURRENCY, HKD_CURRENCY))
        assertEquals(
            DEFAULT_JPY_HKD_RATE,
            ExchangeRateSelection.initialForNewJpyEntry(memory)
        )
        assertTrue(store.values.isEmpty())
    }

    @Test
    fun manuallyEnteredRateIsPersistedByCurrencyPairAndUsedForNextEntry() {
        assertTrue(memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06"))

        assertEquals("0.06", memory.lastManualRate("JPY", "HKD"))
        assertEquals("0.06", ExchangeRateSelection.initialForNewJpyEntry(memory))
        assertEquals("JPY->HKD", store.values.keys.single())
    }

    @Test
    fun laterManualRateReplacesPreviousRateForSamePair() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.052")

        assertEquals("0.052", memory.lastManualRate(JPY_CURRENCY, HKD_CURRENCY))
        assertEquals("0.052", ExchangeRateSelection.initialForNewJpyEntry(memory))
    }

    @Test
    fun differentCurrencyPairsDoNotOverwriteEachOther() {
        memory.rememberManualRate("JPY", "HKD", "0.06")
        memory.rememberManualRate("USD", "HKD", "7.8")
        memory.rememberManualRate("JPY", "USD", "0.0067")

        assertEquals("0.06", memory.lastManualRate("JPY", "HKD"))
        assertEquals("7.8", memory.lastManualRate("USD", "HKD"))
        assertEquals("0.0067", memory.lastManualRate("JPY", "USD"))
    }

    @Test
    fun invalidOrIncompleteRatesDoNotReplaceLastValidManualRate() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        listOf("", "   ", "0", "-0.01", "abc", "0.0.1", "NaN", "Infinity").forEach { invalid ->
            assertFalse(memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, invalid))
        }

        assertEquals("0.06", memory.lastManualRate(JPY_CURRENCY, HKD_CURRENCY))
    }

    @Test
    fun newJpyTravelEntryUsesRememberedRateOnCurrencyOrCategoryChange() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        val resolved = ExchangeRateSelection.onCurrencyOrCategoryChanged(
            memory = memory,
            category = TRAVEL_CATEGORY,
            sourceCurrency = JPY_CURRENCY,
            currentRateText = DEFAULT_JPY_HKD_RATE,
            userEditedThisSession = false,
            rateLockedFromRecord = false,
            editingRecordId = null
        )

        assertEquals("0.06", resolved)
    }

    @Test
    fun currentManualEditingRateIsNotOverwrittenByMemoryWhenSwitchingCurrency() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        val resolved = ExchangeRateSelection.onCurrencyOrCategoryChanged(
            memory = memory,
            category = TRAVEL_CATEGORY,
            sourceCurrency = JPY_CURRENCY,
            currentRateText = "0.07",
            userEditedThisSession = true,
            rateLockedFromRecord = false,
            editingRecordId = null
        )

        // null 代表呼叫端保留目前正在編輯的 0.07，而不是寫入 0.06。
        assertNull(resolved)
    }

    @Test
    fun editingOldRecordKeepsItsOwnRateAndIsNotPollutedByNewEntryMemory() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        val resolved = ExchangeRateSelection.onCurrencyOrCategoryChanged(
            memory = memory,
            category = TRAVEL_CATEGORY,
            sourceCurrency = JPY_CURRENCY,
            currentRateText = "0.041",
            userEditedThisSession = false,
            rateLockedFromRecord = true,
            editingRecordId = "existing-record"
        )

        assertNull(resolved)
        val rateUsedByKeyboard = resolved ?: "0.041"
        assertEquals("0.041", rateUsedByKeyboard)
    }

    @Test
    fun copyOfOldRecordAlsoKeepsItsOriginalRate() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        val resolved = ExchangeRateSelection.onCurrencyOrCategoryChanged(
            memory = memory,
            category = TRAVEL_CATEGORY,
            sourceCurrency = JPY_CURRENCY,
            currentRateText = "0.05",
            userEditedThisSession = false,
            rateLockedFromRecord = true,
            editingRecordId = null
        )

        assertNull(resolved)
    }

    @Test
    fun nonJpyOrNonTravelInputDoesNotUseJpyRateMemory() {
        memory.rememberManualRate(JPY_CURRENCY, HKD_CURRENCY, "0.06")

        assertNull(
            ExchangeRateSelection.onCurrencyOrCategoryChanged(
                memory = memory,
                category = TRAVEL_CATEGORY,
                sourceCurrency = HKD_CURRENCY,
                currentRateText = DEFAULT_JPY_HKD_RATE,
                userEditedThisSession = false,
                rateLockedFromRecord = false,
                editingRecordId = null
            )
        )
        assertNull(
            ExchangeRateSelection.onCurrencyOrCategoryChanged(
                memory = memory,
                category = "飲食",
                sourceCurrency = JPY_CURRENCY,
                currentRateText = DEFAULT_JPY_HKD_RATE,
                userEditedThisSession = false,
                rateLockedFromRecord = false,
                editingRecordId = null
            )
        )
    }

    @Test
    fun onlyExplicitValidManualJpyTravelSaveIsRemembered() {
        assertTrue(
            ExchangeRateSelection.shouldRememberOnSave(
                category = TRAVEL_CATEGORY,
                usedCurrency = JPY_CURRENCY,
                userEditedThisSession = true,
                rateText = "0.06"
            )
        )

        assertFalse(
            ExchangeRateSelection.shouldRememberOnSave(
                category = TRAVEL_CATEGORY,
                usedCurrency = JPY_CURRENCY,
                userEditedThisSession = false,
                rateText = DEFAULT_JPY_HKD_RATE
            )
        )
        assertFalse(
            ExchangeRateSelection.shouldRememberOnSave(
                category = TRAVEL_CATEGORY,
                usedCurrency = JPY_CURRENCY,
                userEditedThisSession = true,
                rateText = "0"
            )
        )
        assertFalse(
            ExchangeRateSelection.shouldRememberOnSave(
                category = "飲食",
                usedCurrency = JPY_CURRENCY,
                userEditedThisSession = true,
                rateText = "0.06"
            )
        )
    }
}
