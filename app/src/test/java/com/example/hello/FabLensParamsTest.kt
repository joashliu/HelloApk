package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * FAB 鏡片參數純邏輯測試。AGSL 本體無法喺 JVM 單測，
 * 但密度校準、邊界同參數合理性由呢度把關，確保唔會再出現固定 px 喺高密度機失效。
 */
class FabLensParamsTest {

    @Test
    fun params_scaleWithDensityAt56dp() {
        val mdpi = computeFabLensParams(56f, 1f)
        val xxhdpi = computeFabLensParams(56f, 3f)

        assertEquals(56f, mdpi.sizePx, 0.01f)
        assertEquals(168f, xxhdpi.sizePx, 0.01f)
        // 色散/內彎跟密度線性放大，唔係固定 px；73.87 提高到 1.8/1.5dp。
        assertEquals(1.8f, mdpi.chromaPx, 0.01f)
        assertEquals(5.4f, xxhdpi.chromaPx, 0.01f)
        assertEquals(1.5f, mdpi.bendPx, 0.01f)
        assertEquals(4.5f, xxhdpi.bendPx, 0.01f)
    }

    @Test
    fun params_keepCenterClearAndEdgeStrengthBounded() {
        val p = computeFabLensParams(56f, 3f)
        // 中央清晰區起點合理（約一半半徑），放大強度唔可以超過 1。
        assertTrue(p.edgeStart in 0.4f..0.6f)
        assertTrue(p.mag in 0f..1f)
        assertTrue(p.rimStrength in 0f..1f)
        // 色散/彎曲要係可見但唔會誇張到成個 FAB 變彩虹（每邊 <= 約 2.5dp）。
        assertTrue(p.chromaPx <= 2.5f * 3f)
        assertTrue(p.bendPx <= 2.5f * 3f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectZeroSize() {
        computeFabLensParams(0f, 3f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectNegativeDensity() {
        computeFabLensParams(56f, -1f)
    }
}
