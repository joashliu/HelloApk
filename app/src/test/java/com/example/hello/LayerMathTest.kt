package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 鎖死記賬頁四條層次公式，對應真機出過嘅錯：
 * - 座標漏加 contentPadding → Header 重複兩個（71.6）
 * - 置頂門檻用錯 → Header 淡到消失／縮入 TopStats（71.5）
 * - 模糊副本原點用錯 → 成段模糊錯位（71.2）
 * - 模糊伸出範圍 → 大模糊層蓋住內容（71.2）
 */
class LayerMathTest {

    // ===== 模糊對位：itemRootY 必須計埋 beforeContentPadding =====

    @Test
    fun itemRootY_includesBeforeContentPadding() {
        // 視口頂 0、頂部 padding 300px（約100dp）、項目 offset -300：
        // 真位置啱啱喺視口頂。漏加 padding 會計成 -300，提早成段切換。
        assertEquals(0f, LayerMath.itemRootY(0f, 300, -300), 0.001f)
        assertEquals(500f, LayerMath.itemRootY(0f, 300, 200), 0.001f)
        assertEquals(620f, LayerMath.itemRootY(120f, 300, 200), 0.001f)
    }

    @Test
    fun blurCopyTranslateY_zeroOffsetAlignment() {
        // 模糊帶頂 + 平移量 == 視口頂，副本同實體零偏離
        val viewportTop = 0f
        for (regionTop in listOf(0f, 240f, 480f, 900f)) {
            val translate = LayerMath.blurCopyTranslateY(viewportTop, regionTop)
            assertEquals(viewportTop, regionTop + translate, 0.001f)
        }
        // 視口唔喺畫面最頂嗰陣一樣對齊
        val translate = LayerMath.blurCopyTranslateY(150f, 480f)
        assertEquals(150f, 480f + translate, 0.001f)
    }

    // ===== 置頂門檻：到 pin 線先切換，唔提早唔遲 =====

    // 場景：pin 線喺 root Y=480（TopStats 底），padding 300px，視口頂 0。
    // Header A index 2、Header B index 8。
    private fun pinnedPosition(
        offsetA: Int?,
        offsetB: Int?,
        firstVisibleIndex: Int
    ): Int? = LayerMath.pinnedHeaderPosition(
        headers = listOf(2 to offsetA, 8 to offsetB),
        firstVisibleIndex = firstVisibleIndex,
        listViewportTopInRoot = 0f,
        beforeContentPadding = 300,
        pinRootY = 480f
    )

    @Test
    fun pinned_noHeaderReachedPinLine_returnsNull() {
        // A 頂喺 root 600（offset 300），未到 pin 線 480，唔置頂
        assertNull(pinnedPosition(offsetA = 300, offsetB = 1500, firstVisibleIndex = 0))
    }

    @Test
    fun pinned_headerExactlyAtPinLine_becomesCurrent() {
        // A 頂啱啱到 pin 線：offset = 480 - 300 = 180
        assertEquals(0, pinnedPosition(offsetA = 180, offsetB = 1400, firstVisibleIndex = 0))
    }

    @Test
    fun pinned_doesNotSwitchEarlyWhenPaddingCounted() {
        // 71.6 重複 Header 場景：B 頂仲喺 pin 線下面約100dp（300px），
        // 即 root Y=780、offset=480。漏加 padding 會計成 480<=480 提早切換，
        // 真 B 仲喺下面，變兩個。正確計法 current 仍然係 A。
        assertEquals(0, pinnedPosition(offsetA = -400, offsetB = 480, firstVisibleIndex = 3))
    }

    @Test
    fun pinned_switchesWhenNextHeaderReachesPinLine() {
        // B 頂到 pin 線（offset 180）先切換去 B，唔遲：唔使等佢碌過狀態欄
        assertEquals(1, pinnedPosition(offsetA = -900, offsetB = 180, firstVisibleIndex = 5))
    }

