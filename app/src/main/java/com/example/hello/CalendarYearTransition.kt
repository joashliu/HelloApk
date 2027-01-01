package com.example.hello

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor

/**
 * 月曆跨年 Header 跟手動畫：某一幀要繪製嘅一個年份頁。
 *
 * @param delta 對應月份三頁 roll 嘅偏移（-1／0／+1）
 * @param year 該頁年份
 * @param offsetPx 相對中心嘅水平位移（px），同月份文字使用同一條翻頁進度
 * @param alpha 0..1 透明度，用於跨年新舊年份交叉淡入淡出
 */
data class CalendarYearPage(
    val delta: Int,
    val year: Int,
    val offsetPx: Float,
    val alpha: Float,
)

/**
 * 依「實際翻頁進度」決定年份 Header 要點畫，而唔係用當前月份常駐嘅相鄰年份窗口。
 *
 * 月份以 -1／0／+1 三頁 roll，翻頁進度 [scrollQ] 為一個月頁寬度嘅倍數：
 * 負數=往後月、正數=往前月；中心頁對應 delta ≈ -scrollQ。
 *
 * 只有正在互相滑動嘅兩個相鄰月頁（floor/ceil 包住中心）年份唔同，先係真正跨年，
 * 此時回傳兩個分開滑動＋淡入淡出嘅年份頁。若兩頁同年（例如 12 月滑去 11 月，
 * 雖然 12 月嘅常駐窗口含下年 1 月，但本次方向係同年），則回傳單一居中、靜態嘅年份。
 *
 * @param prevYear  delta=-1 月頁嘅年份
 * @param baseYear  delta=0 月頁（起始／當前月）嘅年份
 * @param nextYear  delta=+1 月頁嘅年份
 * @param scrollQ   翻頁進度（單位：月頁寬），會收斂到 -1..1
 * @param stepPx    一個月頁寬度（px），用於位移與透明度換算
 */
fun calendarYearRollPages(
    prevYear: Int,
    baseYear: Int,
    nextYear: Int,
    scrollQ: Float,
    stepPx: Float,
): List<CalendarYearPage> {
    val q = scrollQ.coerceIn(-1f, 1f)
    fun yearAt(delta: Int): Int = when (delta) {
        -1 -> prevYear
        1 -> nextYear
        else -> baseYear
    }

    // 中心頁對應 delta = -q；包住中心嘅兩個整數 delta 即係正在切換嘅兩個月頁。
    val centerDelta = -q
    val dLo = floor(centerDelta).toInt()
    val dHi = ceil(centerDelta).toInt()

    // 停在定位（q 為整數）或兩頁同年：年份保持居中靜態，唔做位移／淡入淡出。
    if (dLo == dHi || yearAt(dLo) == yearAt(dHi)) {
        val staticYear = if (dLo == dHi) yearAt(dLo) else baseYear
        return listOf(CalendarYearPage(0, staticYear, 0f, 1f))
    }

    // 真正跨年：新舊年份跟月份同一進度分開滑動，並按偏離中心程度淡入淡出。
    return listOf(dLo, dHi).map { delta ->
        val offsetPx = (q + delta) * stepPx
        val alpha = if (stepPx <= 0f) {
            1f
        } else {
            (1f - abs(offsetPx) / stepPx).coerceIn(0f, 1f)
        }
        CalendarYearPage(delta, yearAt(delta), offsetPx, alpha)
    }
}

/**
 * 年份動畫錨點（base 月）嘅同步規則。
 *
 * 程序化箭嘴／今日跳月時，`currentMonthKey` 會即時更新，但 `safeMonthKey` 要等
 * 背景計算嘅 `calendarUi` 到達先翻；若年份喺 title roll 途中跟住翻轉，
 * 會令 delta 映射同 alpha 即時重算，睇落像「偵測太遲、再播一次」。
 *
 * 因此翻頁動畫進行中（[animating]=true）凍結喺翻頁開始時嘅 [frozenKey]；
 * 動畫結束、標題歸位後（false）先同步到最新嘅 [settledKey]。
 * 拖曳 swipe commit 係 offset 歸零同 `safeMonthKey` 翻轉同一刻發生，
 * 歸位後先同步，唔會喺 commit 後觸發任何重播。
 */
fun calendarYearAnchorForFrame(
    animating: Boolean,
    settledKey: String,
    frozenKey: String,
): String = if (animating) frozenKey else settledKey
