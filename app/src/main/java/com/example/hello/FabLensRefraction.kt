package com.example.hello

import android.graphics.RuntimeShader
import android.util.Log
import androidx.annotation.RequiresApi

/**
 * FAB 凸透鏡折射（73.91 架構重做）。
 *
 * 前三版（73.88–73.90）失敗根因：用 Haze 0.6.2 hazeChild 做「背景取樣」，
 * 但 Haze 係模糊庫——blurRadius=0 + tint=Transparent 時 hazeChild 實際
 * 幾乎唔畫嘢，AGSL 扭曲嘅係透明像素，真機見到嘅 -55.0 只係透鏡後面
 * 真背景直通，零變形。調 mag/bend/modifier 次序都救唔到，因為取樣
 * 來源根本係空。
 *
 * 73.91 改用導航藥丸已驗證嘅同一架構：頁面內容錄入 GraphicsLayer
 * （navBlurLayer，FAB 喺錄影範圍外），FAB 喺自己圓形 clip 入面
 * drawLayer 嗰份錄影，layer.renderEffect 掛呢個 AGSL，shader 以
 * FAB 圓心（layer 座標）做徑向折射取樣。取樣到嘅係未模糊原內容，
 * 背後數字/圖標過透鏡邊緣會真彎曲移位。
 *
 * 量化（56dp FAB，radius=28dp）：edge=smoothstep(0.15,1,rn)，
 * 取樣半徑乘 (1-0.52*edge) 再沿法線內彎 bendPx*edge^2。
 * rn=1（邊緣）：取樣點收縮到 0.48R，位移約 0.52*28+3.5 ≈ 18dp；
 * rn=0.8：edge≈0.86，位移約 0.45*22.4+2.6 ≈ 12.6dp；
 * rn=0.5：edge≈0.36，位移約 0.19*14+0.45 ≈ 3.1dp；
 * 中心 rn<0.15 近乎原樣。唔疊 rim/高光圈，FAB 淨一條外圈描邊。
 */
data class FabLensParams(
    /** 邊緣最大 RGB 分離（px），按密度校準。 */
    val chromaPx: Float,
    /** 邊緣沿法線額外內彎位移（px），按密度校準。 */
    val bendPx: Float,
)

fun computeFabLensParams(density: Float): FabLensParams {
    require(density > 0f) { "density must be > 0" }
    return FabLensParams(
        chromaPx = 1.4f * density,
        bendPx = 3.5f * density,
    )
}

/**
 * AGSL：content 係錄低嘅頁面內容 GraphicsLayer。
 * coord / center 都係 layer 座標（px），radius 係 FAB 半徑（px）。
 * 只喺 FAB 圓形 clip 入面畫，clip 外唔受影響。
 */
const val FAB_BACKDROP_SHADER = """
uniform shader content;
uniform float2 center;
uniform float radius;
uniform float chromaPx;
uniform float bendPx;
half4 main(float2 coord) {
    float2 p = coord - center;
    float r = length(p);
    float rn = clamp(r / max(radius, 1.0), 0.0, 1.0);
    float edge = smoothstep(0.15, 1.0, rn);
    float2 n = r > 0.0001 ? p / r : float2(0.0);
    // 凸透鏡放大：邊緣取樣半徑向中心收縮，背景線條向外拉伸彎曲；
    // 再疊沿法線內彎，邊緣扭曲最強、中心近乎原樣。
    float radial = 1.0 - 0.52 * edge;
    float bend = bendPx * edge * edge;
    float2 uv = center + p * radial - n * bend;
    float ca = chromaPx * edge;
    half4 col;
    col.r = content.eval(uv + n * ca).r;
    col.g = content.eval(uv).g;
    col.b = content.eval(uv - n * ca).b;
    col.a = content.eval(uv).a;
    return col;
}
"""

/** 建立 FAB backdrop 折射 shader。API33+；失敗回傳 null 走清晰玻璃降級。 */
@RequiresApi(33)
fun createFabLensShader(): RuntimeShader? =
    try {
        RuntimeShader(FAB_BACKDROP_SHADER).also {
            Log.i("FabLens", "backdrop GraphicsLayer refraction active: api=${android.os.Build.VERSION.SDK_INT}")
        }
    } catch (t: Throwable) {
        Log.w("FabLens", "backdrop shader unavailable, fallback to clear glass", t)
        null
    }