    @Test
    fun pinned_headerScrolledOutOfView_countsAsPassed() {
        // A 已經碌出視口（唔可見、index 細過 firstVisible），B 未到 pin 線
        assertEquals(0, pinnedPosition(offsetA = null, offsetB = 900, firstVisibleIndex = 4))
        // 兩個都碌出視口：最後嗰個係 current
        assertEquals(1, pinnedPosition(offsetA = null, offsetB = null, firstVisibleIndex = 12))
    }

    @Test
    fun pinned_headerBelowViewport_notPassed() {
        // B 唔可見但 index 大過 firstVisible（仲喺視口下面），唔算過 pin 線
        assertEquals(0, pinnedPosition(offsetA = -400, offsetB = null, firstVisibleIndex = 3))
    }

    // ===== Header 只准一個 =====

    @Test
    fun realHeaderAlpha_pinnedDayHidden_othersVisible() {
        assertEquals(0f, LayerMath.realHeaderAlpha("2026-12-16", "2026-12-16"), 0.001f)
        assertEquals(1f, LayerMath.realHeaderAlpha("2026-12-15", "2026-12-16"), 0.001f)
        assertEquals(1f, LayerMath.realHeaderAlpha("2026-12-16", null), 0.001f)
    }

    @Test
    fun exactlyOneHeaderVisible_whenPinned() {
        // overlay 顯示 pinnedKey 嗰陣，真 Header 同日必須隱藏，
        // 可見 Header 總數永遠係 1
        val pinnedKey = "2026-12-16"
        val overlayVisible = 1
        val realVisible = if (LayerMath.realHeaderAlpha(pinnedKey, pinnedKey) > 0f) 1 else 0
        assertEquals(1, overlayVisible + realVisible)
    }

    // ===== push：推走距離封頂，唔升入 TopStats =====

    @Test
    fun pushPx_clampedBetweenZeroAndMinusHeaderHeight() {
        val pin = 480f
        val headerH = 180f // 60dp
        // 下一個 Header 未埋身：唔推
        assertEquals(0f, LayerMath.pushPx(pin + headerH + 50f, pin, headerH), 0.001f)
        // 啱啱掂到置頂 Header 底：開始推
        assertEquals(0f, LayerMath.pushPx(pin + headerH, pin, headerH), 0.001f)
        // 推一半
        assertEquals(-90f, LayerMath.pushPx(pin + 90f, pin, headerH), 0.001f)
        // 完全推走封頂，唔會推過頭升入 TopStats
        assertEquals(-headerH, LayerMath.pushPx(pin - 500f, pin, headerH), 0.001f)
    }

    // ===== 模糊範圍唔伸出 =====

    @Test
    fun pinnedBlurFade_startsAtHeaderBottom_notInsideHeader() {
        // 淡出開始位置要貼住 Header 底（60dp），差唔夠 1dp，
        // 唔准淡入 Header 本身令佢變模糊
        val fadeStartDp =
            LayerMath.PINNED_BLUR_FADE_START_FRACTION * LayerMath.PINNED_BAND_HEIGHT_DP
        assertTrue(
            "fade start $fadeStartDp must be within 1dp of header bottom",
            kotlin.math.abs(fadeStartDp - LayerMath.HEADER_HEIGHT_DP) < 1f
        )
        // 淡出段存在：帶高大過 Header 高
        assertTrue(LayerMath.PINNED_BAND_HEIGHT_DP > LayerMath.HEADER_HEIGHT_DP)
    }

    @Test
    fun blurRegionBottom_staysWithinRegion() {
        // 頂部區模糊底邊 == 區底，唔向下伸出遮 Header／項目
        assertEquals(480f, LayerMath.blurRegionBottomInRoot(0f, 480f), 0.001f)
        assertEquals(744f, LayerMath.blurRegionBottomInRoot(480f, 264f), 0.001f)
    }

    // ===== 真 Header 全隱藏 + pin 位夾實 =====

