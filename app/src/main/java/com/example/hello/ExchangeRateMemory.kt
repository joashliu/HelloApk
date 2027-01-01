package com.example.hello

import android.content.Context

// 旅遊外幣轉換目前只支援 JPY → HKD；保留一對一的通用 key 格式，方便日後增加其他幣別組合。
const val TRAVEL_CATEGORY = "旅遊"
const val JPY_CURRENCY = "JPY"
const val HKD_CURRENCY = "HKD"
const val DEFAULT_JPY_HKD_RATE = "0.052"

data class ExchangeRatePair(
    val source: String,
    val target: String
) {
    val storageKey: String = "$source->$target"

    companion object {
        fun jpyToHkd(): ExchangeRatePair = ExchangeRatePair(JPY_CURRENCY, HKD_CURRENCY)

        fun from(source: String?, target: String?): ExchangeRatePair? {
            val normalizedSource = source?.trim()?.uppercase()
            val normalizedTarget = target?.trim()?.uppercase()
            if (normalizedSource.isNullOrEmpty() || normalizedTarget.isNullOrEmpty()) return null
            if (!CURRENCY_CODE_REGEX.matches(normalizedSource) ||
                !CURRENCY_CODE_REGEX.matches(normalizedTarget)
            ) {
                return null
            }
            return ExchangeRatePair(normalizedSource, normalizedTarget)
        }

        private val CURRENCY_CODE_REGEX = Regex("[A-Z0-9]{2,8}")
    }
}

interface ExchangeRateStore {
    fun loadRate(pairKey: String): String?
    fun saveRate(pairKey: String, rateText: String)
}

class SharedPreferencesExchangeRateStore(context: Context) : ExchangeRateStore {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    override fun loadRate(pairKey: String): String? {
        return prefs.getString(KEY_PREFIX + pairKey, null)?.takeIf { isValidExchangeRate(it) }
    }

    override fun saveRate(pairKey: String, rateText: String) {
        prefs.edit()
            .putString(KEY_PREFIX + pairKey, rateText)
            .apply()
    }

    companion object {
        const val PREFS_NAME = "ledger_exchange_rate_prefs"
        const val KEY_PREFIX = "manual_rate:"
    }
}

/**
 * 記住使用者在新增／編輯記錄時明確輸入並保存的有效匯率。
 * 預設值、草稿自動帶入值或未完成/無效輸入不會覆蓋上一個有效值。
 */
class ExchangeRateMemory(private val store: ExchangeRateStore) {
    fun lastManualRate(source: String, target: String): String? {
        val pair = ExchangeRatePair.from(source, target) ?: return null
        return store.loadRate(pair.storageKey)
    }

    fun rememberManualRate(source: String, target: String, rateText: String): Boolean {
        val pair = ExchangeRatePair.from(source, target) ?: return false
        val normalizedRate = rateText.trim().takeIf { isValidExchangeRate(it) } ?: return false
        store.saveRate(pair.storageKey, normalizedRate)
        return true
    }

    fun defaultRate(source: String, target: String): String? {
        return if (source == JPY_CURRENCY && target == HKD_CURRENCY) {
            DEFAULT_JPY_HKD_RATE
        } else {
            null
        }
    }

    fun initialRateForNewEntry(source: String, target: String): String? {
        return lastManualRate(source, target) ?: defaultRate(source, target)
    }
}

fun isValidExchangeRate(rawRate: String?): Boolean {
    val rate = rawRate?.trim()?.toDoubleOrNull() ?: return false
    return rate.isFinite() && rate > 0.0
}

/**
 * 純狀態機：決定鍵盤狀態應如何帶入匯率。
 *
 * 回傳 null 代表「不要覆寫目前匯率」；例如正在編輯舊記錄、使用者本次已手動改過，
 * 或目前不是旅遊 JPY 轉 HKD 的輸入狀態。
 */
object ExchangeRateSelection {
    fun initialForNewJpyEntry(
        memory: ExchangeRateMemory,
        source: String = JPY_CURRENCY,
        target: String = HKD_CURRENCY
    ): String {
        return memory.initialRateForNewEntry(source, target) ?: DEFAULT_JPY_HKD_RATE
    }

    fun onCurrencyOrCategoryChanged(
        memory: ExchangeRateMemory,
        category: String?,
        sourceCurrency: String?,
        targetCurrency: String = HKD_CURRENCY,
        currentRateText: String,
        userEditedThisSession: Boolean,
        rateLockedFromRecord: Boolean,
        editingRecordId: String?
    ): String? {
        if (category != TRAVEL_CATEGORY || sourceCurrency != JPY_CURRENCY) return null

        // 編輯或複製舊記錄時，舊記錄自己的匯率優先，不能被新記錄的記憶值覆蓋。
        if (editingRecordId != null || rateLockedFromRecord) return null

        // 使用者正在本次鍵盤輸入中修改匯率時，切換幣別/分類也不應蓋掉其輸入。
        if (userEditedThisSession && currentRateText.isNotBlank()) return null

        return memory.initialRateForNewEntry(sourceCurrency, targetCurrency)
            ?: DEFAULT_JPY_HKD_RATE
    }

    fun shouldRememberOnSave(
        category: String?,
        usedCurrency: String?,
        userEditedThisSession: Boolean,
        rateText: String?
    ): Boolean {
        return category == TRAVEL_CATEGORY &&
            usedCurrency == JPY_CURRENCY &&
            userEditedThisSession &&
            isValidExchangeRate(rateText)
    }
}
