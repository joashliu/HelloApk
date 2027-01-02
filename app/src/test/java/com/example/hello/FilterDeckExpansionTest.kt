package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FilterDeckExpansionTest {
    private val machine = FilterDeckStateMachine

    @Test
    fun initialStateKeepsBothGroupsExpanded() {
        assertEquals(FilterDeckMode.BOTH, machine.initial())
        assertTrue(machine.isCategoryExpanded(FilterDeckMode.BOTH))
        assertTrue(machine.isDateExpanded(FilterDeckMode.BOTH))
    }

    @Test
    fun initialPartialCollapseKeepsOtherGroupExpanded() {
        val collapseCategory = machine.toggle(FilterDeckMode.BOTH, FilterDeckSection.CATEGORY)
        assertEquals(FilterDeckMode.DATE_ONLY, collapseCategory)
        assertFalse(machine.isCategoryExpanded(collapseCategory))
        assertTrue(machine.isDateExpanded(collapseCategory))

        val collapseDate = machine.toggle(FilterDeckMode.BOTH, FilterDeckSection.DATE)
        assertEquals(FilterDeckMode.CATEGORY_ONLY, collapseDate)
        assertTrue(machine.isCategoryExpanded(collapseDate))
        assertFalse(machine.isDateExpanded(collapseDate))
    }

    @Test
    fun singleOpenGroupSwitchesWhenOtherTriggerTapped() {
        val categoryOnly = FilterDeckMode.CATEGORY_ONLY
        val switchedToDate = machine.toggle(categoryOnly, FilterDeckSection.DATE)
        assertEquals(FilterDeckMode.DATE_ONLY, switchedToDate)
        assertFalse(machine.isCategoryExpanded(switchedToDate))
        assertTrue(machine.isDateExpanded(switchedToDate))

        val dateOnly = FilterDeckMode.DATE_ONLY
        val switchedToCategory = machine.toggle(dateOnly, FilterDeckSection.CATEGORY)
        assertEquals(FilterDeckMode.CATEGORY_ONLY, switchedToCategory)
        assertTrue(machine.isCategoryExpanded(switchedToCategory))
        assertFalse(machine.isDateExpanded(switchedToCategory))
    }

    @Test
    fun tappingOpenGroupCollapsesOnlyThatGroup() {
        assertEquals(
            FilterDeckMode.NONE,
            machine.toggle(FilterDeckMode.CATEGORY_ONLY, FilterDeckSection.CATEGORY)
        )
        assertEquals(
            FilterDeckMode.NONE,
            machine.toggle(FilterDeckMode.DATE_ONLY, FilterDeckSection.DATE)
        )
    }

    @Test
    fun collapsedStackOpensOnlyTappedGroup() {
        assertEquals(
            FilterDeckMode.CATEGORY_ONLY,
            machine.toggle(FilterDeckMode.NONE, FilterDeckSection.CATEGORY)
        )
        assertEquals(
            FilterDeckMode.DATE_ONLY,
            machine.toggle(FilterDeckMode.NONE, FilterDeckSection.DATE)
        )
    }

    @Test
    fun flingVelocityWithoutTopGeometryNeverExpands() {
        assertFalse(
            machine.canExpandOnFling(
                listAtTop = false,
                downwardTowardTop = true,
                collapseOffsetPx = 100f,
                velocityY = 1200f,
            )
        )
        assertFalse(
            machine.canExpandOnFling(
                listAtTop = true,
                downwardTowardTop = false,
                collapseOffsetPx = 100f,
                velocityY = 1200f,
            )
        )
        assertFalse(
            machine.canExpandOnFling(
                listAtTop = true,
                downwardTowardTop = true,
                collapseOffsetPx = 0f,
                velocityY = 1200f,
            )
        )
    }

    @Test
    fun fastDownwardFlingAtTopCanExpand() {
        assertTrue(
            machine.canExpandOnFling(
                listAtTop = true,
                downwardTowardTop = true,
                collapseOffsetPx = 100f,
                velocityY = 900f,
            )
        )
    }

    @Test
    fun topRestoreRequiresLeavingTopAndIdle() {
        val threshold = 2

        assertFalse(
            machine.canRestoreAfterScrollToTop(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffsetPx = 0,
                topThresholdPx = threshold,
                wasAwayFromTop = false,
                manuallyCollapsedAtTop = false,
                isScrollInProgress = false,
            )
        )
        assertFalse(
            machine.canRestoreAfterScrollToTop(
                firstVisibleItemIndex = 1,
                firstVisibleItemScrollOffsetPx = 0,
                topThresholdPx = threshold,
                wasAwayFromTop = true,
                manuallyCollapsedAtTop = false,
                isScrollInProgress = false,
            )
        )
        assertFalse(
            machine.canRestoreAfterScrollToTop(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffsetPx = 0,
                topThresholdPx = threshold,
                wasAwayFromTop = true,
                manuallyCollapsedAtTop = true,
                isScrollInProgress = false,
            )
        )
        assertFalse(
            machine.canRestoreAfterScrollToTop(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffsetPx = 0,
                topThresholdPx = threshold,
                wasAwayFromTop = true,
                manuallyCollapsedAtTop = false,
                isScrollInProgress = true,
            )
        )
        assertTrue(
            machine.canRestoreAfterScrollToTop(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffsetPx = 0,
                topThresholdPx = threshold,
                wasAwayFromTop = true,
                manuallyCollapsedAtTop = false,
                isScrollInProgress = false,
            )
        )
    }

    @Test
    fun selectionChangesKeepClickedValueAndToggleClear() {
        assertEquals("飲食", machine.nextSelection(null, "飲食"))
        assertEquals("交通", machine.nextSelection("飲食", "交通"))
        assertEquals(null, machine.nextSelection("飲食", "飲食"))
        assertEquals(null, machine.nextSelection(null, null))
    }

    @Test
    fun pinGeometryUsesSameGapForBandAndContentPadding() {
        val headerBottom = 320f
        val gap = 30f
        assertEquals(350f, machine.pinnedFilterBandTopRootPx(headerBottom, gap), 0.01f)
        assertEquals(350f, machine.filterContentPaddingTopPx(headerBottom, gap), 0.01f)
    }
}
