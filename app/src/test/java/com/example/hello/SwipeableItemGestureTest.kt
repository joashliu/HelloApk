package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 右滑操作 item 嘅跟手位移同鬆手吸附邊界測試。
 * 主列表同月曆 DayDetailPanel 共用 [SwipeableItemGesture]，
 * 確保 #153 嘅「左滑收合、未展開不出左鍵、無圖示直接改圖標」語義唔會被改壞。
 */
class SwipeableItemGestureTest {

    private val maxRight = 64f
    private val closeSlop = 10f

    private fun settle(
        start: Float,
        target: Float,
        hasIcon: Boolean = true,
    ) = SwipeableItemGesture.settleOnRelease(
        startOffset = start,
        targetOffset = target,
        maxRight = maxRight,
        closeSlopPx = closeSlop,
        hasIcon = hasIcon,
    )

    @Test
    fun openItem_dragLeftBeyondSlop_closes() {
        // 由全開位向左拖 14px（>10dp 門檻），鬆手收合。
        val r = settle(start = maxRight, target = 50f)
        assertEquals(0f, r.offset, 0.01f)
        assertFalse(r.triggerIconAction)
    }

    @Test
    fun openItem_smallLeftDrag_belowSlop_staysOpen() {
        // 只向左拖 6px（未過收合門檻），且仍在吸附閾值之上，保持展開，避免誤關。
        val r = settle(start = maxRight, target = 58f)
        assertEquals(maxRight, r.offset, 0.01f)
    }

    @Test
    fun closedItem_dragRightPastThreshold_snapsOpen() {
        val r = settle(start = 0f, target = 50f)
        assertEquals(maxRight, r.offset, 0.01f)
    }

    @Test
    fun closedItem_smallRightDrag_belowThreshold_springsClosed() {
        val r = settle(start = 0f, target = 20f)
        assertEquals(0f, r.offset, 0.01f)
    }

    @Test
    fun itemWithoutIcon_pastThreshold_triggersIconActionAndCloses() {
        // 無圖示項目唔會停喺空展開位，而是直接觸發改圖標並收合。
        val r = settle(start = 0f, target = 50f, hasIcon = false)
        assertEquals(0f, r.offset, 0.01f)
        assertTrue(r.triggerIconAction)
    }

    @Test
    fun closedItem_dragLeft_neverOpensLeftActions() {
        // 未展開時向左滑：跟手邏輯封頂 0，唔會產生任何左側操作位移。
        assertEquals(0f, SwipeableItemGesture.followDrag(0f, -20f, maxRight), 0.01f)
    }

    @Test
    fun followDrag_normalAndOverscrollDamp() {
        assertEquals(10f, SwipeableItemGesture.followDrag(0f, 10f, maxRight), 0.01f)
        // 越過展開位後向右用 0.35 阻尼，但仍可繼續 overscroll。
        assertEquals(73.5f, SwipeableItemGesture.followDrag(70f, 10f, maxRight), 0.01f)
    }

    @Test
    fun followDrag_leftClampsAtZero() {
        assertEquals(0f, SwipeableItemGesture.followDrag(20f, -100f, maxRight), 0.01f)
        assertEquals(15f, SwipeableItemGesture.followDrag(20f, -5f, maxRight), 0.01f)
    }
}
