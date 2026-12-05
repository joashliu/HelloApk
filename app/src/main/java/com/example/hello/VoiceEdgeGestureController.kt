package com.example.hello

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.RectF
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import kotlin.math.atan2
import kotlin.math.hypot

// ===== 左下角語音手勢設定（SharedPreferences）=====
private const val PREF_VOICE_EDGE_ENABLED = "voice_edge_gesture_enabled"
private const val PREF_VOICE_EDGE_SENSITIVITY = "voice_edge_sensitivity"       // 1..5（數字越大越靈敏）
private const val PREF_VOICE_EDGE_ZONE_WIDTH = "voice_edge_zone_width_dp"      // 16..48 dp
private const val PREF_VOICE_EDGE_ZONE_HEIGHT = "voice_edge_zone_height_dp"    // 70..200 dp
private const val PREF_VOICE_EDGE_BOTTOM_OFFSET = "voice_edge_bottom_offset_dp"// 0..180 dp
private const val PREF_VOICE_EDGE_SHOW_HINT = "voice_edge_show_hint"           // 顯示微淡邊緣提示條
private const val PREF_VOICE_EDGE_HAPTIC = "voice_edge_haptic"                 // 觸發震動回饋

data class VoiceEdgeGestureConfig(
    val enabled: Boolean = false,
    val sensitivity: Int = 3,
    val zoneWidthDp: Int = 24,
    val zoneHeightDp: Int = 120,
    val bottomOffsetDp: Int = 24,
    val showHint: Boolean = true,
    val haptic: Boolean = true
)

fun loadVoiceEdgeGestureConfig(context: Context): VoiceEdgeGestureConfig {
    val p = context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
    return VoiceEdgeGestureConfig(
        enabled = p.getBoolean(PREF_VOICE_EDGE_ENABLED, false),
        sensitivity = p.getInt(PREF_VOICE_EDGE_SENSITIVITY, 3).coerceIn(1, 5),
        zoneWidthDp = p.getInt(PREF_VOICE_EDGE_ZONE_WIDTH, 24).coerceIn(16, 48),
        zoneHeightDp = p.getInt(PREF_VOICE_EDGE_ZONE_HEIGHT, 120).coerceIn(70, 200),
        bottomOffsetDp = p.getInt(PREF_VOICE_EDGE_BOTTOM_OFFSET, 24).coerceIn(0, 180),
        showHint = p.getBoolean(PREF_VOICE_EDGE_SHOW_HINT, true),
        haptic = p.getBoolean(PREF_VOICE_EDGE_HAPTIC, true)
    )
}

fun saveVoiceEdgeGestureConfig(context: Context, config: VoiceEdgeGestureConfig) {
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE).edit()
        .putBoolean(PREF_VOICE_EDGE_ENABLED, config.enabled)
        .putInt(PREF_VOICE_EDGE_SENSITIVITY, config.sensitivity.coerceIn(1, 5))
        .putInt(PREF_VOICE_EDGE_ZONE_WIDTH, config.zoneWidthDp.coerceIn(16, 48))
        .putInt(PREF_VOICE_EDGE_ZONE_HEIGHT, config.zoneHeightDp.coerceIn(70, 200))
        .putInt(PREF_VOICE_EDGE_BOTTOM_OFFSET, config.bottomOffsetDp.coerceIn(0, 180))
        .putBoolean(PREF_VOICE_EDGE_SHOW_HINT, config.showHint)
        .putBoolean(PREF_VOICE_EDGE_HAPTIC, config.haptic)
        .apply()
}

fun voiceEdgeSensitivityLabel(level: Int): String = when (level.coerceIn(1, 5)) {
    1 -> "1（最防誤觸）"
    2 -> "2（偏低）"
    3 -> "3（標準）"
    4 -> "4（偏高）"
    else -> "5（最靈敏）"
}

/**
 * 全域左下角側邊手勢控制器：
 * 由左下角向右上方斜拉即可直接呼出語音記帳。
 */
object VoiceEdgeGestureController {
    private var appContext: Context? = null
    private var edgeView: VoiceEdgeGestureView? = null
    private var layoutParams: WindowManager.LayoutParams? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    @Volatile private var lastTriggerMs: Long = 0L

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun refresh(context: Context, previewHighlight: Boolean = false) {
        val ctx = context.applicationContext
        appContext = ctx
        mainHandler.post {
            applyStateOnMain(ctx, previewHighlight)
        }
    }

    fun dismiss() {
        mainHandler.post {
            removeViewOnMain()
        }
    }

    private fun applyStateOnMain(ctx: Context, previewHighlight: Boolean) {
        val config = loadVoiceEdgeGestureConfig(ctx)
        if (!config.enabled || !canDrawCaptureOverlay(ctx)) {
            removeViewOnMain()
            return
        }

        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager ?: return
        val density = ctx.resources.displayMetrics.density
        fun dp(v: Int) = (v * density + 0.5f).toInt()

        val existing = edgeView
        val params = layoutParams

        if (existing != null && params != null) {
            existing.updateConfig(config, previewHighlight)
            params.width = dp(config.zoneWidthDp)
            params.height = dp(config.zoneHeightDp)
            params.y = dp(config.bottomOffsetDp)
            try {
                wm.updateViewLayout(existing, params)
            } catch (_: Exception) {
                removeViewOnMain()
                addViewOnMain(ctx, wm, config, previewHighlight)
            }
        } else {
            addViewOnMain(ctx, wm, config, previewHighlight)
        }
    }

