package com.example.hello

/**
 * 記賬頁層次公式（純函數，唔掂 Compose 狀態）。
 *
 * 抽出嚟嘅原因：模糊對位、置頂門檻、Header 只准一個、模糊範圍唔伸出
 * 呢四條公式之前散喺 MainActivity 入面，座標漏加 contentPadding 之類嘅錯
 * 要等真機影相先知。抽做純函數之後有 unit test 鎖死（LayerMathTest），
 * 公式層面錯即刻紅燈。行為同抽出前完全一樣，唔改任何數值。
 */
object LayerMath {

    /**
     * 列表項目喺 root 座標嘅頂部 Y。
     *
     * visibleItemsInfo.offset 唔計 contentPadding（相對內容區起點），
     * 必須加返 beforeContentPadding；漏加會計少成段頂部 padding（約100dp），
     * 置頂提早切換、真 Header 仲喺 pin 線下面，變兩個重複（71.6 真機）。
     */
    fun itemRootY(
        listViewportTopInRoot: Float,
        beforeContentPadding: Int,
        itemOffset: Int
    ): Float = listViewportTopInRoot + beforeContentPadding + itemOffset

    /**
     * 模糊副本繪製時嘅 Y 平移量：副本同實體零偏離。
     *
     * 模糊帶頂喺 regionTopInRoot，列表視口頂喺 listViewportTopInRoot，
     * 平移之後副本嘅視口頂正正對返實體視口頂：
     * regionTopInRoot + blurCopyTranslateY(...) == listViewportTopInRoot。
     * 用錯原點（例如列表 Box 頂而唔係視口頂）就會成段模糊錯位（71.2 真機）。
     */
    fun blurCopyTranslateY(
        listViewportTopInRoot: Float,
        regionTopInRoot: Float
    ): Float = listViewportTopInRoot - regionTopInRoot

    /**
     * 置頂判斷：最後一個頂部已到/過 pin 線嘅 Header 喺 [headers] 入面嘅位置，
     * 冇就 null。
     *
     * [headers] 每項係 (列表 index, 可見時嘅 offset；唔可見就 null)。
     * 唔可見兼 index 細過 [firstVisibleIndex] 即已碌過視口頂，必然過咗 pin 線。
     * 唔可以用 firstVisibleItemIndex 做門檻：視口伸到畫面最頂，嗰陣要等
     * Header 碌過狀態欄先變，期間舊 Header 已俾推走、模糊帶仲蓋住下一日
     * 真 Header，令佢淡到消失（71.5 真機）。
     */
    fun pinnedHeaderPosition(
        headers: List<Pair<Int, Int?>>,
        firstVisibleIndex: Int,
        listViewportTopInRoot: Float,
        beforeContentPadding: Int,
        pinRootY: Float
    ): Int? {
        var result: Int? = null
        headers.forEachIndexed { position, (index, offset) ->
            val passed = if (offset != null) {
                itemRootY(listViewportTopInRoot, beforeContentPadding, offset) <= pinRootY + 1f
            } else {
                index < firstVisibleIndex
            }
            if (passed) result = position
        }
        return result
    }

    /**
     * 下一個 Header 推走置頂 Header 嘅距離：0（未埋身）到 -headerH（完全推走）。
     * 唔准推過頭，舊 Header 喺模糊帶頂裁走，唔升入 TopStats。
     */
    fun pushPx(nextHeaderRootY: Float, pinRootY: Float, headerHeightPx: Float): Float =
        (nextHeaderRootY - (pinRootY + headerHeightPx)).coerceIn(-headerHeightPx, 0f)

    /**
     * 真 Header（列表入面嗰個）嘅 alpha：置頂緊嗰日隱藏，永遠得一個 Header。
     * overlay 顯示 pinnedKey，真 Header 同日就 0，唔准清晰重影透出。
     */
    fun realHeaderAlpha(dateKey: String, pinnedKey: String?): Float =
        if (dateKey == pinnedKey) 0f else 1f

    /**
     * 真 Header alpha（按列表 index）：置頂嗰日同佢之前（已過 pin 線）嘅
     * 真 Header 全部隱藏。淨隱藏置頂嗰日唔夠：之前嘅日期 Header 仲喺
     * 上方透明統計／圖表區透出，同 TopStats 重疊（真機回報）。
     * 永遠只准 overlay 嗰一個 Header 見到。
     */
    fun realHeaderAlphaByIndex(headerIndex: Int?, pinnedIndex: Int?): Float =
        if (headerIndex != null && pinnedIndex != null && headerIndex <= pinnedIndex) 0f else 1f

    /**
     * 置頂帶頂夾實：唔准高過最新量度嘅 pin 位（記賬 TopStats 底／
     * 篩選成個 header 底）。pinnedState 係 derived 快照，量度更新嗰幀
     * 可能仲係舊 pin 位，帶頂用最新量度再夾一次，Header 停底邊唔穿入。
     */
    fun clampedPinRootY(snapshotPinRootY: Float, freshPinRootY: Float): Float =
        maxOf(snapshotPinRootY, freshPinRootY)

