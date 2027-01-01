package com.example.hello

import android.graphics.RuntimeShader
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * FAB Liquid Glass 真玻璃折射（73.92）：
 *
 * - API 33+：用獨立 `fabBackdropLayer`（唔再同 `navBlurLayer` 共用，
 *   避免同一幀互改 `renderEffect` 導致 RenderThread replay 丟失折射/模糊），
 *   配合 AGSL 邊緣折射 Shader：中央高透明 1:1 透視（無灰磨砂），
 *   折射、放大、克制色散、方向性高光與內反射集中喺圓形邊緣。
 * - API 24–32 或 shader 失敗：輕量光學玻璃降級版（透明中央、雙層細邊框、
 *   內/外高光、厚度漸層、內反射與柔和陰影），唔會退回普通實色 FAB。
 */
data class FabGlassConfig(
    /** 邊緣折射強度（0f..0.45f；越大邊緣向內拉越明顯）。 */
    val refractionStrength: Float = 0.28f,
    /** 邊緣額外法線內彎量（dp，配合 density 轉 px）。 */
    val rimBendDp: Float = 2.2f,
    /** 折射開始嘅正規化半徑（0.58 代表中央 58% 幾乎零變形）。 */
    val rimStartRatio: Float = 0.58f,
    /** 邊緣色散強度（dp，克制避免粗重彩虹邊）。 */
    val chromaDp: Float = 0.65f,
    /** 中央底色透明度（極低，保持高透視）。 */
    val centerTintAlpha: Float = 0.04f,
    /** 邊緣厚度覆蓋透明度。 */
    val rimTintAlpha: Float = 0.14f,
    /** 外圈細邊寬（dp）。 */
    val outerBorderWidthDp: Float = 0.85f,
    /** 內高光邊寬（dp）。 */
    val innerBorderWidthDp: Float = 0.65f,
    /** 主高光角度（度，-45f 代表左上 10:30 方向）。 */
    val lightAngleDeg: Float = -45f,
    /** 高光強度（0f..0.7f，克制細緻）。 */
    val specularStrength: Float = 0.38f,
    /** 柔和外陰影透明度（0f..1f）。 */
    val shadowAlpha: Float = 0.14f,
    /** 按壓縮放比。 */
    val pressedScale: Float = 0.90f,
    /** 按壓/反光動畫時長（ms）。 */
    val pressAnimDurationMs: Int = 140,
    /** 圖標切換動畫時長（ms）。 */
    val iconCrossfadeMs: Int = 110,
    /** 中央「＋」基礎色＋微弱襯光色（確保深淺背景都有足夠對比）。 */
    val iconTint: Color = Color(0xFF5E4314),
    val iconHaloColor: Color = Color.White,
    val iconHaloAlpha: Float = 0.55f,
)

val DEFAULT_FAB_GLASS_CONFIG = FabGlassConfig()

data class FabLensParams(
    val refractionStrength: Float,
    val rimStartRatio: Float,
    /** 邊緣最大 RGB 分離（px），按密度校準。 */
    val chromaPx: Float,
    /** 邊緣沿法線額外內彎位移（px），按密度校準。 */
    val bendPx: Float,
    val lightDirX: Float,
    val lightDirY: Float,
    val specularStrength: Float,
    val centerTintAlpha: Float,
    val rimTintAlpha: Float,
)

fun computeFabLensParams(
    density: Float,
    config: FabGlassConfig = DEFAULT_FAB_GLASS_CONFIG,
    lightAngleOffsetDeg: Float = 0f,
): FabLensParams {
    require(density > 0f) { "density must be > 0" }
    val rad = ((config.lightAngleDeg + lightAngleOffsetDeg) * PI / 180.0)
    return FabLensParams(
        refractionStrength = config.refractionStrength.coerceIn(0f, 0.45f),
        rimStartRatio = config.rimStartRatio.coerceIn(0.35f, 0.85f),
        chromaPx = config.chromaDp.coerceIn(0f, 1.5f) * density,
        bendPx = config.rimBendDp.coerceIn(0f, 4.5f) * density,
        lightDirX = cos(rad).toFloat(),
        lightDirY = sin(rad).toFloat(),
        specularStrength = config.specularStrength.coerceIn(0f, 0.7f),
        centerTintAlpha = config.centerTintAlpha.coerceIn(0f, 0.18f),
        rimTintAlpha = config.rimTintAlpha.coerceIn(0f, 0.35f),
    )
}

