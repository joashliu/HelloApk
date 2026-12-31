package com.example.hello

import kotlin.math.abs

/**
 * 月曆跨年 Header 跟手動畫的邊界判斷。
 *
 * 月曆標題用 -1／0／+1 三個月份頁一起 roll（見 MainActivity 的月份 Box）。
 * 只有當這個三頁窗口真正跨年份時，年份才需要跟著位移；同年份切月維持靜態。
 *
 * @param baseYear 目前（起始）月份所屬年份
 * @param prevYear 上一個月頁（delta=-1）的年份
 * @param nextYear 下一個月頁（delta=+1）的年份
 */
fun calendarYearWindowCrosses(baseYear: Int, prevYear: Int, nextYear: Int): Boolean =
    baseYear != prevYear || baseYear != nextYear

/**
 * 年份頁隨翻頁位移的透明度：位於中心（offset≈0）時全透明顯示，
 * 越偏離中心越淡，到一個月頁寬時歸零。用於跨年時新舊年份交叉淡入淡出，
 * 避免兩個年份在中間重疊成模糊字。
 *
 * @param offsetPx 該年份頁相對中心的水平位移（px）
 * @param stepPx 一個月份頁的寬度（px），需 > 0
 */
fun calendarYearPageAlpha(offsetPx: Float, stepPx: Float): Float {
    if (stepPx <= 0f) return 1f
    return (1f - abs(offsetPx) / stepPx).coerceIn(0f, 1f)
}
