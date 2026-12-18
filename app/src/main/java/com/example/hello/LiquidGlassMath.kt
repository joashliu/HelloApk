package com.example.hello

/**
 * Liquid Glass 導航欄藥丸公式（純函數，唔掂 Compose 狀態）。
 *
 * 藥丸唔係均勻 scale：底下 icon/文字俾透鏡折射，取樣點向中心拉，
 * 拉力近邊緣大、中心細（凸透鏡/水滴感）；藥丸本體㩒住脹出條欄、
 * 先 squash 後脹，鬆手 spring overshoot/undershoot 彈兩下。
 * AGSL shader 入面嘅常數同呢度 lensPull 一致，改一邊要改埋另一邊。
 */
object LiquidGlassMath {

    /** 折射拉力上限：strength=1、邊緣 r2=1 時取樣點向中心拉 16%。 */
    const val LENS_MAX_PULL = 0.16f

    /** 中心保留拉力比例：中心放大少但唔係零，先有整體放大感。 */
    const val LENS_CENTER_RATIO = 0.35f

    /** 邊緣色散上限（取樣比例差），極輕微，唔可以明顯。 */
    const val CHROMATIC_MAX = 0.006f

    /**
     * 取樣點向中心拉嘅比例 k：sample = center + (coord-center)*(1-k)。
     * r2 係正規化距離平方（中心 0、邊緣約 1），strength 係㩒壓進度 0..1
     * （spring overshoot 可以略大過 1，封頂 1.2 唔好拉到變形過火）。
     */
    fun lensPull(r2: Float, strength: Float): Float {
        val s = strength.coerceIn(0f, 1.2f)
        val r = r2.coerceIn(0f, 1f)
        return s * LENS_MAX_PULL * (LENS_CENTER_RATIO + (1f - LENS_CENTER_RATIO) * r)
    }

    /**
     * 透鏡中心（layer 座標）：navLensLayer 係成行 icon 嘅 layer，
     * shader coord 係 layer 座標，唔係藥丸局部座標。中心必須係
     * 藥丸而家位置嘅中心（offset + pad + 藥丸一半），唔可以寫死
     * 藥丸尺寸一半——寫死咗藥丸去到右邊 tab，取樣就向第一格
     * 中心拉，成個 icon 移晒位（72.4 真機回報）。
     */
    fun lensCenterX(pillOffsetPx: Float, pillPadPx: Float, pillInnerWidthPx: Float): Float =
        pillOffsetPx + pillPadPx + pillInnerWidthPx * 0.5f

    fun lensCenterY(pillPadPx: Float, pillInnerHeightPx: Float): Float =
        pillPadPx + pillInnerHeightPx * 0.5f

    /**
     * 取樣映射（同 shader 一致）：sample = center + (coord-center)*(1-k)。
     * coord 正正喺中心時 sample 必須等於中心，任何 tab 位置都零偏離；
     * 呢個係藥丸停喺掣上方時 icon/文字同下邊對齊嘅保證。
     */
    fun lensSample(coord: Float, center: Float, r2: Float, strength: Float): Float =
        center + (coord - center) * (1f - lensPull(r2, strength))

    /** 色散量：跟 r2 同 strength 走，中心零、邊緣先有。 */
    fun chromatic(r2: Float, strength: Float): Float =
        strength.coerceIn(0f, 1.2f) * CHROMATIC_MAX * r2.coerceIn(0f, 1f)

    /**
     * 藥丸水平縮放：㩒住脹闊少少（+7%），squash 嗰下反而再闊啲
     * （壓扁向兩邊擠）。squash 係 -1..0，-1 係壓到最扁嗰刻。
     * press 可以 overshoot/undershoot，封頂唔好彈到離譜。
     */
    fun pillScaleX(press: Float, squash: Float): Float {
        val p = press.coerceIn(-0.35f, 1.25f)
        val q = squash.coerceIn(-1f, 0f)
        return 1f + 0.07f * p - 0.03f * q
    }

    /**
     * 藥丸垂直縮放：㩒住脹高 +24%，溢出條欄上下（液體脹出嚟）；
     * squash 嗰下壓扁 -5%。鬆手 press undershoot 去負數，
     * 藥丸縮細過原狀再彈返，係嗰種彈兩下嘅來源。
     */
    fun pillScaleY(press: Float, squash: Float): Float {
        val p = press.coerceIn(-0.35f, 1.25f)
        val q = squash.coerceIn(-1f, 0f)
        return 1f + 0.24f * p + 0.05f * q
    }

    /** 陰影高度 dp：㩒住浮起，影變大；鬆手跟 press 彈返。 */
    fun pillShadowDp(press: Float): Float =
        6f + 10f * press.coerceIn(-0.35f, 1.25f)
}