/**
 * AGSL 邊緣真玻璃折射 Shader（API 33+）：
 * - baseBg 使用 float3（sRGB 0..1），避免 layout(color) 喺部分機型拋異常。
 * - 中央 rn < rimStart 保持高透明清晰透視，無灰磨砂。
 * - 折射與色散集中喺邊緣，並疊單層克制嘅方向高光同對角內反射。
 */
const val FAB_BACKDROP_SHADER = """
uniform shader content;
uniform float2 center;
uniform float radius;
uniform float refractionStrength;
uniform float rimStart;
uniform float chromaPx;
uniform float bendPx;
uniform float2 lightDir;
uniform float specularStrength;
uniform float centerTintAlpha;
uniform float rimTintAlpha;
uniform float press;
uniform float3 baseBg;

half4 main(float2 coord) {
    float2 p = coord - center;
    float r = length(p);
    float invR = 1.0 / max(radius, 1.0);
    float rn = clamp(r * invR, 0.0, 1.0);
    float2 n = r > 0.0001 ? p / r : float2(0.0);

    float edge = smoothstep(rimStart, 1.0, rn);
    float edgePow = edge * edge;
    float radial = 1.0 - refractionStrength * edgePow;
    float bend = bendPx * edgePow * edge;
    float2 uv = center + p * radial - n * bend;

    float caMask = smoothstep(0.72, 1.0, rn);
    float ca = chromaPx * caMask * (1.0 + 0.18 * press);

    half4 srcG = content.eval(uv);
    half rC = content.eval(uv + n * ca).r;
    half bC = content.eval(uv - n * ca).b;
    half3 refracted = mix(half3(baseBg), half3(rC, srcG.g, bC), srcG.a);

    float bodyTint = mix(centerTintAlpha, rimTintAlpha, edgePow);
    float ndl = dot(n, lightDir);
    float specArc = pow(clamp(ndl, 0.0, 1.0), 4.0) * smoothstep(0.80, 0.99, rn);
    float bounceArc = pow(clamp(-ndl, 0.0, 1.0), 3.0) * smoothstep(0.84, 0.995, rn) * 0.45;
    float innerRimShadow = smoothstep(0.88, 1.0, rn) * clamp(-ndl * 0.5 + 0.5, 0.0, 1.0) * 0.08;

    float lightBoost = (specArc + bounceArc) * specularStrength * (1.0 + 0.25 * press);
    half3 outRgb = mix(refracted, half3(1.0), half(bodyTint * 0.35 + lightBoost));
    outRgb -= half3(innerRimShadow);

    return half4(clamp(outRgb, 0.0, 1.0), 1.0);
}
"""

/** 建立 FAB 獨立 backdrop 折射 shader。API 33+；失敗回傳 null 走光學玻璃降級。 */
@RequiresApi(33)
fun createFabLensShader(): RuntimeShader? =
    try {
        RuntimeShader(FAB_BACKDROP_SHADER).also {
            Log.i("FabLens", "dedicated backdrop shader active: api=${Build.VERSION.SDK_INT}")
        }
    } catch (t: Throwable) {
        Log.w("FabLens", "backdrop shader unavailable, fallback to optical glass", t)
        null
    }

private data class FabUniformCacheKey(
    val centerX: Float,
    val centerY: Float,
    val radius: Float,
    val press: Float,
    val lightDirX: Float,
    val lightDirY: Float,
)

/**
 * Liquid Glass FAB 表面（唔包「＋」圖標，確保圖標固定喺最頂層始終清晰）。
 */
