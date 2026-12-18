package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 鎖死 Liquid Glass 藥丸公式：
 * - 折射拉力中心細、邊緣大（非均勻放大，唔係成塊 scale）
 * - 色散極輕微、中心零
 * - 藥丸㩒住脹高溢出條欄、squash 壓扁擠闊、鬆手 undershoot 縮細過原狀
 */
class LiquidGlassMathTest {

    @Test
    fun lensPull_edgeStrongerThanCenter() {
        val center = LiquidGlassMath.lensPull(0f, 1f)
        val mid = LiquidGlassMath.lensPull(0.5f, 1f)
        val edge = LiquidGlassMath.lensPull(1f, 1f)
        assertTrue(center > 0f)
        assertTrue(center < mid)
        assertTrue(mid < edge)
        assertEquals(LiquidGlassMath.LENS_MAX_PULL, edge, 0.0001f)
    }

    @Test
    fun lensPull_zeroWhenNotPressed() {
        assertEquals(0f, LiquidGlassMath.lensPull(1f, 0f), 0.0001f)
        assertEquals(0f, LiquidGlassMath.lensPull(0f, 0f), 0.0001f)
    }

    @Test
    fun lensPull_overshootClamped() {
        // spring overshoot 去到 2 都唔可以拉到變形過火
        assertEquals(
            LiquidGlassMath.lensPull(1f, 1.2f),
            LiquidGlassMath.lensPull(1f, 2f), 0.0001f
        )
    }

    @Test
    fun chromatic_subtleAndZeroAtCenter() {
        assertEquals(0f, LiquidGlassMath.chromatic(0f, 1f), 0.0001f)
        assertTrue(LiquidGlassMath.chromatic(1f, 1f) <= 0.01f)
    }

    @Test
    fun pillScale_pressedBulgesTallerThanWide() {
        // 脹高幅度要大過脹闊，先溢出條欄上下有液體感
        assertTrue(LiquidGlassMath.pillScaleY(1f, 0f) > LiquidGlassMath.pillScaleX(1f, 0f))
        assertEquals(1.24f, LiquidGlassMath.pillScaleY(1f, 0f), 0.0001f)
        assertEquals(1f, LiquidGlassMath.pillScaleY(0f, 0f), 0.0001f)
        assertEquals(1f, LiquidGlassMath.pillScaleX(0f, 0f), 0.0001f)
    }

    @Test
    fun pillScale_squashFlattensAndWidens() {
        assertTrue(LiquidGlassMath.pillScaleY(0f, -1f) < 1f)
        assertTrue(LiquidGlassMath.pillScaleX(0f, -1f) > 1f)
    }

    @Test
    fun pillScale_releaseUndershootShrinksBelowRest() {
        // 鬆手 spring undershoot：press 負數，藥丸縮細過原狀再彈返
        assertTrue(LiquidGlassMath.pillScaleY(-0.2f, 0f) < 1f)
        assertTrue(LiquidGlassMath.pillScaleX(-0.2f, 0f) < 1f)
    }

    @Test
    fun pillShadow_liftsWhenPressed() {
        assertEquals(6f, LiquidGlassMath.pillShadowDp(0f), 0.0001f)
        assertEquals(16f, LiquidGlassMath.pillShadowDp(1f), 0.0001f)
    }
}
