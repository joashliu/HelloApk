package com.example.hello

/**
 * 日期分組列表嘅純版面邏輯。
 *
 * 一個日期 section 包含日期 Header、該日所有項目卡同底部間距，
 * 所以 Lazy 索引、釘頂計算同跳轉日期都必須以「section 起點」為準，
 * 唔可以再假設 Header、group、spacer 係三個獨立 item。
 */
object DateSectionLayout {
    const val HEADER_HEIGHT_DP = 60f

    /**
     * 計算每個可見日期 section 喺 LazyColumn 入面嘅 item index。
     *
     * @param dateKeys 已過濾掉整組刪除中嘅日期 key，順序同列表一致（由新到舊）
     * @param initialIndex LazyColumn 頭兩個固定 item 之後嘅起始 index
     * @param currentYear 目前年份；第一年分隔線保留現有「非本年先顯示」規則
     */
    fun sectionIndices(
        dateKeys: List<String>,
        initialIndex: Int = 2,
        currentYear: Int,
    ): Map<String, Int> {
        var nextIndex = initialIndex
        var previousVisibleYear: Int? = null
        val result = LinkedHashMap<String, Int>(dateKeys.size)

        dateKeys.forEach { dateKey ->
            val groupYear = dateKey.substringBefore('-').toIntOrNull()
            val showYearDivider = groupYear != null && (
                (previousVisibleYear == null && groupYear != currentYear) ||
                    (previousVisibleYear != null && groupYear != previousVisibleYear)
                )

            // 年份分隔線本身都佔一個 Lazy item。
            if (showYearDivider) nextIndex++
            if (groupYear != null) previousVisibleYear = groupYear

            result[dateKey] = nextIndex
            nextIndex++
        }

        return result
    }

    /**
     * 滾動/fling 或篩選模式切換期間，唔好讓日期 section 跑 placement spring。
     *
     * 快速 fling 會令 Lazy 項目回收、預取同可見位置快速變化；呢個時候若放置動畫
     * 用舊嘅 item 位置做起點，就可能出現 Header 同內容唔同步、項目短暫覆蓋 Header。
     * 真正新增/刪除仍由項目級動畫處理，而且只作用喺被變更嘅 item。
     */
    fun placementAnimationAllowed(
        isScrollInProgress: Boolean,
        isModeSwitching: Boolean,
    ): Boolean = !isScrollInProgress && !isModeSwitching

    /**
     * 釘頂 Header 嘅幾何資料是否已足夠計算。
     *
     * 篩選模式要等頂部資訊/篩選區實際量度完成；直屏一般模式要等 TopStats 底邊；
     * 橫屏改用狀態欄 inset 計 pin 位，所以唔依賴 TopStats 高度。
     *
     * 注意：唔可以用「listViewportTopInRoot == 0 且 rootTopInRoot == 0」作為
     * 未初始化判斷。列表視口為咗伸到狀態欄後面，正常佈局後亦可能係 0。
     */
    fun canResolvePinnedBand(
        listGeometryReady: Boolean,
        isFilterMode: Boolean,
        isLandscape: Boolean,
        headerHeightPx: Float,
        topStatsBottomInRoot: Float,
    ): Boolean = when {
        !listGeometryReady -> false
        isFilterMode -> headerHeightPx > 0f
        !isLandscape -> topStatsBottomInRoot > 0f
        else -> true
    }
}