@Composable
fun LiquidGlassFabSurface(
    pressed: Boolean,
    backdropLayer: GraphicsLayer?,
    backdropOriginProvider: () -> Offset,
    backdropFrameProvider: () -> Int,
    centerRootProvider: () -> Offset? = { FabBoundsState.centerRootState.value },
    lightAngleOffsetProvider: () -> Float = { 0f },
    config: FabGlassConfig = DEFAULT_FAB_GLASS_CONFIG,
    baseBgColor: Color = SURFACE_BG,
    tintOverlayColor: Color = Color.Transparent,
    enableLiveRefraction: Boolean = true,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current.density
    val pressProgress by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = tween(durationMillis = config.pressAnimDurationMs, easing = FastOutSlowInEasing),
        label = "fabGlassPress"
    )
    val fabLensShader = remember(enableLiveRefraction) {
        if (Build.VERSION.SDK_INT >= 33 && enableLiveRefraction) createFabLensShader() else null
    }

    // 快取 Path 與 RenderEffect，避免每幀重複配置
    val circlePath = remember { Path() }
    val pathSizeRef = remember { arrayOf(Size.Zero) }
    val effectCacheKeyRef = remember { arrayOf<FabUniformCacheKey?>(null) }
    val cachedEffectRef = remember { arrayOf<RenderEffect?>(null) }

    Box(modifier = modifier) {
        // 柔和外陰影（克制，按壓時微收）
        Box(
            modifier = Modifier
                .matchParentSize()
                .drawBehind {
                    val r = size.minDimension / 2f
                    val alpha = config.shadowAlpha * (1f - 0.30f * pressProgress)
                    drawCircle(
                        brush = Brush.radialGradient(
                            0.72f to Color.Transparent,
                            0.90f to Color.Black.copy(alpha = alpha * 0.6f),
                            1.0f to Color.Transparent
                        ),
                        radius = r * 1.16f,
                        center = Offset(
                            size.width / 2f,
                            size.height / 2f + 2.dp.toPx() * (1f - 0.4f * pressProgress)
                        )
                    )
                }
        )

        // 玻璃主體：API 33+ 用獨立 backdropLayer 真折射，API 24–32 用光學玻璃模擬降級
        Box(
            modifier = Modifier
                .matchParentSize()
                .drawBehind {
                    @Suppress("UNUSED_EXPRESSION") backdropFrameProvider()
                    val lightAngleOffset = lightAngleOffsetProvider()
                    val params = computeFabLensParams(density, config, lightAngleOffset)
                    val layer = backdropLayer
                    val fabCenterRoot = centerRootProvider()

                    if (size != pathSizeRef[0]) {
                        circlePath.reset()
                        circlePath.addOval(Rect(Offset.Zero, size))
                        pathSizeRef[0] = size
                    }

                    if (Build.VERSION.SDK_INT >= 33 &&
                        enableLiveRefraction &&
                        fabLensShader != null &&
                        layer != null &&
                        fabCenterRoot != null &&
                        layer.size.width > 0
                    ) {
                        val originRoot = backdropOriginProvider()
                        val centerInLayer = fabCenterRoot - originRoot
                        val fabTopLeftRoot = fabCenterRoot - Offset(size.width / 2f, size.height / 2f)
                        val radius = size.minDimension / 2f

                        val cacheKey = FabUniformCacheKey(
                            centerX = centerInLayer.x,
                            centerY = centerInLayer.y,
                            radius = radius,
                            press = pressProgress,
                            lightDirX = params.lightDirX,
                            lightDirY = params.lightDirY,
                        )
                        if (effectCacheKeyRef[0] != cacheKey || cachedEffectRef[0] == null) {
                            fabLensShader.setFloatUniform("center", centerInLayer.x, centerInLayer.y)
                            fabLensShader.setFloatUniform("radius", radius)
                            fabLensShader.setFloatUniform("refractionStrength", params.refractionStrength)
                            fabLensShader.setFloatUniform("rimStart", params.rimStartRatio)
                            fabLensShader.setFloatUniform("chromaPx", params.chromaPx)
                            fabLensShader.setFloatUniform("bendPx", params.bendPx)
                            fabLensShader.setFloatUniform("lightDir", params.lightDirX, params.lightDirY)
                            fabLensShader.setFloatUniform("specularStrength", params.specularStrength)
                            fabLensShader.setFloatUniform("centerTintAlpha", params.centerTintAlpha)
                            fabLensShader.setFloatUniform("rimTintAlpha", params.rimTintAlpha)
                            fabLensShader.setFloatUniform("press", pressProgress)
                            fabLensShader.setFloatUniform("baseBg", baseBgColor.red, baseBgColor.green, baseBgColor.blue)

                            cachedEffectRef[0] =
                                android.graphics.RenderEffect.createRuntimeShaderEffect(
                                    fabLensShader, "content"
                                ).asComposeRenderEffect()
                            effectCacheKeyRef[0] = cacheKey
                        }

                        // 此 layer 為 FAB 專用，絕不可與 navBlurLayer 共用，
                        // 亦不可喺 drawLayer 之後 set null，否則 RenderThread replay 會丟失折射。
                        layer.renderEffect = cachedEffectRef[0]

                        clipPath(circlePath) {
                            withTransform({
                                translate(originRoot.x - fabTopLeftRoot.x, originRoot.y - fabTopLeftRoot.y)
                            }) {
                                drawLayer(layer)
                            }
                        }

                        // 啟用狀態（例如篩選模式開啟）加極淡透光色調，保持透明玻璃透視同時一眼辨識狀態
                        if (tintOverlayColor.alpha > 0.001f) {
                            drawCircle(color = tintOverlayColor)
                        }

                        // 克制嘅雙層細邊框定形（唔疊粗白圈）
                        drawFallbackGlassRimOnly(
                            config = config,
                            params = params,
                            pressProgress = pressProgress,
                        )
                    } else {
                        drawFallbackGlassFab(
                            config = config,
                            params = params,
                            pressProgress = pressProgress,
                        )
                        if (tintOverlayColor.alpha > 0.001f) {
                            drawCircle(color = tintOverlayColor)
                        }
                    }
                }
        )
    }
}

