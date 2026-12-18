package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CalendarWeekMathTest {

    @Test
    fun `only fully expanded detail swipes by week`() {
        assertTrue(CalendarWeekMath.isWeekSwipeState(true, 1f))
        assertTrue(CalendarWeekMath.isWeekSwipeState(true, 0.95f))
        assertFalse(CalendarWeekMath.isWeekSwipeState(true, 0.5f))
        assertFalse(CalendarWeekMath.isWeekSwipeState(false, 1f))
    }

    @Test
    fun `13 to 19 week right swipe goes to 6 to 12`() {
        // 2026-12-15（週二）喺 13-19 嗰行，上星期係 12-08，嗰行 6-12
        val prev = CalendarWeekMath.shiftWeeks(2026, 12, 15, -1)
        assertEquals(CalendarWeekMath.Ymd(2026, 12, 8), prev)
        assertEquals(CalendarWeekMath.colIndex(CalendarWeekMath.Ymd(2026, 12, 15)),
            CalendarWeekMath.colIndex(prev))
        assertEquals(CalendarWeekMath.rowIndexInMonth(CalendarWeekMath.Ymd(2026, 12, 15)) - 1,
            CalendarWeekMath.rowIndexInMonth(prev))
    }

    @Test
    fun `next week adds seven days not one month`() {
        assertEquals(CalendarWeekMath.Ymd(2026, 12, 22),
            CalendarWeekMath.shiftWeeks(2026, 12, 15, 1))
    }

    @Test
    fun `cross month and cross year`() {
        assertEquals(CalendarWeekMath.Ymd(2026, 11, 25),
            CalendarWeekMath.shiftWeeks(2026, 12, 2, -1))
        assertEquals("2026-11", CalendarWeekMath.shiftWeeks(2026, 12, 2, -1).monthKey)
        assertEquals(CalendarWeekMath.Ymd(2027, 1, 5),
            CalendarWeekMath.shiftWeeks(2026, 12, 29, 1))
        assertEquals(CalendarWeekMath.Ymd(2026, 12, 29),
            CalendarWeekMath.shiftWeeks(2027, 1, 5, -1))
    }
}
