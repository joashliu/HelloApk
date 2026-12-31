package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 月曆跨年 Header 跟手動畫的邊界純邏輯測試。
 * 注意：現有 CI 只執行 assembleDebug（不跑 testDebugUnitTest），
 * 本測試供本地／日後開啟單測時把關。
 */
class CalendarYearTransitionTest {

    @Test
    fun sameYearMonthSwipe_windowDoesNotCross() {
        // 2026-11 -> 2026-12：三個月頁都在同年，年份不應跟著位移。
        assertFalse(
            calendarYearWindowCrosses(
                baseYear = 2026,
                prevYear = 2026,
                nextYear = 2026,
            ),
        )
    }

    @Test
    fun crossYearForward_decToJan_windowCrosses() {
        // 2026-12 往後翻到 2027-01：窗口含 2026 與 2027。
        assertTrue(
            calendarYearWindowCrosses(
                baseYear = 2026,
                prevYear = 2026,
                nextYear = 2027,
            ),
        )
    }

    @Test
    fun crossYearBackward_janToDec_windowCrosses() {
        // 2027-01 往前翻回 2026-12（反向滑回）。
        assertTrue(
            calendarYearWindowCrosses(
                baseYear = 2027,
                prevYear = 2026,
                nextYear = 2027,
            ),
        )
    }

    @Test
    fun alphaIsFullAtCenterAndZeroOneStepAway() {
        val step = 74f
        assertEquals(1f, calendarYearPageAlpha(0f, step), 0.001f)
        assertEquals(0.5f, calendarYearPageAlpha(step * 0.5f, step), 0.001f)
        assertEquals(0f, calendarYearPageAlpha(step, step), 0.001f)
        assertEquals(0f, calendarYearPageAlpha(-step, step), 0.001f)
    }

    @Test
    fun alphaClampsToUnitRange() {
        val step = 74f
        // 超出一個月頁寬（例如過度滑動）不應出現負透明度或 >1。
        assertEquals(0f, calendarYearPageAlpha(step * 1.5f, step), 0.001f)
        assertEquals(0f, calendarYearPageAlpha(-step * 1.5f, step), 0.001f)
        // step 無效時兜底為全不透明，避免除零。
        assertEquals(1f, calendarYearPageAlpha(10f, 0f), 0.001f)
    }

    @Test
    fun forwardSwipeWithinSameYear_keepsStaticWindow() {
        // 從 2026-06 往後連續翻，相鄰月仍同年：不啟用跨年 roll。
        assertFalse(
            calendarYearWindowCrosses(
                baseYear = 2026,
                prevYear = 2026,
                nextYear = 2026,
            ),
        )
    }
}
