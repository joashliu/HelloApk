package com.example.hello

import android.graphics.RuntimeShader
import android.graphics.RenderEffect as AndroidRenderEffect
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.asComposeRenderEffect

/**
 * FAB 透鏡邊緣折射（API33+ AGSL）。
 *
 * 設計重點（73.85 修正）：
 * - 中央 [edgeStart] 以內完全恆等於原畫面（唔變形、唔色散），保留清晰透視。
 * - 外圍帶用「凸透鏡放大」徑向映射：取樣半徑向中心收縮，令背景線條/文字喺邊緣向外拉伸，
 *   而唔係只係成塊圖平移；再疊加沿法線嘅微彎曲。
 * - RGB 色散只喺邊緣帶增強，且按密度換成實際 px，避免固定 1.8px 喺高密度機幾乎睇唔到。
 * - 另外保留好克制嘅物理邊緣輪廓（迎光面微亮、背光面微暗），令淨色背景都有鏡片邊；
 *   但主要效果係真實 UV 取樣位移，唔係純 Fresnel/色散弧裝飾。
 *
 * 參數全部由 [computeFabLensParams] 按 56dp 實際 px 與密度校準，純函式部分可單測。
 * 無 API33／shader 編譯失敗時回傳 null，由呼叫端降級到清晰冷白漸層（非灰磨砂）。
 */
data class FabLensParams(
    /** FAB 直徑（px），shader 用嚟正規化半徑。 */
    val sizePx: Float,
    /** 開始出現折射嘅正規化半徑（0..1），中央保留清晰區。 */
    val edgeStart: Float = 0.35f, // ★ 73.88 折射由更入開始，成個凸透鏡感，唔淨係最邊一圈
    /** 邊緣最大徑向放大強度（0..1）；取樣半徑乘以 (1 - mag*edge)。 */
    val mag: Float = 0.44f, // ★ 73.88 邊緣扭曲加強到導航藥丸級數，真機要睇得出背後內容彎
    /** 邊緣最大 RGB 分離（px），按密度校準。 */
    val chromaPx: Float,
    /** 邊緣沿法線額外內彎位移（px），按密度校準。 */
    val bendPx: Float,
    /** 邊緣明暗輪廓強度（0..1），克制使用。 */
    val rimStrength: Float = 0.36f,
) {
    init {
        require(sizePx > 0f) { "sizePx must be > 0" }
        require(edgeStart in 0f..1f) { "edgeStart must be in [0,1]" }
        require(mag in 0f..1f) { "mag must be in [0,1]" }
        require(chromaPx >= 0f) { "chromaPx must be >= 0" }
        require(bendPx >= 0f) { "bendPx must be >= 0" }
        require(rimStrength in 0f..1f) { "rimStrength must be in [0,1]" }
    }
}

/**
 * 由 FAB 邏輯尺寸（dp）同設備密度計算 shader 參數。
 * 56dp 直徑下：色散約 1.8dp、內彎約 1.5dp，喺 xxhdpi（density=3）分別約 5.4px/4.5px。
 * 73.87 略為提高，令高對比背景邊緣嘅真實折射更易察覺；色散只跟背景取樣，唔係常駐彩弧。
 */
fun computeFabLensParams(sizeDp: Float, density: Float): FabLensParams {
    require(density > 0f) { "density must be > 0" }
    val d = density
    return FabLensParams(
        sizePx = sizeDp * d,
        chromaPx = 1.1f * d, // ★ 73.88 色散收細，唔好出顏色邊
        bendPx = 2.8f * d, // ★ 73.88 邊緣內彎加強
    )
}

/**
 * AGSL：輸入係 Haze 擷取到嘅 FAB 後方畫面。
 * fragCoord 為圖層內實體像素座標，size 為 FAB 直徑 px。
 */
