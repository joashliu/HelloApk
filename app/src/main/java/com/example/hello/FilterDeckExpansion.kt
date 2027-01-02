package com.example.hello

/**
 * 篩選區類別／日期 Chips 的互斥展開狀態。
 *
 * 首次進入篩選頁保留舊版體驗：兩組同時展開（[BOTH]）。使用者第一次手動收合其中一組時，
 * 另一組保持展開；進入單組展開或完全收合後，改為 accordion 規則：
 * 打開一組會收合另一組，再點已展開組的觸發掣則收合該組。
 */
enum class FilterDeckMode {
    BOTH,
    CATEGORY_ONLY,
    DATE_ONLY,
    NONE,
}

enum class FilterDeckSection {
    CATEGORY,
    DATE,
}

object FilterDeckStateMachine {
    fun initial(): FilterDeckMode = FilterDeckMode.BOTH

    /**
     * 點擊某一組的展開／收合觸發掣。
     *
     * - [FilterDeckMode.BOTH] 下收合 A，只讓 B 留下來，不強制連帶收合 B。
     * - 單組展開時點另一組＝切換；點同一組＝收合。
     * - 完全收合時點任一組，只展開該組。
     */
    fun toggle(current: FilterDeckMode, section: FilterDeckSection): FilterDeckMode = when (current) {
        FilterDeckMode.BOTH -> when (section) {
            FilterDeckSection.CATEGORY -> FilterDeckMode.DATE_ONLY
            FilterDeckSection.DATE -> FilterDeckMode.CATEGORY_ONLY
        }
        FilterDeckMode.CATEGORY_ONLY -> when (section) {
            FilterDeckSection.CATEGORY -> FilterDeckMode.NONE
            FilterDeckSection.DATE -> FilterDeckMode.DATE_ONLY
        }
        FilterDeckMode.DATE_ONLY -> when (section) {
            FilterDeckSection.CATEGORY -> FilterDeckMode.CATEGORY_ONLY
            FilterDeckSection.DATE -> FilterDeckMode.NONE
        }
        FilterDeckMode.NONE -> when (section) {
            FilterDeckSection.CATEGORY -> FilterDeckMode.CATEGORY_ONLY
            FilterDeckSection.DATE -> FilterDeckMode.DATE_ONLY
        }
    }

    fun isCategoryExpanded(mode: FilterDeckMode): Boolean =
        mode == FilterDeckMode.BOTH || mode == FilterDeckMode.CATEGORY_ONLY

    fun isDateExpanded(mode: FilterDeckMode): Boolean =
        mode == FilterDeckMode.BOTH || mode == FilterDeckMode.DATE_ONLY

    /** 點擊非目前選項時切換；點擊目前選項的明確清除邏輯保留給既有篩選狀態。 */
    fun nextSelection(current: String?, clicked: String?): String? =
        if (clicked == current) null else clicked

    /**
     * fling 過程中不准因 velocity 或未到頂而自動打開篩選 Chips。
     *
     * 只有 fling 開始時已經在頂部、方向是向下（朝頂部恢復）且篩選區先前被跟手收合，
     * 才允許 fling 動畫把篩選區展開。列表尚未到頂時，即使 velocity 很大也只應由列表滾動接管。
     */
    fun canExpandOnFling(
        listAtTop: Boolean,
        downwardTowardTop: Boolean,
        collapseOffsetPx: Float,
        velocityY: Float,
        velocityThresholdPxPerSecond: Float = 800f,
    ): Boolean = listAtTop &&
        downwardTowardTop &&
        collapseOffsetPx > 0f &&
        kotlin.math.abs(velocityY) > velocityThresholdPxPerSecond

    /**
     * 列表滾到頂後，是否可由「從下方滾回頂部」的明確滾動餘量恢復篩選區。
     *
     * 使用者從未離開頂部、或剛剛在頂部手動收合時，不應因 idle／殘留 velocity 被立刻打開。
     */
    fun canRestoreAfterScrollToTop(
        firstVisibleItemIndex: Int,
        firstVisibleItemScrollOffsetPx: Int,
        topThresholdPx: Int,
        wasAwayFromTop: Boolean,
        manuallyCollapsedAtTop: Boolean,
        isScrollInProgress: Boolean,
    ): Boolean = firstVisibleItemIndex == 0 &&
        firstVisibleItemScrollOffsetPx <= topThresholdPx &&
        wasAwayFromTop &&
        !manuallyCollapsedAtTop &&
        !isScrollInProgress

    /** 篩選模式釘頂線與列表 content padding 必須共用的淨間距。 */
    const val PINNED_GAP_DP = 10f

    fun pinnedFilterBandTopRootPx(headerBottomInRootPx: Float, gapPx: Float): Float =
        headerBottomInRootPx + gapPx

    fun filterContentPaddingTopPx(
        headerBottomRelativeToRootPx: Float,
        gapPx: Float,
    ): Float = headerBottomRelativeToRootPx + gapPx
}

/**
 * 篩選區頂部觸發列與網格收合的幾何規則。
 *
 * 類別／日期 trigger 固定由真實頂部 Row 左右排列；網格只在各自 trigger 下方展開，
 * 滾動收合時網格高度跟手縮為 0。這樣日期 trigger 不會沿用舊版絕對座標停在時間軸、
 * 圖表或日期分組 Header 上。
 */
object FilterDeckGeometry {
    fun triggerWidthDp(totalWidthDp: Float, gapDp: Float): Float =
        (totalWidthDp - gapDp) / 2f

    fun triggerRightXpx(leftXpx: Float, triggerWidthPx: Float, gapPx: Float): Float =
        leftXpx + triggerWidthPx + gapPx

    fun gridShellHeightScale(
        manualExpandProgress: Float,
        scrollCollapseProgress: Float,
    ): Float =
        manualExpandProgress.coerceIn(0f, 1f) *
            (1f - scrollCollapseProgress.coerceIn(0f, 1f))

    fun gridShellHeightPx(
        naturalHeightPx: Float,
        manualExpandProgress: Float,
        scrollCollapseProgress: Float,
    ): Float =
        naturalHeightPx.coerceAtLeast(0f) *
            gridShellHeightScale(manualExpandProgress, scrollCollapseProgress)

    /**
     * 日期分組 Header 必須位於整個篩選 deck 底部再加統一間距；
     * 頂部 trigger 自身底邊不得越過 deck 底部。
     */
    fun dateHeaderTopPx(filterDeckBottomPx: Float, gapPx: Float): Float =
        filterDeckBottomPx + gapPx

    fun triggerBottomPx(triggerTopPx: Float, triggerHeightPx: Float): Float =
        triggerTopPx + triggerHeightPx
}
