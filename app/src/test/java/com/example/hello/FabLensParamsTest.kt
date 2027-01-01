package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.hypot

/**
 * FAB Liquid Glass 參數純邏輯測試（73.92）。
 * AGSL 本體無法喺 JVM 單測，密度校準、範圍夾限同光線方向由呢度把關。
 */
class FabLensParamsTest {

    @Test
    fun params_scaleWithDensity() {
        val mdpi = computeFabLensParams(1f)
        val xxhdpi = computeFabLensParams(3f)
        // 預設色散 0.65dp、內彎 2.2dp，跟密度線性放大，唔係固定 px。
        assertEquals(0.65f, mdpi.chromaPx, 0.01f)
        assertEquals(1.95f, xxhdpi.chromaPx, 0.01f)
        assertEquals(2.2f, mdpi.bendPx, 0.01f)
        assertEquals(6.6f, xxhdpi.bendPx, 0.01f)
    }

    @Test
    fun params_boundedAndClamped() {
        val extreme = FabGlassConfig(
            refractionStrength = 2.0f,
            rimStartRatio = 0.1f,
            chromaDp = 10f,
            rimBendDp = 20f,
            specularStrength = 2.0f,
            centerTintAlpha = 0.9f,
            rimTintAlpha = 0.9f,
        )
        val p = computeFabLensParams(3f, config = extreme)
        assertTrue(p.refractionStrength <= 0.45f)
        assertTrue(p.rimStartRatio >= 0.35f)
        assertTrue(p.chromaPx <= 1.5f * 3f)
        assertTrue(p.bendPx <= 4.5f * 3f)
        assertTrue(p.specularStrength <= 0.7f)
        assertTrue(p.centerTintAlpha <= 0.18f)
        assertTrue(p.rimTintAlpha <= 0.35f)
    }

    @Test
    fun lightDirection_isUnitVectorAndRespondsToOffset() {
        val base = computeFabLensParams(2f, lightAngleOffsetDeg = 0f)
        val shifted = computeFabLensParams(2f, lightAngleOffsetDeg = 12f)
        assertEquals(1f, hypot(base.lightDirX, base.lightDirY), 0.001f)
        assertEquals(1f, hypot(shifted.lightDirX, shifted.lightDirY), 0.001f)
        assertTrue(base.lightDirX != shifted.lightDirX || base.lightDirY != shifted.lightDirY)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectNegativeDensity() {
        computeFabLensParams(-1f)
    }
}