    @Test
    fun realHeaderAlphaByIndex_hidesPinnedAndEarlierHeaders() {
        // 置頂 index 8：之前（2）同置頂（8）真 Header 隱藏，之後（14）照顯示
        assertEquals(0f, LayerMath.realHeaderAlphaByIndex(2, 8), 0.001f)
        assertEquals(0f, LayerMath.realHeaderAlphaByIndex(8, 8), 0.001f)
        assertEquals(1f, LayerMath.realHeaderAlphaByIndex(14, 8), 0.001f)
        // 未置頂全部顯示
        assertEquals(1f, LayerMath.realHeaderAlphaByIndex(2, null), 0.001f)
    }

    @Test
    fun clampedPinRootY_neverAboveFreshMeasurement() {
        // 舊快照 pin 高過最新 TopStats 底：夾返落最新底邊，唔穿入
        assertEquals(500f, LayerMath.clampedPinRootY(420f, 500f), 0.001f)
        assertEquals(500f, LayerMath.clampedPinRootY(500f, 420f), 0.001f)
    }

    // ===== 模糊帶底跟新 Header 頂（72.3 真機：推到成個唔見咗）=====

    @Test
    fun pinnedBandHeight_shrinksToNextHeaderTop_neverCoversIt() {
        val pin = 480f
        val maxBand = 264f // 88dp
        // 下一個 Header 未入可見範圍：用足帶高
        assertEquals(maxBand, LayerMath.pinnedBandHeightPx(null, pin, maxBand), 0.001f)
        // 下一個 Header 仲喺帶底下面：用足帶高
        assertEquals(maxBand, LayerMath.pinnedBandHeightPx(pin + 400f, pin, maxBand), 0.001f)
        // 新 Header 入咗帶範圍：帶底貼住佢頂，唔蓋住佢
        assertEquals(200f, LayerMath.pinnedBandHeightPx(pin + 200f, pin, maxBand), 0.001f)
        // 推到一半：帶高得返半個 Header，舊 Header 上半裁走、新 Header 清晰相貼
        assertEquals(90f, LayerMath.pinnedBandHeightPx(pin + 90f, pin, maxBand), 0.001f)
        // 新 Header 到 pin 線：帶高 0，切換置頂冇空窗
        assertEquals(0f, LayerMath.pinnedBandHeightPx(pin, pin, maxBand), 0.001f)
        assertEquals(0f, LayerMath.pinnedBandHeightPx(pin - 50f, pin, maxBand), 0.001f)
    }

    @Test
    fun pinnedBand_oldBottomTouchesNextTop_noGapNoOverlap() {
        // 推走全程：舊 Header 底（pin+push+headerH）== 新 Header 頂，
        // 帶底（pin+bandH）== 新 Header 頂，冇罅位、冇重疊、冇消失段
        val pin = 480f
        val headerH = 180f
        val maxBand = 264f
        var nextY = pin + maxBand
        while (nextY >= pin) {
            val push = LayerMath.pushPx(nextY, pin, headerH)
            val bandH = LayerMath.pinnedBandHeightPx(nextY, pin, maxBand)
            if (nextY <= pin + headerH) {
                assertEquals(nextY, pin + push + headerH, 0.001f)
            }
            assertEquals(nextY, pin + bandH, 0.001f)
            nextY -= 15f
        }
    }

    @Test
    fun pinnedBlurFadeStart_shrinksWithBand() {
        val headerH = 180f
        // 足帶高：同舊常數一致 60/88
        assertEquals(
            LayerMath.PINNED_BLUR_FADE_START_FRACTION,
            LayerMath.pinnedBlurFadeStartFraction(264f, headerH), 0.01f
        )
        // 帶高縮到 Header 高：全濃到帶底，冇淡出段蓋新 Header
        assertEquals(1f, LayerMath.pinnedBlurFadeStartFraction(headerH, headerH), 0.001f)
        assertEquals(1f, LayerMath.pinnedBlurFadeStartFraction(90f, headerH), 0.001f)
        assertEquals(1f, LayerMath.pinnedBlurFadeStartFraction(0f, headerH), 0.001f)
    }

