package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DateSectionLayoutTest {
    @Test
    fun `first current-year section starts after fixed items without year divider`() {
        val indices = DateSectionLayout.sectionIndices(
            dateKeys = listOf("2027-01-12"),
            currentYear = 2027,
        )

        assertEquals(mapOf("2027-01-12" to 2), indices)
    }

    @Test
    fun `first historical year gets divider before its section`() {
        val indices = DateSectionLayout.sectionIndices(
            dateKeys = listOf("2026-10-31", "2026-10-24"),
            currentYear = 2027,
        )

        // item 2 = 2026 年份分隔線；item 3 = 第一個日期 section；item 4 = 第二個。
        assertEquals(
            mapOf(
                "2026-10-31" to 3,
                "2026-10-24" to 4,
            ),
            indices,
        )
    }

    @Test
    fun `year transition adds exactly one divider and one index per date section`() {
        val indices = DateSectionLayout.sectionIndices(
            dateKeys = listOf(
                "2027-01-12",
                "2026-12-31",
                "2026-12-30",
            ),
            currentYear = 2027,
        )

        // 2027-01-12: index 2；2026 divider: index 3；2026-12-31: index 4；
        // 同一年嘅下一個日期只加 1，唔會再插年份分隔線。
        assertEquals(
            mapOf(
                "2027-01-12" to 2,
                "2026-12-31" to 4,
                "2026-12-30" to 5,
            ),
            indices,
        )
    }

    @Test
    fun `multiple year transitions add one divider for each new year`() {
        val indices = DateSectionLayout.sectionIndices(
            dateKeys = listOf(
                "2027-01-02",
                "2026-12-31",
                "2025-12-31",
            ),
            currentYear = 2027,
        )

        assertEquals(
            mapOf(
                "2027-01-02" to 2,
                "2026-12-31" to 4,
                "2025-12-31" to 6,
            ),
            indices,
        )
    }

    @Test
    fun `placement animation is disabled during fling and mode switching`() {
        assertTrue(
            DateSectionLayout.placementAnimationAllowed(
                isScrollInProgress = false,
                isModeSwitching = false,
            ),
        )
        assertFalse(
            DateSectionLayout.placementAnimationAllowed(
                isScrollInProgress = true,
                isModeSwitching = false,
            ),
        )
        assertFalse(
            DateSectionLayout.placementAnimationAllowed(
                isScrollInProgress = false,
                isModeSwitching = true,
            ),
        )
    }

    @Test
    fun `pinned band waits for valid geometry but does not reject zero root coordinates`() {
        assertFalse(
            DateSectionLayout.canResolvePinnedBand(
                listGeometryReady = false,
                isFilterMode = false,
                isLandscape = false,
                headerHeightPx = 100f,
                topStatsBottomInRoot = 200f,
            ),
        )
        assertFalse(
            DateSectionLayout.canResolvePinnedBand(
                listGeometryReady = true,
                isFilterMode = true,
                isLandscape = false,
                headerHeightPx = 0f,
                topStatsBottomInRoot = 200f,
            ),
        )
        assertTrue(
            DateSectionLayout.canResolvePinnedBand(
                listGeometryReady = true,
                isFilterMode = true,
                isLandscape = false,
                headerHeightPx = 100f,
                topStatsBottomInRoot = 200f,
            ),
        )
        assertFalse(
            DateSectionLayout.canResolvePinnedBand(
                listGeometryReady = true,
                isFilterMode = false,
                isLandscape = false,
                headerHeightPx = 100f,
                topStatsBottomInRoot = 0f,
            ),
        )
        assertTrue(
            DateSectionLayout.canResolvePinnedBand(
                listGeometryReady = true,
                isFilterMode = false,
                isLandscape = true,
                headerHeightPx = 0f,
                topStatsBottomInRoot = 0f,
            ),
        )
    }
}
