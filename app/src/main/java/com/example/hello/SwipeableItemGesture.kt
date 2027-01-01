package com.example.hello

/**
 * 記賬項目右滑操作嘅純手勢狀態機（73.86 抽出）。
 *
 * 主記賬列表同月曆 DayDetailPanel 都用同一組 [SwipeableRecordItem]，
 * 吸附/收合/誤觸門檻唔可以兩邊各自實作而 divergence。
 *
 * 語義（同 #153）：
 * - 未展開時向左滑**唔會**彈出任何左側操作鍵（左側無动作），offset 封頂 0。
 * - 已展開（起點貼近最大右滑距離）時，向左拖超過 [closeSlopPx] 先喺鬆手收合；
 *   輕微拖動唔會誤關。
 * - 向右拖超過 65% 閾值先吸附展開；若項目本身無圖示（[hasIcon]=false），
 *   鬆手時改為直接觸發「改圖標」動作並收合，而唔係停喺一個空嘅展開位。
 */
object SwipeableItemGesture {

    /**
     * 跟手拖拽期間嘅位移更新（對應 onHorizontalDrag）。
     *
     * @param current 拖動前/上一幀 offset（px）
     * @param delta   本幀水平增量（px，正=向右）
     * @param maxRight 展開位總寬度（px）
     */
    fun followDrag(current: Float, delta: Float, maxRight: Float): Float = when {
        // 越過展開位後繼續向右，用 0.35 阻尼但唔硬性封頂（保留 overscroll 手感）。
        delta > 0f -> current + delta * if (current > maxRight) 0.35f else 1f
        // 向左收合：只喺已展開/展開中（current>0）生效，未展開時不允許越過 0。
        delta < 0f && current > 0f -> (current + delta).coerceAtLeast(0f)
        else -> current
    }

    /** 鬆手吸附結果。 */
    data class Settle(
        /** 最終 offset（px）；0 表示收合。 */
        val offset: Float,
        /** 是否應觸發「改圖標」（無圖示項目拖過閾值時）。 */
        val triggerIconAction: Boolean = false,
    )

    /**
     * 鬆手時依起點、當前 offset 同門檻決定吸附目標。
     *
     * @param startOffset 拖曳開始時嘅 offset
     * @param targetOffset 鬆手當下嘅 offset
     * @param maxRight 展開位總寬度（px）
     * @param closeSlopPx 已展開時向左收合所需嘅最小拖距（px）
     * @param hasIcon 項目是否已有圖示（有圖示先會停喺展開鍵，否則直接觸發改圖標）
     */
    fun settleOnRelease(
        startOffset: Float,
        targetOffset: Float,
        maxRight: Float,
        closeSlopPx: Float,
        hasIcon: Boolean,
    ): Settle {
        val dist = targetOffset - startOffset
        return when {
            // 由全開位向左拖超過收合門檻：鬆手即收。0.5f 係起點判定嘅誤差容忍。
            startOffset >= maxRight - 0.5f && dist < -closeSlopPx ->
                Settle(0f)

            // 向右拖過展開閾值：有圖示就吸附，無圖示就直接開改圖標並收合。
            targetOffset > maxRight * OPEN_THRESHOLD ->
                if (hasIcon) Settle(maxRight)
                else Settle(0f, triggerIconAction = true)

            // 其餘情況（拖幅不足、或向左但未過收合門檻）一律彈返關閉。
            else -> Settle(0f)
        }
    }

    /** 展開吸附閾值（佔最大右滑距離比例）。 */
    const val OPEN_THRESHOLD = 0.65f
}