/** API 24–32 / Shader 失敗時嘅輕量光學玻璃降級版。 */
private fun DrawScope.drawFallbackGlassFab(
    config: FabGlassConfig,
    params: FabLensParams,
    pressProgress: Float,
) {
    val c = Offset(size.width / 2f, size.height / 2f)
    val r = size.minDimension / 2f
    val lightStart = c + Offset(params.lightDirX, params.lightDirY) * r
    val lightEnd = c - Offset(params.lightDirX, params.lightDirY) * r

    // 1. 透明中央＋邊緣厚度漸層
    drawCircle(
        brush = Brush.radialGradient(
            0.0f to Color.White.copy(alpha = config.centerTintAlpha + 0.03f * pressProgress),
            0.62f to Color.White.copy(alpha = config.centerTintAlpha + 0.02f),
            0.90f to Color(0xFFE7DFD3).copy(alpha = config.rimTintAlpha * 0.85f),
            1.0f to Color(0xFFD5CCC0).copy(alpha = config.rimTintAlpha),
            center = c,
            radius = r,
        ),
        radius = r,
        center = c,
    )

    // 2. 內高光弧（高光側）＋對角內反射弧（背光側）
    val insetStroke = config.innerBorderWidthDp.dp.toPx()
    drawArc(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = config.specularStrength * (1.1f + 0.25f * pressProgress)),
                Color.Transparent
            ),
            start = lightStart,
            end = c
        ),
        startAngle = 195f,
        sweepAngle = 110f,
        useCenter = false,
        topLeft = Offset(insetStroke * 1.4f, insetStroke * 1.4f),
        size = Size(size.width - insetStroke * 2.8f, size.height - insetStroke * 2.8f),
        style = Stroke(width = insetStroke, cap = StrokeCap.Round),
    )
    drawArc(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.Transparent,
                Color.White.copy(alpha = config.specularStrength * 0.55f)
            ),
            start = c,
            end = lightEnd
        ),
        startAngle = 25f,
        sweepAngle = 85f,
        useCenter = false,
        topLeft = Offset(insetStroke * 1.6f, insetStroke * 1.6f),
        size = Size(size.width - insetStroke * 3.2f, size.height - insetStroke * 3.2f),
        style = Stroke(width = insetStroke * 0.85f, cap = StrokeCap.Round),
    )

    // 3. 雙層極細邊框
    drawFallbackGlassRimOnly(config, params, pressProgress)
}

private fun DrawScope.drawFallbackGlassRimOnly(
    config: FabGlassConfig,
    params: FabLensParams,
    pressProgress: Float,
) {
    val c = Offset(size.width / 2f, size.height / 2f)
    val outerW = config.outerBorderWidthDp.dp.toPx()
    val innerW = config.innerBorderWidthDp.dp.toPx()
    val r = size.minDimension / 2f
    val lightStart = c + Offset(params.lightDirX, params.lightDirY) * r
    val lightEnd = c - Offset(params.lightDirX, params.lightDirY) * r

    // 外層中性微描邊（淺底與深底都清晰定形）
    drawCircle(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.Black.copy(alpha = 0.14f + 0.06f * pressProgress),
                Color.Black.copy(alpha = 0.05f),
                Color.Black.copy(alpha = 0.11f + 0.04f * pressProgress),
            ),
            start = lightStart,
            end = lightEnd
        ),
        radius = (size.minDimension - outerW) / 2f,
        center = c,
        style = Stroke(width = outerW),
    )

    // 內層細高光邊（克制，避免白底出現粗白圈）
    drawCircle(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = config.specularStrength * 0.9f),
                Color.White.copy(alpha = 0.04f),
                Color.White.copy(alpha = config.specularStrength * 0.35f),
            ),
            start = lightStart,
            end = lightEnd
        ),
        radius = (size.minDimension - outerW * 2f - innerW) / 2f,
        center = c,
        style = Stroke(width = innerW),
    )
}
