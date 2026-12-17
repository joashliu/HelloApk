package com.example.hello

import java.util.Calendar

/**
 * 月曆「一行星期」狀態嘅滑動規則（純函數）。
 *
 * 當日詳情完全展開、格仔收剩一行星期嗰陣，左右滑係切上星期／下星期
 * （選中日 ±7 日），唔係切上個月／下個月同一日。其他狀態（未選日、
 * 詳情未完全展開）照舊切月份。
 */
object CalendarWeekMath {

    /** 詳情完全展開先算一行星期狀態；收起途中唔好中途轉規則。 */
    fun isWeekSwipeState(hasSelectedDay: Boolean, collapseP: Float): Boolean =
        hasSelectedDay && collapseP >= 0.95f

    data class Ymd(val year: Int, val month: Int, val day: Int) {
        val monthKey: String get() = "$year-${pad2(month)}"
    }

    /** 選中日加減 [deltaWeeks] 個星期，跨月跨年自動處理。 */
    fun shiftWeeks(year: Int, month: Int, day: Int, deltaWeeks: Int): Ymd {
        val cal = Calendar.getInstance().apply {
            clear()
            set(year, month - 1, day)
            add(Calendar.DAY_OF_MONTH, deltaWeeks * 7)
        }
        return Ymd(
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    /** [ymd] 喺佢所屬月份格仔入面第幾行（0 起）。 */
    fun rowIndexInMonth(ymd: Ymd): Int {
        val cal = Calendar.getInstance().apply {
            clear()
            set(ymd.year, ymd.month - 1, 1)
        }
        val firstDayOffset = cal.get(Calendar.DAY_OF_WEEK) - 1
        return (firstDayOffset + ymd.day - 1) / 7
    }

    /** [ymd] 喺星期入面第幾格（0=星期日），切星期前後不變。 */
    fun colIndex(ymd: Ymd): Int {
        val cal = Calendar.getInstance().apply {
            clear()
            set(ymd.year, ymd.month - 1, ymd.day)
        }
        return cal.get(Calendar.DAY_OF_WEEK) - 1
    }
}