const val FAB_LENS_SHADER = """
uniform shader inputShader;
uniform float2 size;
uniform float edgeStart;
uniform float mag;
uniform float chromaPx;
uniform float bendPx;
uniform float rimStrength;

half4 main(float2 fragCoord) {
    float2 c = size * 0.5;
    float2 p = fragCoord - c;
    float r = length(p);
    float radius = max(size.x * 0.5, 1.0);
    float rn = clamp(r / radius, 0.0, 1.0);

    // 中央清晰區完全不折射，向外平滑增強。
    float edge = smoothstep(edgeStart, 1.0, rn);
    float2 n = r > 0.0001 ? p / r : float2(0.0);

    // 凸透鏡放大：邊緣取樣半徑向內收縮，背景線條被向外拉伸；
    // 再疊一點沿法線嘅內彎，令圓邊有液體鏡片感。
    float radial = 1.0 - mag * edge;
    float bend = bendPx * edge * edge;
    float2 uv = c + p * radial - n * bend;

    // RGB 色散跟住 edge 增強，只喺外圍帶出現。
    float ca = chromaPx * edge;
    half4 sR = inputShader.eval(uv + n * ca);
    half4 sG = inputShader.eval(uv);
    half4 sB = inputShader.eval(uv - n * ca);

    half4 col;
    col.r = sR.r;
    col.g = sG.g;
    col.b = sB.b;
    col.a = sG.a;

    // 克制嘅物理邊緣輪廓：迎光面（左上）微亮、背光面（右下）微暗。
    // 只係輔助，真正嘅鏡片扭曲由上面嘅 UV 取樣完成。
    float rim = smoothstep(0.80, 1.0, rn);
    float lightDir = clamp(dot(n, normalize(float2(-0.55, -0.83))) * 0.5 + 0.5, 0.0, 1.0);
    float darkAmt = rim * (1.0 - lightDir) * rimStrength * 0.22; // ★ 73.88 背光暗部收細，底部唔好一條深色邊
    float lightAmt = rim * lightDir * rimStrength * 0.55;
    // 73.87：背光面用暖中性暗部，唔好出冷藍邊；迎光面用暖白高光。
    col.r = mix(col.r, half(0.24), darkAmt);
    col.g = mix(col.g, half(0.20), darkAmt);
    col.b = mix(col.b, half(0.15), darkAmt);
    col.r = mix(col.r, half(1.0), lightAmt);
    col.g = mix(col.g, half(0.97), lightAmt);
    col.b = mix(col.b, half(0.90), lightAmt);
    col.b = mix(col.b, half(1.0), lightAmt);

    return col;
}
"""

/**
 * 建立 FAB 折射 RenderEffect。API33+ 先有 RuntimeShader；
 * 任何編譯/制服設定失敗都回傳 null，由呼叫端走清晰玻璃降級，唔會令 FAB 崩潰。
 */
@RequiresApi(33)
fun createFabLensEffect(params: FabLensParams): RenderEffect? =
    try {
        val shader = RuntimeShader(FAB_LENS_SHADER)
        shader.setFloatUniform("size", params.sizePx, params.sizePx)
        shader.setFloatUniform("edgeStart", params.edgeStart)
        shader.setFloatUniform("mag", params.mag)
        shader.setFloatUniform("chromaPx", params.chromaPx)
        shader.setFloatUniform("bendPx", params.bendPx)
        shader.setFloatUniform("rimStrength", params.rimStrength)
        AndroidRenderEffect
            .createRuntimeShaderEffect(shader, "inputShader")
            .asComposeRenderEffect()
            .also {
                // 73.87：自動記錄實際命中嘅 API/密度/參數，方便日後唔使靠用家手動 log
                // 都能判斷係咪走咗 AGSL 路徑；只喺建立成功時打一次。
                Log.i(
                    "FabLens",
                    "AGSL refraction active: api=${android.os.Build.VERSION.SDK_INT}, " +
                        "sizePx=${params.sizePx}, chromaPx=${params.chromaPx}, " +
                        "bendPx=${params.bendPx}, mag=${params.mag}"
                )
            }
    } catch (t: Throwable) {
        Log.w("FabLens", "refraction effect unavailable, fallback to clear glass", t)
        null
    }
