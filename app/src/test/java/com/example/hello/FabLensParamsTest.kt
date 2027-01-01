package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * FAB backdrop 折射參數純邏輯測試（73.91 架構重做後）。
 * AGSL 本體無法喺 JVM 單測，密度校準由呢度把關。
 */
class FabLensParamsTest {

    @Test
    fun params_scaleWithDensity() {
        val mdpi = computeFabLensParams(1f)
        val xxhdpi = computeFabLensParams(3f)
        // 色散 1.4dp、內彎 3.5dp，跟密度線性放大，唔係固定 px。
        assertEquals(1.4f, mdpi.chromaPx, 0.01f)
        assertEquals(4.2f, xxhdpi.chromaPx, 0.01f)
        assertEquals(3.5f, mdpi.bendPx, 0.01f)
        assertEquals(10.5f, xxhdpi.bendPx, 0.01f)
    }

    @Test
    fun params_bounded() {
        val p = computeFabLensParams(3f)
        assertTrue(p.chromaPx <= 2.5f * 3f)
        assertTrue(p.bendPx <= 4f * 3f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectNegativeDensity() {
        computeFabLensParams(-1f)
    }
}
