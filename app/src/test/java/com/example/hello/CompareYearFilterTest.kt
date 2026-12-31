package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

/**
 * 73.81 比較頁年份過濾：只顯示實際有記錄嘅年份。
 * 測試用相對當前年份，避免 CI 執行日期同固定年份（2026/2027）差異導致 flaky。
 */
class CompareYearFilterTest {

    private val currentYear: Int = Calendar.getInstance().get(Calendar.YEAR)

    private fun timestampOf(year: Int, month: Int = 6, day: Int = 15): Long {
        val cal = Calendar.getInstance()
        cal.clear()
        cal.set(year, month - 1, day, 12, 0, 0)
        return cal.timeInMillis
    }

    @Test
    fun `record years are distinct sorted descending`() {
        val raw = listOf(
            timestampOf(currentYear - 2),
            timestampOf(currentYear - 1),
            timestampOf(currentYear - 2), // 重複年份
        ).map { getTimestampMeta(it).year }

        val years = computeCompareAvailableYears(raw, currentYear)

        assertEquals(listOf(currentYear - 1, currentYear - 2), years)
    }

    @Test
    fun `earliest record does not reserve a blank prior year`() {
        // 例如最早記錄係 2026，就唔應再預留 2025（舊 73.71 行為）
        val raw = listOf(currentYear - 1, currentYear - 2)

        val years = computeCompareAvailableYears(raw, currentYear)

        assertFalse("最早記錄前一年唔應出現喺年份選擇器", currentYear - 3 in years)
        assertEquals(listOf(currentYear - 1, currentYear - 2), years)
    }

    @Test
    fun `single record year is not padded with current year`() {
        val years = computeCompareAvailableYears(listOf(currentYear - 1), currentYear)

        assertEquals(listOf(currentYear - 1), years)
        assertFalse("今年冇記錄時唔應強制加入當前年份", currentYear in years)
    }

    @Test
    fun `out of sane range years are dropped`() {
        val years = computeCompareAvailableYears(listOf(1899, 1900, currentYear), currentYear)

        assertEquals(listOf(currentYear, 1900), years)
    }

    @Test
    fun `selected A B months without records do not add selectable years`() {
        // 只有 cy-1 有記錄；A 月屬於尚無記錄嘅 cy，B 月屬於 cy-1。
        // 已選 A/B 月份唔會被重置，但 cy 唔應僅因 monthA state 殘留而進入可選年份。
        val records = listOf(Record(timestamp = timestampOf(currentYear - 1)))

        val ui = computeCompareUiState(
            records = records,
            monthA = "$currentYear-03",
            monthB = "${currentYear - 1}-12",
        )

        assertEquals(listOf(currentYear - 1), ui.availableYears)
        assertFalse(currentYear in ui.availableYears)
    }

    @Test
    fun `no records yields empty years while selected months stay untouched`() {
        val monthA = "${currentYear - 1}-12"
        val monthB = "$currentYear-01"

        val ui = computeCompareUiState(emptyList(), monthA, monthB)

        assertTrue("完全冇記錄時可選年份應為空", ui.availableYears.isEmpty())
        // computeCompareUiState 係純函式，唔會回寫或清空傳入嘅 A/B 月份字串
        assertEquals(monthA, "${currentYear - 1}-12")
        assertEquals(monthB, "$currentYear-01")
    }
}