    /**
     * 置頂模糊帶實際高度（px）：下一個 Header 埋身嗰陣，帶底跟佢頂部走，
     * 唔准固定 88dp 蓋住推緊上嚟嘅新 Header。固定帶高嗰陣，舊 Header
     * 推走晒、新 Header 仲喺帶入面俾模糊副本加白罩蒙住，成個消失，
     * 切換置頂之後先出返嚟（72.3 真機四格圖）。帶底貼住新 Header 頂，
     * 新 Header 全程清晰，舊 Header 底同新 Header 頂相貼冇罅位。
     * [nextHeaderRootY] null（下一個 Header 未入可見範圍）用足 [maxBandPx]。
     */
    fun pinnedBandHeightPx(
        nextHeaderRootY: Float?,
        pinRootY: Float,
        maxBandPx: Float
    ): Float {
        if (nextHeaderRootY == null) return maxBandPx
        return (nextHeaderRootY - pinRootY).coerceIn(0f, maxBandPx)
    }

    /**
     * 模糊淡出開始位置（帶高比例）：帶高縮到 Header 高以下嗰陣，
     * 淡出段一齊縮走，全濃到帶底貼住新 Header 頂，唔留半截淡模糊
     * 蓋住新 Header。帶高足 88dp 嗰陣同舊常數一致（60/88）。
     */
    /**
     * 置頂帶即時幾何：(帶高, push)。layout 階段用列表即時位置計，
     * 唔用 composition 快照。下一個 Header 頂未到 pin+Header 高，
     * push 必定 0、帶高足額，舊 Header 完整停喺 TopStats 底，
     * 唔准因為快照慢一拍而留住縮入狀態（72.7 真機）。
     * 推緊嗰陣帶底貼新 Header 頂、舊底貼新頂，冇罅冇重疊。
     */
    fun livePinnedGeometry(
        nextHeaderRootY: Float?,
        pinRootY: Float,
        headerHeightPx: Float,
        maxBandPx: Float
    ): Pair<Float, Float> {
        if (nextHeaderRootY == null) return maxBandPx to 0f
        val bandH = pinnedBandHeightPx(nextHeaderRootY, pinRootY, maxBandPx)
        val push = pushPx(nextHeaderRootY, pinRootY, headerHeightPx)
        return bandH to push
    }

    fun pinnedBlurFadeStartFraction(bandHeightPx: Float, headerHeightPx: Float): Float {
        if (bandHeightPx <= 0f) return 1f
        return (headerHeightPx / bandHeightPx).coerceIn(0f, 1f)
    }

    /**
     * 清晰列表裁剪下界（root 座標）：置頂日期 Header 覆蓋範圍（頂到 Header 底，
     * 推走時跟實際帶高收細）只准出模糊副本，清晰實體唔准畫入去透出。
     * Header 下面嘅 28dp 淡出段保留清晰列表，畀模糊層平滑淡出到清晰；
     * 推走時帶高細過 Header 高，裁剪邊跟新 Header 頂走，唔會裁到新 Header。
     */
    fun pinnedHeaderClipBottomInRoot(
        bandTopInRoot: Float,
        bandHeightPx: Float,
        headerHeightPx: Float
    ): Float = bandTopInRoot + minOf(bandHeightPx.coerceAtLeast(0f), headerHeightPx.coerceAtLeast(0f))

    /** 置頂模糊帶高度（dp）：Header 60dp 加下面 28dp 淡出段。 */
    const val PINNED_BAND_HEIGHT_DP = 88f

    /** 日期 Header 高度（dp）。 */
    const val HEADER_HEIGHT_DP = 60f

    /**
     * 置頂模糊帶淡出開始位置（帶高比例）：模糊全濃到 Header 底先淡出，
     * 唔准淡入 Header 本身令佢變模糊（71.5 真機）。
     * 0.68 × 88dp = 59.84dp，同 Header 底 60dp 差唔夠 1dp。
     */
    const val PINNED_BLUR_FADE_START_FRACTION = 0.68f

    /**
     * 模糊區底邊（root 座標）：模糊只畫喺自己範圍入面，
     * 唔准向下伸出遮住日期 Header 同項目（71.2 真機大模糊層蓋住內容）。
     */
    fun blurRegionBottomInRoot(regionTopInRoot: Float, regionHeightPx: Float): Float =
        regionTopInRoot + regionHeightPx

    /**
     * 距離下一個本地午夜仲有幾多毫秒（加 1 秒緩衝，確保醒嗰陣已經過咗界）。
     * 月曆「今日」高亮用：瞓到午夜先醒更新，唔密密 polling 耗電。
     * 用 Calendar 計下一個午夜，夏令時間嗰日都啱，唔好用固定 24 小時減。
     */
    fun millisUntilNextMidnight(nowMillis: Long): Long {
        val cal = java.util.Calendar.getInstance()
        cal.timeInMillis = nowMillis
        cal.add(java.util.Calendar.DAY_OF_YEAR, 1)
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0)
        cal.set(java.util.Calendar.MINUTE, 0)
        cal.set(java.util.Calendar.SECOND, 0)
        cal.set(java.util.Calendar.MILLISECOND, 0)
        return (cal.timeInMillis - nowMillis).coerceAtLeast(1_000L) + 1_000L
    }
}
