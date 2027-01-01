package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 月曆跨年 Header 跟手動畫的邊界純邏輯測試。
 *
 * 重點：12 月的常駐 -1/0/+1 窗口含下年 1 月，但「本次」若係 12→11（同年），
 * 年份必須完全靜態；只有實際滑動方向上的兩個月頁跨年時先 roll。
 *
 * 注意：現有 CI 只執行 assembleDebug（不跑 testDebugUnitTest），
 * 本測試供本地／日後開啟單測時把關。
 */
class CalendarYearTransitionTest {

    private val step = 74f

    /** 同年切月：返回單一居中、零位移、全不透明嘅靜態年份。 */
    private fun assertStatic(pages: List<CalendarYearPage>, expectedYear: Int) {
        assertEquals(1, pages.size)
        assertEquals(expectedYear, pages[0].year)
        assertEquals(0f, pages[0].offsetPx, 0.001f)
        assertEquals(1f, pages[0].alpha, 0.001f)
    }

    @Test
    fun decToNov_sameYear_evenThoughWindowContainsNextJan_isStatic() {
        // base=2026-12，窗口 prev=2026-11、next=2027-01；但本次向前滑（q>0）去 11 月，
        // 正在切換嘅 12 月／11 月都係 2026，唔應有年份 roll 或淡入淡出。
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2026,
            nextYear = 2027,
            scrollQ = 0.5f,
            stepPx = step,
        )
        assertStatic(pages, 2026)
    }

    @Test
    fun novToDec_sameYear_isStatic() {
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2026,
            nextYear = 2026,
            scrollQ = -0.5f,
            stepPx = step,
        )
        assertStatic(pages, 2026)
    }

    @Test
    fun decToJan_forwardCrossYear_rollsTwoYearsWithSameProgress() {
        // 2026-12 -> 2027-01，q=-0.5：舊年向左、新年由右入，各自半透明。
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2026,
            nextYear = 2027,
            scrollQ = -0.5f,
            stepPx = step,
        )
        assertEquals(2, pages.size)
        val old = pages.first { it.year == 2026 }
        val new = pages.first { it.year == 2027 }
        assertEquals(-0.5f * step, old.offsetPx, 0.01f)
        assertEquals(0.5f * step, new.offsetPx, 0.01f)
        assertEquals(0.5f, old.alpha, 0.001f)
        assertEquals(0.5f, new.alpha, 0.001f)
        // 兩頁分開一個月頁寬，唔會重疊。
        assertTrue(kotlin.math.abs(old.offsetPx - new.offsetPx) >= step * 0.99f)
    }

    @Test
    fun janToDec_backwardCrossYear_rollsReverseDirection() {
        // 2027-01 -> 2026-12，q=+0.5：2027 向右走、2026 由左入。
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2027,
            nextYear = 2027,
            scrollQ = 0.5f,
            stepPx = step,
        )
        assertEquals(2, pages.size)
        val old = pages.first { it.year == 2027 }
        val new = pages.first { it.year == 2026 }
        assertEquals(0.5f * step, old.offsetPx, 0.01f)
        assertEquals(-0.5f * step, new.offsetPx, 0.01f)
    }

    @Test
    fun atRestQZero_showsBaseCentered() {
        val pages = calendarYearRollPages(2026, 2026, 2027, 0f, step)
        assertStatic(pages, 2026)
    }

    @Test
    fun fullyCommittedQMinusOne_showsTargetYearCentered() {
        // 滑到盡（q=-1）：中心已是下年 1 月，只顯示 2027 且居中。
        val pages = calendarYearRollPages(2026, 2026, 2027, -1f, step)
        assertStatic(pages, 2027)
    }

    @Test
    fun fullyCommittedQPlusOne_showsPrevYearCentered() {
        val pages = calendarYearRollPages(2027, 2027, 2027, 1f, step)
        assertStatic(pages, 2026)
    }

    @Test
    fun dragHalfwayThenReverse_returnsToStaticBase() {
        // 跨年拖到一半（兩頁 roll），反向拉回 q=0 後應收斂回單一靜態年份，
        // 唔會卡住或殘留第二個年份。
        val halfway = calendarYearRollPages(2026, 2026, 2027, -0.5f, step)
        assertEquals(2, halfway.size)
        val back = calendarYearRollPages(2026, 2026, 2027, 0f, step)
        assertStatic(back, 2026)
    }

    @Test
    fun qIsClampedAndAlphaInUnitRange() {
        val overshoot = calendarYearRollPages(2026, 2026, 2027, -1.6f, step)
        // 收斂到 q=-1，只留目標年。
        assertEquals(1, overshoot.size)
        assertEquals(2027, overshoot[0].year)
        overshoot.forEach {
            assertTrue(it.alpha in 0f..1f)
        }
        // step 無效時兜底為全不透明，避免除零。
        val badStep = calendarYearRollPages(2026, 2026, 2027, -0.5f, 0f)
        assertEquals(2, badStep.size)
        badStep.forEach { assertEquals(1f, it.alpha, 0.001f) }
    }

    @Test
    fun rapidSameYearSwipes_neverProducesCrossYearPages() {
        // 連續快速喺同年月份之間切（11<->12、1<->2），任何進度都唔應出現兩個年份頁。
        listOf(-0.9f, -0.5f, -0.1f, 0.1f, 0.5f, 0.9f).forEach { q ->
            val pages = calendarYearRollPages(2026, 2026, 2026, q, step)
            assertEquals("q=$q 應為單一靜態年份", 1, pages.size)
            assertEquals(2026, pages[0].year)
        }
    }

    @Test
    fun anchorFrozenDuringTitleRollAndSyncedWhenSettled() {
        // 程序化箭嘴：title roll 途中 safeMonthKey 因背景計算延遲翻轉，
        // 年份基準要凍結喺翻頁開始時嘅 key，避免 delta 映射/alpha 重算造成重播。
        val frozen = "2026-12"
        val settledLate = "2027-01"
        assertEquals(
            frozen,
            calendarYearAnchorForFrame(
                animating = true,
                settledKey = settledLate,
                frozenKey = frozen,
            ),
        )
        // 標題歸位（swipe commit offset 歸零／titleRoll 停）後先同步到新月。
        assertEquals(
            settledLate,
            calendarYearAnchorForFrame(
                animating = false,
                settledKey = settledLate,
                frozenKey = frozen,
            ),
        )
    }

    @Test
    fun swipeCommitDoesNotReplayYearAnchor() {
        // swipe commit：safeMonthKey 翻 target 同 offset 歸零同一刻發生，
        // 歸位狀態下 anchor 直接取最新 key，唔會保留舊 key 再觸發一次 roll。
        val target = "2027-01"
        val anchor = calendarYearAnchorForFrame(
            animating = false,
            settledKey = target,
            frozenKey = "2026-12",
        )
        assertEquals(target, anchor)
    }

    @Test
    fun janToFeb_firstSwipeAfterEnteringNewYear_isStatic() {
        // Joash 關鍵重現：2026-12->2027-01 跨年後，第一次 2027-01->02 仍誤播。
        // 1 月常駐窗口含上年 12 月（prevYear=2026），但本次往後滑動中嘅兩頁係
        // 1 月/2 月，全部 2027，必須靜態；唔可以用窗口是否含異年作充分條件。
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2027,
            nextYear = 2027,
            scrollQ = -0.5f,
            stepPx = step,
        )
        assertStatic(pages, 2027)
    }

    @Test
    fun decToNov_backwardSameYear_isStaticEvenThoughWindowContainsJan() {
        // 同類：12 月窗口含下年 1 月，但 12->11 往前滑動中係 12 月/11 月，同年靜態。
        val pages = calendarYearRollPages(
            prevYear = 2026,
            baseYear = 2026,
            nextYear = 2027,
            scrollQ = 0.5f,
            stepPx = step,
        )
        assertStatic(pages, 2026)
    }

    @Test
    fun crossYearCommitThenFirstSameYearSwipe_doesNotReplay() {
        // 模擬完整序列：2026-12 -> 2027-01 跨年（跟手兩頁），settle 歸位、anchor 同步到 1 月；
        // 之後第一次 2027-01 -> 02 同年切月，必須只回傳靜態 2027，唔會重播跨年動畫。
        val duringCross = calendarYearRollPages(
            prevYear = 2026, baseYear = 2026, nextYear = 2027,
            scrollQ = -0.5f, stepPx = step,
        )
        assertEquals(2, duringCross.size)

        // settle：q 歸零，anchor 由 frozen 2026-12 同步到 settled 2027-01。
        val anchorAfterCommit = calendarYearAnchorForFrame(
            animating = false, settledKey = "2027-01", frozenKey = "2026-12",
        )
        assertEquals("2027-01", anchorAfterCommit)
        val settled = calendarYearRollPages(
            prevYear = 2026, baseYear = 2027, nextYear = 2027,
            scrollQ = 0f, stepPx = step,
        )
        assertStatic(settled, 2027)

        // 抵達新年後第一次同年往後滑（1->2）：移動中兩頁同年，靜態。
        val firstSameYearSwipe = calendarYearRollPages(
            prevYear = 2026, baseYear = 2027, nextYear = 2027,
            scrollQ = -0.5f, stepPx = step,
        )
        assertStatic(firstSameYearSwipe, 2027)
    }

    @Test
    fun febToMar_alsoStaticAfterWindowFullyInsideYear() {
        // 2 月窗口已全部係 2027（Joash 回報 2->3 唔播），斷言保持靜態。
        val pages = calendarYearRollPages(
            prevYear = 2027, baseYear = 2027, nextYear = 2027,
            scrollQ = -0.5f, stepPx = step,
        )
        assertStatic(pages, 2027)
    }
}