    @Test
    fun millisUntilNextMidnight_wakesJustAfterMidnight() {
        fun at(day: Int, h: Int, m: Int, s: Int): Long {
            val c = java.util.Calendar.getInstance()
            c.set(2026, java.util.Calendar.DECEMBER, day, h, m, s)
            c.set(java.util.Calendar.MILLISECOND, 0)
            return c.timeInMillis
        }
        // 23:59:30 瞓 31 秒（30 秒到午夜 + 1 秒緩衝），醒嗰陣已係新一日
        assertEquals(31_000L, LayerMath.millisUntilNextMidnight(at(18, 23, 59, 30)))
        // 啱啱過午夜 00:00:30：瞓差唔多成日，唔會即刻再醒
        assertEquals(86_371_000L, LayerMath.millisUntilNextMidnight(at(19, 0, 0, 30)))
        // 中午：12 小時 + 1 秒
        assertEquals(43_201_000L, LayerMath.millisUntilNextMidnight(at(19, 12, 0, 0)))
    }

    @Test
    fun livePinnedGeometry_atRest_headerFullSizeNeverShrunk() {
        val pin = 300f; val headerH = 180f; val maxBand = 264f
        // 下一個 Header 未埋身：push 0、帶高足額，Header 完整停 TopStats 底
        var g = LayerMath.livePinnedGeometry(null, pin, headerH, maxBand)
        assertEquals(maxBand, g.first, 0.001f); assertEquals(0f, g.second, 0.001f)
        g = LayerMath.livePinnedGeometry(pin + headerH + 200f, pin, headerH, maxBand)
        assertEquals(maxBand, g.first, 0.001f); assertEquals(0f, g.second, 0.001f)
        // 啱啱掂到舊 Header 底：仍然完整，唔縮
        g = LayerMath.livePinnedGeometry(pin + headerH, pin, headerH, maxBand)
        assertEquals(0f, g.second, 0.001f)
        // 推緊：舊底貼新頂，帶底貼新頂
        g = LayerMath.livePinnedGeometry(pin + 90f, pin, headerH, maxBand)
        assertEquals(90f, g.first, 0.001f)
        assertEquals(pin + 90f, pin + g.second + headerH, 0.001f)
        // 碌返落去（新 Header 離開）：即刻回復完整，唔留縮入狀態
        g = LayerMath.livePinnedGeometry(pin + headerH + 50f, pin, headerH, maxBand)
        assertEquals(0f, g.second, 0.001f)
    }

    @Test
    fun pinnedHeaderClipBottom_clipsHeaderOnlyAndNeverNextHeader() {
        val bandTop = 300f
        val headerH = 180f
        val maxBand = 264f
        // 靜止：只裁到置頂 Header 底（480），保留 28dp 淡出段畀模糊層過渡
        assertEquals(
            bandTop + headerH,
            LayerMath.pinnedHeaderClipBottomInRoot(bandTop, maxBand, headerH),
            0.001f
        )
        // 新 Header 進入淡出段（bandH 220 > 180）：仍然只裁到 Header 底
        assertEquals(
            bandTop + headerH,
            LayerMath.pinnedHeaderClipBottomInRoot(bandTop, 220f, headerH),
            0.001f
        )
        // 推走緊（bandH 90 < 180）：跟新 Header 頂走，唔裁新 Header
        assertEquals(
            bandTop + 90f,
            LayerMath.pinnedHeaderClipBottomInRoot(bandTop, 90f, headerH),
            0.001f
        )
        // 帶高 0 或負數：退回帶頂
        assertEquals(bandTop, LayerMath.pinnedHeaderClipBottomInRoot(bandTop, 0f, headerH), 0.001f)
        assertEquals(bandTop, LayerMath.pinnedHeaderClipBottomInRoot(bandTop, -10f, headerH), 0.001f)
    }
}