    private fun addViewOnMain(
        ctx: Context,
        wm: WindowManager,
        config: VoiceEdgeGestureConfig,
        previewHighlight: Boolean
    ) {
        val density = ctx.resources.displayMetrics.density
        fun dp(v: Int) = (v * density + 0.5f).toInt()

        val view = VoiceEdgeGestureView(ctx, config, previewHighlight) {
            triggerVoiceInput(ctx)
        }

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE

        val params = WindowManager.LayoutParams(
            dp(config.zoneWidthDp),
            dp(config.zoneHeightDp),
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.BOTTOM or Gravity.START
            x = 0
            y = dp(config.bottomOffsetDp)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }

        try {
            wm.addView(view, params)
            edgeView = view
            layoutParams = params
        } catch (_: Exception) {
            edgeView = null
            layoutParams = null
        }
    }

    private fun removeViewOnMain() {
        val ctx = appContext ?: return
        val view = edgeView ?: return
        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
        try {
            wm?.removeView(view)
        } catch (_: Exception) {}
        edgeView = null
        layoutParams = null
    }

    private fun triggerVoiceInput(ctx: Context) {
        val now = System.currentTimeMillis()
        if (now - lastTriggerMs < 1200L) return
        lastTriggerMs = now
        try {
            val intent = Intent(ctx, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                putExtra(MainActivity.EXTRA_VOICE_INPUT, true)
            }
            ctx.startActivity(intent)
        } catch (_: Exception) {}
    }

    private class VoiceEdgeGestureView(
        context: Context,
        private var config: VoiceEdgeGestureConfig,
        private var previewHighlight: Boolean,
        private val onTrigger: () -> Unit
    ) : View(context) {

        private val density = context.resources.displayMetrics.density
        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.5f * density
            color = 0xFFB68D40.toInt() // 泥黃色主色
        }
        private val rect = RectF()

        private var downRawX = 0f
        private var downRawY = 0f
        private var isTracking = false
        private var triggered = false

        fun updateConfig(newConfig: VoiceEdgeGestureConfig, preview: Boolean) {
            config = newConfig
            previewHighlight = preview
            invalidate()
        }

        override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
            super.onLayout(changed, left, top, right, bottom)
            // 保護左下角細條感應區，避免被 Android 系統側滑返回攔截
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                systemGestureExclusionRects = listOf(Rect(0, 0, right - left, bottom - top))
            }
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val w = width.toFloat()
            val h = height.toFloat()
            if (w <= 0f || h <= 0f) return

            if (previewHighlight) {
                // 設定預覽模式：完整顯示實際感應範圍
                val r = 10f * density
                rect.set(1f * density, 1f * density, w - 1f * density, h - 1f * density)
                fillPaint.color = 0x55B68D40
                canvas.drawRoundRect(rect, r, r, fillPaint)
                canvas.drawRoundRect(rect, r, r, strokePaint)
                return
            }

            if (config.showHint || isTracking) {
                // 平時只顯示貼邊極幼提示條；按住滑動時變亮畀即時回饋
                val barW = (if (isTracking) 5f else 3.5f) * density
                val barH = h * (if (isTracking) 0.62f else 0.48f)
                val topY = (h - barH) / 2f
                rect.set(0f, topY, barW, topY + barH)
                fillPaint.color = when {
                    triggered -> 0xEEB68D40.toInt()
                    isTracking -> 0xB8B68D40.toInt()
                    else -> 0x66B68D40
                }
                val r = barW / 2f
                canvas.drawRoundRect(rect, r, r, fillPaint)
            }
        }

        override fun onTouchEvent(ev: MotionEvent): Boolean {
            when (ev.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    downRawX = ev.rawX
                    downRawY = ev.rawY
                    isTracking = true
                    triggered = false
                    invalidate()
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    if (!isTracking || triggered) return true
                    val dx = ev.rawX - downRawX   // 向右為正
                    val dy = downRawY - ev.rawY   // 向上為正
                    if (dx > 0f && dy > 0f) {
                        val distPx = hypot(dx, dy)
                        val triggerDistDp = when (config.sensitivity) {
                            1 -> 110f
                            2 -> 92f
                            3 -> 74f
                            4 -> 58f
                            else -> 42f
                        }
                        val minAngle = if (config.sensitivity >= 4) 15.0 else 20.0
                        val maxAngle = if (config.sensitivity >= 4) 78.0 else 74.0
                        val angleDeg = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble()))

                        if (distPx >= triggerDistDp * density && angleDeg in minAngle..maxAngle) {
                            triggered = true
                            invalidate()
                            if (config.haptic) {
                                performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                            }
                            onTrigger()
                        }
                    }
                    return true
                }
                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_CANCEL -> {
                    isTracking = false
                    triggered = false
                    invalidate()
                    return true
                }
            }
            return super.onTouchEvent(ev)
        }
    }
}
