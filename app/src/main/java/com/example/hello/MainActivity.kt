package com.example.hello

import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.util.lerp
import kotlin.math.sin
import kotlin.math.abs
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import androidx.compose.ui.unit.Constraints
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.ui.unit.Velocity
import kotlinx.coroutines.isActive
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.ui.window.Popup
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.layout
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.BorderStroke
import android.app.Application
import android.app.DatePickerDialog
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.res.Configuration
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.content.BroadcastReceiver
import android.content.IntentFilter
import android.view.animation.AlphaAnimation
import android.util.TypedValue
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.ExperimentalComposeUiApi
import android.view.MotionEvent
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.round
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import androidx.compose.ui.zIndex
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.imageLoader
import coil.request.ImageRequest
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.segmentation.subject.SubjectSegmentation
import com.google.mlkit.vision.segmentation.subject.SubjectSegmenterOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.Calendar
import java.util.Locale
import java.util.Random
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.tanh
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.asImageBitmap

// ===== 由通知／快捷入口啟動時嘅標記（top-level state） =====
internal val keyboardLaunchToken = mutableStateOf(0)
// ★ 記錄快捷入口觸發鍵盤嘅時間戳，過期就唔會喺手動入返 App 時誤彈
internal val keyboardLaunchRequestTimeMs = mutableStateOf(0L)
internal val keyboardPrefillNote = mutableStateOf<String?>(null)
internal val keyboardPrefillAmount = mutableStateOf<Double?>(null)
internal val keyboardPrefillCategory = mutableStateOf<String?>(null)
internal val keyboardPrefillNotifId = mutableStateOf<Int?>(null)
internal val keyboardPrefillFluidCardId = mutableStateOf<String?>(null)
// 🟢 桌面 Shortcut / 外部入口觸發語音記帳
internal val voiceLaunchToken = mutableStateOf(0)
// ★ 記錄觸發語音嘅時間戳，超過 3 秒過期就唔會喺手動開 App 時誤彈
internal val voiceLaunchRequestTimeMs = mutableStateOf(0L)

internal val topQuickNotesInfo = mutableStateOf<List<QuickNoteInfo>>(emptyList())
internal val topLatestCapturedNotification = mutableStateOf<CapturedNotification?>(null)

object NotificationCaptureBridge {

    private var appContext: Context? = null
    private val confirmHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private var pendingConfirmRunnable: Runnable? = null

    @Volatile private var lastNote: String? = null
    @Volatile private var lastAmount: Double = 0.0
    @Volatile private var lastPushMs: Long = 0L

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun pushCaptured(note: String, amount: Double, category: String) {
        if (note.isBlank() || amount <= 0.0) return
        val trimmed = note.trim()
        val now = System.currentTimeMillis()
        if (lastNote == trimmed && abs(lastAmount - amount) < 0.01 && (now - lastPushMs) < 30_000L) return
        lastNote = trimmed
        lastAmount = amount
        lastPushMs = now
        val captured = CapturedNotification(
            note = trimmed, amount = amount, category = category, timestamp = now
        )
        topLatestCapturedNotification.value = captured
        val ctx = appContext ?: return
        try { refreshQuickAddNotification(ctx) } catch (_: Exception) {}
        // 可選 Overlay（有權限且開關開先顯示；否則只走原有通知）
        try { CaptureOverlayController.show(ctx, captured) } catch (_: Exception) {}
        pendingConfirmRunnable?.let { confirmHandler.removeCallbacks(it) }
        val runnable = Runnable {
            pendingConfirmRunnable = null
            val latest = topLatestCapturedNotification.value ?: return@Runnable
            try { showCaptureConfirmNotification(ctx, latest) } catch (_: Exception) {}
        }
        pendingConfirmRunnable = runnable
        confirmHandler.postDelayed(runnable, 800L)
    }

    fun clear() {
        pendingConfirmRunnable?.let { confirmHandler.removeCallbacks(it) }
        pendingConfirmRunnable = null
        topLatestCapturedNotification.value = null
        lastNote = null
        lastAmount = 0.0
        lastPushMs = 0L
        try { CaptureOverlayController.dismiss() } catch (_: Exception) {}
        appContext?.let {
            try { refreshQuickAddNotification(it) } catch (_: Exception) {}
        }
    }

    fun formatAmountForLabel(v: Double): String =
        String.format(java.util.Locale.US, "%.2f", v)
            .trimEnd('0').trimEnd('.').ifEmpty { "0" }
}

// ===== 可選：消費通知底部 Overlay 浮窗（需「顯示在其他應用之上」）=====
private const val PREF_OVERLAY_CAPTURE_ENABLED = "overlay_capture_enabled"
private const val OVERLAY_AUTO_DISMISS_MS = 8_000L

// 未完成入帳鍵盤草稿（名稱／金額／開關狀態）
private const val PREF_KB_OPEN = "keyboard_draft_open"
private const val PREF_KB_AMOUNT = "keyboard_draft_amount"
private const val PREF_KB_NOTE = "keyboard_draft_note"
private const val PREF_KB_CATEGORY = "keyboard_draft_category"
private const val PREF_KB_EDITING_NOTE = "keyboard_draft_editing_note"
private const val PREF_KB_EDIT_ID = "keyboard_draft_edit_id"
private const val PREF_KB_TIMESTAMP = "keyboard_draft_timestamp"
private const val PREF_KB_CURRENCY = "keyboard_draft_currency"
private const val PREF_KB_RATE = "keyboard_draft_rate"
private const val PREF_KB_RATE_MANUAL = "keyboard_draft_rate_manual"
private const val PREF_KB_RATE_LOCKED = "keyboard_draft_rate_locked"
private const val PREF_KB_FOCUS = "keyboard_draft_focus"

fun loadKeyboardDraft(context: Context): Pair<Boolean, KeyboardState> {
    val p = context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
    val open = p.getBoolean(PREF_KB_OPEN, false)
    val category = p.getString(PREF_KB_CATEGORY, "飲食") ?: "飲食"
    val currency = p.getString(PREF_KB_CURRENCY, "HKD") ?: "HKD"
    val storedRate = p.getString(PREF_KB_RATE, null)
    val defaultRate = if (category == TRAVEL_CATEGORY && currency == JPY_CURRENCY) {
        ExchangeRateMemory(SharedPreferencesExchangeRateStore(context))
            .initialRateForNewEntry(JPY_CURRENCY, HKD_CURRENCY)
            ?: DEFAULT_JPY_HKD_RATE
    } else {
        DEFAULT_JPY_HKD_RATE
    }
    val state = KeyboardState(
        amountText = p.getString(PREF_KB_AMOUNT, "") ?: "",
        noteText = p.getString(PREF_KB_NOTE, "") ?: "",
        category = category,
        editingNote = p.getBoolean(PREF_KB_EDITING_NOTE, false),
        editingRecordId = p.getString(PREF_KB_EDIT_ID, null),
        timestamp = p.getLong(PREF_KB_TIMESTAMP, System.currentTimeMillis()),
        selectAmountOnInput = false,
        currency = currency,
        exchangeRateText = storedRate ?: defaultRate,
        rateManuallyEdited = p.getBoolean(PREF_KB_RATE_MANUAL, false),
        rateLockedFromRecord = p.getBoolean(PREF_KB_RATE_LOCKED, false),
        focusedField = p.getString(PREF_KB_FOCUS, "amount") ?: "amount"
    )
    return open to state
}

fun saveKeyboardDraft(context: Context, open: Boolean, state: KeyboardState) {
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE).edit()
        .putBoolean(PREF_KB_OPEN, open)
        .putString(PREF_KB_AMOUNT, state.amountText)
        .putString(PREF_KB_NOTE, state.noteText)
        .putString(PREF_KB_CATEGORY, state.category)
        .putBoolean(PREF_KB_EDITING_NOTE, state.editingNote)
        .putString(PREF_KB_EDIT_ID, state.editingRecordId)
        .putLong(PREF_KB_TIMESTAMP, state.timestamp)
        .putString(PREF_KB_CURRENCY, state.currency)
        .putString(PREF_KB_RATE, state.exchangeRateText)
        .putBoolean(PREF_KB_RATE_MANUAL, state.rateManuallyEdited)
        .putBoolean(PREF_KB_RATE_LOCKED, state.rateLockedFromRecord)
        .putString(PREF_KB_FOCUS, state.focusedField)
        .apply()
}

fun clearKeyboardDraftPrefs(context: Context) {
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE).edit()
        .putBoolean(PREF_KB_OPEN, false)
        .putString(PREF_KB_AMOUNT, "")
        .putString(PREF_KB_NOTE, "")
        .putString(PREF_KB_EDIT_ID, null)
        .putBoolean(PREF_KB_EDITING_NOTE, false)
        .remove(PREF_KB_RATE)
        .remove(PREF_KB_RATE_MANUAL)
        .remove(PREF_KB_RATE_LOCKED)
        .apply()
}

fun isOverlayCapturePrefEnabled(context: Context): Boolean =
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
        .getBoolean(PREF_OVERLAY_CAPTURE_ENABLED, true)

fun setOverlayCapturePrefEnabled(context: Context, enabled: Boolean) {
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
        .edit().putBoolean(PREF_OVERLAY_CAPTURE_ENABLED, enabled).apply()
}

// ===== 全螢幕懸浮讀屏（Accessibility，唔截圖）=====
private const val PREF_SCREEN_READ_FAB_ENABLED = "screen_read_fab_enabled"

fun isScreenReadFabPrefEnabled(context: Context): Boolean =
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
        .getBoolean(PREF_SCREEN_READ_FAB_ENABLED, false)

fun setScreenReadFabPrefEnabled(context: Context, enabled: Boolean) {
    context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
        .edit().putBoolean(PREF_SCREEN_READ_FAB_ENABLED, enabled).apply()
}

// ===== 名稱別名：識別到 A → 統一記為 B（例如 港鐵 → 地鐵）=====
private const val PREF_NOTE_ALIASES = "note_aliases_json"

fun loadNoteAliases(context: Context): Map<String, String> {
    return try {
        val raw = context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
            .getString(PREF_NOTE_ALIASES, null) ?: return emptyMap()
        val obj = org.json.JSONObject(raw)
        val map = LinkedHashMap<String, String>()
        val keys = obj.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            val v = obj.optString(k, "").trim()
            if (k.isNotBlank() && v.isNotBlank()) map[k.trim()] = v
        }
        map
    } catch (_: Exception) {
        emptyMap()
    }
}

fun saveNoteAliases(context: Context, map: Map<String, String>) {
    try {
        val obj = org.json.JSONObject()
        map.forEach { (k, v) ->
            val key = k.trim()
            val value = v.trim()
            if (key.isNotBlank() && value.isNotBlank() && key != value) obj.put(key, value)
        }
        context.getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
            .edit().putString(PREF_NOTE_ALIASES, obj.toString()).apply()
    } catch (_: Exception) {}
}

fun setNoteAlias(context: Context, alias: String, canonical: String) {
    val a = alias.trim()
    val c = canonical.trim()
    if (a.isBlank() || c.isBlank() || a == c) return
    val map = loadNoteAliases(context).toMutableMap()
    map[a] = c
    map.entries.removeAll { it.key == c && it.value == a }
    saveNoteAliases(context, map)
}

fun removeNoteAlias(context: Context, alias: String) {
    val map = loadNoteAliases(context).toMutableMap()
    map.remove(alias.trim())
    saveNoteAliases(context, map)
}

fun removeAliasesForCanonical(context: Context, canonical: String) {
    val c = canonical.trim()
    saveNoteAliases(context, loadNoteAliases(context).filterValues { it != c })
}

fun resolveNoteAlias(context: Context, note: String): String {
    if (note.isBlank()) return note
    val map = loadNoteAliases(context)
    if (map.isEmpty()) return note
    var cur = note.trim()
    repeat(3) {
        val next = map[cur] ?: return cur
        if (next == cur) return cur
        cur = next
    }
    return cur
}

fun groupNoteAliases(map: Map<String, String>): Map<String, List<String>> {
    val groups = LinkedHashMap<String, MutableList<String>>()
    map.forEach { (alias, canonical) ->
        groups.getOrPut(canonical) { mutableListOf() }.add(alias)
    }
    groups.values.forEach { it.sort() }
    return groups.toList().sortedBy { it.first }.toMap()
}

fun canDrawCaptureOverlay(context: Context): Boolean =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) Settings.canDrawOverlays(context) else true

/** 輕量 Toast 風格浮窗：非搶焦、單實例、5–10 秒自動淡出 */
object CaptureOverlayController {
    private var appContext: Context? = null
    private var overlayView: View? = null
    private val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private var dismissRunnable: Runnable? = null

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun isShowing(): Boolean = overlayView != null

    /** 重新排程自動關閉（拖返上嚟之後用） */
    private fun scheduleAutoDismiss() {
        dismissRunnable?.let { mainHandler.removeCallbacks(it) }
        val r = Runnable { dismiss(fade = true) }
        dismissRunnable = r
        mainHandler.postDelayed(r, OVERLAY_AUTO_DISMISS_MS)
    }

    /** 取消自動關閉倒數（手指拖緊彈窗時用） */
    private fun cancelAutoDismiss() {
        dismissRunnable?.let { mainHandler.removeCallbacks(it) }
    }

    fun dismissSlidingDown() {
        val ctx = appContext ?: return
        val view = overlayView ?: return
        dismissRunnable?.let { mainHandler.removeCallbacks(it) }
        dismissRunnable = null
        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
        val density = ctx.resources.displayMetrics.density
        val fallback = (260 * density).toInt()
        val travel = (view.height.takeIf { it > 0 } ?: fallback) +
            view.translationY.toInt() + (28 * density).toInt()
        try {
            view.animate().translationY(travel.toFloat()).alpha(0f)
                .setDuration(190)
                .setInterpolator(android.view.animation.AccelerateInterpolator())
                .withEndAction {
                    try { wm?.removeView(view) } catch (_: Exception) {}
                    if (overlayView === view) overlayView = null
                }
                .start()
        } catch (_: Exception) {
            try { wm?.removeView(view) } catch (_: Exception) {}
            if (overlayView === view) overlayView = null
        }
    }

    fun dismiss(fade: Boolean = false) {
        val ctx = appContext ?: return
        val view = overlayView ?: return
        dismissRunnable?.let { mainHandler.removeCallbacks(it) }
        dismissRunnable = null
        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
        if (fade) {
            val anim = AlphaAnimation(1f, 0f).apply {
                duration = 220
                fillAfter = true
            }
            view.startAnimation(anim)
            mainHandler.postDelayed({
                try { wm?.removeView(view) } catch (_: Exception) {}
                if (overlayView === view) overlayView = null
            }, 230)
        } else {
            try { wm?.removeView(view) } catch (_: Exception) {}
            overlayView = null
        }
    }

    fun show(context: Context, captured: CapturedNotification) {
        val ctx = context.applicationContext
        appContext = ctx
        // 權限或開關關閉 → 完全唔顯示，保留原有通知流程
        if (!canDrawCaptureOverlay(ctx) || !isOverlayCapturePrefEnabled(ctx)) return

        // 防重複：已有浮窗先拆走
        dismiss(fade = false)

        val density = ctx.resources.displayMetrics.density
        fun dp(v: Int) = (v * density + 0.5f).toInt()

        val panelBg = GradientDrawable().apply {
            setColor(0xF21C1C1E.toInt())
            cornerRadius = dp(28).toFloat()
            setStroke(dp(1), 0x22000000)
        }
        val primaryBtnBg = GradientDrawable().apply {
            setColor(0xFFB8912F.toInt())
            cornerRadius = dp(999).toFloat()
        }
        val ignoreBtnBg = GradientDrawable().apply {
            setColor(0x33FFFFFF.toInt())
            cornerRadius = dp(999).toFloat()
        }

        val amountStr = NotificationCaptureBridge.formatAmountForLabel(captured.amount)
        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(18))
            background = panelBg
            elevation = dp(8).toFloat()
        }
        val title = TextView(ctx).apply {
            text = "檢測到消費"
            setTextColor(0xFF9A9AA0.toInt())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        val body = TextView(ctx).apply {
            text = "${captured.note}  ·  HKD $amountStr"
            setTextColor(0xFFFFFFFF.toInt())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setPadding(0, dp(4), 0, dp(12))
        }
        val btnRow = LinearLayout(ctx).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        val ignoreBtn = TextView(ctx).apply {
            text = "忽略"
            gravity = Gravity.CENTER
            setTextColor(0xFFD8D8DE.toInt())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            background = ignoreBtnBg
            setPadding(dp(12), dp(10), dp(12), dp(10))
            isClickable = true
            isFocusable = true
        }
        val addBtn = TextView(ctx).apply {
            text = "記賬"
            gravity = Gravity.CENTER
            setTextColor(0xFFFDFDFD.toInt())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            background = primaryBtnBg
            setPadding(dp(12), dp(10), dp(12), dp(10))
            isClickable = true
            isFocusable = true
        }
        val ignoreLp = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).apply {
            marginEnd = dp(8)
        }
        val addLp = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        btnRow.addView(ignoreBtn, ignoreLp)
        btnRow.addView(addBtn, addLp)
        root.addView(title)
        root.addView(body)
        root.addView(btnRow)

        val container = FrameLayout(ctx).apply {
            setPadding(dp(16), 0, dp(16), dp(28))
            addView(
                root,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
                )
            )
        }

        ignoreBtn.setOnClickListener {
            dismiss(fade = true)
        }
        addBtn.setOnClickListener {
            dismiss(fade = false)
            try {
                val intent = buildLaunchIntentForMain(
                    ctx, captured.note, captured.amount, captured.category, null
                ).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                ctx.startActivity(intent)
            } catch (_: Exception) {}
        }

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.BOTTOM
            y = 0
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }

        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager ?: return
        try {
            wm.addView(container, params)
            overlayView = container
            val fadeIn = AlphaAnimation(0f, 1f).apply { duration = 180 }
            container.startAnimation(fadeIn)
            val r = Runnable { dismiss(fade = true) }
            dismissRunnable = r
            mainHandler.postDelayed(r, OVERLAY_AUTO_DISMISS_MS)
        } catch (_: Exception) {
            overlayView = null
        }
    }

    fun showOcrChoices(context: Context, candidates: List<OcrCandidate>) {
        if (candidates.isEmpty()) return
        val ctx = context.applicationContext
        appContext = ctx
        if (!canDrawCaptureOverlay(ctx)) return

        dismiss(fade = false)

        val density = ctx.resources.displayMetrics.density
        fun dp(v: Int) = (v * density + 0.5f).toInt()

        val panelBg = GradientDrawable().apply {
            setColor(0xF5FFFFFF.toInt())
            cornerRadius = dp(14).toFloat()
            setStroke(dp(1), 0x22000000)
        }
        val primaryBtnBg = GradientDrawable().apply {
            setColor(0xFF2563EB.toInt())
            cornerRadius = dp(8).toFloat()
        }

        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(10), dp(12), dp(10))
            background = panelBg
            elevation = dp(6).toFloat()
        }

        candidates.take(4).forEachIndexed { index, cand ->
            val amountStr = NotificationCaptureBridge.formatAmountForLabel(cand.amount)

            val row = LinearLayout(ctx).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                if (index > 0) setPadding(0, dp(8), 0, 0)
            }

            val nameTv = TextView(ctx).apply {
                text = cand.note.ifBlank { "消費" }
                setTextColor(0xFF0F172A.toInt())
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                maxLines = 1
                ellipsize = android.text.TextUtils.TruncateAt.END
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).apply {
                    marginEnd = dp(8)
                }
            }

            val amountTv = TextView(ctx).apply {
                text = "HKD $amountStr"
                setTextColor(0xFF0F172A.toInt())
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
                typeface = android.graphics.Typeface.create(
                    android.graphics.Typeface.MONOSPACE,
                    android.graphics.Typeface.BOLD
                )
                gravity = Gravity.END or Gravity.CENTER_VERTICAL
                maxLines = 1
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    marginEnd = dp(10)
                }
                minWidth = dp(96)
            }

            val addBtn = TextView(ctx).apply {
                this.text = "記帳"
                gravity = Gravity.CENTER
                setTextColor(0xFFFDFDFD.toInt())
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                background = primaryBtnBg
                setPadding(dp(14), dp(8), dp(14), dp(8))
                isClickable = true
                isFocusable = true
            }
            addBtn.setOnClickListener {
                dismiss(fade = false)
                try {
                    val intent = buildLaunchIntentForMain(
                        ctx, resolveNoteAlias(ctx, cand.note).ifBlank { null }, cand.amount, null, null
                    ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
                    ctx.startActivity(intent)
                } catch (_: Exception) {}
            }
            row.addView(nameTv)
            row.addView(amountTv)
            row.addView(addBtn)
            root.addView(row)
        }

        val swipeSlop = android.view.ViewConfiguration.get(ctx).scaledTouchSlop.toFloat()
        var swipeDownX = 0f
        var swipeDownY = 0f
        var swipeIntercepting = false
        var swipeTracker: android.view.VelocityTracker? = null
        val container = object : FrameLayout(ctx) {
            @Suppress("DEPRECATION")
            override fun onInterceptTouchEvent(ev: android.view.MotionEvent): Boolean {
                when (ev.actionMasked) {
                    android.view.MotionEvent.ACTION_DOWN -> {
                        swipeDownX = ev.rawX
                        swipeDownY = ev.rawY
                        swipeIntercepting = false
                        swipeTracker?.recycle()
                        swipeTracker = android.view.VelocityTracker.obtain()
                        swipeTracker?.addMovement(ev)
                    }
                    android.view.MotionEvent.ACTION_MOVE -> {
                        swipeTracker?.addMovement(ev)
                        val dy = ev.rawY - swipeDownY
                        val dx = kotlin.math.abs(ev.rawX - swipeDownX)
                        if (!swipeIntercepting && dy > swipeSlop * 1.2f && dy > dx * 0.8f) {
                            swipeIntercepting = true
                            cancelAutoDismiss()
                        }
                    }
                    android.view.MotionEvent.ACTION_UP,
                    android.view.MotionEvent.ACTION_CANCEL -> {
                        swipeTracker?.recycle()
                        swipeTracker = null
                        swipeIntercepting = false
                    }
                }
                return swipeIntercepting
            }

            @Suppress("DEPRECATION")
            override fun onTouchEvent(ev: android.view.MotionEvent): Boolean {
                when (ev.actionMasked) {
                    android.view.MotionEvent.ACTION_MOVE -> {
                        swipeTracker?.addMovement(ev)
                        val dy = ev.rawY - swipeDownY
                        swipeDownY = ev.rawY
                        if (dy > 0f) {
                            translationY = (translationY + dy).coerceAtLeast(0f)
                            val h = (height.takeIf { it > 0 } ?: (200 * resources.displayMetrics.density).toInt())
                            alpha = (1f - translationY / (h * 1.4f)).coerceAtLeast(0.25f)
                        }
                        return true
                    }
                    android.view.MotionEvent.ACTION_UP,
                    android.view.MotionEvent.ACTION_CANCEL -> {
                        val tracker = swipeTracker
                        var vy = 0f
                        if (tracker != null) {
                            tracker.computeCurrentVelocity(1000)
                            vy = tracker.yVelocity
                        }
                        tracker?.recycle()
                        swipeTracker = null
                        swipeIntercepting = false
                        val h = height.takeIf { it > 0 } ?: (200 * resources.displayMetrics.density).toInt()
                        val shouldDismiss = translationY > h * 0.28f || vy > 800f
                        if (shouldDismiss) {
                            CaptureOverlayController.dismissSlidingDown()
                        } else {
                            animate().translationY(0f).alpha(1f)
                                .setDuration(220)
                                .setInterpolator(android.view.animation.DecelerateInterpolator())
                                .start()
                            scheduleAutoDismiss()
                        }
                        return true
                    }
                }
                return super.onTouchEvent(ev)
            }
        }.apply {
            setPadding(dp(16), 0, dp(16), dp(24))
            addView(
                root,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
                )
            )
        }

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.BOTTOM
            y = 0
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }

        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager ?: return
        try {
            wm.addView(container, params)
            overlayView = container
            container.alpha = 0f
            container.translationY = 24f * ctx.resources.displayMetrics.density
            container.animate().alpha(1f).translationY(0f)
                .setDuration(180)
                .setInterpolator(android.view.animation.DecelerateInterpolator())
                .start()
            val r = Runnable { dismiss(fade = true) }
            dismissRunnable = r
            mainHandler.postDelayed(r, OVERLAY_AUTO_DISMISS_MS)
        } catch (_: Exception) {
            overlayView = null
        }
    }
}

// 🟢 升級 Channel ID，強制系統重置橫幅權限
private const val QUICK_ADD_CHANNEL_ID = "ledger_quick_add_v2"
private const val CONFIRM_CHANNEL_ID = "ledger_capture_confirm_v5"
private const val QUICK_ADD_NOTIFICATION_ID = 1001
private const val CONFIRM_NOTIFICATION_BASE_ID = 2000

fun ensureNotificationChannels(context: Context) {
    if (Build.VERSION.SDK_INT < 26) return
    val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
    try {
        val staleIds = listOf(
            "ledger_capture_confirm", "ledger_capture_confirm_v2",
            "ledger_capture_confirm_v3", "ledger_capture_confirm_v3_old",
            "ledger_capture_confirm_v4", "ledger_quick_add"
        )
        for (oldId in staleIds) {
            try { nm.deleteNotificationChannel(oldId) } catch (_: Exception) {}
        }
    } catch (_: Exception) {}

    val quick = NotificationChannel(
        QUICK_ADD_CHANNEL_ID, "快速記帳 (常駐)", NotificationManager.IMPORTANCE_LOW
    ).apply {
        description = "常駐快速記賬入口"
        setShowBadge(false)
    }
    val confirm = NotificationChannel(
        CONFIRM_CHANNEL_ID, "消費確認 (強制橫幅)", NotificationManager.IMPORTANCE_HIGH
    ).apply {
        description = "檢測到消費通知時，強制橫幅彈出詢問"
        enableVibration(true)
        enableLights(true)
        setBypassDnd(true)
    }
    nm.createNotificationChannel(quick)
    nm.createNotificationChannel(confirm)
}

fun cleanupStaleConfirmNotifications(context: Context) {
    try {
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        val knownIds = listOf(CONFIRM_NOTIFICATION_BASE_ID, QUICK_ADD_NOTIFICATION_ID)
        for (id in knownIds) {
            try { nm.cancel(id) } catch (_: Exception) {}
        }
        for (id in 2000..2100) {
            try { nm.cancel(id) } catch (_: Exception) {}
        }
    } catch (_: Exception) {}
}

fun buildLaunchIntentForMain(
    context: Context, prefillNote: String?,
    prefillAmount: Double? = null, prefillCategory: String? = null,
    cancelNotifId: Int? = null
): Intent {
    return Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        putExtra(MainActivity.EXTRA_OPEN_KEYBOARD, true)
        if (!prefillNote.isNullOrBlank()) putExtra(MainActivity.EXTRA_PREFILL_NOTE, prefillNote)
        if (!prefillCategory.isNullOrBlank()) putExtra(MainActivity.EXTRA_PREFILL_CATEGORY, prefillCategory)
        if (prefillAmount != null && prefillAmount > 0.0) putExtra(MainActivity.EXTRA_PREFILL_AMOUNT, prefillAmount)
        if (cancelNotifId != null) putExtra(MainActivity.EXTRA_CANCEL_NOTIF_ID, cancelNotifId)
    }
}

fun refreshQuickAddNotification(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= 33) {
            val granted = context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") ==
                PackageManager.PERMISSION_GRANTED
            if (!granted) return
        }
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        ensureNotificationChannels(context)

        val normalIntent = buildLaunchIntentForMain(context, prefillNote = null)
        val normalPi = PendingIntent.getActivity(
            context, 0, normalIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val infos = topQuickNotesInfo.value
        val first = infos.firstOrNull()

        val builder = NotificationCompat.Builder(context, QUICK_ADD_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_input_add)
            .setContentTitle("快速記帳")
            .setContentText("撳一下即開鍵盤記一筆")
            .setContentIntent(normalPi)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)

        if (first != null && first.note.isNotBlank()) {
            val noteIntent = buildLaunchIntentForMain(context, first.note, first.amount, first.category)
            val notePi = PendingIntent.getActivity(
                context, 1, noteIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.addAction(android.R.drawable.ic_menu_edit, first.note, notePi)
        }

        val captured = topLatestCapturedNotification.value
        if (captured != null && captured.note.isNotBlank()) {
            val todayStart = getTimestampMeta(System.currentTimeMillis()).startOfDayMillis
            val capturedStart = getTimestampMeta(captured.timestamp).startOfDayMillis
            if (capturedStart == todayStart) {
                val label = "${captured.note} · ${NotificationCaptureBridge.formatAmountForLabel(captured.amount)}"
                val capturedIntent = buildLaunchIntentForMain(context, captured.note, captured.amount, captured.category)
                val capturedPi = PendingIntent.getActivity(
                    context, 2, capturedIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                builder.addAction(android.R.drawable.ic_menu_recent_history, label, capturedPi)
            }
        }

        nm.notify(QUICK_ADD_NOTIFICATION_ID, builder.build())
    } catch (_: Exception) {}
}

fun showCaptureConfirmNotification(context: Context, captured: CapturedNotification) {
    try {
        if (Build.VERSION.SDK_INT >= 33) {
            val granted = context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") ==
                PackageManager.PERMISSION_GRANTED
            if (!granted) return
        }
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        ensureNotificationChannels(context)

        val notifId = CONFIRM_NOTIFICATION_BASE_ID + (captured.timestamp % 10000).toInt()
        val amountStr = NotificationCaptureBridge.formatAmountForLabel(captured.amount)
        val title = "檢測到消費：${captured.note} · HKD $amountStr"

        val piFlags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE

        val addIntent = buildLaunchIntentForMain(
            context, captured.note, captured.amount, captured.category, notifId
        )
        val addPi = PendingIntent.getActivity(context, notifId, addIntent, piFlags)

        val fullScreenPi = PendingIntent.getActivity(context, notifId + 100, addIntent, piFlags)

        val ignoreIntent = Intent(context, NotificationActionReceiver::class.java).apply {
            action = "com.example.hello.ACTION_IGNORE_CAPTURE"
            putExtra("notif_id", notifId)
        }
        val ignorePi = PendingIntent.getBroadcast(context, notifId + 10000, ignoreIntent, piFlags)

        val builder = NotificationCompat.Builder(context, CONFIRM_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText("是否新增這筆記錄？（分類：${captured.category}）")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("是否新增這筆記錄？\n\n📝 名稱：${captured.note}\n💰 金額：HKD $amountStr\n🏷 分類：${captured.category}")
            )
            .setContentIntent(addPi)
            .setFullScreenIntent(fullScreenPi, true)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .setCategory(NotificationCompat.CATEGORY_CALL)
            .setSound(android.provider.Settings.System.DEFAULT_NOTIFICATION_URI)
            .setVibrate(longArrayOf(0, 300, 200, 300))
            .setTimeoutAfter(10 * 60 * 1000L)
            .addAction(android.R.drawable.ic_menu_save, "✅ 記賬", addPi)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "❌ 忽略", ignorePi)

        nm.notify(notifId, builder.build())
    } catch (_: Exception) {}
}

private val SWIPE_SPRING = spring<Float>(
    stiffness = Spring.StiffnessMediumLow,
    dampingRatio = Spring.DampingRatioNoBouncy
)

private val WEEKDAY_LABELS = arrayOf("週日", "週一", "週二", "週三", "週四", "週五", "週六")
internal val WEEKDAY_CHARS = arrayOf("日", "一", "二", "三", "四", "五", "六")
private val timestampMetaCache = ConcurrentHashMap<Long, TimestampMeta>(2048)
private val dominantColorCache = ConcurrentHashMap<String, Color>(128)
private val noteTextWidthCache = ConcurrentHashMap<String, Float>()

internal val threadLocalCal = object : java.lang.ThreadLocal<Calendar>() {
    override fun initialValue(): Calendar = Calendar.getInstance()
}

internal fun pad2(n: Int): String = if (n < 10) "0$n" else n.toString()

internal fun getTimestampMeta(timestamp: Long): TimestampMeta {
    timestampMetaCache[timestamp]?.let { return it }
    val cal = threadLocalCal.get()!!
    cal.timeInMillis = timestamp
    val y = cal.get(Calendar.YEAR)
    val m = cal.get(Calendar.MONTH) + 1
    val d = cal.get(Calendar.DAY_OF_MONTH)
    val dow = cal.get(Calendar.DAY_OF_WEEK)
    val hh = cal.get(Calendar.HOUR_OF_DAY)
    val mm = cal.get(Calendar.MINUTE)
    val secOfDay = hh * 3600 + mm * 60

    cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
    val startOfDay = cal.timeInMillis

    val mStr = pad2(m)
    val dStr = pad2(d)
    val hhStr = pad2(hh)
    val mmStr = pad2(mm)
    val wk = WEEKDAY_LABELS[dow - 1]
    val monthKey = "$y-$mStr"
    val dateKey = "$monthKey-$dStr"
    val datePart = "${m}月${d}日 $wk"
    val timePart = "$hhStr:$mmStr"
    val weekTimePrefix = "$wk．$timePart"

    val meta = TimestampMeta(
        year = y, month = m, dayOfMonth = d, dayOfWeek = dow, hour = hh, minute = mm,
        secOfDay = secOfDay, startOfDayMillis = startOfDay,
        dateKey = dateKey, monthKey = monthKey, datePart = datePart,
        timePart = timePart, weekTimePrefix = weekTimePrefix
    )
    if (timestampMetaCache.size > 10_000) timestampMetaCache.clear()
    timestampMetaCache[timestamp] = meta
    return meta
}

@Volatile private var cachedTodayCheckMillis = 0L
@Volatile private var cachedTodayStartMillis = 0L
@Volatile private var cachedCurrentYear = 2026

internal fun getTodayStartMillis(): Long {
    val now = System.currentTimeMillis()
    if (now - cachedTodayCheckMillis < 30_000L && cachedTodayStartMillis > 0L) {
        return cachedTodayStartMillis
    }
    val meta = getTimestampMeta(now)
    cachedTodayStartMillis = meta.startOfDayMillis
    cachedCurrentYear = meta.year
    cachedTodayCheckMillis = now
    return meta.startOfDayMillis
}

object CategoryMenuPositionProvider : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize
    ): IntOffset {
        val margin = 8
        val targetX = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
        val x = targetX.coerceIn(
            margin,
            (windowSize.width - popupContentSize.width - margin).coerceAtLeast(margin)
        )
        val yAbove = anchorBounds.top - popupContentSize.height - margin
        if (yAbove >= margin) return IntOffset(x, yAbove)
        val yBelow = anchorBounds.bottom + margin
        if (yBelow + popupContentSize.height <= windowSize.height - margin) {
            return IntOffset(x, yBelow)
        }
        val maxY = (windowSize.height - popupContentSize.height - margin).coerceAtLeast(margin)
        return IntOffset(x, yAbove.coerceIn(margin, maxY))
    }
}

object AboveAnchorPositionProvider : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect, windowSize: IntSize,
        layoutDirection: LayoutDirection, popupContentSize: IntSize
    ): IntOffset {
        val x = anchorBounds.left
        val yAbove = anchorBounds.top - popupContentSize.height - 4
        if (yAbove >= 0) return IntOffset(x, yAbove)
        val yBelow = anchorBounds.bottom + 4
        if (yBelow + popupContentSize.height <= windowSize.height) return IntOffset(x, yBelow)
        val maxY = (windowSize.height - popupContentSize.height).coerceAtLeast(0)
        return IntOffset(x, yAbove.coerceIn(0, maxY))
    }
}

fun formatAmount(amount: Double): String = String.format(Locale.US, "%,.1f", amount)
fun formatAmountNoDecimal(amount: Double): String = String.format(Locale.US, "%,.0f", amount)

// 語音同音字：衫→三、狗→九、耳→二、試→四、碌→六、出→七、發→八、拾→十
private val CN_DIGIT_MAP = mapOf(
    '零' to 0, '〇' to 0, '○' to 0,
    '一' to 1, '壹' to 1,
    '二' to 2, '兩' to 2, '两' to 2, '贰' to 2, '貳' to 2, '耳' to 2,
    '三' to 3, '叁' to 3, '衫' to 3,
    '四' to 4, '肆' to 4, '試' to 4,
    '五' to 5, '伍' to 5,
    '六' to 6, '陸' to 6, '陆' to 6, '碌' to 6,
    '七' to 7, '柒' to 7, '出' to 7,
    '八' to 8, '捌' to 8, '發' to 8,
    '九' to 9, '玖' to 9,
    '狗' to 9
)

// ---------- 正则片段 ----------

private const val CN_INT_CHARS  = "零〇○一二耳兩两三衫四五六七八九十拾百千廿卅壹贰貳叁肆伍陸陆柒捌玖"
private const val CN_FRAC_CHARS = "零〇○一二耳兩两三衫四試五六碌七出八發九狗壹贰貳叁肆伍陸陆柒捌玖"

private const val INT_PART  = "(?:\\d+|[$CN_INT_CHARS]+)"
// 关键修复：小数部分必须包含阿拉伯数字 \d+，否则 1.37 会匹配不到小数而被截成 1. + 37
private const val FRAC_PART = "(?:\\d+|[$CN_FRAC_CHARS]+|半)"
// 把半角点、全角点、中文句号、间隔号、顿号、口语「個/个/點/点」都算作小数点
// ASR 將「三個九」聽錯做「三角九」，角等於個
private const val DOT_CHARS = "[.．。·・個个角點点、]"
// ASR 將「蚊」聽錯做「分」（唐記包點20分），分當蚊咁解析
private const val HALF_UNIT_OPT = "[個个角蚊元塊块分]?"
private const val CURRENCY_OPT = "(?:块钱|塊錢|港幣|港元|(?i:dollars?|hkd)|[蚊元塊块圓圆钱錢币幣分])?"
private const val CURRENCY_REQ = "(?:块钱|塊錢|港幣|港元|(?i:dollars?|hkd)|[蚊元塊块圓圆钱錢币幣分])"

private val SEP_NORMALIZE_REGEX by lazy {
    val cnNum = "[$CN_INT_CHARS$CN_FRAC_CHARS]"
    val digitLike = "(?:\\d|$cnNum)"
    Regex("($digitLike)\\s*$DOT_CHARS\\s*(?=$digitLike)")
}

private val LEADING_DECIMAL by lazy {
    Regex("^($INT_PART)\\s*$DOT_CHARS\\s*($FRAC_PART)(?![\\d.])\\s*$CURRENCY_OPT[\\s，,、]*(.+)\$")
}
private val LEADING_HALF by lazy {
    Regex("^($INT_PART)\\s*$HALF_UNIT_OPT\\s*半\\s*$CURRENCY_OPT[\\s，,、]*(.+)\$")
}
private val LEADING_CURR by lazy {
    Regex("^($INT_PART)(?![\\d.])\\s*$CURRENCY_REQ[\\s，,、]*(.+)\$")
}

private val TRAILING_DECIMAL by lazy {
    Regex("^(.*?)[\\s，,、]*(?<![\\d.])($INT_PART)\\s*$DOT_CHARS\\s*($FRAC_PART)\\s*$CURRENCY_OPT\$")
}
private val TRAILING_HALF by lazy {
    Regex("^(.*?)[\\s，,、]*(?<![\\d.])($INT_PART)\\s*$HALF_UNIT_OPT\\s*半\\s*$CURRENCY_OPT\$")
}
private val TRAILING_INT by lazy {
    Regex("^(.*?)[\\s，,、]*(?<![\\d.])($INT_PART)\\s*[個个角]?$CURRENCY_OPT\$")
}

// ASR 將「七十一蚊」寫成「7-11蚊」（七=7、十一=11）、「七一蚊」寫成「7-1蚊」：
// 尾數 dash 分段 + 貨幣字尾要成段食晒，唔好淨食尾段留低「松屋7-」殘尾。
private val TRAILING_DASH_AMOUNT by lazy {
    Regex("^(.*?)[\\s，,、]*(\\d+)\\s*[-－—]\\s*(\\d+)\\s*$CURRENCY_REQ\$")
}

// 混合中文/阿拉伯數字尾數（例如「七十1蚊」「7十一蚊」「一百20蚊」），必須含十百千先算
private val TRAILING_MIXED_CN by lazy {
    Regex("^(.*?)[\\s，,、]*([\\d$CN_INT_CHARS]+)\\s*$CURRENCY_REQ\$")
}

// ---------- 工具 ----------

fun parseChineseInteger(s: String): Int? {
    val t = s.trim()
    if (t.isEmpty()) return null
    if (t.all { it in CN_DIGIT_MAP }) {
        var v = 0
        for (c in t) v = v * 10 + (CN_DIGIT_MAP[c] ?: return null)
        return v
    }
    var result = 0
    var unit = 0
    for (c in t) {
        when {
            c in CN_DIGIT_MAP -> unit = CN_DIGIT_MAP[c]!!
            c == '廿' -> { result += 20; unit = 0 }
            c == '卅' -> { result += 30; unit = 0 }
            c == '十' || c == '拾' -> { result += (if (unit == 0) 1 else unit) * 10; unit = 0 }
            c == '百' -> { result += (if (unit == 0) 1 else unit) * 100; unit = 0 }
            c == '千' -> { result += (if (unit == 0) 1 else unit) * 1000; unit = 0 }
            else -> return null
        }
    }
    result += unit
    return result
}

private fun parseAmount(intStr: String, fracStr: String?): Double? {
    val intPart = intStr.toIntOrNull() ?: parseChineseInteger(intStr) ?: return null
    if (fracStr.isNullOrEmpty()) return intPart.toDouble()
    if (fracStr == "半") return intPart + 0.5
    var digits = buildString(fracStr.length) {
        for (c in fracStr) {
            val d = when {
                c in '0'..'9' -> c - '0'
                else -> CN_DIGIT_MAP[c] ?: return null
            }
            append(d)
        }
    }
    // 小數位永遠逐個數字讀（毫、仙兩位），唔會讀出「五百」；
    // 識別成 X00（例如 11.58 → 11.500）係「八 baat」誤聽做「百 baak」，還原做 X8
    if (digits.length == 3 && digits[0] != '0' && digits[1] == '0' && digits[2] == '0') {
        digits = "${digits[0]}8"
    }
    return "$intPart.$digits".toDoubleOrNull()
}

// 混合數字串解析：阿拉伯數字同中文數字都當單位值，十/百/千做倍數（七十1=71、7十一=71）
private fun parseMixedChineseInteger(s: String): Int? {
    if (s.none { it in "十拾百千廿卅" }) return null
    var result = 0
    var unit = 0
    var seen = false
    for (c in s) {
        when {
            c in '0'..'9' -> { unit = c - '0'; seen = true }
            c in CN_DIGIT_MAP -> { unit = CN_DIGIT_MAP[c]!!; seen = true }
            c == '廿' -> { result += 20; unit = 0; seen = true }
            c == '卅' -> { result += 30; unit = 0; seen = true }
            c == '十' || c == '拾' -> { result += (if (unit == 0) 1 else unit) * 10; unit = 0; seen = true }
            c == '百' -> { result += (if (unit == 0) 1 else unit) * 100; unit = 0; seen = true }
            c == '千' -> { result += (if (unit == 0) 1 else unit) * 1000; unit = 0; seen = true }
            else -> return null
        }
    }
    return if (seen) result + unit else null
}

// 把「数字 + 分隔符（含可选空格）+ 数字」统一成 '.'，同时不破坏项目名本身的空格与标点
private fun normalizeNumericSeparators(s: String): String {
    val cleaned = s
        .map { c -> if (c in '０'..'９') '0' + (c - '０') else c }.joinToString("")
        .replace('\u00A0', ' ')
        .replace('\u3000', ' ')
        .trim()
        .trimEnd('。', '！', '!', '？', '?', '，', ',', '、', '.')
        .trim()
    return SEP_NORMALIZE_REGEX.replace(cleaned, "$1.")
}

private fun isNumericOnly(s: String): Boolean =
    s.isNotEmpty() && s.all { it in '0'..'9' || it in CN_FRAC_CHARS || it == '.' || it == '半' }

fun capitalizeNoteFirstLetter(name: String): String {
    val t = name.trim().trim('，', ',', '、', '。', '！', '!', '？', '?', '-', '－', '—').trim()
    if (t.isEmpty()) return t
    val idx = t.indexOfFirst { it.isLetter() }
    if (idx < 0) return t
    val ch = t[idx]
    if (!ch.isLowerCase()) return t
    return t.substring(0, idx) +
            ch.titlecase(java.util.Locale.getDefault()) +
            t.substring(idx + 1)
}

// ---------- 主入口 ----------

// 暫存最近一次語音識別係咪日元
@Volatile
internal var lastVoiceParsedIsJpy = false

private val JPY_UNIT_REGEX by lazy {
    Regex("(?i)(?:日元|日圓|日幣|yen|jpy|¥|￥)")
}

fun parseVoiceLedgerInput(raw: String): Pair<String, Double?> {
    val original = raw.trim()
    if (original.isEmpty()) {
        lastVoiceParsedIsJpy = false
        return "" to null
    }

    // 1. 偵測並抽走「日元 / yen / JPY / ¥」字眼
    val isJpy = JPY_UNIT_REGEX.containsMatchIn(original)
    lastVoiceParsedIsJpy = isJpy
    val withoutJpy = if (isJpy) {
        JPY_UNIT_REGEX.replace(original, " ").replace(Regex("\\s+"), " ").trim()
    } else {
        original
    }

    val normalized = normalizeNumericSeparators(withoutJpy)
    if (normalized.isEmpty()) return "" to null

    // 2) 純金額（例如「日元 30」、「日元 30蚊」、「30蚊日元」、「30 yen」、「日元 12.5」）
    Regex("^($INT_PART)\\s*$DOT_CHARS\\s*($FRAC_PART)\\s*$CURRENCY_OPT\$")
        .find(normalized)?.let { m ->
            val amt = parseAmount(m.groupValues[1], m.groupValues[2])
            if (amt != null && amt > 0) return "" to amt
        }
    Regex("^($INT_PART)\\s*$HALF_UNIT_OPT\\s*半\\s*$CURRENCY_OPT\$")
        .find(normalized)?.let { m ->
            val amt = parseAmount(m.groupValues[1], "半")
            if (amt != null && amt > 0) return "" to amt
        }
    Regex("^($INT_PART)\\s*[個个角]?$CURRENCY_OPT\$")
        .find(normalized)?.let { m ->
            val amt = parseAmount(m.groupValues[1], null)
            if (amt != null && amt > 0 && normalized != "衫" && normalized != "耳") return "" to amt
        }

    // 3) 金额在前（例如「日元 30蚊 拉麵」、「30 yen 咖啡」）
    LEADING_DECIMAL.find(normalized)?.let { m ->
        val amt = parseAmount(m.groupValues[1], m.groupValues[2])
        val rest = capitalizeNoteFirstLetter(m.groupValues[3])
        if (amt != null && amt > 0 && rest.isNotEmpty() && !isNumericOnly(rest))
            return rest to amt
    }
    LEADING_HALF.find(normalized)?.let { m ->
        val amt = parseAmount(m.groupValues[1], "半")
        val rest = capitalizeNoteFirstLetter(m.groupValues[2])
        if (amt != null && amt > 0 && rest.isNotEmpty() && !isNumericOnly(rest))
            return rest to amt
    }
    LEADING_CURR.find(normalized)?.let { m ->
        val amt = parseAmount(m.groupValues[1], null)
        val rest = capitalizeNoteFirstLetter(m.groupValues[2])
        if (amt != null && amt > 0 && rest.isNotEmpty() && !isNumericOnly(rest))
            return rest to amt
    }

    // 4) 金额在后（例如「拉麵 1200 yen」、「一蘭 980蚊 日元」）
    TRAILING_DECIMAL.find(normalized)?.let { m ->
        val amt = parseAmount(m.groupValues[2], m.groupValues[3])
        if (amt != null && amt > 0)
            return capitalizeNoteFirstLetter(m.groupValues[1]) to amt
    }
    TRAILING_HALF.find(normalized)?.let { m ->
        val amt = parseAmount(m.groupValues[2], "半")
        if (amt != null && amt > 0)
            return capitalizeNoteFirstLetter(m.groupValues[1]) to amt
    }
    TRAILING_DASH_AMOUNT.find(normalized)?.let { m ->
        val left = m.groupValues[2]
        val right = m.groupValues[3]
        // 「7-11蚊」= 七十一：左邊係十位、右邊「1x」係十一至十九
        val amt = if (left.length == 1 && left[0] in '2'..'9' &&
            right.length == 2 && right[0] == '1'
        ) left.toInt() * 10 + (right[1] - '0')
        else (left + right).toIntOrNull()
        if (amt != null && amt > 0)
            return capitalizeNoteFirstLetter(m.groupValues[1]) to amt.toDouble()
    }
    TRAILING_MIXED_CN.find(normalized)?.let { m ->
        val amt = parseMixedChineseInteger(m.groupValues[2])
        if (amt != null && amt > 0)
            return capitalizeNoteFirstLetter(m.groupValues[1]) to amt.toDouble()
    }
    TRAILING_INT.find(normalized)?.let { m ->
        val tail = normalized.substring(m.groupValues[1].length)
        val amt = parseAmount(m.groupValues[2], null)
        // 避免「買衫」「洗衫」「木耳」冇金額時被拆成 3／2，但保留「地鐵 衫」「地鐵衫蚊」「地鐵十衫」「地鐵耳蚊」等
        if (amt != null && amt > 0 && !(m.groupValues[1].isNotEmpty() && (tail == "衫" || tail == "耳")))
            return capitalizeNoteFirstLetter(m.groupValues[1]) to amt
    }

    return capitalizeNoteFirstLetter(normalized) to null
}

fun compactAmount(value: Double): String {
    val absV = abs(value)
    val sign = if (value < 0) "-" else ""
    return when {
        absV < 1000 -> "${sign}${absV.roundToInt()}"
        absV < 10000 -> "${sign}${String.format(Locale.US, "%.1f", absV / 1000.0).removeSuffix(".0")}K"
        absV < 1000000 -> "${sign}${(absV / 1000.0).roundToInt()}K"
        absV < 10000000 -> "${sign}${String.format(Locale.US, "%.1f", absV / 1000000.0).removeSuffix(".0")}M"
        else -> "${sign}${(absV / 1000000.0).roundToInt()}M"
    }
}

fun displayAmount(record: Record): String =
    if (record.category == INCOME_CATEGORY) formatAmount(record.amount)
    else formatAmount(-record.amount)

fun amountColor(category: String): Color =
    if (category == INCOME_CATEGORY) COLOR_INCOME else COLOR_EXPENSE

fun formatRecordTime(timestamp: Long): String {
    // ★ 73.35 項目副標只留類別＋時間：星期同相對日（琴日／幾日前）Header 已顯示，唔重複
    return getTimestampMeta(timestamp).timePart
}

fun formatDatePart(timestamp: Long): String = getTimestampMeta(timestamp).datePart
fun formatTimePart(timestamp: Long): String = getTimestampMeta(timestamp).timePart
fun dateKeyFromTimestamp(timestamp: Long): String = getTimestampMeta(timestamp).dateKey
fun monthKeyFromTimestamp(timestamp: Long): String = getTimestampMeta(timestamp).monthKey

fun shiftMonthKey(key: String, delta: Int): String {
    val parts = key.split("-")
    if (parts.size != 2) return key
    val y = parts[0].toIntOrNull() ?: return key
    val m = parts[1].toIntOrNull() ?: return key
    val totalMonths = y * 12 + (m - 1) + delta
    val newY = totalMonths / 12
    val newM = (totalMonths % 12) + 1
    return "$newY-${pad2(newM)}"
}

fun formatMonthLabel(ym: String, alwaysShowYear: Boolean = false): String {
    val p = ym.split("-"); if (p.size != 2) return ym
    val y = p[0].toIntOrNull() ?: return ym
    val m = p[1].toIntOrNull() ?: return ym
    getTodayStartMillis()
    return if (!alwaysShowYear && y == cachedCurrentYear) "${m}月" else "${y % 100}年${m}月"
}

/**
 * 某一年可供選擇嘅月份 key（YYYY-MM）：
 * 當前年份只到現時月份（同舊有行為一致），歷史年份返回 1–12 月。
 */
fun monthKeysForYear(year: Int, nowMillis: Long = System.currentTimeMillis()): List<String> {
    if (year <= 0) return emptyList()
    val meta = getTimestampMeta(nowMillis)
    val lastMonth = if (year == meta.year) meta.month else 12
    return (1..lastMonth).map { m -> "$year-${pad2(m)}" }
}

fun formatDateHeader(dateKey: String): String {
    val info = parseDateHeader(dateKey) ?: return dateKey
    val wk = "週${info.weekdayChar}"
    return "${info.year}年${info.month}月${info.day}日 $wk"
}

fun parseDateHeader(dateKey: String): DateHeaderInfo? {
    val p = dateKey.split("-")
    if (p.size != 3) return null
    val y = p[0].toIntOrNull() ?: return null
    val mo = p[1].toIntOrNull() ?: return null
    val d = p[2].toIntOrNull() ?: return null

    val todayStart = getTodayStartMillis()

    val cal = threadLocalCal.get()!!.apply {
        set(y, mo - 1, d)
        set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
    }

    val targetMillis = cal.timeInMillis
    val dow = cal.get(Calendar.DAY_OF_WEEK)
    val weekdayChar = WEEKDAY_CHARS[dow - 1]
    val isWeekend = dow == Calendar.SUNDAY || dow == Calendar.SATURDAY

    val diff = ((todayStart - targetMillis) / 86_400_000L).toInt()
    val tag = when {
        diff == -1 -> "明日"
        diff == -2 -> "後日"
        diff < -2 -> "${-diff}日後"
        diff == 0 -> "今日"
        diff == 1 -> "琴日"
        diff == 2 -> "前日"
        diff > 2 -> "${diff}日前"
        else -> null
    }
    return DateHeaderInfo(y, mo, d, weekdayChar, isWeekend, tag)
}

fun noteNameSimilarity(query: String, candidate: String): Double {
    val q = query.trim().lowercase()
    val c = candidate.trim().lowercase()
    if (q.isEmpty() || c.isEmpty()) return 0.0
    if (q == c) return 1.0
    if (c.startsWith(q) || q.startsWith(c)) {
        val shorter = minOf(q.length, c.length).toDouble()
        val longer = maxOf(q.length, c.length).toDouble()
        return 0.85 + 0.1 * (shorter / longer)
    }
    if (c.contains(q) || q.contains(c)) {
        val shorter = minOf(q.length, c.length).toDouble()
        val longer = maxOf(q.length, c.length).toDouble()
        return 0.55 + 0.2 * (shorter / longer)
    }
    val qs = q.toSet()
    val cs = c.toSet()
    val inter = qs.intersect(cs).size.toDouble()
    val union = qs.union(cs).size.toDouble().coerceAtLeast(1.0)
    val jaccard = inter / union
    var bestRun = 0
    var i = 0
    while (i < q.length) {
        var j = 0
        while (j < c.length) {
            var k = 0
            while (i + k < q.length && j + k < c.length && q[i + k] == c[j + k]) k++
            if (k > bestRun) bestRun = k
            j++
        }
        i++
    }
    val runBonus = (bestRun.toDouble() / maxOf(q.length, c.length)).coerceIn(0.0, 1.0) * 0.35
    return (jaccard * 0.65 + runBonus).coerceIn(0.0, 0.54)
}

fun filterNoteSuggestions(query: String, all: List<String>): List<String> {
    if (query.isBlank()) return emptyList()
    val q = query.trim()
    if (q.isEmpty()) return emptyList()
    val result = ArrayList<String>(8)
    for (s in all) {
        if (s.startsWith(q, ignoreCase = true)) {
            result.add(s)
            if (result.size >= 8) return result
        }
    }
    for (s in all) {
        if (!s.startsWith(q, ignoreCase = true) && s.contains(q, ignoreCase = true)) {
            result.add(s)
            if (result.size >= 8) return result
        }
    }
    return result
}

fun avatarColor(name: String): Color {
    if (name.isBlank()) return AVATAR_COLORS[0]
    return AVATAR_COLORS[(name.hashCode() and 0x7fffffff) % AVATAR_COLORS.size]
}

fun getDominantMutedColor(bitmap: Bitmap): Color {
    if (bitmap.width <= 0 || bitmap.height <= 0) return Color(0xFFF1F5F9)
    val targetSize = 48
    val scaled: Bitmap = if (bitmap.width > targetSize || bitmap.height > targetSize) {
        val ratio = minOf(targetSize.toFloat() / bitmap.width, targetSize.toFloat() / bitmap.height)
        val nw = (bitmap.width * ratio).toInt().coerceAtLeast(1)
        val nh = (bitmap.height * ratio).toInt().coerceAtLeast(1)
        Bitmap.createScaledBitmap(bitmap, nw, nh, true)
    } else bitmap

    val w = scaled.width; val h = scaled.height
    val pixels = IntArray(w * h)
    scaled.getPixels(pixels, 0, w, 0, 0, w, h)
    if (scaled !== bitmap) scaled.recycle()

    val colorCount = HashMap<Int, Int>(64)
    var bestRgb = android.graphics.Color.LTGRAY
    var bestCount = 0
    for (p in pixels) {
        val a = p ushr 24
        if (a < 120) continue
        val r = ((p shr 16) and 0xFF) / 24 * 24
        val g = ((p shr 8) and 0xFF) / 24 * 24
        val b = (p and 0xFF) / 24 * 24
        val maxC = maxOf(r, g, b); val minC = minOf(r, g, b)
        if (maxC > 235 && minC > 220) continue
        if (maxC < 28) continue
        val rgb = (0xFF shl 24) or (r shl 16) or (g shl 8) or b
        val cnt = (colorCount[rgb] ?: 0) + 1
        colorCount[rgb] = cnt
        if (cnt > bestCount) { bestCount = cnt; bestRgb = rgb }
    }
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(bestRgb, hsv)
    hsv[1] = (hsv[1] * 0.42f).coerceAtMost(0.45f)
    hsv[2] = 0.96f
    return Color(android.graphics.Color.HSVToColor(hsv))
}

// ★ 73.25 pie 幾何單一來源：畫掣、高亮、放手判定全部用同一條
// arcCenterAngle（root 座標計），唔准各自用唔同座標系計 rotation，
// 否則橫屏右欄偏移時高亮篩選、放手變刪除。
fun fanArcCenterAngle(centerXRoot: Float, screenWidthPx: Float, edgeThresholdPx: Float): Float {
    val leftSpace = centerXRoot
    val rightSpace = screenWidthPx - centerXRoot
    val rotation = when {
        leftSpace < edgeThresholdPx -> (1f - leftSpace / edgeThresholdPx).coerceIn(0f, 1f) * 80f
        rightSpace < edgeThresholdPx -> -(1f - rightSpace / edgeThresholdPx).coerceIn(0f, 1f) * 80f
        else -> 0f
    }
    return -90f + rotation
}

fun fanButtonCenter(center: Offset, arcCenterAngle: Float, radiusPx: Float, index: Int): Offset {
    val angleRad = Math.toRadians((arcCenterAngle - 60f + index * 40f).toDouble())
    return Offset(
        center.x + radiusPx * kotlin.math.cos(angleRad).toFloat(),
        center.y + radiusPx * kotlin.math.sin(angleRad).toFloat()
    )
}

fun getHoveredActionIndexWithCenter(
    center: Offset,
    touch: Offset,
    minRadiusPx: Float,
    arcCenterAngle: Float,
    radiusPx: Float,
    hitRadiusPx: Float
): Int? {
    val distFromCenter = (touch - center).getDistance()
    if (distFromCenter < minRadiusPx) return null

    // ★ 73.25 指邊個就邊個：先計手指同四粒掣中心嘅實際距離，
    // 最近嗰粒喺命中半徑內就係佢（舊版淨睇角度、容差 60°，
    // 手指明明喺篩選掣上面，角度差少少就判咗刪除）。
    var bestIndex: Int? = null
    var bestDist = Float.MAX_VALUE
    for (i in 0 until 4) {
        val d = (touch - fanButtonCenter(center, arcCenterAngle, radiusPx, i)).getDistance()
        if (d < bestDist) { bestDist = d; bestIndex = i }
    }
    if (bestDist <= hitRadiusPx) return bestIndex

    // 扇形後備：手指喺弧帶範圍內（唔太近中心、唔太遠）先用角度，
    // 而且角度差唔可以大過掣距一半（20°），掃去弧外唔會誤觸刪除。
    if (distFromCenter > radiusPx + hitRadiusPx) return null
    var touchAngleDeg = Math.toDegrees(
        kotlin.math.atan2(touch.y - center.y, touch.x - center.x).toDouble()
    ).toFloat()
    if (touchAngleDeg < 0) touchAngleDeg += 360f
    var sectorIndex: Int? = null
    var minAngleDiff = Float.MAX_VALUE
    for (i in 0 until 4) {
        var btnAngle = (arcCenterAngle - 60f + i * 40f) % 360f
        if (btnAngle < 0) btnAngle += 360f
        var diff = kotlin.math.abs(touchAngleDeg - btnAngle)
        if (diff > 180f) diff = 360f - diff
        if (diff < minAngleDiff) { minAngleDiff = diff; sectorIndex = i }
    }
    return if (minAngleDiff <= 20f) sectorIndex else null
}

private val FAN_MENU_ACTIONS = listOf(
    Triple(Icons.Default.ContentCopy, "複製", Color(0xFF64748B)),
    Triple(Icons.Default.Edit, "編輯", Color(0xFF3B82F6)),
    Triple(Icons.Default.FilterList, "篩選", Color(0xFF8B5CF6)),
    Triple(Icons.Default.Delete, "刪除", COLOR_EXPENSE)
)

@Composable
fun FanMenuOverlay(
    progressProvider: () -> Float,
    centerProvider: () -> Offset,
    touchProvider: () -> Offset
) {
    val boxPositionInRoot = remember { mutableStateOf(Offset.Zero) }

    val progress = progressProvider()
    // ★ 73.31 唔准 early-return：Box 要常駐量度 boxPositionInRoot，
    // 否則旋轉後第一次開 pie 嗰幀用返舊方向嘅位置，畫出嚟嘅掣同
    // 手指位置對唔上。progress=0 時淨係唔畫掣，Box 本身唔食觸控。

    val centerRoot = centerProvider()
    val center = centerRoot - boxPositionInRoot.value
    val currentTouch = touchProvider() - boxPositionInRoot.value

    val density = LocalDensity.current
    val configuration = LocalConfiguration.current
    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx() }

    val minRadiusPx = remember(density) { with(density) { 16.dp.toPx() } }
    val radiusPx = remember(density) { with(density) { 105.dp.toPx() } } 
    val halfBtnPx = remember(density) { with(density) { 24.dp.toPx() } }

    // ★ 73.25 rotation 用 root 座標計，同放手判定完全一致；
    // 舊版用 overlay local 座標，橫屏右欄偏移令畫出嚟嘅弧同判定弧唔同
    val arcCenterAngle = fanArcCenterAngle(centerRoot.x, screenWidthPx, radiusPx + halfBtnPx)

    val hoveredIndex = getHoveredActionIndexWithCenter(
        center = center,
        touch = currentTouch,
        minRadiusPx = minRadiusPx,
        arcCenterAngle = arcCenterAngle,
        // ★ 73.25 高亮判定用完整半徑，同放手判定一致（唔乘 progress）
        radiusPx = radiusPx,
        hitRadiusPx = with(density) { 56.dp.toPx() }
    )

    val haptic = LocalHapticFeedback.current
    var previousHovered by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(hoveredIndex) {
        if (hoveredIndex != null && hoveredIndex != previousHovered) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
        previousHovered = hoveredIndex
    }

    Box(
        Modifier
            .fillMaxSize()
            // 73.18：pie 永遠最 top（95 高過置頂日期 Header 90），
            // 長按拖動時滑列表都唔准畀 Header 遮；只低過全屏彈窗 100/200
            .zIndex(95f)
            .onGloballyPositioned { coords ->
                boxPositionInRoot.value = coords.boundsInRoot().topLeft
            }
    ) {
        if (progress > 0.001f) FAN_MENU_ACTIONS.forEachIndexed { i, action ->
            val angle = arcCenterAngle - 60f + i * 40f
            val angleRad = Math.toRadians(angle.toDouble())
            val currentRadius = radiusPx * progress
            val cx = center.x + currentRadius * kotlin.math.cos(angleRad).toFloat()
            val cy = center.y + currentRadius * kotlin.math.sin(angleRad).toFloat()
            val isHovered = hoveredIndex == i
            val btnScale = if (isHovered) 1.4f else 1f
            val btnAlpha = progress.coerceIn(0f, 1f)

            Box(
                modifier = Modifier
                    .offset { IntOffset((cx - halfBtnPx).roundToInt(), (cy - halfBtnPx).roundToInt()) }
                    .size(48.dp)
                    .graphicsLayer {
                        scaleX = btnScale * progress
                        scaleY = btnScale * progress
                        alpha = btnAlpha
                    }
                    .shadow(if (isHovered) 10.dp else 0.dp, CircleShape)
                    .clip(CircleShape)
                    .background(action.third)
                    // ★ 73.25 放手前高亮確認：白圈＋放大＋標籤，
                    // 高亮邊粒放手就執行邊粒，唔會估錯
                    .then(if (isHovered) Modifier.border(3.dp, Color.White, CircleShape) else Modifier)
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(action.first, action.second, tint = Color(0xFFFDFDFD), modifier = Modifier.size(24.dp))
                androidx.compose.animation.AnimatedVisibility(
                    visible = isHovered,
                    enter = fadeIn() + slideInVertically { 20 },
                    exit = fadeOut() + slideOutVertically { 20 },
                    modifier = Modifier.offset(y = (-38).dp)
                ) {
                    Text(
                        text = action.second,
                        color = Color(0xFFFDFDFD),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .background(Color(0x99000000), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

// 🟢 定義 APP 當前渲染模式
enum class AppUiMode { LIGHTWEIGHT, FULL }

// 🟢 判斷進程係咪啱啱啟動 (冷啟動)
private var isProcessAlive = false

// =========================================================
//  ★ MainActivity
// =========================================================
class MainActivity : ComponentActivity() {

    companion object {
        const val EXTRA_OPEN_KEYBOARD = "extra_open_keyboard"
        const val EXTRA_PREFILL_NOTE = "extra_prefill_note"
        const val EXTRA_PREFILL_AMOUNT = "extra_prefill_amount"
        const val EXTRA_PREFILL_CATEGORY = "extra_prefill_category"
        const val EXTRA_CANCEL_NOTIF_ID = "extra_cancel_notif_id"
        const val EXTRA_FROM_TILE = "extra_from_tile"
        /** 桌面長按 App icon → 語音記帳 Shortcut */
        const val EXTRA_VOICE_INPUT = "extra_voice_input"
    }

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        splash.setKeepOnScreenCondition { !AppStartupState.isFirstDataReady }
        super.onCreate(savedInstanceState)

        // ★ 效能：Splash 最多等 1.5 秒，數據未到都先入 App 顯示 loading，唔好無限等網絡
        lifecycleScope.launch {
            delay(1500)
            AppStartupState.isFirstDataReady = true
        }

        // ★ 強制 edge-to-edge + 透明狀態欄同導航欄（深色圖示）
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val isColdStart = !isProcessAlive
        isProcessAlive = true
        val isFromTile = intent?.getBooleanExtra(EXTRA_FROM_TILE, false) == true
        val startLightweight = isColdStart && isFromTile

        handleLaunchIntent(intent)

        lifecycleScope.launch(Dispatchers.IO) {
            // controller init 已經喺 LedgerApplication 做咗，呢度唔再重複
            ensureNotificationChannels(applicationContext)
            cleanupStaleConfirmNotifications(applicationContext)
            try {
                if (isScreenReadFabPrefEnabled(applicationContext)) {
                    ScreenReadFabController.refresh(applicationContext)
                } else {
                    ScreenReadFabController.dismiss()
                }
            } catch (_: Exception) {}
            try { VoiceEdgeGestureController.refresh(applicationContext) } catch (_: Exception) {}
        }

        setContent {
            val token = keyboardLaunchToken.value
            val voiceToken = voiceLaunchToken.value
            val prefillNote = keyboardPrefillNote.value
            val prefillAmount = keyboardPrefillAmount.value
            val prefillCategory = keyboardPrefillCategory.value
            val notesInfo = topQuickNotesInfo.value

            var currentAppMode by rememberSaveable {
                mutableStateOf(if (startLightweight) AppUiMode.LIGHTWEIGHT else AppUiMode.FULL)
            }

            LaunchedEffect(notesInfo) {
                // ★ 效能：寫 prefs + 組 JSON 搬去 IO，唔好喺主線程做
                withContext(Dispatchers.IO) { persistTopQuickNotes(notesInfo) }
                showQuickAddNotification()
            }

            LaunchedEffect(Unit) {
                delay(800)
                askNotificationPermissionIfNeeded()
            }

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SURFACE_BG
                ) {
                    if (currentAppMode == AppUiMode.LIGHTWEIGHT) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .windowInsetsPadding(WindowInsets.systemBars)
                        ) {
                            LightweightEntryApp(
                                vm = viewModel(),
                                onTransitionToMain = { stateToTransfer ->
                                    if (stateToTransfer != null) {
                                        keyboardPrefillAmount.value = stateToTransfer.amountText.toDoubleOrNull()
                                        keyboardPrefillNote.value = stateToTransfer.noteText
                                        keyboardPrefillCategory.value = stateToTransfer.category
                                        keyboardLaunchRequestTimeMs.value = System.currentTimeMillis()
                                        keyboardLaunchToken.value += 1
                                    } else {
                                        keyboardLaunchToken.value = 0
                                        keyboardPrefillAmount.value = null
                                        keyboardPrefillNote.value = null
                                        keyboardPrefillCategory.value = null
                                    }
                                    currentAppMode = AppUiMode.FULL
                                }
                            )
                        }
                    } else {
                        // ★ MainApp 放開頂部 statusBar inset，交由 RepaymentReminderBanner 延伸上通知欄同步閃動
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .navigationBarsPadding()
                        ) {
                            MainApp(
                                keyboardLaunchToken = token,
                                voiceLaunchToken = voiceToken,
                                prefillNoteOnLaunch = prefillNote,
                                prefillAmountOnLaunch = prefillAmount,
                                prefillCategoryOnLaunch = prefillCategory,
                                onKeyboardLaunchConsumed = {
                                    keyboardPrefillNote.value = null
                                    keyboardPrefillAmount.value = null
                                    keyboardPrefillCategory.value = null
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        showQuickAddNotification()
        try { VoiceEdgeGestureController.refresh(applicationContext) } catch (_: Exception) {}
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleLaunchIntent(intent)
    }

    private fun handleLaunchIntent(intent: Intent?) {
        if (intent == null) return
        // ★ 忽略由「最近任務」切返入嚟嘅舊 Intent，避免重複觸發語音捷徑
        if ((intent.flags and Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0) return

        // 🟢 桌面 Shortcut：語音記帳（extra 可能係 boolean 或字串 "true"）
        val voiceExtra = intent.getBooleanExtra(EXTRA_VOICE_INPUT, false) ||
            intent.getStringExtra(EXTRA_VOICE_INPUT) == "true"
        if (voiceExtra) {
            voiceLaunchRequestTimeMs.value = System.currentTimeMillis()
            voiceLaunchToken.value += 1
            intent.removeExtra(EXTRA_VOICE_INPUT)
            return
        }
        // 🟢 DeepLink：ledgerapp://voice
        val uri = intent.data
        if (uri != null && uri.scheme == "ledgerapp" && uri.host == "voice") {
            voiceLaunchRequestTimeMs.value = System.currentTimeMillis()
            voiceLaunchToken.value += 1
            intent.data = null
            return
        }
        // 🟢 處理來自 UPK 流体云嘅 DeepLink 指令
        if (uri != null && uri.scheme == "ledgerapp" && uri.host == "quickadd") {
            keyboardLaunchRequestTimeMs.value = System.currentTimeMillis()
            keyboardLaunchToken.value += 1
            keyboardPrefillNote.value = uri.getQueryParameter("note")
            keyboardPrefillCategory.value = uri.getQueryParameter("category")
            keyboardPrefillAmount.value = uri.getQueryParameter("amount")?.toDoubleOrNull()
            keyboardPrefillFluidCardId.value = uri.getQueryParameter("card_id")
            intent.data = null
        }
        // 處理原生通知 / 磁貼啟動
        else if (intent.getBooleanExtra(EXTRA_OPEN_KEYBOARD, false)) {
            keyboardLaunchRequestTimeMs.value = System.currentTimeMillis()
            keyboardLaunchToken.value += 1
            keyboardPrefillNote.value = intent.getStringExtra(EXTRA_PREFILL_NOTE)
            keyboardPrefillCategory.value = intent.getStringExtra(EXTRA_PREFILL_CATEGORY)
            keyboardPrefillAmount.value = if (intent.hasExtra(EXTRA_PREFILL_AMOUNT))
                intent.getDoubleExtra(EXTRA_PREFILL_AMOUNT, 0.0) else null

            if (intent.hasExtra(EXTRA_CANCEL_NOTIF_ID)) {
                keyboardPrefillNotifId.value = intent.getIntExtra(EXTRA_CANCEL_NOTIF_ID, -1)
            }

            intent.removeExtra(EXTRA_OPEN_KEYBOARD)
        }
    }

    private fun askNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < 33) return
        val granted = checkSelfPermission("android.permission.POST_NOTIFICATIONS") ==
            PackageManager.PERMISSION_GRANTED
        if (!granted) notificationPermissionLauncher.launch("android.permission.POST_NOTIFICATIONS")
    }

    private fun persistTopQuickNotes(infos: List<QuickNoteInfo>) {
        try {
            val prefs = getSharedPreferences("ledger_prefs", Context.MODE_PRIVATE)
            val arr = org.json.JSONArray()
            infos.take(5).forEach { info ->
                val obj = org.json.JSONObject()
                obj.put("note", info.note)
                obj.put("category", info.category)
                obj.put("amount", info.amount)
                arr.put(obj)
            }
            prefs.edit().putString("top_quick_notes", arr.toString()).apply()
        } catch (_: Throwable) {}
    }

    private fun showQuickAddNotification() {
        val ctx = applicationContext
        lifecycleScope.launch(Dispatchers.IO) {
            try { refreshQuickAddNotification(ctx) } catch (_: Exception) {}
        }
    }
}

// =========================================================
//  ★ LightweightEntryApp (極簡冷啟動介面)
// =========================================================
@Composable
fun LightweightEntryApp(
    vm: LedgerViewModel,
    onTransitionToMain: (KeyboardState?) -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val rateMemory = remember(context) {
        ExchangeRateMemory(SharedPreferencesExchangeRateStore(context))
    }

    val ui by vm.ledgerUiState.collectAsStateWithLifecycle()
    val lastSavedCategory by vm.lastSavedCategory.collectAsStateWithLifecycle()

    var keyboardState by remember {
        val cat = if (lastSavedCategory == "旅遊") "旅遊" else "飲食"
        val cur = if (cat == "旅遊") "JPY" else "HKD"
        val rate = if (cat == TRAVEL_CATEGORY && cur == JPY_CURRENCY) {
            ExchangeRateSelection.initialForNewJpyEntry(rateMemory)
        } else {
            DEFAULT_JPY_HKD_RATE
        }
        mutableStateOf(
            KeyboardState(
                category = cat,
                currency = cur,
                exchangeRateText = rate,
                selectAmountOnInput = false
            )
        )
    }

    val appearProgress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        appearProgress.animateTo(1f, spring(dampingRatio = 0.85f, stiffness = 300f))
    }

    fun performSave() {
        val inputAmt = keyboardState.amountText.toDoubleOrNull() ?: return
        if (inputAmt <= 0.0) {
            Toast.makeText(context, "請輸入金額", Toast.LENGTH_SHORT).show()
            return
        }
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        val usedCurrency = if (keyboardState.category == TRAVEL_CATEGORY) keyboardState.currency else "HKD"
        if (ExchangeRateSelection.shouldRememberOnSave(
                keyboardState.category,
                usedCurrency,
                keyboardState.rateManuallyEdited,
                keyboardState.exchangeRateText
            )
        ) {
            rateMemory.rememberManualRate(
                JPY_CURRENCY,
                HKD_CURRENCY,
                keyboardState.exchangeRateText
            )
        }
        val savedRate = keyboardState.exchangeRateText.toDoubleOrNull()?.takeIf { it > 0.0 }
            ?: DEFAULT_JPY_HKD_RATE.toDouble()
        val amt = if (usedCurrency == JPY_CURRENCY) inputAmt * savedRate else inputAmt
        val savedOriginalAmount = if (usedCurrency == JPY_CURRENCY) inputAmt else 0.0
        val savedExchangeRateText = if (usedCurrency == JPY_CURRENCY) keyboardState.exchangeRateText else ""

        val ts = keyboardState.timestamp
        val inherited = vm.latestIconForNote(keyboardState.noteText)

        vm.updateLastSavedCategory(keyboardState.category)
        vm.addRecord(
            Record(
                amount = amt, note = keyboardState.noteText, category = keyboardState.category,
                timestamp = ts, iconUrl = inherited,
                originalAmount = savedOriginalAmount,
                currency = usedCurrency,
                exchangeRateText = savedExchangeRateText
            )
        )
        Toast.makeText(context, "✅ 記帳成功", Toast.LENGTH_SHORT).show()

        focusManager.clearFocus()
        onTransitionToMain(null)
    }

    Box(Modifier.fillMaxSize().background(SURFACE_BG)) {
        Row(
            Modifier.fillMaxWidth().padding(top = 64.dp, start = 24.dp, end = 20.dp)
                .graphicsLayer {
                    alpha = appearProgress.value
                    translationY = (1f - appearProgress.value) * -50f
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("快速記帳", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = TEXT_PRIMARY)
                Spacer(Modifier.height(4.dp))
                Text("極速啟動模式", fontSize = 14.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.Medium)
            }

            Surface(
                onClick = {
                    focusManager.clearFocus()
                    onTransitionToMain(keyboardState)
                },
                shape = CircleShape,
                color = BRAND_PRIMARY_LIGHT
            ) {
                Row(Modifier.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.OpenInFull, null, modifier = Modifier.size(16.dp), tint = BRAND_PRIMARY_DARK)
                    Spacer(Modifier.width(6.dp))
                    Text("完整模式", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BRAND_PRIMARY_DARK)
                }
            }
        }

        val densityLw = LocalDensity.current
        val imeBottomLw = WindowInsets.ime.getBottom(densityLw)
        val navBottomLw = WindowInsets.navigationBars.getBottom(densityLw)
        val imeLiftLw = with(densityLw) { (imeBottomLw - navBottomLw).coerceAtLeast(0).toDp() }
        val isImeOpenLw = imeLiftLw > 0.dp // ★ 加入呢行：偵測系統鍵盤是否打開

        Column(
            Modifier.align(Alignment.BottomCenter)
                .padding(bottom = 20.dp + imeLiftLw)
                .graphicsLayer {
                    alpha = appearProgress.value
                    translationY = (1f - appearProgress.value) * 150f
                }
        ) {

            if (ui.topNotes.isNotEmpty() || ui.hiddenQuickNotes.isNotEmpty()) {
                QuickInputSection(
                    topNotes = ui.topNotes,
                    noteIconMap = ui.noteIconMap,
                    noteCategoryMap = ui.noteCategoryMap,
                    noteUsageCount = ui.noteUsageCount,
                    maxRowsPerPage = 3,
                    skipAppearAnimation = false,
                    collapseProgressProvider = { 0f },
                    onExpandClick = {},
                    onClick = { name ->
                        val amt = ui.recentAmountByNote[name]
                        val cat = ui.noteCategoryMap[name] ?: if (lastSavedCategory == "旅遊") "旅遊" else "飲食"
                        val cur = if (cat == "旅遊") "JPY" else "HKD"
                        val amtText = amt?.let { if (it % 1.0 == 0.0) it.toInt().toString() else it.toString() } ?: ""
                        val nextRate = ExchangeRateSelection.onCurrencyOrCategoryChanged(
                            memory = rateMemory,
                            category = cat,
                            sourceCurrency = cur,
                            currentRateText = keyboardState.exchangeRateText,
                            userEditedThisSession = keyboardState.rateManuallyEdited,
                            rateLockedFromRecord = keyboardState.rateLockedFromRecord,
                            editingRecordId = keyboardState.editingRecordId
                        ) ?: keyboardState.exchangeRateText

                        keyboardState = keyboardState.copy(
                            noteText = name,
                            amountText = amtText,
                            category = cat,
                            currency = cur,
                            exchangeRateText = nextRate,
                            selectAmountOnInput = amt != null && amt > 0.0,
                            focusedField = "amount"
                        )
                    },
                    hiddenQuickNotes = ui.hiddenQuickNotes,
                    onHideNote = { vm.hideQuickNote(it) },
                    onUnhideNote = { vm.unhideQuickNote(it) }
                )
                Spacer(Modifier.height(8.dp))
            }

            LedgerKeyboardPanel(
                state = keyboardState,
                onStateChange = { keyboardState = it },
                onDismiss = {
                    focusManager.clearFocus()
                    onTransitionToMain(null)
                },
                onConfirm = { performSave() },
                onNext = { keyboardState = keyboardState.copy(editingNote = true) },
                allNoteNames = ui.allNoteNames,
                noteCategoryMap = ui.noteCategoryMap,
                noteIconMap = ui.noteIconMap,
                nameFlashTrigger = 0,
                showKeyboard = true,
                imeOpen = isImeOpenLw, // ★ 加入呢行：將系統鍵盤狀態傳入
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            )
        }
    }
}

// =========================================================
//  導航 & 模糊緩存
// =========================================================
private val MAIN_NAV_ITEMS = listOf(
    NavItem("記帳", Icons.Default.Receipt),
    NavItem("比較", Icons.Default.CompareArrows),
    NavItem("月曆", Icons.Default.CalendarMonth),
    NavItem("透視", Icons.Default.TableView)      // ★ 新增第 4 個 Tab
)

private val blurEffectCache = ConcurrentHashMap<Int, androidx.compose.ui.graphics.RenderEffect>(32)

private fun getCachedBlurEffect(radiusPx: Int): androidx.compose.ui.graphics.RenderEffect? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || radiusPx <= 0) return null
    return blurEffectCache.getOrPut(radiusPx) {
        val r = radiusPx.toFloat()
        android.graphics.RenderEffect.createBlurEffect(
            r, r, android.graphics.Shader.TileMode.CLAMP
        ).asComposeRenderEffect()
    }
}

// =========================================================
//  ★ MainApp
// =========================================================
private fun formatRepayStatusText(daysRemaining: Int): String = when {
    daysRemaining < 0 -> "已逾期"
    daysRemaining == 0 -> "今日到期"
    else -> "剩 ${daysRemaining} 日"
}

private fun formatRepayBannerCopy(item: RepaymentReminderInfo): String =
    "${item.note}｜${item.dueMonth}月${item.dueDay}日｜${formatRepayStatusText(item.daysRemaining)}"

private fun repayBannerColors(daysRemaining: Int): Pair<Color, Color> = when {
    daysRemaining < 0 -> Color(0xFFFEE2E2) to COLOR_EXPENSE          // 逾期：淺紅底 + 紅字
    daysRemaining <= 3 -> Color(0xFFFFF3E0) to Color(0xFFEA580C)     // 1–3日 / 今日到期：淺橙底 + 橙字
    else -> Color(0xFFF3F4F6) to Color(0xFF374151)                   // 4日或以上：淺灰底 + 深灰字
}

@Composable
private fun RepayBannerContentText(
    bannerCopy: String,
    accentColorState: androidx.compose.runtime.State<Color>,
    pulseState: androidx.compose.runtime.State<Float>
) {
    val contentColor = androidx.compose.ui.graphics.lerp(
        Color(0xFFFDFDFD),
        accentColorState.value,
        pulseState.value.coerceIn(0f, 1f)
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Default.NotificationsActive,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        AnimatedContent(
            targetState = bannerCopy,
            transitionSpec = {
                fadeIn(tween(220, easing = FastOutSlowInEasing)) togetherWith
                    fadeOut(tween(160, easing = FastOutSlowInEasing))
            },
            label = "repayBannerCopy",
            modifier = Modifier.weight(1f)
        ) { copy ->
            Text(
                text = copy,
                color = contentColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun RepayBannerCloseButton(
    accentColorState: androidx.compose.runtime.State<Color>,
    pulseState: androidx.compose.runtime.State<Float>,
    onDismiss: () -> Unit
) {
    val contentColor = androidx.compose.ui.graphics.lerp(
        Color(0xFFFDFDFD),
        accentColorState.value,
        pulseState.value.coerceIn(0f, 1f)
    )
    IconButton(
        onClick = onDismiss,
        modifier = Modifier.size(30.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "隱藏提示",
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun RepaymentReminderBanner(
    info: RepaymentReminderInfo?,
    visible: Boolean,
    isLandscape: Boolean = false,
    onDismiss: () -> Unit,
    onTapToPay: (RepaymentReminderInfo) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val latestOnTapToPay by rememberUpdatedState(onTapToPay)
    val view = androidx.compose.ui.platform.LocalView.current
    var showAllDialog by remember { mutableStateOf(false) }

    val isBannerActive = visible && info != null
    var lastInfo by remember { mutableStateOf(info) }
    LaunchedEffect(info) {
        if (info != null) {
            lastInfo = info
        } else {
            showAllDialog = false
        }
    }

    val displayItem = info ?: lastInfo
    val targetAccent = displayItem?.let { repayBannerColors(it.daysRemaining).second } ?: COLOR_EXPENSE
    val accentColorState = animateColorAsState(
        targetValue = targetAccent,
        animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing),
        label = "repayAccent"
    )

    val pulseState: androidx.compose.runtime.State<Float> = if (isBannerActive) {
        val infiniteTransition = rememberInfiniteTransition(label = "repayBannerPulse")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "repayPulse"
        )
    } else {
        remember { mutableFloatStateOf(1f) }
    }

    // ★ 效能：文字/圖示顏色用量化版 pulse（每 1/24 步先變），避免每幀重組；
    // 背景漸變仍然喺 drawBehind 用平滑版，視覺上睇唔出分別
    val pulseQuantizedState = remember(pulseState) {
        derivedStateOf { (pulseState.value * 24f).roundToInt() / 24f }
    }

    val activeWeightState = animateFloatAsState(
        targetValue = if (isBannerActive) 1f else 0f,
        animationSpec = tween(durationMillis = 250, easing = FastOutSlowInEasing),
        label = "repayStatusBarWeight"
    )

    val lastBgRef = remember { mutableListOf(SURFACE_BG) }

    val useWhiteStatusBarIcons by remember(isBannerActive, pulseState) {
        derivedStateOf { isBannerActive && pulseState.value < 0.45f }
    }
    LaunchedEffect(useWhiteStatusBarIcons, view) {
        if (!view.isAttachedToWindow) return@LaunchedEffect
        runCatching {
            val window = generateSequence(view.context) {
                (it as? android.content.ContextWrapper)?.baseContext
            }.filterIsInstance<android.app.Activity>().firstOrNull()?.window
            if (window != null) {
                androidx.core.view.WindowCompat
                    .getInsetsController(window, view)
                    .isAppearanceLightStatusBars = !useWhiteStatusBarIcons
            }
        }
    }
    DisposableEffect(view) {
        onDispose {
            runCatching {
                val window = generateSequence(view.context) {
                    (it as? android.content.ContextWrapper)?.baseContext
                }.filterIsInstance<android.app.Activity>().firstOrNull()?.window
                if (window != null) {
                    androidx.core.view.WindowCompat
                        .getInsetsController(window, view)
                        .isAppearanceLightStatusBars = true
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .then(if (isLandscape) Modifier.wrapContentWidth() else Modifier.fillMaxWidth())
            .clip(if (isLandscape) RoundedCornerShape(20.dp) else RoundedCornerShape(0.dp))
            .drawBehind {
                val w = activeWeightState.value.coerceIn(0f, 1f)
                val bg = if (isBannerActive) {
                    val live = androidx.compose.ui.graphics.lerp(
                        accentColorState.value,
                        Color(0xFFFDFDFD),
                        pulseState.value.coerceIn(0f, 1f)
                    )
                    lastBgRef[0] = live
                    androidx.compose.ui.graphics.lerp(SURFACE_BG, live, w)
                } else {
                    androidx.compose.ui.graphics.lerp(SURFACE_BG, lastBgRef[0], w)
                }
                drawRect(color = bg)
                // ★ 73.36 banner底邊漸變融入背景，唔留橫分割線
                val fadeH = 14.dp.toPx().coerceAtMost(size.height) // ★ 73.38 banner漸變收窄柔和，唔遮內容
                drawRect(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(0f to Color.Transparent, 0.55f to SURFACE_BG.copy(alpha=0.30f), 1f to SURFACE_BG.copy(alpha=0.75f)),
                        startY = size.height - fadeH, endY = size.height
                    ),
                    topLeft = androidx.compose.ui.geometry.Offset(0f, size.height - fadeH),
                    size = androidx.compose.ui.geometry.Size(size.width, fadeH)
                )
            }
    ) {
        AnimatedVisibility(
            visible = isBannerActive,
            enter = expandVertically(expandFrom = Alignment.Top) + fadeIn(tween(250)),
            exit = shrinkVertically(shrinkTowards = Alignment.Top) + fadeOut(tween(200))
        ) {
            val item = displayItem ?: return@AnimatedVisibility
            val latestItem by rememberUpdatedState(item)
            val bannerCopy = formatRepayBannerCopy(item)

            // ★ 73.0：背景 Column 延伸上狀態欄同步閃，但內容行加返
            // statusBarsPadding，文字/icon/關閉掣坐喺狀態欄下面唔重疊；
            // 橫額總高 = 狀態欄 inset + 內容行，下面 TopStats 照排唔被遮；
            // 隱藏/關閉時 AnimatedVisibility 收埋成行，唔留空位。
            Row(
                modifier = Modifier
                    .then(if (isLandscape) Modifier.wrapContentWidth() else Modifier.fillMaxWidth())
                    .statusBarsPadding()
                    .padding(start = if (isLandscape) 16.dp else 0.dp, end = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onTap = { latestOnTapToPay(latestItem) },
                                onLongPress = {
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                    showAllDialog = true
                                }
                            )
                        }
                        .padding(start = 14.dp, end = 6.dp, top = 8.dp, bottom = 8.dp)
                ) {
                    RepayBannerContentText(
                        bannerCopy = bannerCopy,
                        accentColorState = accentColorState,
                        pulseState = pulseQuantizedState
                    )
                }
                RepayBannerCloseButton(
                    accentColorState = accentColorState,
                    pulseState = pulseQuantizedState,
                    onDismiss = onDismiss
                )
            }
        }
    }

    if (showAllDialog && info != null) {
        val allItems = info.allPending.ifEmpty { listOf(info) }
        AlertDialog(
            onDismissRequest = { showAllDialog = false },
            title = {
                Text(
                    "全部待還清單（${allItems.size}）",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 360.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    allItems.forEach { entry ->
                        val (rowBg, rowFg) = repayBannerColors(entry.daysRemaining)
                        Surface(
                            onClick = {
                                showAllDialog = false
                                latestOnTapToPay(entry)
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = rowBg,
                            border = BorderStroke(0.5.dp, rowFg.copy(alpha = 0.22f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.NotificationsActive,
                                    contentDescription = null,
                                    tint = rowFg,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = formatRepayBannerCopy(entry),
                                    color = rowFg,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAllDialog = false }) {
                    Text("關閉", fontWeight = FontWeight.Bold)
                }
            },
            shape = RoundedCornerShape(20.dp),
            containerColor = SURFACE_CARD
        )
    }
}

// =========================================================
//  ★ 73.11 橫屏最佳化（Joash 指定：導航欄放右手邊）
//  橫屏高度最矜貴：導航搬去右邊直欄，底部唔再食高度，
//  右手拇指順手㩒到；內容用盡剩餘闊度（超闊螢幕限
//  920dp 置中，唔拉伸難讀）；鍵盤限寬 680dp、限高，
//  避開右欄；FAB／篩選列貼底。直向完全唔郁，模糊／
//  層次／藥丸邏輯照舊；旋轉唔重置（Manifest configChanges）。
// =========================================================
// ★ 73.15 FAB 滾動隱藏：向下滾即時跟手向下消失，向上滾即顯示
object FabBoundsState { val centerRootState = mutableStateOf<androidx.compose.ui.geometry.Offset?>(null); val sizePxState = mutableFloatStateOf(0f) }
object FabScrollState { val hidePxState = mutableFloatStateOf(0f); var hidePx: Float get() = hidePxState.floatValue; set(v) { hidePxState.floatValue = v } }

// ★ 73.24 橫屏記賬頁左欄：三粒泡泡卡通道闊 184dp，右欄內容
// （快速輸入＋近7日＋列表）整體由 196dp 起收窄靠右，讓位畀左欄。
private val LANDSCAPE_STATS_RAIL_WIDTH = 184.dp
private val LANDSCAPE_LEDGER_RIGHT_START = 196.dp

@Composable
private fun rememberIsLandscapeWide(): Boolean {
    val cfg = LocalConfiguration.current
    return cfg.orientation == Configuration.ORIENTATION_LANDSCAPE && cfg.screenWidthDp >= 600
}

@Composable
private fun LandscapeNavRail(
    items: List<NavItem>,
    selectedIndex: Int,
    onIndexChange: (Int) -> Unit,
    keyboardProgressProvider: () -> Float,
    modifier: Modifier = Modifier
) {
    // ★ 73.16 橫屏右欄跟返豎屏 FloatingNavBar 全部邏輯，方向轉垂直：
    // 㩒落即時切頁、Liquid Glass 藥丸㩒住脹大 squash、拖動跟手、
    // 藥丸拖到邊頁面實時切換到邊、放手吸附、果凍拉伸、透鏡折射。
    val density = LocalDensity.current
    // ★ 73.41 第4掣藥丸仲切真根因：73.39 用 screenHeightDp 估，banner
    // 預留 44dp，但 banner 實際 = 狀態欄 inset + 內容行約 64dp，rail
    // 高過可用位約 20dp，內框被 parent 壓矮、clip 切走藥丸底。
    // 改實測：onSizeChanged 量 padding 後真可用高，格高 =
    // (可用高 - rail 上下留白 14dp) / 格數，任何 banner/狀態欄都唔切。
    // 未量到第一幀用保守估計（banner 72dp）唔閃切。
    var availableHeightPx by remember { mutableFloatStateOf(0f) }
    val screenHeightDp = LocalConfiguration.current.screenHeightDp.toFloat()
    val tabHeightDp = if (availableHeightPx > 0f) {
        ((with(density) { availableHeightPx.toDp() } - 14.dp) / items.size)
            .coerceIn(40.dp, 60.dp)
    } else {
        (((screenHeightDp - 96f - 72f - 14f) / items.size)
            .coerceIn(40f, 60f)).dp
    }
    val tabHeightPx = with(density) { tabHeightDp.toPx() }
    val maxOffset = tabHeightPx * (items.size - 1)
    val vc = LocalViewConfiguration.current
    val latestSel by rememberUpdatedState(selectedIndex)
    val latestOnChange by rememberUpdatedState(onIndexChange)
    val latestSize by rememberUpdatedState(items.size)
    var bubbleOffset by remember { mutableFloatStateOf(selectedIndex * tabHeightPx) }
    var isDragging by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }
    var fingerNormY by remember { mutableFloatStateOf(0f) }
    var dragStartOffset by remember { mutableFloatStateOf(selectedIndex * tabHeightPx) }
    var stretchTarget by remember { mutableFloatStateOf(0f) }
    val barStretch by animateFloatAsState(
        targetValue = stretchTarget,
        animationSpec = if (isDragging) snap() else spring(dampingRatio = 0.55f, stiffness = 380f),
        label = "railStretch"
    )
    LaunchedEffect(selectedIndex, tabHeightPx) { if (!isDragging) bubbleOffset = selectedIndex * tabHeightPx } // ★ 73.41 格高實測變咗藥丸跟住對位
    val animatedOffset by animateFloatAsState(
        bubbleOffset,
        if (isDragging) spring(stiffness = 900f, dampingRatio = 0.9f)
        else spring(stiffness = Spring.StiffnessMediumLow, dampingRatio = Spring.DampingRatioNoBouncy),
        label = "railBubble"
    )
    val pressProgress by animateFloatAsState(
        targetValue = if (isPressed || isDragging) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 420f),
        label = "railPillPress"
    )
    val squash = remember { Animatable(0f) }
    LaunchedEffect(isPressed) {
        if (isPressed) {
            squash.snapTo(0f)
            squash.animateTo(-1f, tween(durationMillis = 55))
            squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
        } else squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
    }
    val navContentLayer = rememberGraphicsLayer()
    val navLensLayer = rememberGraphicsLayer()
    val lensShader = remember {
        if (Build.VERSION.SDK_INT >= 33) android.graphics.RuntimeShader(NAV_LENS_AGSL) else null
    }
    // ★ 73.17 藥丸內縮置中喺揀中格（同豎屏 padding 4dp 一致）：
    // 格 60x62，藥丸 52x54，邊框離 icon/文字有距離，唔再遮住。
    val pillWidthPx = with(density) { 52.dp.toPx() }
    val pillHeightPx = with(density) { (tabHeightDp - 12.dp).toPx() }
    val pillShape = RoundedCornerShape(27.dp)
    val railHeightDp = 20.dp + tabHeightDp * items.size - 6.dp

    Box(
        modifier = modifier
            .width(88.dp)
            .fillMaxHeight()
            .graphicsLayer {
                val p = keyboardProgressProvider()
                alpha = (1f - p * 2.5f).coerceIn(0f, 1f)
                val sc = 1f - 0.08f * p
                scaleX = sc; scaleY = sc
                translationX = p * 40.dp.toPx()
            }
            .padding(end = 12.dp, top = 12.dp, bottom = 84.dp) // ★ 73.35
            .onSizeChanged { availableHeightPx = it.height.toFloat() }, // ★ 73.41 padding後真可用高 底預留 FAB 56+底距12+間距16，導航移高唔重疊唔貼住
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.width(72.dp).height(railHeightDp)
                .graphicsLayer {
                    val a = abs(barStretch)
                    scaleY = 1f + 0.025f * a
                    scaleX = 1f - 0.012f * a
                    translationY = barStretch * 6.dp.toPx()
                    transformOrigin = TransformOrigin(0.5f, 0.5f - 0.5f * barStretch)
                }
                .clip(RoundedCornerShape(36.dp))
                .background(Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.62f), Color.White.copy(alpha = 0.38f))))
                .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(36.dp))
        ) {
            // z1 icon/文字，錄 layer 畀藥丸折射
            Column(
                Modifier.fillMaxSize().padding(vertical = 10.dp)
                    .drawWithContent {
                        navContentLayer.record { this@drawWithContent.drawContent() }
                        navLensLayer.record { this@drawWithContent.drawContent() }
                        drawLayer(navContentLayer)
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items.forEachIndexed { idx, item ->
                    val sel = idx == selectedIndex
                    val tint = if (sel) BRAND_PRIMARY_DARK else Color(0xFF636366)
                    Box(Modifier.width(60.dp).height(tabHeightDp - 6.dp), contentAlignment = Alignment.Center) {
                        // ★ 73.37 橫屏導航淨icon唔show文字，icon放大置中
                        Icon(item.icon, item.label, tint = tint, modifier = Modifier.size(24.dp))
                    }
                }
            }
            // z2 Liquid Glass 藥丸（垂直版）
            val press = pressProgress
            Box(
                Modifier
                    // 置中：x=(72-52)/2=10dp；y=10dp 上 padding + 格 offset + (62-54)/2=4dp
                    .offset { IntOffset(with(density) { 10.dp.toPx() }.roundToInt(),
                        (with(density) { 13.dp.toPx() } + animatedOffset).roundToInt()) }
                    .width(52.dp).height(tabHeightDp - 12.dp)
                    .graphicsLayer {
                        // 豎屏 scaleX/Y 轉置：拖動方向係 Y；原點寫死中心，
                        // 脹縮以藥丸中心為軸，唔會向下沉遮 icon
                        transformOrigin = TransformOrigin(0.5f, 0.5f)
                        scaleY = LiquidGlassMath.pillScaleX(press, squash.value)
                        scaleX = LiquidGlassMath.pillScaleY(press, squash.value)
                    }
                    .shadow(LiquidGlassMath.pillShadowDp(press).dp, pillShape, clip = false)
            ) {
                Box(
                    Modifier.fillMaxSize().clip(pillShape)
                        .background(Brush.verticalGradient(
                            listOf(Color.White.copy(alpha = 0.96f), Color.White.copy(alpha = 0.88f))))
                        .drawWithContent {
                            drawContent()
                            val strength = press.coerceIn(0f, 1.2f)
                            // ★ 73.17 layer 座標修正：Column 係 padding 之後先
                            // drawWithContent，layer 原點喺格仔區左上（唔包
                            // 10dp 上 padding），格中心 layer 座標=(36dp, offset+31dp)。
                            // 舊寫法多加 pad，折射副本偏位、icon 好似俾邊框遮。
                            if (lensShader != null && strength > 0.01f) {
                                lensShader.setFloatUniform("size", pillWidthPx, pillHeightPx)
                                lensShader.setFloatUniform("center",
                                    36.dp.toPx(),
                                    animatedOffset + ((tabHeightDp - 6.dp) / 2).toPx())
                                lensShader.setFloatUniform("strength", strength)
                                lensShader.setFloatUniform("fingerX", fingerNormY)
                                navLensLayer.renderEffect =
                                    android.graphics.RenderEffect.createRuntimeShaderEffect(
                                        lensShader, "content").asComposeRenderEffect()
                            } else navLensLayer.renderEffect = null
                            // 藥丸左上=(10dp,14dp+offset)，layer 原點=(0,10dp)：
                            // 平移 (-10dp, -(4dp+offset)) 令副本同原 icon 零偏離
                            val lensTx = -10.dp.toPx()
                            val lensTy = -(3.dp.toPx() + animatedOffset)
                            withTransform({ translate(lensTx, lensTy) }) {
                                drawLayer(navLensLayer)
                            }
                        }
                )
                Box(Modifier.fillMaxSize().clip(pillShape).background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = (0.10f + 0.32f * press).coerceIn(0f, 0.55f)),
                            Color.Transparent),
                        center = Offset(pillWidthPx / 2f,
                            (fingerNormY * 0.5f + 0.5f) * pillHeightPx),
                        radius = pillHeightPx * 0.75f)))
                Box(Modifier.fillMaxSize().clip(pillShape)
                    .background(Brush.verticalGradient(
                        0f to Color.White.copy(alpha = (0.18f - 0.06f * press).coerceIn(0.05f, 0.25f)),
                        0.45f to Color.Transparent,
                        1f to Color.White.copy(alpha = (0.04f + 0.14f * press).coerceIn(0f, 0.25f))))
                    .border((1f + 0.5f * press.coerceIn(0f, 1f)).dp,
                        Color.White.copy(alpha = (0.85f + 0.15f * press).coerceIn(0f, 1f)), pillShape))
            }
            // z3 觸控：㩒落即切、拖到邊實時切到邊、放手吸附（同豎屏）
            Box(Modifier.fillMaxSize().pointerInput(tabHeightPx) { // ★ 73.41 格高變觸控跟住，唔用舊格高
                awaitPointerEventScope {
                    val padYPx = 10.dp.toPx()
                    while (true) {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        val downY = down.position.y - padYPx
                        val pid = down.id
                        isPressed = true
                        val downIndex = (downY / tabHeightPx).toInt().coerceIn(0, latestSize - 1)
                        bubbleOffset = downIndex * tabHeightPx
                        val notifiedOnDown = downIndex != latestSel
                        if (notifiedOnDown) latestOnChange(downIndex)
                        fingerNormY = ((downY - (downIndex * tabHeightPx + tabHeightPx / 2f)) /
                            (tabHeightPx / 2f)).coerceIn(-1f, 1f)
                        var dy = 0f; var dragged = false
                        while (true) {
                            val e = awaitPointerEvent()
                            val c = e.changes.firstOrNull { it.id == pid }
                            if (c == null || !c.pressed) {
                                if (!dragged) {
                                    if (!notifiedOnDown) latestOnChange(downIndex)
                                    bubbleOffset = downIndex * tabHeightPx
                                } else {
                                    val i = (bubbleOffset / tabHeightPx).roundToInt()
                                        .coerceIn(0, latestSize - 1)
                                    bubbleOffset = i * tabHeightPx
                                    if (i != latestSel) latestOnChange(i)
                                }
                                stretchTarget = 0f; isDragging = false; isPressed = false
                                break
                            }
                            fingerNormY = (((c.position.y - padYPx) -
                                (animatedOffset + tabHeightPx / 2f)) /
                                (tabHeightPx / 2f)).coerceIn(-1f, 1f)
                            val d = c.positionChange().y; dy += d
                            if (!dragged && abs(dy) > vc.touchSlop) {
                                dragged = true; isDragging = true; dragStartOffset = bubbleOffset
                            }
                            if (isDragging) {
                                bubbleOffset = (bubbleOffset + d).coerceIn(0f, maxOffset)
                                stretchTarget = ((bubbleOffset - dragStartOffset) /
                                    (tabHeightPx * 1.5f)).coerceIn(-1f, 1f)
                                c.consume()
                                // 藥丸拖到邊，頁面實時切換到邊
                                val i = (bubbleOffset / tabHeightPx).roundToInt()
                                    .coerceIn(0, latestSize - 1)
                                if (i != latestSel) latestOnChange(i)
                            }
                        }
                    }
                }
            })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)   // 🟢 加呢行（PullToRefreshBox 係 experimental）
@Composable
fun MainApp(
    keyboardLaunchToken: Int = 0,
    voiceLaunchToken: Int = 0,
    prefillNoteOnLaunch: String? = null,
    prefillAmountOnLaunch: Double? = null,
    prefillCategoryOnLaunch: String? = null,
    onKeyboardLaunchConsumed: () -> Unit = {},
    vm: LedgerViewModel = viewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    // 🟢 GitHub 更新 state（邏輯喺 GitHubUpdater.kt）
    val gitHubUpdate = rememberGitHubUpdateState()

    // ★ 效能：collectAsStateWithLifecycle（背景時停止收集）+ 統計由 ViewModel 喺 Default 線程計好先派落嚟
    val lastSavedCategory by vm.lastSavedCategory.collectAsStateWithLifecycle()
    val ui by vm.ledgerUiState.collectAsStateWithLifecycle()
    val filter by vm.filterState.collectAsStateWithLifecycle()
    val justAddedIds by vm.justAddedIds.collectAsStateWithLifecycle()
    val deletingIds by vm.deletingIds.collectAsStateWithLifecycle()
    val weeklyExpenses by vm.weeklyExpenses.collectAsStateWithLifecycle()
    var hasPlayedWeeklyIntro by rememberSaveable { mutableStateOf(false) }

    // 全局到期還錢提示（每次重開 App 都會自動重設顯示）
    val repaymentReminder by vm.repaymentReminder.collectAsStateWithLifecycle()
    var repaymentBannerDismissed by remember { mutableStateOf(false) }

    var ledgerHasBeenShownOnce by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) { ledgerHasBeenShownOnce = true }

    var expandedId by remember { mutableStateOf<String?>(null) }
    var currentPage by remember { mutableIntStateOf(0) }
    // 記錄開過邊幾頁，開過就保留唔銷毀（Keep-Alive）
    var visitedPages by remember { mutableStateOf(setOf(0)) }
    LaunchedEffect(currentPage) {
        if (currentPage !in visitedPages) {
            visitedPages = visitedPages + currentPage
        }
    }

    // ★ 分頁轉場狀態：FAB 返記帳頁用短距離垂直微移（Shared Axis Y），一般導覽列切換用俐落淡入淡出
    val pageDecelEasing = remember {
        androidx.compose.animation.core.CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    }
    var leavingPage by remember { mutableStateOf<Int?>(null) }
    var isFabVerticalTransition by remember { mutableStateOf(false) }
    var pageTransitionToken by remember { mutableIntStateOf(0) }
    var appliedTransitionToken by remember { mutableIntStateOf(0) }
    val pageTransitionProgress = remember { Animatable(1f) }

    fun switchToPage(target: Int, fabVertical: Boolean = false) {
        if (target == currentPage) return
        if (target !in visitedPages) visitedPages = visitedPages + target
        leavingPage = currentPage
        isFabVerticalTransition = fabVertical
        pageTransitionToken++
        currentPage = target
    }

    LaunchedEffect(pageTransitionToken) {
        if (pageTransitionToken == 0) return@LaunchedEffect
        pageTransitionProgress.snapTo(0f)
        appliedTransitionToken = pageTransitionToken
        pageTransitionProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = if (isFabVerticalTransition) 320 else 180,
                easing = androidx.compose.animation.core.LinearEasing
            )
        )
        leavingPage = null
        isFabVerticalTransition = false
    }

    fun Modifier.pageTransitionLayer(pageIndex: Int): Modifier {
        val active = currentPage == pageIndex
        val isLeaving = leavingPage == pageIndex && pageIndex != currentPage
        return this
            .zIndex(
                when {
                    active -> 1f
                    isLeaving -> 0f
                    else -> -1f
                }
            )
            .graphicsLayer {
                if (!active && !isLeaving) {
                    alpha = 0f
                    translationX = 100_000f
                    translationY = 0f
                    return@graphicsLayer
                }

                // 同步防閃：LaunchedEffect 未跑 snapTo(0f) 前，第一幀強制由 0f 開始
                val rawP = if (appliedTransitionToken != pageTransitionToken) {
                    0f
                } else {
                    pageTransitionProgress.value.coerceIn(0f, 1f)
                }

                if (isFabVerticalTransition) {
                    if (isLeaving) {
                        // 舊頁：前段約 170ms 輕輕向下沉 36.dp 同時淡出
                        val tOut = (rawP / 0.53f).coerceIn(0f, 1f)
                        val easedOut = androidx.compose.animation.core.FastOutLinearInEasing.transform(tOut)
                        val outAlpha = 1f - easedOut
                        alpha = outAlpha
                        translationY = easedOut * 36.dp.toPx()
                        translationX = if (outAlpha <= 0.001f) 100_000f else 0f
                    } else {
                        // 記帳頁：接住舊頁淡出，由上方 -32.dp 順滑落返原位＋淡入（同下面升起嘅鍵盤配合）
                        val tIn = ((rawP - 0.12f) / 0.88f).coerceIn(0f, 1f)
                        val easedIn = pageDecelEasing.transform(tIn)
                        alpha = easedIn
                        translationY = (1f - easedIn) * (-32.dp.toPx())
                        translationX = 0f
                    }
                } else {
                    // 平時撳底部導覽列：俐落短淡入淡出
                    if (isLeaving) {
                        val outAlpha = (1f - rawP * 1.4f).coerceIn(0f, 1f)
                        alpha = outAlpha
                        translationY = 0f
                        translationX = if (outAlpha <= 0.001f) 100_000f else 0f
                    } else {
                        alpha = rawP
                        translationY = 0f
                        translationX = 0f
                    }
                }
            }
    }

    // 成頁已經由上向下微移進場，唔再單獨隱藏 TopStats 避免雙重位移
    var headerEnterFromHidden by remember { mutableStateOf(false) }

    fun goLedgerAndAdd(openKeyboard: () -> Unit = {}) {
        if (currentPage != 0) {
            headerEnterFromHidden = false
            switchToPage(0, fabVertical = true)
        }
        openKeyboard()
    }
    var filterSearch by remember { mutableStateOf(TextFieldValue("")) }
    var filterSearchHasFocus by remember { mutableStateOf(false) }
    var filterSelectAllTrigger by remember { mutableIntStateOf(0) }
    val filterSearchFocusRequester = remember { FocusRequester() }

    fun exitFilterMode() {
        filterSearch = TextFieldValue("")
        vm.setFilterModeOn(false)
    }

    var iconTargetRecord by remember { mutableStateOf<Record?>(null) }
    var webSearchTarget by remember { mutableStateOf<Record?>(null) }
    var showIconSourceDialog by remember { mutableStateOf(false) }
    var showPickIconFromOtherDialog by remember { mutableStateOf(false) }
    var showUrlInputDialog by remember { mutableStateOf(false) }
    var urlInput by remember { mutableStateOf("") }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }
    var uploading by remember { mutableStateOf(false) }
    // ★ 待確認圖片效果
    var pendingImageUpload by remember { mutableStateOf<PendingImageUpload?>(null) }
    // 還原未完成入帳草稿；普通開 App 永遠唔自動彈鍵盤（除 shortcut／磁貼）
    val restoredDraft = remember { loadKeyboardDraft(context) }
    var showKeyboard by remember { mutableStateOf(false) }
    var keyboardState by remember { mutableStateOf(restoredDraft.second) }

    var lastManualAmountInputMs by remember { mutableLongStateOf(0L) }
    val rateMemory = remember(context) {
        ExchangeRateMemory(SharedPreferencesExchangeRateStore(context))
    }

    // ★ iOS 27.3 Beta 式展開：比舊版快約 30%（開約 0.17s、關約 0.235s），
    // 輕微 spring 彈性（damping 0.85，到位有一丁點過衝回彈）；背景唔縮細，維持原狀
val keyboardAnimProgress = remember { Animatable(0f) }
var isDraggingKeyboard by remember { mutableStateOf(false) }
// ★ 73.93：統一動畫 job——返回鍵／拖曳／鬆手 settle 共用同一參考，任何新動作立即 cancel 舊動畫
var keyboardAnimJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }

fun animateKeyboardTo(
    target: Float,
    dampingRatio: Float,
    stiffness: Float,
    onFinished: (() -> Unit)? = null,
) {
    keyboardAnimJob?.cancel()
    keyboardAnimJob = scope.launch {
        try {
            if (target == 1f && keyboardAnimProgress.value < 0.02f) {
                keyboardAnimProgress.snapTo(0f)
            }
            keyboardAnimProgress.animateTo(
                targetValue = target,
                animationSpec = spring(
                    dampingRatio = dampingRatio,
                    stiffness = stiffness,
                    visibilityThreshold = 0.001f
                )
            )
            keyboardAnimProgress.snapTo(target)
            onFinished?.invoke()
        } catch (_: kotlinx.coroutines.CancellationException) {
            // 被新拖曳或新狀態取代時安靜退出，唔觸發 onFinished
        }
    }
}

LaunchedEffect(showKeyboard) {
    if (isDraggingKeyboard) return@LaunchedEffect
    if (showKeyboard) {
        if (keyboardAnimProgress.value < 0.999f) {
            animateKeyboardTo(target = 1f, dampingRatio = 0.90f, stiffness = 380f)
        }
    } else {
        if (keyboardAnimProgress.value > 0.001f) {
            animateKeyboardTo(target = 0f, dampingRatio = 0.92f, stiffness = 320f)
        }
    }
}

    // 持續保存草稿同開關狀態
    LaunchedEffect(showKeyboard, keyboardState) {
        saveKeyboardDraft(context, showKeyboard, keyboardState)
    }

    var scrollToTopTrigger by remember { mutableIntStateOf(0) }
    var quickInputScrollToFirstTrigger by remember { mutableIntStateOf(0) }
    var nameFlashTrigger by remember { mutableIntStateOf(0) }
    var afterSaveHint by remember { mutableStateOf<AfterSaveHint?>(null) }
    var afterSaveHintVisible by remember { mutableStateOf(false) }

    /** 收起鍵盤，但保留未完成輸入 */
    fun dismissKeyboard() {
        isDraggingKeyboard = false
        showKeyboard = false
        keyboardController?.hide()
        focusManager.clearFocus()
        saveKeyboardDraft(context, false, keyboardState)
    }

    /** 73.93：拖曳鬆手決定收起——由當前拖曳進度直落 0f，播完先解鎖避免雙重動畫 */
    fun dismissKeyboardFromDrag(velocityY: Float) {
        val stiffness = if (velocityY > 1800f) 560f else 460f
        keyboardController?.hide()
        focusManager.clearFocus()
        animateKeyboardTo(
            target = 0f,
            dampingRatio = 0.92f,
            stiffness = stiffness,
            onFinished = {
                showKeyboard = false
                isDraggingKeyboard = false
                saveKeyboardDraft(context, false, keyboardState)
            }
        )
    }

    /** 73.93：拖曳鬆手決定彈返展開狀態 */
    fun snapBackKeyboardFromDrag() {
        animateKeyboardTo(
            target = 1f,
            dampingRatio = 0.86f,
            stiffness = 420f,
            onFinished = { isDraggingKeyboard = false }
        )
    }

    /** 入帳成功後先清空草稿 */
    fun clearKeyboardAfterSave() {
        isDraggingKeyboard = false
        keyboardState = KeyboardState()
        showKeyboard = false
        keyboardController?.hide()
        focusManager.clearFocus()
        clearKeyboardDraftPrefs(context)
    }

    LaunchedEffect(currentPage) {
        // 轉去其他頁只收起鍵盤，保留草稿
        if (currentPage != 0 && showKeyboard) {
            isDraggingKeyboard = false
            showKeyboard = false
            keyboardController?.hide()
            focusManager.clearFocus()
        }
    }

    // ★ 比較頁快照 & 月曆頁預設類別 - 導航切換觸發
    LaunchedEffect(currentPage) {
        if (currentPage == 1) vm.onComparePageEnter()
        else vm.onComparePageExit()

        if (currentPage == 2) vm.onCalendarPageEnter()
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> {
                    // 離開 App：保存狀態，唔清空、唔強制關（還原時跟 prefs）
                    saveKeyboardDraft(context, showKeyboard, keyboardState)
                }
                Lifecycle.Event.ON_RESUME -> {
                    // 唔自動開關鍵盤；只確保草稿仍在 memory
                    val (_, draft) = loadKeyboardDraft(context)
                    // 若 memory 已被清但 prefs 有草稿，補返
                    if (keyboardState.amountText.isBlank() && keyboardState.noteText.isBlank() &&
                        (draft.amountText.isNotBlank() || draft.noteText.isNotBlank())
                    ) {
                        keyboardState = draft
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(filterSearch.text) {
        delay(250)
        val cur = vm.filterState.value
        if (cur.modeOn && filterSearch.text != cur.search) {
            vm.setFilterSearch(filterSearch.text)
        }
    }

    LaunchedEffect(ui.topQuickNotesInfo) {
        topQuickNotesInfo.value = ui.topQuickNotesInfo
    }

    LaunchedEffect(afterSaveHint?.recordId) {
        val hint = afterSaveHint
        if (hint == null) {
            afterSaveHintVisible = false
            return@LaunchedEffect
        }
        afterSaveHintVisible = true
        delay(5000)
        afterSaveHintVisible = false
        delay(320)
        if (afterSaveHint?.recordId == hint.recordId) afterSaveHint = null
    }

    var recentlyDeletedRecord by remember { mutableStateOf<Record?>(null) }
    var showUndoToast by remember { mutableStateOf(false) }
    var deleteJob by remember { mutableStateOf<Job?>(null) }

    val pickImageLauncher = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        val target = iconTargetRecord
        if (uri != null && target != null) {
            scope.launch {
                uploading = true
                val bitmaps = loadAndProcessBitmaps(context, uri)
                uploading = false
                if (bitmaps != null) {
                    pendingImageUpload = PendingImageUpload(target, bitmaps.first, bitmaps.second)
                } else {
                    Toast.makeText(context, "讀取圖片失敗", Toast.LENGTH_SHORT).show()
                }
            }
        }
        iconTargetRecord = null
    }

    val takePictureLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
        val target = iconTargetRecord
        val uri = pendingCameraUri
        if (ok && target != null && uri != null) {
            scope.launch {
                uploading = true
                val bitmaps = loadAndProcessBitmaps(context, uri)
                uploading = false
                if (bitmaps != null) {
                    pendingImageUpload = PendingImageUpload(target, bitmaps.first, bitmaps.second)
                } else {
                    Toast.makeText(context, "讀取圖片失敗", Toast.LENGTH_SHORT).show()
                }
                try {
                    uri.path?.let { p ->
                        val f = java.io.File(p)
                        if (f.exists()) f.delete()
                    }
                } catch (_: Exception) {}
            }
        }
        pendingCameraUri = null
        iconTargetRecord = null
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        val target = iconTargetRecord
        if (granted && target != null) {
            try {
                val uri = createTempImageUri(context)
                if (uri != null) {
                    pendingCameraUri = uri
                    takePictureLauncher.launch(uri)
                } else {
                    Toast.makeText(context, "開啟相機失敗", Toast.LENGTH_SHORT).show()
                    iconTargetRecord = null
                }
            } catch (e: Exception) {
                Toast.makeText(context, "開啟相機失敗：${e.message}", Toast.LENGTH_SHORT).show()
                iconTargetRecord = null
            }
        } else if (!granted) {
            Toast.makeText(context, "需要相機權限才能拍照", Toast.LENGTH_SHORT).show()
            iconTargetRecord = null
        }
    }

    // ★ 記住每個項目上次手動輸入嘅原始金額＋貨幣（HKD / JPY）
    val noteInputPrefs = remember(context) {
        context.applicationContext.getSharedPreferences(
            "ledger_note_input_prefs",
            android.content.Context.MODE_PRIVATE
        )
    }

    fun saveLastNoteInput(rawNote: String, originalAmount: Double, currency: String) {
        val key = resolveNoteAlias(context, rawNote).trim()
        if (key.isBlank() || originalAmount <= 0.0) return
        val safeCurrency = if (currency == "JPY") "JPY" else "HKD"
        noteInputPrefs.edit()
            .putString(key, "$safeCurrency|$originalAmount")
            .commit()
    }

    fun loadLastNoteInput(rawNote: String): Pair<Double, String>? {
        val key = resolveNoteAlias(context, rawNote).trim()
        if (key.isBlank()) return null
        val raw = noteInputPrefs.getString(key, null) ?: return null
        val parts = raw.split("|")
        if (parts.size != 2) return null
        val currency = parts[0]
        val amount = parts[1].toDoubleOrNull() ?: return null
        if (amount <= 0.0 || (currency != "JPY" && currency != "HKD")) return null
        return amount to currency
    }

    fun openKeyboardForNew(
        note: String = "",
        amount: Double? = null,
        forceCategory: String? = null,
        forceCurrency: String? = null
    ) {
        val now = System.currentTimeMillis()
        val keepManualAmount = showKeyboard &&
            keyboardState.amountText.isNotBlank() &&
            lastManualAmountInputMs > 0L &&
            (now - lastManualAmountInputMs) < 15_000L
        val amtText = if (keepManualAmount) keyboardState.amountText else {
            amount?.let { if (it % 1.0 == 0.0) it.toInt().toString() else it.toString() } ?: ""
        }
        // ★ 別名：港鐵 → 地鐵；分類跟返「解析後」同名項目
        val resolvedNote = if (note.isNotBlank()) resolveNoteAlias(context, note) else note
        val defaultCategory = forceCategory
            ?: resolvedNote.takeIf { it.isNotBlank() }?.let { ui.noteCategoryMap[it] }
            ?: if (lastSavedCategory == "旅遊") "旅遊" else "飲食"
        val defaultCurrency = when {
            defaultCategory != TRAVEL_CATEGORY -> "HKD"
            keepManualAmount && keyboardState.category == TRAVEL_CATEGORY -> keyboardState.currency
            forceCurrency == HKD_CURRENCY || forceCurrency == JPY_CURRENCY -> forceCurrency
            else -> JPY_CURRENCY
        }
        val initialRate = if (defaultCategory == TRAVEL_CATEGORY && defaultCurrency == JPY_CURRENCY) {
            ExchangeRateSelection.initialForNewJpyEntry(rateMemory)
        } else {
            DEFAULT_JPY_HKD_RATE
        }
        if (!showKeyboard) {
            keyboardState = KeyboardState(
                noteText = resolvedNote, amountText = amtText,
                category = defaultCategory, currency = defaultCurrency,
                exchangeRateText = initialRate,
                rateManuallyEdited = false,
                rateLockedFromRecord = false,
                selectAmountOnInput = amount != null && !keepManualAmount,
                editingNote = false,
                focusedField = "amount"
            )
            showKeyboard = true
        } else {
            val resolvedRate = ExchangeRateSelection.onCurrencyOrCategoryChanged(
                memory = rateMemory,
                category = defaultCategory,
                sourceCurrency = defaultCurrency,
                currentRateText = keyboardState.exchangeRateText,
                userEditedThisSession = keyboardState.rateManuallyEdited,
                rateLockedFromRecord = keyboardState.rateLockedFromRecord,
                editingRecordId = keyboardState.editingRecordId
            ) ?: keyboardState.exchangeRateText
            keyboardState = keyboardState.copy(
                noteText = resolvedNote,
                amountText = amtText.ifBlank { keyboardState.amountText },
                category = defaultCategory, currency = defaultCurrency,
                exchangeRateText = resolvedRate,
                selectAmountOnInput = if (keepManualAmount) false else (amount != null),
                editingNote = false,
                focusedField = "amount"
            )
        }
        if (resolvedNote.isNotBlank()) nameFlashTrigger++
    }

    fun foreignMetadata(r: Record): Triple<Double, String, String> {
        val hasForeign = r.currency == JPY_CURRENCY && r.originalAmount > 0.0
        return if (hasForeign) {
            Triple(r.originalAmount, JPY_CURRENCY, r.exchangeRateText.ifEmpty { DEFAULT_JPY_HKD_RATE })
        } else {
            Triple(r.amount, HKD_CURRENCY, DEFAULT_JPY_HKD_RATE)
        }
    }

    fun formatRecordAmount(value: Double): String {
        return if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()
    }

    fun openKeyboardForCopy(r: Record) {
        val (copyAmount, copyCurrency, copyRate) = foreignMetadata(r)
        keyboardState = KeyboardState(
            amountText = formatRecordAmount(copyAmount), noteText = r.note,
            category = r.category, selectAmountOnInput = true,
            editingNote = false, focusedField = "amount",
            currency = copyCurrency, exchangeRateText = copyRate,
            rateManuallyEdited = false, rateLockedFromRecord = true)
        showKeyboard = true
    }

    fun openKeyboardForEdit(r: Record) {
        val (editAmount, editCurrency, editRate) = foreignMetadata(r)
        keyboardState = KeyboardState(
            amountText = formatRecordAmount(editAmount), noteText = r.note, category = r.category,
            editingNote = false, focusedField = "amount",
            editingRecordId = r.id, timestamp = r.timestamp, selectAmountOnInput = true,
            currency = editCurrency, exchangeRateText = editRate,
            rateManuallyEdited = false, rateLockedFromRecord = true)
        showKeyboard = true
    }

    fun openKeyboardForce(note: String?, forceCategory: String? = null) {
        val defaultCategory = forceCategory ?: if (lastSavedCategory == TRAVEL_CATEGORY) "旅遊" else "飲食"
        val defaultCurrency = if (defaultCategory == TRAVEL_CATEGORY) JPY_CURRENCY else HKD_CURRENCY
        val initialRate = if (defaultCategory == TRAVEL_CATEGORY && defaultCurrency == JPY_CURRENCY) {
            ExchangeRateSelection.initialForNewJpyEntry(rateMemory)
        } else {
            DEFAULT_JPY_HKD_RATE
        }
        if (note == null) {
            keyboardState = KeyboardState(
                noteText = "", amountText = "",
                category = defaultCategory, currency = defaultCurrency,
                exchangeRateText = initialRate,
                rateManuallyEdited = false, rateLockedFromRecord = false
            )
        } else {
            if (showKeyboard) {
                val resolvedRate = ExchangeRateSelection.onCurrencyOrCategoryChanged(
                    memory = rateMemory,
                    category = defaultCategory,
                    sourceCurrency = defaultCurrency,
                    currentRateText = keyboardState.exchangeRateText,
                    userEditedThisSession = keyboardState.rateManuallyEdited,
                    rateLockedFromRecord = keyboardState.rateLockedFromRecord,
                    editingRecordId = keyboardState.editingRecordId
                ) ?: keyboardState.exchangeRateText
                keyboardState = keyboardState.copy(
                    noteText = note,
                    category = defaultCategory,
                    currency = defaultCurrency,
                    exchangeRateText = resolvedRate,
                    editingNote = false
                )
            } else {
                keyboardState = KeyboardState(
                    noteText = note, amountText = "",
                    category = defaultCategory, currency = defaultCurrency,
                    exchangeRateText = initialRate,
                    rateManuallyEdited = false, rateLockedFromRecord = false
                )
            }
            if (note.isNotBlank()) nameFlashTrigger++
        }
        showKeyboard = true
    }

    fun deleteRecordWithUndo(r: Record) {
        deleteJob?.cancel()
        vm.markAsDeleting(r.id)
        recentlyDeletedRecord = r
        showUndoToast = true
        deleteJob = scope.launch {
            delay(900)
            vm.commitDelete(r.id)
            delay(4100)
            if (recentlyDeletedRecord?.id == r.id) {
                showUndoToast = false
                recentlyDeletedRecord = null
            }
        }
    }

    fun restoreDeletedRecord() {
        val target = recentlyDeletedRecord ?: return
        deleteJob?.cancel(); deleteJob = null
        showUndoToast = false
        recentlyDeletedRecord = null
        vm.cancelDelete(target.id)
        vm.restoreRecord(target)
    }

    fun saveFromKeyboard() {
        val inputAmt = keyboardState.amountText.toDoubleOrNull() ?: return
        if (inputAmt <= 0.0) {
            Toast.makeText(context, "請輸入金額", Toast.LENGTH_SHORT).show(); return
        }
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        val note = keyboardState.noteText
        val category = keyboardState.category
        val usedCurrency = if (category == TRAVEL_CATEGORY) keyboardState.currency else HKD_CURRENCY
        if (ExchangeRateSelection.shouldRememberOnSave(
                category,
                usedCurrency,
                keyboardState.rateManuallyEdited,
                keyboardState.exchangeRateText
            )
        ) {
            rateMemory.rememberManualRate(
                JPY_CURRENCY,
                HKD_CURRENCY,
                keyboardState.exchangeRateText
            )
        }
        val savedRate = keyboardState.exchangeRateText.toDoubleOrNull()?.takeIf { it > 0.0 }
            ?: DEFAULT_JPY_HKD_RATE.toDouble()
        val amt = if (usedCurrency == JPY_CURRENCY) inputAmt * savedRate else inputAmt
        val savedOriginalAmount = if (usedCurrency == JPY_CURRENCY) inputAmt else 0.0
        val savedExchangeRateText = if (usedCurrency == JPY_CURRENCY) keyboardState.exchangeRateText else ""
        vm.updateLastSavedCategory(category)
        val editId = keyboardState.editingRecordId
        val ts = keyboardState.timestamp
        if (editId != null) {
            vm.updateRecord(
                editId, amt, note, category, ts,
                savedOriginalAmount, usedCurrency, savedExchangeRateText
            )
        } else {
            if (note.isNotBlank()) {
                saveLastNoteInput(note, inputAmt, usedCurrency)
            }
            val inherited = vm.latestIconForNote(note)
            val monthKey = monthKeyFromTimestamp(ts)
            val totalThisMonth = vm.monthTotal(category, monthKey) + amt
            vm.addRecord(
                Record(
                    amount = amt, note = note, category = category,
                    timestamp = ts, iconUrl = inherited,
                    originalAmount = savedOriginalAmount,
                    currency = usedCurrency,
                    exchangeRateText = savedExchangeRateText
                )
            ) { newId -> afterSaveHint = AfterSaveHint(newId, category, totalThisMonth) }
        }

        clearKeyboardAfterSave()
        // ★ 編輯儲存後保持原位；新增先碌返最頂睇新紀錄
        if (editId == null) scrollToTopTrigger++

        keyboardPrefillNotifId.value?.let { notifId ->
            if (notifId != -1) {
                val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                nm?.cancel(notifId)
                keyboardPrefillNotifId.value = null
            }
        }

        keyboardPrefillFluidCardId.value?.let { cardId ->
            OppoFluidCloudBridge.dismissCard(context, cardId)
            keyboardPrefillFluidCardId.value = null
        }
    }

    LaunchedEffect(keyboardLaunchToken) {
        if (keyboardLaunchToken > 0) {
            // ★ 超過 10 秒視為過期：舊 token 唔可以喺手動入返 App 時重播彈鍵盤
            val reqTime = com.example.hello.keyboardLaunchRequestTimeMs.value
            if (reqTime > 0L && (System.currentTimeMillis() - reqTime) > 10_000L) {
                com.example.hello.keyboardLaunchToken.value = 0
                return@LaunchedEffect
            }
            delay(400)
            // ★ 用完即歸零，MainApp 重組／重入都唔會再觸發
            com.example.hello.keyboardLaunchToken.value = 0
            if (filter.modeOn) exitFilterMode()
            if (currentPage != 0) switchToPage(0, fabVertical = true)

            val note = prefillNoteOnLaunch
            val amt = prefillAmountOnLaunch
            val cat = prefillCategoryOnLaunch

            // 🟢 當收到「地鐵」且有通知 ID 時，直接彈鍵盤，默認地鐵
            if (note == "地鐵" && amt != null && amt > 0.0 && keyboardPrefillNotifId.value != null) {
                openKeyboardForNew("地鐵", amt, "交通")
            } else {
                // 原有邏輯
                when {
                    note.isNullOrBlank() && amt == null -> openKeyboardForce(null)
                    amt != null && amt > 0.0 -> openKeyboardForNew(note ?: "", amt, cat)
                    else -> openKeyboardForce(note, cat)
                }
            }

            quickInputScrollToFirstTrigger++
            onKeyboardLaunchConsumed()
            keyboardPrefillCategory.value = null
        }
    }

    BackHandler(enabled = showKeyboard) { dismissKeyboard() }
    BackHandler(enabled = filter.modeOn && !showKeyboard && currentPage == 0) {
        exitFilterMode()
    }
    LaunchedEffect(filterSelectAllTrigger) {
        if (filterSelectAllTrigger > 0 && filter.modeOn && currentPage == 0) {
            delay(300)
            try {
                filterSearchFocusRequester.requestFocus()
                filterSearch = filterSearch.copy(selection = TextRange(0, filterSearch.text.length))
            } catch (_: Exception) {}
        }
    }

    val keyboardProgressProvider = remember { { keyboardAnimProgress.value } }

    // 導航欄漸變模糊：錄低頁面內容，導航欄上下畫返模糊版（同日期 Header 一樣做法）
    val navBlurLayer = rememberGraphicsLayer()
    // ★ 73.92：FAB 獨立 backdrop 錄影層，絕對唔同 navBlurLayer 共用，
    // 防止同一幀互改 renderEffect 令 RenderThread replay 互相污染。
    val fabBackdropLayer = rememberGraphicsLayer()
    // ★ 73.94：篩選掣獨立 backdrop 錄影層，避免同 FAB 共用 renderEffect 互相覆寫。
    val filterBackdropLayer = rememberGraphicsLayer()
    // ★ 72.6：頁面內容每錄一幀就 bump，模糊帶 drawBehind 讀佢嚟失效重畫，
    // 模糊副本即時跟內容，唔使等下一次重組（㩒實藥丸拖動嗰陣曾經清晰半秒先模糊返）
    var navBlurFrame by remember { mutableIntStateOf(0) }
    var fabBackdropFrame by remember { mutableIntStateOf(0) }
    // ★ 73.92：反光角度跟隨滾動做極輕微偏移，停低後平滑回正
    var fabScrollLightTargetDeg by remember { mutableFloatStateOf(0f) }
    val fabScrollLightOffsetDeg by animateFloatAsState(
        targetValue = fabScrollLightTargetDeg,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 260f),
        label = "fabScrollLight"
    )
    LaunchedEffect(fabScrollLightTargetDeg) {
        if (fabScrollLightTargetDeg != 0f) {
            delay(140)
            fabScrollLightTargetDeg = 0f
        }
    }
    // ★ 切頁後頭 ~0.75 秒逐幀 bump：由其他頁切返記賬頁嗰陣，
    // 模糊帶同 FAB backdrop 唔使等頁面重組先更新
    LaunchedEffect(currentPage) {
        repeat(45) {
            androidx.compose.runtime.withFrameNanos { }
            navBlurFrame++
            fabBackdropFrame++
        }
    }
    var rootHeightPx by remember { mutableFloatStateOf(0f) }
    // ★ 73.1 頂部 inset 單一來源：還款吧出現時佢自己已食狀態欄高度
    // （73.0 內容行 statusBarsPadding），四頁唔准再加一次，否則吧下面
    // 空一節狀態欄咁高（2026-12-20 真機）。吧收埋先由頁面食返 inset，
    // 用同吧 expand/shrink 一樣嘅 250ms 動畫同步，內容貼頂唔跳位。
    val repayBannerActive = !repaymentBannerDismissed && repaymentReminder != null
    val statusTopInsetDp = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val pageTopInsetDp by animateDpAsState(
        targetValue = if (repayBannerActive) 0.dp else statusTopInsetDp, // ★ 73.37 banner同內容貼齊唔留白位斷層
        animationSpec = tween(durationMillis = 250, easing = FastOutSlowInEasing),
        label = "pageTopInset"
    )
    val isLandscapeWide = rememberIsLandscapeWide()
    val latestLandscapeWideState = rememberUpdatedState(isLandscapeWide)
    LaunchedEffect(isLandscapeWide) { FabScrollState.hidePx = 0f }
    // ★ 73.12 橫屏左邊 padding：避開左邊鏡頭 cutout（safeDrawing 含
    // cutout／系統欄），再加 16dp 呼吸感，元素唔貼邊唔畀鏡頭遮。
    // 直屏 0，完全唔郁；成個內容 Column 一齊移，模糊層跟住移零偏離。
    val landscapeStartPadDp = if (isLandscapeWide) {
        WindowInsets.safeDrawing.asPaddingValues()
            .calculateLeftPadding(androidx.compose.ui.platform.LocalLayoutDirection.current) + 16.dp
    } else 0.dp
    // ★ 73.92 移除常駐 while(true) 幀循環（節省電量/避免靜止空轉），
    // 改由滾動 onPostScroll、頁籤切換、資料/版面狀態變動按需 invalidate FAB backdrop。
    var fabContentOriginRoot by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(ui.ledgerRecords.size, filter.modeOn, isLandscapeWide, repayBannerActive, showKeyboard) {
        if (showKeyboard) return@LaunchedEffect
        repeat(3) {
            androidx.compose.runtime.withFrameNanos { }
            fabBackdropFrame++
        }
    }
    // ★ 73.93：鍵盤拖曳／收起 morph 接近完成期間同步刷新 FAB backdrop，
    // 確保 FAB 浮現嗰一幀已經係最新後方列表，唔閃舊圖
    LaunchedEffect(Unit) {
        androidx.compose.runtime.snapshotFlow { keyboardAnimProgress.value }
            .collect { p ->
                if (p <= 0.25f) {
                    fabBackdropFrame++
                }
            }
    }
    Box(Modifier.fillMaxSize().background(SURFACE_BG)
        .onSizeChanged { rootHeightPx = it.height.toFloat() }) {

        // ★ 73.34 還款橫幅全寬（橫屏唔再畀左 padding 同右導航欄收窄）
        Column(Modifier.fillMaxSize()) {
        // ===== 全局最頂到期還錢提示條 =====
        RepaymentReminderBanner(
            info = repaymentReminder,
            visible = !repaymentBannerDismissed,
            isLandscape = isLandscapeWide,
            onDismiss = { repaymentBannerDismissed = true },
            onTapToPay = { item ->
                goLedgerAndAdd {
                openKeyboardForNew(
                    note = item.note,
                    amount = item.amount.takeIf { it > 0.0 },
                    forceCategory = "還錢"
                )
                }
            }
        )

        Row(Modifier.weight(1f).fillMaxWidth().nestedScroll(remember {
            object : androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
                override fun onPostScroll(consumed: Offset, available: Offset,
                    source: androidx.compose.ui.input.nestedscroll.NestedScrollSource): Offset {
                    // consumed.y<0 向下滾內容→FAB 向下隱藏；>0 即顯示。只限橫屏，
                    // 豎屏 FAB/篩選固定原位（篩選喺 FAB 左邊、導航欄上面）
                    if (latestLandscapeWideState.value)
                        FabScrollState.hidePx = (FabScrollState.hidePx - consumed.y).coerceIn(0f, 160f)
                    if (consumed.y != 0f || consumed.x != 0f) {
                        fabBackdropFrame++
                        fabScrollLightTargetDeg = (consumed.y * 0.25f).coerceIn(-10f, 10f)
                    }
                    return Offset.Zero
                }
            }
        })) {
        Column(Modifier.weight(1f).fillMaxHeight().padding(start = landscapeStartPadDp)) {
            // ===== 4 個頁面容器 =====
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth().clipToBounds()
            ) {
                Box(Modifier.fillMaxSize()
                    .onGloballyPositioned { fabContentOriginRoot = it.positionInRoot() }
                    .drawWithContent {
                    // 唔好喺 draw 階段寫 state（72.6 navBlurFrame++）：每幀寫入
                    // 會令成版不停失效重組，置頂 Header 快照跟唔切滾動，
                    // 停低嗰陣仲留住推走緊嘅縮入狀態（72.7 真機）。
                    // 切頁即時模糊由上面 LaunchedEffect 逐幀 bump 負責就夠。
                    // ★ 73.92：navBlurLayer 只喺豎屏有底欄模糊帶時錄；
                    // fabBackdropLayer 獨立錄製（API 33+），先墊實 SURFACE_BG 防止
                    // 卡片之間透明罅位被折射拉出空洞，兩層唔共用 renderEffect。
                    if (!isLandscapeWide) {
                        navBlurLayer.record {
                            drawRect(SURFACE_BG)
                            this@drawWithContent.drawContent()
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 33) {
                        fabBackdropLayer.record {
                            drawRect(SURFACE_BG)
                            this@drawWithContent.drawContent()
                        }
                        filterBackdropLayer.record {
                            drawRect(SURFACE_BG)
                            this@drawWithContent.drawContent()
                        }
                    }
                    drawContent()
                }) {

                // ===== Page 0: 記帳 =====
                if (0 in visitedPages) {
                    Box(Modifier.widthIn(max = 920.dp).fillMaxHeight().align(Alignment.TopCenter).pageTransitionLayer(0)) {
                        LedgerContent(
                            isFirstShow = !ledgerHasBeenShownOnce,
                            loading = ui.loading,
                            filtered = ui.ledgerRecords,
                            groupedByDate = ui.groupedByDate,
                            topNotes = ui.topNotes,
                            noteIconMap = ui.noteIconMap,
                            noteCategoryMap = ui.noteCategoryMap,
                            noteUsageCount = ui.noteUsageCount,
                            hasIncome = ui.hasIncome,
                            hasExpense = ui.hasExpense,
                            totalIncome = ui.totalIncome,
                            totalExpense = ui.totalExpense,
                            // 用 filter.modeOn（即時）而非 appliedFilterMode，令退出篩選時頂部卡 + 7日支出立刻開始過渡
                            filterMode = filter.modeOn,
                            filterCategory = ui.appliedFilterCategory,
                            onFilterCategoryChange = { vm.setFilterCategory(it) },
                            filterMonth = ui.appliedFilterMonth,
                            onFilterMonthChange = { vm.setFilterMonth(it) },
                            filterStartTimeMin = filter.startTimeMin,
                            filterEndTimeMin = filter.endTimeMin,
                            onFilterTimeRangeChange = { s, e -> vm.setFilterTimeRange(s, e) },
                            availableMonths = ui.availableMonths,
                            visibleCategories = ui.visibleCategories,
                            expandedId = expandedId,
                            onExpandChange = { expandedId = it },
                            isExactNoteFilter = ui.isExactNoteFilter,
                            onQuickInputClick = { name ->
                                val savedInput = loadLastNoteInput(name)
                                if (savedInput != null) {
                                    openKeyboardForNew(
                                        note = name,
                                        amount = savedInput.first,
                                        forceCurrency = savedInput.second
                                    )
                                } else {
                                    val amt = ui.recentAmountByNote[name]
                                    openKeyboardForNew(
                                        note = name,
                                        amount = if (amt != null && amt > 0.0) amt else null,
                                        forceCurrency = if (amt != null && amt > 0.0) "HKD" else null
                                    )
                                }
                            },
                            onCopyClick = { openKeyboardForCopy(it) },
                            onEditClick = { openKeyboardForEdit(it) },
                            onDeleteClick = { deleteRecordWithUndo(it) },
                            onChangeIconClick = { iconTargetRecord = it; showIconSourceDialog = true },
                            onFilterByName = { name ->
                                val trimmed = name.trim()
                                filterSearch = TextFieldValue(trimmed)
                                vm.filterByName(trimmed)
                            },
                            showKeyboard = showKeyboard,
                            keyboardEditingRecord = keyboardState.editingRecordId != null,
                            showFuture = filter.showFuture,
                            onShowFutureChange = { vm.setShowFuture(it) },
                            onRefresh = { gitHubUpdate.triggerCheck(context, scope) },
                            scrollToTopTrigger = scrollToTopTrigger,
                            justAddedIds = justAddedIds,
                            deletingIds = deletingIds,
                            afterSaveHint = afterSaveHint,
                            afterSaveHintVisible = afterSaveHintVisible,
                            keyboardProgressProvider = keyboardProgressProvider,
                            weeklyExpenses = weeklyExpenses,
                            shouldPlayWeeklyIntro = !hasPlayedWeeklyIntro && !ui.loading,
                            onWeeklyIntroFinished = { hasPlayedWeeklyIntro = true },
                            hiddenQuickNotes = ui.hiddenQuickNotes,
                            onHideNote = { vm.hideQuickNote(it) },
                            onUnhideNote = { vm.unhideQuickNote(it) },
                            quickInputScrollToFirstTrigger = quickInputScrollToFirstTrigger,
                            topInsetDp = pageTopInsetDp,
                            headerEnterFromHidden = headerEnterFromHidden,
                            onHeaderEnterConsumed = { headerEnterFromHidden = false }
                        )
                    }
                }

                // ===== Page 1: 比較 =====
                if (1 in visitedPages) {
                    Box(Modifier.widthIn(max = 920.dp).fillMaxHeight().align(Alignment.TopCenter).padding(top = pageTopInsetDp).pageTransitionLayer(1)) {
                        val compareMonthA by vm.compareMonthA.collectAsStateWithLifecycle()
                        val compareMonthB by vm.compareMonthB.collectAsStateWithLifecycle()
                        val compareViewYear by vm.compareViewYear.collectAsStateWithLifecycle()
                        val compareUi by vm.compareUiState.collectAsStateWithLifecycle()
                        CompareContent(
                            isActive = currentPage == 1,
                            compareUi = compareUi,
                            selectedMonthA = compareMonthA,
                            onMonthAChange = { newA ->
                                var newB = compareMonthB
                                if (newA == newB) newB = shiftMonthKey(newA, 1)
                                vm.setCompareMonthA(newA)
                                if (newB != compareMonthB) vm.setCompareMonthB(newB)
                            },
                            selectedMonthB = compareMonthB,
                            onMonthBChange = { newB ->
                                var newA = compareMonthA
                                if (newB == newA) newA = shiftMonthKey(newB, -1)
                                vm.setCompareMonthB(newB)
                                if (newA != compareMonthA) vm.setCompareMonthA(newA)
                            },
                            viewYear = compareViewYear,
                            availableYears = compareUi.availableYears,
                            onYearChange = { vm.setCompareViewYear(it) },
                            onAddClick = { goLedgerAndAdd { openKeyboardForNew() } }
                        )
                    }
                }

                // ===== Page 2: 月曆 =====
                if (2 in visitedPages) {
                    val active = currentPage == 2
                    Box(Modifier.widthIn(max = 920.dp).fillMaxHeight().align(Alignment.TopCenter).padding(top = pageTopInsetDp).pageTransitionLayer(2)) {
                        val calendarMonthKey by vm.calendarMonthKey.collectAsStateWithLifecycle()
                        val calendarFilterCategory by vm.calendarFilterCategory.collectAsStateWithLifecycle()
                        val calendarUi by vm.calendarUiState.collectAsStateWithLifecycle()
                        val calendarPrevUi by vm.calendarPrevUiState.collectAsStateWithLifecycle()
                        val calendarNextUi by vm.calendarNextUiState.collectAsStateWithLifecycle()
                        CalendarContent(
                            calendarUi = calendarUi,
                            prevCalendarUi = calendarPrevUi,
                            nextCalendarUi = calendarNextUi,
                            currentMonthKey = calendarMonthKey,
                            onMonthChange = { vm.setCalendarMonthKey(it) },
                            filterCategory = calendarFilterCategory,
                            onFilterCategoryChange = { vm.setCalendarFilterCategory(it) },
                            onCopyClick = { r -> goLedgerAndAdd { openKeyboardForCopy(r) } },
                            onEditClick = { r -> goLedgerAndAdd { openKeyboardForEdit(r) } },
                            onFilterClick = { r ->
                                goLedgerAndAdd {
                                    val trimmed = r.note.trim()
                                    filterSearch = TextFieldValue(trimmed)
                                    vm.filterByName(trimmed)
                                }
                            },
                            onDeleteClick = { deleteRecordWithUndo(it) },
                            onChangeIconClick = { iconTargetRecord = it; showIconSourceDialog = true },
                            onAddClick = { goLedgerAndAdd { openKeyboardForNew() } },
                            deletingIds = deletingIds,
                            justAddedIds = justAddedIds,
                            isActive = active,
                            bannerActive = repayBannerActive // ★ 73.40 有banner壓縮多啲保底行
                        )
                    }
                }

                // ===== Page 3: 透視 =====
                if (3 in visitedPages) {
                    Box(Modifier.widthIn(max = 920.dp).fillMaxHeight().align(Alignment.TopCenter).padding(top = pageTopInsetDp).pageTransitionLayer(3)) {
                        val pivotUi by vm.pivotUiState.collectAsStateWithLifecycle()
                        PivotContent(
                            isActive = currentPage == 3,
                            pivotUi = pivotUi,
                            onYearChange = { vm.setPivotYear(it) },
                            onAddClick = { goLedgerAndAdd { openKeyboardForNew() } }
                        )
                    }
                }
                }   // 🟢 閉合內層 Box(Modifier.fillMaxSize())
            }       // 🟢 閉合內容 Box
        }   // 閉合內容 Column
            if (isLandscapeWide) {
                LandscapeNavRail(
                    items = MAIN_NAV_ITEMS,
                    selectedIndex = currentPage,
                    onIndexChange = { idx ->
                        if (idx == 0 && currentPage == 0) scrollToTopTrigger++
                        switchToPage(idx, fabVertical = false)
                    },
                    keyboardProgressProvider = keyboardProgressProvider
                )
            }
        }   // 閉合 Row（內容 + 橫屏右直欄）
        }   // 閉合全寬橫幅 Column

        AnimatedVisibility(
            visible = showUndoToast,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ) + fadeIn(tween(250)),
            exit = slideOutVertically(
                targetOffsetY = { it },
                animationSpec = tween(250, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(200)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = if (isLandscapeWide) 88.dp else NAV_HEIGHT + NAV_BOTTOM_PADDING + 88.dp)
                .padding(horizontal = 20.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(CircleShape)
                    .background(SURFACE_CARD)
                    .border(0.5.dp, DIVIDER_COLOR, CircleShape)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(start = 8.dp, end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(SURFACE_ELEVATED),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Delete, "刪除", tint = Color(0xFFF87171),
                                modifier = Modifier.size(20.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Text("記錄已刪除", color = TEXT_PRIMARY, fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold)
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { restoreDeletedRecord() }
                            .background(BRAND_PRIMARY.copy(alpha = 0.12f))
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("復原", color = BRAND_PRIMARY_DARK,
                            fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }

        // 導航欄上下漸變模糊帶：內容去到導航欄後面會矇，上下邊淡出唔生硬
        // 橫屏導航已搬右直欄，底部模糊帶同底欄唔出，高度畀返內容
        if (!isLandscapeWide) {
        val navBlurOffsetPx = with(LocalDensity.current) { 8.dp.toPx() }
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(NAV_HEIGHT + NAV_BOTTOM_PADDING + 56.dp)
                .drawBehind {
                    // 讀 navBlurFrame：內容錄咗新一幀就即刻重畫模糊帶，零延遲
                    @Suppress("UNUSED_EXPRESSION") navBlurFrame
                    if (rootHeightPx > 0f) {
                        navBlurLayer.renderEffect = getCachedBlurEffect(40)
                        with(drawContext.canvas) {
                            saveLayer(
                                androidx.compose.ui.geometry.Rect(0f, 0f, size.width, size.height),
                                androidx.compose.ui.graphics.Paint()
                            )
                            withTransform({ translate(0f, size.height - navBlurLayer.size.height.toFloat()) }) { // ★ 73.37 用錄影層自己高度對齊底邊：root高過錄影層（banner），舊式底截冇模糊副本露清楚項目；零偏離唔加offset
                                drawLayer(navBlurLayer)
                            }
                            drawRect(
                                brush = Brush.verticalGradient(
                                    0f to Color.Transparent,
                                    0.35f to Color.Black,
                                    0.85f to Color.Black,
                                    1f to Color.Black
                                ),
                                blendMode = BlendMode.DstIn
                            )
                            restore()
                        }
                        drawRect(
                            brush = Brush.verticalGradient(
                                0f to SURFACE_BG.copy(alpha = 0f),
                                0.35f to SURFACE_BG.copy(alpha = 0.55f),
                                0.85f to SURFACE_BG.copy(alpha = 0.82f),
                                1f to SURFACE_BG.copy(alpha = 0.82f)
                            )
                        )
                    }
                }
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = NAV_BOTTOM_PADDING)
                .graphicsLayer {
                    val p = keyboardProgressProvider()
                    val effectiveP = if (currentPage == 0) p else 0f
                    alpha = (1f - effectiveP * 2.5f).coerceIn(0f, 1f)
                    val s = 1f - (0.15f * effectiveP)
                    scaleX = s
                    scaleY = s
                    translationY = effectiveP * 60.dp.toPx()
                    transformOrigin = TransformOrigin(0.5f, 1f)
                }
        ) {
            FloatingNavBar(
                items = MAIN_NAV_ITEMS,
                selectedIndex = currentPage,
                onIndexChange = { idx ->
                    // 已在記帳頁再撳「記帳」→ 滾到最頂
                    if (idx == 0 && currentPage == 0) {
                        scrollToTopTrigger++
                    }
                    switchToPage(idx, fabVertical = false)
                },
                modifier = Modifier
            )
        }
        }   // 閉合 if (!isLandscapeWide) 底欄

        KeyboardAndFabLayer(
            showKeyboard = showKeyboard,
            progressProvider = keyboardProgressProvider,
            keyboardAnimProgress = keyboardAnimProgress,
            onKeyboardDragStart = {
                isDraggingKeyboard = true
                keyboardAnimJob?.cancel()
            },
            onKeyboardDismissFromDrag = { vy -> dismissKeyboardFromDrag(vy) },
            onKeyboardSnapBackFromDrag = { snapBackKeyboardFromDrag() },
            currentPage = currentPage,
            filterModeOn = filter.modeOn,
            filterSearch = filterSearch,
            onFilterSearchChange = { filterSearch = it },
            filterSearchHasFocus = filterSearchHasFocus,
            onFilterSearchFocusChange = { filterSearchHasFocus = it },
            filterSearchFocusRequester = filterSearchFocusRequester,
            onFilterButtonTap = {
                if (currentPage != 0) {
                    switchToPage(0, fabVertical = false)
                    vm.setFilterModeOn(true)
                } else if (!filter.modeOn) {
                    vm.setFilterModeOn(true)
                } else {
                    filterSelectAllTrigger++
                }
            },
            onFabTap = {
                quickInputScrollToFirstTrigger++
                if (showKeyboard) {
                    keyboardState = keyboardState.copy(amountText = "", selectAmountOnInput = false)
                } else {
                    if (filter.modeOn) exitFilterMode()
                    goLedgerAndAdd { openKeyboardForNew() }
                }
            },
            onVoiceResult = { note, amount ->
                if (filter.modeOn) exitFilterMode()
                val isJpy = lastVoiceParsedIsJpy
                lastVoiceParsedIsJpy = false
                val cat = when {
                    isJpy -> "旅遊"
                    note.isNotBlank() -> ui.noteCategoryMap[note]
                    else -> null
                }
                goLedgerAndAdd {
                    openKeyboardForNew(
                        note = note,
                        amount = amount,
                        forceCategory = cat,
                        forceCurrency = if (isJpy) "JPY" else null
                    )
                }
                quickInputScrollToFirstTrigger++
            },
            voiceLaunchToken = voiceLaunchToken,
            backdropLayer = fabBackdropLayer,
            filterBackdropLayer = filterBackdropLayer,
            backdropOriginProvider = { fabContentOriginRoot },
            backdropFrameProvider = { fabBackdropFrame },
            lightAngleOffsetProvider = { fabScrollLightOffsetDeg },
            keyboardState = keyboardState,
            onKeyboardStateChange = { newState ->
                if (newState.amountText != keyboardState.amountText) {
                    lastManualAmountInputMs = System.currentTimeMillis()
                }
                keyboardState = newState
            },
            onKeyboardDismiss = { dismissKeyboard() },
            onKeyboardConfirm = { saveFromKeyboard() },
            onKeyboardNext = { keyboardState = keyboardState.copy(editingNote = true) },
            allNoteNames = ui.allNoteNames,
            noteCategoryMap = ui.noteCategoryMap,
            noteIconMap = ui.noteIconMap,
            nameFlashTrigger = nameFlashTrigger
        )

        if (uploading) {
            Box(Modifier.fillMaxSize().background(Color(0x80000000)), contentAlignment = Alignment.Center) {
                Card(shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = BRAND_PRIMARY)
                        Spacer(Modifier.height(12.dp))
                        Text("處理中...", color = TEXT_PRIMARY)
                    }
                }
            }
        }
    }

    // =========================================================
    // 🟢 GitHub 更新 Dialog（邏輯喺 GitHubUpdater.kt）
    // =========================================================
    GitHubUpdateDialog(gitHubUpdate)

    if (showIconSourceDialog) {
        val target = iconTargetRecord
        val hasIcon = target?.iconUrl?.isNotBlank() == true
        AlertDialog(
            onDismissRequest = { showIconSourceDialog = false; iconTargetRecord = null },
            title = { Text("圖標設定") },
            text = {
                Column {
                    if (target != null && target.note.isNotBlank()) {
                        IconSourceOption(Icons.Default.Search, "搜尋「${target.note}」圖標", tint = BRAND_PRIMARY) {
                            showIconSourceDialog = false
                            webSearchTarget = target
                            iconTargetRecord = null
                        }
                        HorizontalDivider(Modifier.padding(vertical = 4.dp),
                            color = DIVIDER_COLOR.copy(alpha = 0.5f))
                    }
                    IconSourceOption(Icons.Default.PhotoLibrary, "從相冊揀") {
                        showIconSourceDialog = false
                        pickImageLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    }
                    IconSourceOption(Icons.Default.PhotoCamera, "即時拍照") {
                        showIconSourceDialog = false
                        val hasPermission = ContextCompat.checkSelfPermission(
                            context, android.Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasPermission) {
                            try {
                                val uri = createTempImageUri(context)
                                if (uri != null) {
                                    pendingCameraUri = uri
                                    takePictureLauncher.launch(uri)
                                } else {
                                    Toast.makeText(context, "開啟相機失敗", Toast.LENGTH_SHORT).show()
                                    iconTargetRecord = null
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "開啟相機失敗：${e.message}", Toast.LENGTH_SHORT).show()
                                iconTargetRecord = null
                            }
                        } else {
                            cameraPermissionLauncher.launch(android.Manifest.permission.CAMERA)
                        }
                    }
                    IconSourceOption(Icons.Default.ContentCopy, "從其他項目選擇") {
                        showIconSourceDialog = false
                        showPickIconFromOtherDialog = true
                    }
                    IconSourceOption(Icons.Default.Link, "貼上網址") {
                        showIconSourceDialog = false; urlInput = ""; showUrlInputDialog = true
                    }
                    if (hasIcon) {
                        HorizontalDivider(Modifier.padding(vertical = 4.dp))
                        IconSourceOption(Icons.Default.Delete, "刪除圖標", tint = COLOR_EXPENSE) {
                            showIconSourceDialog = false
                            if (target != null) {
                                scope.launch {
                                    uploading = true
                                    val db = withContext(Dispatchers.IO) { Firebase.firestore }
                                    removeIconFromSameName(context, db, target.note)
                                    uploading = false
                                }
                            }
                            iconTargetRecord = null
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showIconSourceDialog = false; iconTargetRecord = null }) { Text("取消") }
            }
        )
    }

    // ★ 從其他項目選擇圖標（按名稱相似度排序）
    if (showPickIconFromOtherDialog) {
        val target = iconTargetRecord
        val currentNote = target?.note?.trim().orEmpty()
        val candidates = remember(ui.noteIconMap, currentNote) {
            ui.noteIconMap
                .filter { (name, url) ->
                    name.isNotBlank() &&
                        url.isNotBlank() &&
                        !name.equals(currentNote, ignoreCase = true)
                }
                .map { (name, url) ->
                    Triple(name, url, noteNameSimilarity(currentNote, name))
                }
                .sortedByDescending { it.third }
        }
        AlertDialog(
            onDismissRequest = {
                showPickIconFromOtherDialog = false
                iconTargetRecord = null
            },
            title = {
                Column {
                    Text("從其他項目選擇圖標")
                    if (currentNote.isNotBlank()) {
                        Text(
                            "接近「$currentNote」優先顯示",
                            fontSize = 13.sp,
                            color = TEXT_SECONDARY,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            },
            text = {
                if (candidates.isEmpty()) {
                    Text("暫時未有其他帶圖標的項目", color = TEXT_SECONDARY, fontSize = 14.sp)
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 420.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(candidates.size) { idx ->
                            val (name, url, score) = candidates[idx]
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        showPickIconFromOtherDialog = false
                                        val t = iconTargetRecord
                                        if (t != null && t.note.isNotBlank() && url.isNotBlank()) {
                                            scope.launch {
                                                uploading = true
                                                val db = withContext(Dispatchers.IO) { Firebase.firestore }
                                                applyUrlToSameName(context, db, t.note, url)
                                                uploading = false
                                            }
                                        }
                                        iconTargetRecord = null
                                    }
                                    .padding(horizontal = 8.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconView(iconUrl = url, name = name, size = 40.dp)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        name,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TEXT_PRIMARY,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    if (score >= 0.35) {
                                        Text(
                                            "名稱接近",
                                            fontSize = 11.sp,
                                            color = BRAND_PRIMARY,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                                Icon(
                                    Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = TEXT_TERTIARY,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            if (idx < candidates.lastIndex) {
                                HorizontalDivider(
                                    color = DIVIDER_COLOR.copy(alpha = 0.5f),
                                    thickness = 0.5.dp
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    showPickIconFromOtherDialog = false
                    iconTargetRecord = null
                }) { Text("取消") }
            }
        )
    }

    if (showUrlInputDialog) {
        AlertDialog(
            onDismissRequest = { showUrlInputDialog = false; urlInput = ""; iconTargetRecord = null },
            title = { Text("輸入圖片網址") },
            text = {
                Column {
                    Text("貼上 PNG / JPG / WebP 圖片連結",
                        style = MaterialTheme.typography.bodySmall, color = TEXT_SECONDARY)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = urlInput,
                        onValueChange = { urlInput = it },
                        label = { Text("URL") },
                        placeholder = { Text("https://...") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BRAND_PRIMARY,
                            unfocusedBorderColor = DIVIDER_COLOR
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val url = urlInput.trim()
                    val target = iconTargetRecord
                    val valid = url.startsWith("http://") || url.startsWith("https://")
                    if (target != null && url.isNotBlank() && valid) {
                        scope.launch {
                            uploading = true
                            val db = withContext(Dispatchers.IO) { Firebase.firestore }
                            applyUrlToSameName(context, db, target.note, url)
                            uploading = false
                        }
                    } else if (!valid) {
                        Toast.makeText(context, "網址要 http:// 或 https:// 開頭",
                            Toast.LENGTH_SHORT).show()
                    }
                    showUrlInputDialog = false; urlInput = ""; iconTargetRecord = null
                }) { Text("確定") }
            },
            dismissButton = {
                TextButton(onClick = {
                    showUrlInputDialog = false; urlInput = ""; iconTargetRecord = null
                }) { Text("取消") }
            }
        )
    }

    if (webSearchTarget != null) {
        val target = webSearchTarget!!
        var selectedImageUrl by remember { mutableStateOf<String?>(null) }
        BackHandler { webSearchTarget = null }

        Box(Modifier.fillMaxSize().zIndex(100f).background(SURFACE_BG)) {
            Column(Modifier.fillMaxSize()) {
                Surface(color = SURFACE_CARD, shadowElevation = 0.dp) {
                    Row(
                        Modifier.fillMaxWidth().height(NAV_HEIGHT + 24.dp).padding(top = 24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { webSearchTarget = null }) {
                            Icon(Icons.Default.ArrowBack, "返回", tint = TEXT_PRIMARY)
                        }
                        Text("長按圖片設定圖標", fontSize = 18.sp,
                            fontWeight = FontWeight.Bold, color = TEXT_PRIMARY)
                    }
                }

                androidx.compose.ui.viewinterop.AndroidView(
                    factory = { ctx ->
                        android.webkit.WebView(ctx).apply {
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            webViewClient = android.webkit.WebViewClient()
                            setOnTouchListener { v, event ->
                                when (event.actionMasked) {
                                    android.view.MotionEvent.ACTION_DOWN ->
                                        v.parent?.requestDisallowInterceptTouchEvent(true)
                                    android.view.MotionEvent.ACTION_UP,
                                    android.view.MotionEvent.ACTION_CANCEL ->
                                        v.parent?.requestDisallowInterceptTouchEvent(false)
                                }
                                false
                            }
                            setOnLongClickListener { v ->
                                val result = (v as android.webkit.WebView).hitTestResult
                                if (result.type == android.webkit.WebView.HitTestResult.IMAGE_TYPE ||
                                    result.type == android.webkit.WebView.HitTestResult.SRC_IMAGE_ANCHOR_TYPE) {
                                    val url = result.extra
                                    if (!url.isNullOrBlank()) selectedImageUrl = url
                                }
                                false
                            }
                            val q = Uri.encode(target.note + " icon")
                            loadUrl("https://www.google.com/search?tbm=isch&q=$q")
                        }
                    },
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
            }

            if (selectedImageUrl != null) {
                AlertDialog(
                    onDismissRequest = { selectedImageUrl = null },
                    title = { Text("使用這張圖片？", fontWeight = FontWeight.Bold) },
                    text = {
                        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("將會設為「${target.note}」的專屬圖標",
                                color = TEXT_SECONDARY, fontSize = 14.sp)
                            Spacer(Modifier.height(16.dp))
                            AsyncImage(
                                model = selectedImageUrl,
                                contentDescription = null,
                                modifier = Modifier.size(120.dp).clip(RoundedCornerShape(24.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            val url = selectedImageUrl!!
                            selectedImageUrl = null
                            webSearchTarget = null
                            scope.launch {
                                uploading = true
                                try {
                                    val bitmaps = withContext(Dispatchers.IO) {
                                        val rawBytes = if (url.startsWith("data:image")) {
                                            val base64 = url.substringAfter(",")
                                            android.util.Base64.decode(base64, android.util.Base64.DEFAULT)
                                        } else {
                                            val conn = java.net.URL(url).openConnection() as java.net.HttpURLConnection
                                            conn.setRequestProperty("User-Agent", "Mozilla/5.0")
                                            conn.connectTimeout = 10000
                                            conn.readTimeout = 10000
                                            conn.inputStream.readBytes()
                                        }
                                        val srcBitmap = BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size)
                                            ?: throw Exception("圖片解碼失敗（非圖片 / 被攔截 / 格式不支援）")
                                        val original = if (srcBitmap.width > 800 || srcBitmap.height > 800) {
                                            val scaled = scaleKeepAspectWidth(srcBitmap, 800)
                                            if (scaled !== srcBitmap) srcBitmap.recycle()
                                            scaled
                                        } else srcBitmap
                                        val processed = removeBackground(original)
                                        Pair(original, processed)
                                    }
                                    pendingImageUpload = PendingImageUpload(target, bitmaps.first, bitmaps.second)
                                } catch (e: Exception) {
                                    Toast.makeText(context, "下載失敗：${e.message ?: "未知錯誤"}",
                                        Toast.LENGTH_LONG).show()
                                    e.printStackTrace()
                                } finally {
                                    uploading = false
                                }
                            }
                        }) { Text("使用", fontWeight = FontWeight.Bold) }
                    },
                    dismissButton = {
                        TextButton(onClick = { selectedImageUrl = null }) {
                            Text("取消", color = TEXT_SECONDARY)
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                    containerColor = SURFACE_CARD
                )
            }
        }
    }

    if (pendingImageUpload != null) {
        Box(Modifier.fillMaxSize().zIndex(200f)) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.35f))
                    .pointerInput(Unit) { detectTapGestures { } }
            )
            Box(Modifier.align(Alignment.BottomCenter)) {
                ImageEffectSelectionPanel(
                    state = pendingImageUpload!!,
                    onSelect = { bitmap, forceCrop, isEnhanced ->
                        val current = pendingImageUpload
                        if (current != null) {
                            pendingImageUpload = null
                            val targetRecord = current.record
                            val origBmp = current.originalBitmap
                            val procBmp = current.processedBitmap

                            scope.launch {
                                uploading = true
                                try {
                                    val finalBmp = if (isEnhanced) applyEnhancedFilter(bitmap) else bitmap
                                    val finalBytes = compressBitmapToPngForUpload(finalBmp, forceCrop)

                                    if (finalBmp !== origBmp && finalBmp !== procBmp) finalBmp.recycle()
                                    origBmp.recycle()
                                    procBmp.recycle()

                                    val url = uploadBytesToCloudinary(finalBytes)
                                    if (url != null) {
                                        val db = Firebase.firestore
                                        applyUrlToSameName(context, db, targetRecord.note, url)
                                    } else {
                                        Toast.makeText(context, "上傳失敗,請檢查網絡", Toast.LENGTH_SHORT).show()
                                    }
                                } catch (e: Exception) {
                                    Toast.makeText(context, "處理失敗: ${e.message}", Toast.LENGTH_SHORT).show()
                                } finally {
                                    uploading = false
                                }
                            }
                        }
                    }
                )
            }
        }
    }
}
// =========================================================
//  ★ KeyboardAndFabLayer
// =========================================================
@OptIn(ExperimentalLayoutApi::class, ExperimentalComposeUiApi::class)
@Composable
private fun BoxScope.KeyboardAndFabLayer(
    showKeyboard: Boolean,
    progressProvider: () -> Float,
    keyboardAnimProgress: Animatable<Float, AnimationVector1D>,
    onKeyboardDragStart: () -> Unit = {},
    onKeyboardDismissFromDrag: (Float) -> Unit = {},
    onKeyboardSnapBackFromDrag: () -> Unit = {},
    currentPage: Int,
    filterModeOn: Boolean,
    filterSearch: TextFieldValue,
    onFilterSearchChange: (TextFieldValue) -> Unit,
    filterSearchHasFocus: Boolean,
    onFilterSearchFocusChange: (Boolean) -> Unit,
    filterSearchFocusRequester: FocusRequester,
    onFilterButtonTap: () -> Unit,
    onFabTap: () -> Unit,
    onVoiceResult: (note: String, amount: Double?) -> Unit = { _, _ -> },
    voiceLaunchToken: Int = 0,
    backdropLayer: GraphicsLayer? = null,
    filterBackdropLayer: GraphicsLayer? = null,
    backdropOriginProvider: () -> Offset = { Offset.Zero },
    backdropFrameProvider: () -> Int = { 0 },
    lightAngleOffsetProvider: () -> Float = { 0f },
    keyboardState: KeyboardState,
    onKeyboardStateChange: (KeyboardState) -> Unit,
    onKeyboardDismiss: () -> Unit,
    onKeyboardConfirm: () -> Unit,
    onKeyboardNext: () -> Unit,
    allNoteNames: List<String>,
    noteCategoryMap: Map<String, String>,
    noteIconMap: Map<String, String>,
    nameFlashTrigger: Int,
) {
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()

    // 語音完成後短暫抬高鍵盤，避開系統 Toast／結果提示
    var voiceLiftKeyboard by remember { mutableStateOf(false) }
    LaunchedEffect(voiceLiftKeyboard) {
        if (!voiceLiftKeyboard) return@LaunchedEffect
        delay(3500)
        voiceLiftKeyboard = false
    }
    LaunchedEffect(showKeyboard) {
        if (!showKeyboard) voiceLiftKeyboard = false
    }
    val wrappedOnVoiceResult: (String, Double?) -> Unit = { note, amount ->
        voiceLiftKeyboard = true
        onVoiceResult(note, amount)
    }
    val voiceLiftPad by animateDpAsState(
        targetValue = if (voiceLiftKeyboard && showKeyboard) 140.dp else 0.dp,
        animationSpec = spring(dampingRatio = 0.9f, stiffness = 280f),
        label = "voiceKbLift"
    )
    val focusManager = LocalFocusManager.current
    val imeBottomPx = WindowInsets.ime.getBottom(density)
    val imeTargetBottomPx = WindowInsets.imeAnimationTarget.getBottom(density)
    val navBottomPx = WindowInsets.navigationBars.getBottom(density)
    val imeLiftDp = with(density) { (imeBottomPx - navBottomPx).coerceAtLeast(0).toDp() }
    val imeOpen = imeLiftDp > 0.dp
    // 系統鍵盤一開始收起就會即刻變 false（唔使等鍵盤完全消失）
    val imeTargetOpen = (imeTargetBottomPx - navBottomPx) > 0
    // 73.32：IME inset 動畫進度 0..1（開：lift/target；收：lift/上次全高），
    // 橫屏數字鍵盤↔項目模式高度跟呢個比例同步郁，唔再自己 spring 一步一步
    var imeFullLiftPx by remember { mutableIntStateOf(0) }
    val imeTargetLiftPx = (imeTargetBottomPx - navBottomPx).coerceAtLeast(0)
    val imeLiftPx = (imeBottomPx - navBottomPx).coerceAtLeast(0)
    if (imeTargetLiftPx > 0) imeFullLiftPx = imeTargetLiftPx
    else if (imeLiftPx > imeFullLiftPx) imeFullLiftPx = imeLiftPx
    val imeProgress = if (imeFullLiftPx > 0)
        (imeLiftPx.toFloat() / imeFullLiftPx.toFloat()).coerceIn(0f, 1f) else 0f
    // 令搜尋框同 FAB 落到導航欄上方就自然停低，唔會先跌到貼底再瞬移彈返上嚟
    val isLandscapeWideKb = rememberIsLandscapeWide()
    // 橫屏導航喺右直欄，FAB／篩選列貼底 12dp 就夠，唔使預留底欄高度
    val restChromePad = if (isLandscapeWideKb) 12.dp else NAV_HEIGHT + NAV_BOTTOM_PADDING + 12.dp
    val bottomChromePad = (restChromePad - imeLiftDp).coerceAtLeast(8.dp)

    // 系統鍵盤一開始收起就清走焦點，避免殘留游標同拖慢消失時機
    var prevImeTargetOpen by remember { mutableStateOf(imeTargetOpen) }
    LaunchedEffect(imeTargetOpen) {
        if (prevImeTargetOpen && !imeTargetOpen && filterSearchHasFocus) {
            onFilterSearchFocusChange(false)
            focusManager.clearFocus(force = true)
        }
        prevImeTargetOpen = imeTargetOpen
    }

    // OCR 懸浮掣避讓鍵盤：由 Controller 判斷「掣本身有冇喺鍵盤區域內」
    // —— 喺先抬升（啱啱好離開鍵盤頂邊）；唔喺就唔會刻意升高
    LaunchedEffect(imeBottomPx) {
        try { ScreenReadFabController.setKeyboardLiftFromImeBottom(imeBottomPx) } catch (_: Exception) {}
    }

    // 記錄實體鍵盤實際高度，令拖曳距離 1:1 貼合手指移動
    var keyboardContainerHeightPx by remember { mutableFloatStateOf(950f) }

    // 73.93：單一 CONFLATED 通道序列化拖曳 snapTo，杜絕每幀開新 coroutine 同 settle 搶鎖閃跳
    val dragSnapChannel = remember {
        kotlinx.coroutines.channels.Channel<Float>(kotlinx.coroutines.channels.Channel.CONFLATED)
    }
    LaunchedEffect(Unit) {
        for (p in dragSnapChannel) {
            keyboardAnimProgress.snapTo(p)
        }
    }

    fun finishKeyboardDrag(velocityY: Float) {
        // 先清走尚未消費嘅舊拖曳幀，避免蓋過鬆手後嘅 animateTo
        while (dragSnapChannel.tryReceive().isSuccess) { /* drain stale drag frames */ }
        val currentP = keyboardAnimProgress.value
        val shouldDismiss = velocityY > 900f || (velocityY > -350f && currentP < 0.55f)
        if (shouldDismiss) {
            onKeyboardDismissFromDrag(velocityY)
        } else {
            onKeyboardSnapBackFromDrag()
        }
    }

    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            // 73.18：FAB／篩選成層 z30 高過導航欄模糊遮罩，永遠唔畀遮
            .zIndex(30f)
            .fillMaxWidth()
            // 橫屏避開右直欄：FAB／篩選列／鍵盤成層向左收 88dp，唔疊導航
            .padding(bottom = imeLiftDp, end = if (isLandscapeWideKb) 88.dp else 0.dp)
    ) {
        // [1] 頂部篩選器列
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                // ★ 73.24 橫屏記賬頁左欄泡泡卡佔左邊通道，篩選搜尋列
                // 起點推右避開左欄（右邊篩選／FAB 位置不變）；其他頁／直屏原樣
                .padding(
                    start = if (isLandscapeWideKb && currentPage == 0) 264.dp else 16.dp,
                    end = 16.dp, bottom = bottomChromePad
                )
                .height(56.dp)
                .graphicsLayer {
                    val p = progressProvider()
                    alpha = (1f - p * 2.5f).coerceIn(0f, 1f)
                    val s = 1f - (0.15f * p)
                    scaleX = s
                    scaleY = s
                    translationY = p * 60.dp.toPx()
                    transformOrigin = TransformOrigin(0.5f, 1f)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                if (currentPage == 0) {
                    androidx.compose.animation.AnimatedVisibility(
                        visible = filterModeOn,
                        enter = slideInHorizontally(animationSpec = tween(300, easing = FastOutSlowInEasing)) { -it } + fadeIn(tween(200)),
                        exit = slideOutHorizontally(animationSpec = tween(260, easing = FastOutSlowInEasing)) { -it } + fadeOut(tween(180))
                    ) {
                        Box(Modifier.padding(vertical = 8.dp).padding(end = 8.dp)) {
                            Surface(
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = SURFACE_CARD,
                                border = BorderStroke(0.5.dp, DIVIDER_COLOR)
                            ) {
                                Row(Modifier.fillMaxSize().padding(horizontal = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.weight(1f)) {
                                        BasicTextField(
                                            value = filterSearch,
                                            onValueChange = onFilterSearchChange,
                                            singleLine = true,
                                            textStyle = TextStyle(fontSize = 15.sp, color = TEXT_PRIMARY),
                                            cursorBrush = SolidColor(BRAND_PRIMARY),
                                            decorationBox = { inner ->
                                                Box(Modifier.fillMaxWidth(),
                                                    contentAlignment = Alignment.CenterStart) {
                                                    if (filterSearch.text.isEmpty())
                                                        Text("搜尋項目名稱…", fontSize = 15.sp,
                                                            color = TEXT_TERTIARY)
                                                    inner()
                                                }
                                            },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .focusRequester(filterSearchFocusRequester)
                                                .onFocusChanged { onFilterSearchFocusChange(it.isFocused) }
                                        )
                                    }
                                    if (filterSearch.text.isNotBlank()) {
                                        Spacer(Modifier.width(4.dp))
                                        Icon(
                                            Icons.Default.Close, "清除", tint = TEXT_SECONDARY,
                                            modifier = Modifier.size(20.dp)
                                                .clickable { onFilterSearchChange(TextFieldValue("")) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            val filterGlassConfig = DEFAULT_FAB_GLASS_CONFIG
            val filterActive = filterModeOn && currentPage == 0
            val filterInteractionSource = remember { MutableInteractionSource() }
            val filterPressed by filterInteractionSource.collectIsPressedAsState()
            val filterPressScale by animateFloatAsState(
                targetValue = if (filterPressed) filterGlassConfig.pressedScale else 1f,
                animationSpec = spring(dampingRatio = 0.56f, stiffness = 520f),
                label = "filterPressScale"
            )
            var filterBtnCenterRoot by remember { mutableStateOf<Offset?>(null) }
            // ★ 73.94：篩選掣改用同 FAB 完全一致嘅 Liquid Glass 質感（尺寸維持 44.dp 不變），
            // 用獨立 filterBackdropLayer 避免同 FAB 互相污染 renderEffect。
            Box(
                modifier = Modifier
                    // ★ 73.16 橫屏篩選掣放正 FAB 上便：同 FAB 同一垂直中線
                    // FAB 中心離右邊 20+28=48dp；篩選 44dp，右邊距要 26dp
                    // （Row end 16 + spacedBy 10 + spacer 0），下面 spacer 橫屏歸零達成
                    .offset(x = if (isLandscapeWideKb) 70.dp else 0.dp, y = if (isLandscapeWideKb) with(LocalDensity.current) { FabScrollState.hidePx.toDp() } else 0.dp) // ★ 73.35 篩選貼 FAB 左邊留 12dp 間距
                    .size(44.dp)
                    .onGloballyPositioned { c ->
                        filterBtnCenterRoot = c.positionInRoot() + Offset(c.size.width / 2f, c.size.height / 2f)
                    }
                    .graphicsLayer {
                        // 橫屏跟 FAB 一齊淡出隱藏（直屏原樣）
                        alpha = if (isLandscapeWideKb)
                            (1f - (FabScrollState.hidePx / 160f).coerceIn(0f, 1f)) else 1f
                        scaleX = filterPressScale
                        scaleY = filterPressScale
                        transformOrigin = TransformOrigin(0.5f, 0.5f)
                    }
                    .clickable(
                        interactionSource = filterInteractionSource,
                        indication = null,
                        onClick = { onFilterButtonTap() }
                    ),
                contentAlignment = Alignment.Center
            ) {
                LiquidGlassFabSurface(
                    pressed = filterPressed,
                    backdropLayer = filterBackdropLayer,
                    backdropOriginProvider = backdropOriginProvider,
                    backdropFrameProvider = backdropFrameProvider,
                    centerRootProvider = { filterBtnCenterRoot },
                    lightAngleOffsetProvider = lightAngleOffsetProvider,
                    config = filterGlassConfig,
                    baseBgColor = SURFACE_BG,
                    tintOverlayColor = if (filterActive) BRAND_PRIMARY.copy(alpha = 0.24f) else Color.Transparent,
                    modifier = Modifier.matchParentSize()
                )
                Icon(
                    Icons.Default.FilterAlt, "篩選",
                    tint = if (filterActive) BRAND_PRIMARY_DARK else filterGlassConfig.iconTint,
                    modifier = Modifier
                        .size(22.dp)
                        .drawBehind {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    0f to filterGlassConfig.iconHaloColor.copy(alpha = filterGlassConfig.iconHaloAlpha * 0.45f),
                                    1f to Color.Transparent
                                ),
                                radius = 11.dp.toPx()
                            )
                        }
                )
            }

            // 橫屏 spacer 歸零：篩選掣中線正正對齊 FAB 中線；直屏保留 60dp 原位
            Spacer(modifier = Modifier.width(60.dp))
        }

        // [2] 實體鍵盤面板層 (底層) —— 使用 Initial Pass 攔截垂直拖曳，完全跟手且不影響按鍵點擊
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .onSizeChanged { size ->
                    if (size.height > 0) {
                        keyboardContainerHeightPx = size.height.toFloat()
                    }
                }
                .pointerInput(showKeyboard, imeOpen) {
                    if (!showKeyboard || imeOpen) return@pointerInput
                    val touchSlop = viewConfiguration.touchSlop
                    val velocityTracker = androidx.compose.ui.input.pointer.util.VelocityTracker()

                    awaitPointerEventScope {
                        while (true) {
                            // 1. 等第一隻手指落下（Initial Pass 唔會被子元件食走）
                            val down = awaitFirstDown(
                                requireUnconsumed = false,
                                pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                            )
                            velocityTracker.resetTracking()
                            velocityTracker.addPosition(down.uptimeMillis, down.position)

                            var isDragging = false
                            var totalDx = 0f
                            var totalDy = 0f
                            var dragP = keyboardAnimProgress.value
                            val pointerId = down.id

                            while (true) {
                                val event = awaitPointerEvent(
                                    pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                                )
                                val change = event.changes.firstOrNull { it.id == pointerId } ?: break

                                if (!change.pressed) {
                                    // 手指離開螢幕
                                    if (isDragging) {
                                        change.consume()
                                        val vy = velocityTracker.calculateVelocity().y
                                        finishKeyboardDrag(vy)
                                    }
                                    break
                                }

                                val delta = change.position - change.previousPosition
                                velocityTracker.addPosition(change.uptimeMillis, change.position)

                                if (!isDragging) {
                                    totalDx += delta.x
                                    totalDy += delta.y

                                    // 超過 touchSlop 之後判斷方向：
                                    if (kotlin.math.abs(totalDy) > touchSlop || kotlin.math.abs(totalDx) > touchSlop) {
                                        // 明顯垂直滑動（且向下或正在收縮）→ 啟動跟手收起模式
                                        if (kotlin.math.abs(totalDy) > kotlin.math.abs(totalDx) * 1.15f &&
                                            (totalDy > 0f || keyboardAnimProgress.value < 0.99f)
                                        ) {
                                            isDragging = true
                                            onKeyboardDragStart()
                                            change.consume()

                                            val safeH = keyboardContainerHeightPx.coerceAtLeast(320f)
                                            dragP = (keyboardAnimProgress.value - (totalDy / safeH))
                                                .coerceIn(0f, 1f)
                                            dragSnapChannel.trySend(dragP)
                                        } else {
                                            // 係左右滑動（例如掃常用項目 / 類別），放行俾子元件處理，唔再攔截
                                            break
                                        }
                                    }
                                } else {
                                    // 已進入跟手拖曳模式：食走事件防止誤觸按鍵，並 1:1 序列化更新進度
                                    change.consume()
                                    val safeH = keyboardContainerHeightPx.coerceAtLeast(320f)
                                    dragP = (dragP - (delta.y / safeH)).coerceIn(0f, 1f)
                                    dragSnapChannel.trySend(dragP)
                                }
                            }
                        }
                    }
                }
        ) {
            AnimatedKeyboardLayer(
                showKeyboard = showKeyboard,
                progressProvider = progressProvider,
                keyboardState = keyboardState,
                onKeyboardStateChange = onKeyboardStateChange,
                onKeyboardDismiss = onKeyboardDismiss,
                onKeyboardConfirm = onKeyboardConfirm,
                onKeyboardNext = onKeyboardNext,
                allNoteNames = allNoteNames,
                noteCategoryMap = noteCategoryMap,
                noteIconMap = noteIconMap,
                nameFlashTrigger = nameFlashTrigger,
                imeOpen = imeOpen,
                imeProgress = imeProgress,
                imeTargetOpen = imeTargetOpen,
                extraBottomPadding = voiceLiftPad,
                fabBottomPadding = bottomChromePad,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }

        // [3] FAB 按鈕層 (頂層) — 73.93 傳穩定 restChromePad，避免 IME 收起期間 FAB relayout 抖動
        AnimatedFabLayer(
            progressProvider = progressProvider,
            bottomPadding = restChromePad,
            onFabTap = onFabTap,
            onVoiceResult = wrappedOnVoiceResult,
            voiceLaunchToken = voiceLaunchToken,
            backdropLayer = backdropLayer,
            backdropOriginProvider = backdropOriginProvider,
            backdropFrameProvider = backdropFrameProvider,
            lightAngleOffsetProvider = lightAngleOffsetProvider,
            modifier = Modifier.align(Alignment.BottomEnd)
        )

        // [4] 搜尋建議浮出層
        val filterSuggestions = remember(filterSearch.text, allNoteNames, currentPage, filterModeOn) {
            if (currentPage == 0 && filterModeOn) {
                filterNoteSuggestions(filterSearch.text, allNoteNames)
            } else {
                emptyList()
            }
        }
        val lastNonEmptySuggestions = remember { arrayOf<List<String>>(emptyList()) }
        val renderSuggestions = if (filterSuggestions.isNotEmpty()) {
            lastNonEmptySuggestions[0] = filterSuggestions
            filterSuggestions
        } else {
            lastNonEmptySuggestions[0]
        }
        val showFilterSuggestions =
            currentPage == 0 &&
                filterModeOn &&
                filterSearchHasFocus &&
                imeTargetOpen &&
                filterSuggestions.isNotEmpty()

        androidx.compose.animation.AnimatedVisibility(
            visible = showFilterSuggestions,
            enter = fadeIn(tween(180, easing = FastOutSlowInEasing)) +
                slideInVertically(tween(200, easing = FastOutSlowInEasing)) { it / 5 },
            exit = fadeOut(tween(150, easing = FastOutSlowInEasing)) +
                slideOutVertically(tween(170, easing = FastOutSlowInEasing)) { it / 5 },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = bottomChromePad + 56.dp + 4.dp)
                .zIndex(20f)
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = SURFACE_CARD,
                border = BorderStroke(0.5.dp, DIVIDER_COLOR),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 260.dp)
                    .animateContentSize(
                        animationSpec = spring(dampingRatio = 0.85f, stiffness = 350f),
                        alignment = Alignment.BottomCenter
                    )
            ) {
                BoxWithConstraints(Modifier.fillMaxWidth().padding(12.dp)) {
                    val maxChipWidth = maxWidth
                    val suggestScroll = rememberScrollState()
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(suggestScroll)
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        renderSuggestions.forEach { s ->
                            key(s) {
                                var pressed by remember { mutableStateOf(false) }
                                val iconUrl = noteIconMap[s] ?: ""
                                val chipBgColor = rememberIconMutedBgColor(iconUrl)
                                Surface(
                                    modifier = Modifier
                                        .height(44.dp)
                                        .widthIn(max = maxChipWidth)
                                        .clip(RoundedCornerShape(12.dp))
                                        .pointerInteropFilter { ev ->
                                            when (ev.actionMasked) {
                                                android.view.MotionEvent.ACTION_DOWN -> {
                                                    pressed = true
                                                    true
                                                }
                                                android.view.MotionEvent.ACTION_UP -> {
                                                    if (pressed) {
                                                        pressed = false
                                                        onFilterSearchChange(TextFieldValue(s))
                                                        onFilterSearchFocusChange(false)
                                                        focusManager.clearFocus(force = true)
                                                    }
                                                    true
                                                }
                                                android.view.MotionEvent.ACTION_CANCEL -> {
                                                    pressed = false
                                                    true
                                                }
                                                else -> true
                                            }
                                        },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (pressed) BRAND_PRIMARY_LIGHT else chipBgColor
                                ) {
                                    Row(
                                        Modifier.padding(horizontal = 10.dp).fillMaxHeight(),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        IconView(iconUrl, s, size = 18.dp)
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            s,
                                            fontSize = 13.sp,
                                            color = TEXT_PRIMARY,
                                            fontWeight = FontWeight.Medium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
@OptIn(ExperimentalFoundationApi::class)
private fun AnimatedFabLayer(
    progressProvider: () -> Float,
    bottomPadding: Dp,
    onFabTap: () -> Unit,
    onVoiceResult: (note: String, amount: Double?) -> Unit = { _, _ -> },
    voiceLaunchToken: Int = 0,
    backdropLayer: GraphicsLayer? = null,
    backdropOriginProvider: () -> Offset = { Offset.Zero },
    backdropFrameProvider: () -> Int = { 0 },
    lightAngleOffsetProvider: () -> Float = { 0f },
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    // ★ 73.17 豎屏 FAB 固定原位唔跟手隱藏，隱藏只限橫屏
    val fabLandscape = rememberIsLandscapeWide()
    val fabHidePx = 0f // ★ 73.37 橫屏下滑FAB唔消失，淨篩選掣消失

    // ★ 73.93：唔喺 composition 讀 progressProvider() 亦唔再 early return 拆樹重建，
    // 統一喺 graphicsLayer 內由單一 keyboardAnimProgress 連續插值，徹底消除拖曳閃爍
    val fabClickable by remember { derivedStateOf { progressProvider() <= 0.02f } }

    // Google 系統語音彈窗
    var statusHint by remember { mutableStateOf("") }
    var voiceBubbleVisible by remember { mutableStateOf(false) }

    val googleVoiceLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
                ?.trim()
            if (!spoken.isNullOrBlank()) {
                val (note, amount) = parseVoiceLedgerInput(spoken)
                if (note.isBlank() && (amount == null || amount <= 0.0)) {
                    statusHint = "聽唔明"
                    voiceBubbleVisible = true
                } else {
                    statusHint = buildString {
                        if (note.isNotBlank()) append(note)
                        if (amount != null) {
                            if (isNotEmpty()) append(" · ")
                            append("$")
                            append(
                                if (amount % 1.0 == 0.0) amount.toInt().toString()
                                else String.format(Locale.US, "%.2f", amount)
                                    .trimEnd('0').trimEnd('.')
                            )
                        }
                    }
                    voiceBubbleVisible = true
                    onVoiceResult(note, amount)
                }
            } else {
                statusHint = "未識別到"
                voiceBubbleVisible = true
            }
        }
    }

    fun requestVoiceInput() {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        try {
            val intent = Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                // ★ 強制清走上一次可能卡住嘅語音彈窗，確保每次長撳都彈到全新語音介面
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NO_HISTORY)
                putExtra(
                    android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )
                putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE, "zh-HK")
                putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "zh-HK")
                putExtra(android.speech.RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                putExtra(android.speech.RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
                putExtra(android.speech.RecognizerIntent.EXTRA_PROMPT, "講出項目同金額")
            }
            googleVoiceLauncher.launch(intent)
        } catch (_: Exception) {
            statusHint = "唔支援語音"
            voiceBubbleVisible = true
        }
    }

    LaunchedEffect(voiceLaunchToken) {
        if (voiceLaunchToken <= 0) return@LaunchedEffect
        // ★ 超過 3 秒視為過期（防止之前喺背景失敗，之後手動開 App 先突然彈語音）
        val reqTime = com.example.hello.voiceLaunchRequestTimeMs.value
        if (reqTime > 0L && (System.currentTimeMillis() - reqTime) > 3000L) {
            com.example.hello.voiceLaunchToken.value = 0
            return@LaunchedEffect
        }
        delay(150)
        // ★ 一定要喺 delay 之後、呼叫語音前先歸零，避免提早 cancel 咗個 Effect
        com.example.hello.voiceLaunchToken.value = 0
        requestVoiceInput()
    }

    LaunchedEffect(voiceBubbleVisible, statusHint) {
        if (voiceBubbleVisible && statusHint.isNotBlank()) {
            delay(3000)
            voiceBubbleVisible = false
        }
    }

    Row(
        modifier = modifier
            .padding(bottom = bottomPadding, end = if (fabLandscape) 16.dp else 20.dp)
            .offset(x = if (fabLandscape) 82.dp else 0.dp), // ★ 73.36 FAB中心=導航欄中心（離右50dp：88+16-82+28=50），喺導航欄下便
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End
    ) {
        androidx.compose.animation.AnimatedVisibility(
            visible = voiceBubbleVisible && statusHint.isNotBlank(),
            enter = fadeIn(tween(220)) + slideInHorizontally(tween(260)) { it / 3 },
            exit = fadeOut(tween(280)) + slideOutHorizontally(tween(280)) { it / 3 }
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xE6111827),
                shadowElevation = 6.dp,
                modifier = Modifier
                    .padding(end = 10.dp)
                    .widthIn(min = 80.dp, max = 220.dp)
            ) {
                Text(
                    text = statusHint,
                    color = Color(0xFFFDFDFD),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }
        }

        // ★ 73.92 Liquid Glass 真玻璃 FAB：按壓只做克制縮放＋高光／陰影聯動
        val fabGlassConfig = DEFAULT_FAB_GLASS_CONFIG
        val fabInteractionSource = remember { MutableInteractionSource() }
        val fabPressed by fabInteractionSource.collectIsPressedAsState()
        val fabPressScale by animateFloatAsState(
            targetValue = if (fabPressed) fabGlassConfig.pressedScale else 1f,
            animationSpec = spring(dampingRatio = 0.56f, stiffness = 520f),
            label = "fabPressScale"
        )
        LaunchedEffect(fabPressed) {
            if (fabPressed) {
                try {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                } catch (_: Exception) {
                }
            }
        }

        Box(
            modifier = Modifier
                .size(56.dp)
                .onGloballyPositioned { c ->
                    FabBoundsState.centerRootState.value = c.positionInRoot() + androidx.compose.ui.geometry.Offset(c.size.width / 2f, c.size.height / 2f)
                    FabBoundsState.sizePxState.floatValue = c.size.width.toFloat()
                }
                .graphicsLayer {
                    val p = progressProvider().coerceIn(0f, 1f)
                    // 0.00 -> 0.18 連續淡出，同 morph 圓形無縫交接（無硬切換重影）
                    val morphVis = (1f - p / 0.18f).coerceIn(0f, 1f)
                    val scrollVis = 1f - (fabHidePx / 160f).coerceIn(0f, 1f)
                    val morphScale = 1f - 0.08f * (1f - morphVis)
                    alpha = morphVis * scrollVis
                    translationY = fabHidePx + p * 8.dp.toPx()
                    scaleX = fabPressScale * morphScale
                    scaleY = fabPressScale * morphScale
                    transformOrigin = TransformOrigin(0.5f, 0.5f)
                }
                .combinedClickable(
                    enabled = fabClickable,
                    interactionSource = fabInteractionSource,
                    indication = null,
                    onClick = { onFabTap() },
                    onLongClick = { requestVoiceInput() }
                ),
            contentAlignment = Alignment.Center
        ) {
            // 層 1–2：真玻璃折射主體（API 33+ 獨立 backdropLayer）／低版本光學玻璃降級＋克制邊框同柔影
            LiquidGlassFabSurface(
                pressed = fabPressed,
                backdropLayer = backdropLayer,
                backdropOriginProvider = backdropOriginProvider,
                backdropFrameProvider = backdropFrameProvider,
                lightAngleOffsetProvider = lightAngleOffsetProvider,
                config = fabGlassConfig,
                baseBgColor = SURFACE_BG,
                modifier = Modifier.matchParentSize()
            )
            // 層 3：中央「＋」／語音 Mic 永遠獨立於最頂層，唔受折射、高光、色散、陰影影響
            androidx.compose.animation.Crossfade(
                targetState = fabPressed,
                animationSpec = tween(fabGlassConfig.iconCrossfadeMs),
                label = "fabIcon"
            ) { pressed ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        if (pressed) Icons.Default.Mic else Icons.Default.Add,
                        contentDescription = if (pressed) "語音記帳（放開手指取消）" else "新增（長按語音）",
                        tint = fabGlassConfig.iconTint,
                        modifier = Modifier
                            .size(24.dp)
                            .drawBehind {
                                // 極輕微筆畫後方襯光（唔成可見圓圈），確保深淺背景都有對比
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        0f to fabGlassConfig.iconHaloColor.copy(alpha = fabGlassConfig.iconHaloAlpha * 0.45f),
                                        1f to Color.Transparent
                                    ),
                                    radius = 12.dp.toPx()
                                )
                            }
                    )
                }
            }
        }
    }
}

@Composable
private fun AnimatedKeyboardLayer(
    showKeyboard: Boolean,
    progressProvider: () -> Float,
    keyboardState: KeyboardState,
    onKeyboardStateChange: (KeyboardState) -> Unit,
    onKeyboardDismiss: () -> Unit,
    onKeyboardConfirm: () -> Unit,
    onKeyboardNext: () -> Unit,
    allNoteNames: List<String>,
    noteCategoryMap: Map<String, String>,
    noteIconMap: Map<String, String>,
    nameFlashTrigger: Int,
    imeOpen: Boolean = false,
    imeProgress: Float = 0f,
    imeTargetOpen: Boolean = false,
    extraBottomPadding: Dp = 0.dp,
    fabBottomPadding: Dp = 0.dp,
    modifier: Modifier = Modifier
) {
    val currentP = progressProvider()
    val isActive = currentP > 0.001f || showKeyboard
    if (!isActive) return

    // 73.32 橫屏：底邊距跟 IME 進度連續變（20→8），唔好 inset 一郁就跳 12dp；直屏原樣
    val baseBottom = if (rememberIsLandscapeWide())
        (20f - 12f * imeProgress.coerceIn(0f, 1f)).dp
    else if (imeOpen) 8.dp else 20.dp

    // ===== FAB → 鍵盤 Morph =====
    // 面板本身由 FAB 圓形變出嚟：進度 0 時面板縮到正正 56.dp 圓形，
    // 圓心同 FAB 圓心完全重合、顏色同 FAB 一樣、上面有加號；
    // 進度增加，圓形脹大成鍵盤面板，顏色漸變返面板底色，加號淡出旋轉消失，
    // 鍵盤內容淡入。收起就完全反向：面板縮細、變圓、變返 FAB 顏色、加號漸變返出嚟。
    val p = currentP.coerceIn(0f, 1.05f)
    val pClamped = p.coerceIn(0f, 1f)

    // ★ 73.88 morph 根因：舊圓角公式 34+186(1-p)^3 係面板座標，面板非等比
    // scale 縮細後視覺圓角 = 公式×scale，中段得返約 30dp，成塊大長方形
    // 方角縮到尾先變圓（真機三張截圖）。改視覺尺寸計：量面板真闊高，
    // 視覺闊高由 56dp 同步收窄，視覺圓角中段 = min(視覺闊,視覺高)/2
    // （膠囊形全圓邊），p>0.65 先放鬆返 34dp，再除 scale 換面板座標。
    // 逐幀連續：圓→膠囊→圓角矩形，唔保留大矩形到最後。
    val panelDensity = LocalDensity.current
    var panelSizeDp by remember { mutableStateOf(androidx.compose.ui.geometry.Size(360f, 420f)) }
    val visualWDp = 56f + (panelSizeDp.width - 56f) * pClamped
    val visualHDp = 56f + (panelSizeDp.height - 56f) * pClamped
    val capsuleCornerDp = minOf(visualWDp, visualHDp) / 2f
    val cornerRelax = ((pClamped - 0.65f) / 0.35f).coerceIn(0f, 1f)
    val cornerVisualDp = capsuleCornerDp + (34f - capsuleCornerDp) *
        (cornerRelax * cornerRelax * (3f - 2f * cornerRelax))
    val cornerDp = (cornerVisualDp / (visualWDp / panelSizeDp.width).coerceAtLeast(0.05f))
        .coerceAtMost(600f)
    // 鍵盤內容：收細到膠囊形之前先淡走，唔塞喺縮緊形狀入面
    val contentAlpha = ((pClamped - 0.38f) / 0.34f).coerceIn(0f, 1f)
    // 73.93：morph 加號喺 p > 0.04 之後先接棒顯示／淡出，避免同 FAB 0.00..0.18 疊成雙影閃爍
    val plusAlpha = ((1f - pClamped / 0.40f) * (pClamped / 0.10f).coerceIn(0f, 1f)).coerceIn(0f, 1f)

    // FAB 圓心相對面板底邊／右邊嘅距離（dp）：
    // FAB 右邊距 20.dp、直徑 56.dp；面板右邊距 16.dp、底邊距 baseBottom+extra
    val fabCenterFromPanelRightDp = if (rememberIsLandscapeWide()) -54f else 20f + 28f - 16f // ★ 73.36 橫屏FAB中心離右50dp、面板右邊離右104dp，中心喺面板右邊外54dp，縮放目標對準實際FAB
    val fabCenterFromPanelBottomDp =
        fabBottomPadding.value + 28f - (baseBottom + extraBottomPadding).value

    val isLandscapeWidePanel = rememberIsLandscapeWide()
    var panelPosRoot by remember { mutableStateOf<androidx.compose.ui.geometry.Offset?>(null) }
    var outerPosRoot by remember { mutableStateOf<androidx.compose.ui.geometry.Offset?>(null) }
    val panelMaxHeight = (LocalConfiguration.current.screenHeightDp - 20).coerceAtLeast(120).dp
    Box(modifier = modifier.fillMaxWidth().onGloballyPositioned { outerPosRoot = it.positionInRoot() }) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .then(if (isLandscapeWidePanel) Modifier.widthIn(max = 600.dp) else Modifier)
                .fillMaxWidth()
                .padding(
                    bottom = baseBottom + extraBottomPadding,
                    end = 16.dp,
                    start = 16.dp
                )
                .onGloballyPositioned { panelPosRoot = it.positionInRoot() }
                .onSizeChanged {
                    if (it.width > 0) panelSizeDp = androidx.compose.ui.geometry.Size(
                        with(panelDensity) { it.width.toDp().value },
                        with(panelDensity) { it.height.toDp().value }
                    )
                }
                .graphicsLayer {
                    val w = size.width
                    val h = size.height
                    if (w > 0f && h > 0f) {
                        // 變形原點 = FAB 圓心喺面板座標入面嘅位置，成個動畫圓心唔郁
                        // ★ 73.37 用FAB實際量度中心（root座標）計原點，橫屏中心喺面板外都唔clamp
                        val fabC = FabBoundsState.centerRootState.value
                        val pPos = panelPosRoot
                        val oxPxM = if (fabC != null && pPos != null) fabC.x - pPos.x else w - fabCenterFromPanelRightDp.dp.toPx()
                        val oyPxM = if (fabC != null && pPos != null) fabC.y - pPos.y else h - fabCenterFromPanelBottomDp.dp.toPx()
                        val ox = oxPxM / w
                        val oy = oyPxM / h
                        transformOrigin = TransformOrigin(ox, oy)

                        // 非等比縮放：起點闊高都正正係 FAB 嘅 56.dp
                        val fabPx = FabBoundsState.sizePxState.floatValue.takeIf { it > 0f } ?: 56.dp.toPx()
                        scaleX = androidx.compose.ui.util.lerp(fabPx / w, 1f, p)
                        scaleY = androidx.compose.ui.util.lerp(fabPx / h, 1f, p)
                        // 縮放後矩形中心唔等於變形原點，要平移補返，
                        // 令縮到最細嗰陣圓心正正同 FAB 圓心重合，唔再閃去最終位置
                        val oxPx = oxPxM
                        val oyPx = oyPxM
                        val scaledCenterX = oxPx + (w / 2f - oxPx) * scaleX
                        val scaledCenterY = oyPx + (h / 2f - oyPx) * scaleY
                        translationX = (oxPx - scaledCenterX) * (1f - pClamped)
                        translationY = (oyPx - scaledCenterY) * (1f - pClamped)
                    }
                    shape = RoundedCornerShape(cornerDp.dp)
                    clip = true
                }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    // 單一柔和陰影，展開途中隨進度加深
                    .shadow(
                        elevation = (pClamped * 14f).dp, // ★ 73.91 縮到 FAB 大細時零陰影，唔出八角影
                        shape = RoundedCornerShape(cornerDp.dp), // ★ 73.88 陰影跟形狀，唔好方角影
                        clip = false,
                        ambientColor = Color.Black.copy(alpha = 0.10f),
                        spotColor = Color.Black.copy(alpha = 0.16f)
                    )
                    .graphicsLayer {
                        alpha = contentAlpha
                    }
            ) {
                LedgerKeyboardPanel(
                    state = keyboardState,
                    onStateChange = onKeyboardStateChange,
                    onDismiss = onKeyboardDismiss,
                    onConfirm = onKeyboardConfirm,
                    onNext = onKeyboardNext,
                    allNoteNames = allNoteNames,
                    noteCategoryMap = noteCategoryMap,
                    noteIconMap = noteIconMap,
                    nameFlashTrigger = nameFlashTrigger,
                    showKeyboard = showKeyboard,
                    imeOpen = imeOpen,
                    imeProgress = imeProgress,
                    imeTargetOpen = imeTargetOpen,
                    modifier = Modifier.fillMaxWidth()
                        .then(if (isLandscapeWidePanel) Modifier.heightIn(max = panelMaxHeight) else Modifier)
                )
            }

            // ★ 73.91 morph 白色覆蓋層全拆：嗰層 matchParentSize 白漸層
            // 被面板 RoundedCornerShape(cornerDp) clip 再非等比 scale，
            // 圓角 x/y 縮放唔同就變成白色八角形（73.90 真機截圖 FAB 入面
            // 嗰嚿）。起點形狀靠面板本身膠囊圓角，唔再疊任何顏色層。
        }

        // 加號：固定喺 FAB 圓心位置，唔跟面板縮放，淡出旋轉消失／收起時漸變返嚟
        if (plusAlpha > 0.001f) {
            Icon(
                Icons.Default.Add,
                contentDescription = null,
                tint = DEFAULT_FAB_GLASS_CONFIG.iconTint,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset {
                        val fabC = FabBoundsState.centerRootState.value
                        val pPos = outerPosRoot
                        if (fabC != null && pPos != null) androidx.compose.ui.unit.IntOffset(
                            (fabC.x - pPos.x - 12.dp.toPx()).toInt(),
                            (fabC.y - pPos.y - 12.dp.toPx()).toInt()
                        ) else androidx.compose.ui.unit.IntOffset(0, 0)
                    }
                    .size(24.dp)
                    .graphicsLayer {
                        alpha = plusAlpha
                        val s = 1f - 0.25f * pClamped
                        scaleX = s
                        scaleY = s
                    }
            )
        }
    }
}

// =========================================================
//  ★ FloatingNavBar（★ 支援 4 Tab 自適應寬度）
// =========================================================
@Composable
fun FloatingNavBar(
    items: List<NavItem>,
    selectedIndex: Int,
    onIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // ★ 4 個 Tab 用 80dp，3 個或以下維持 96dp，令膠囊永遠貼合內容
    val tabWidthDp: Dp = if (items.size >= 4) 80.dp else NAV_TAB_WIDTH
    val density = LocalDensity.current
    val tabWidthPx = with(density) { tabWidthDp.toPx() }
    val maxOffset = tabWidthPx * items.size - tabWidthPx
    val vc = LocalViewConfiguration.current
    val latestSel by rememberUpdatedState(selectedIndex)
    val latestOnChange by rememberUpdatedState(onIndexChange)
    val latestSize by rememberUpdatedState(items.size)
    var bubbleOffset by remember { mutableFloatStateOf(selectedIndex * tabWidthPx) }
    var isDragging by remember { mutableStateOf(false) }
    // ★ Liquid Glass：㩒住狀態 + 手指喺藥丸入面嘅相對位置（-1 左 .. 1 右），高光跟手指走
    var isPressed by remember { mutableStateOf(false) }
    var fingerNormX by remember { mutableFloatStateOf(0f) }
    // ★ 導航欄果凍變形：拖膠囊方向同距離驅動，-1（左）..1（右），封頂細量
    var dragStartOffset by remember { mutableFloatStateOf(selectedIndex * tabWidthPx) }
    var stretchTarget by remember { mutableFloatStateOf(0f) }
    val barStretch by animateFloatAsState(
        targetValue = stretchTarget,
        animationSpec = if (isDragging) snap() else spring(dampingRatio = 0.55f, stiffness = 380f),
        label = "navBarStretch"
    )
    // ★ 上下拖拉高：底邊固定、頂邊向上伸，係欄本身高度變高，唔係成條浮移。
    // 向上最多高 14dp、向下最多矮 6dp，tanh 阻尼拉得越遠阻力越大；
    // 跟手 snap 零 delay，放手 spring 彈返原本高度。
    var pullExtraTargetPx by remember { mutableFloatStateOf(0f) }
    var isPullingVertical by remember { mutableStateOf(false) }
    val barExtraPx by animateFloatAsState(
        targetValue = pullExtraTargetPx,
        animationSpec = if (isPullingVertical) snap()
            else spring(dampingRatio = 0.45f, stiffness = 360f),
        label = "navBarPullHeight"
    )

    LaunchedEffect(selectedIndex) { if (!isDragging) bubbleOffset = selectedIndex * tabWidthPx }
    val animatedOffset by animateFloatAsState(
        bubbleOffset,
        // 拖動唔死跟：硬 spring 少少滯後拉伸；放手吸附照舊無彈跳
        if (isDragging) spring(stiffness = 900f, dampingRatio = 0.9f)
        else spring(
            stiffness = Spring.StiffnessMediumLow,
            dampingRatio = Spring.DampingRatioNoBouncy
        ),
        label = "bubble"
    )
    // ★ Liquid Glass 擠壓進度：低阻尼 spring，㩒住 overshoot 脹多啲，
    // 鬆手 undershoot 縮細過原狀再彈返（彈兩下）。公式喺 LiquidGlassMath。
    val pressProgress by animateFloatAsState(
        targetValue = if (isPressed || isDragging) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 420f),
        label = "navPillPress"
    )
    // ★ 㩒落嗰下先 squash 壓扁（-1），跟住彈返 0，之後先脹出嚟
    val squash = remember { Animatable(0f) }
    LaunchedEffect(isPressed) {
        if (isPressed) {
            squash.snapTo(0f)
            squash.animateTo(-1f, tween(durationMillis = 55))
            squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
        } else {
            squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
        }
    }
    // ★ 層次模型（z 序寫死，唔靠宣告次序估）：
    // z0 條欄玻璃背景（唔郁，之前真機話基本上完美）
    // z1 icon/文字行，錄入 layer 畀藥丸折射，同時正常畫一次
    // z2 藥丸：唔透明底遮住 z1 原 icon（唔重影）+ 折射副本 + 高光
    // z3 觸控層最上，藥丸/icon 本身唔接觸控
    val navContentLayer = rememberGraphicsLayer()
    val navLensLayer = rememberGraphicsLayer()
    // Android 13+ 先有 RuntimeShader；舊機 lensShader=null，行 fallback：
    // 藥丸照 squash/脹出/高光/陰影，只係底下 icon 唔彎曲，唔 crash。
    val lensShader = remember {
        if (Build.VERSION.SDK_INT >= 33) {
            android.graphics.RuntimeShader(NAV_LENS_AGSL)
        } else null
    }
    val pillInnerWidthPx = tabWidthPx - with(density) { 8.dp.toPx() }
    val pillInnerHeightPx = with(density) { (NAV_HEIGHT - 8.dp).toPx() }
    val pillShape = RoundedCornerShape((NAV_HEIGHT - 8.dp) / 2)

    Box(
        modifier = modifier
            .width(tabWidthDp * items.size)
            .height(NAV_HEIGHT)
            .graphicsLayer {
                // 拉邊邊就向邊邊伸：原點移去相反邊，scaleX 少少拉肥、scaleY 少少壓扁、成條少少移位
                val a = abs(barStretch)
                scaleX = 1f + 0.025f * a
                scaleY = 1f - 0.012f * a
                translationX = barStretch * 6.dp.toPx()
                transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0.5f - 0.5f * barStretch, 0.5f)
            }
            // 玻璃膠囊背景：底邊固定，頂邊跟 barExtraPx 向上伸（高度變高）；
            // 用 drawBehind 畫出 layout 頂以上，layout 本身唔郁，觸控座標穩定。
            .drawBehind {
                val extra = barExtraPx
                val topLeft = Offset(0f, -extra)
                val bgSize = androidx.compose.ui.geometry.Size(size.width, size.height + extra)
                val corner = CornerRadius((NAV_HEIGHT / 2).toPx(), (NAV_HEIGHT / 2).toPx())
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        listOf(Color.White.copy(alpha = 0.62f), Color.White.copy(alpha = 0.38f)),
                        startY = -extra, endY = size.height
                    ),
                    topLeft = topLeft, size = bgSize, cornerRadius = corner
                )
                val strokePx = 1.dp.toPx()
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.85f),
                    topLeft = Offset(topLeft.x + strokePx / 2f, topLeft.y + strokePx / 2f),
                    size = androidx.compose.ui.geometry.Size(
                        bgSize.width - strokePx, bgSize.height - strokePx
                    ),
                    cornerRadius = corner, style = Stroke(strokePx)
                )
            }
    ) {
        // z1：icon/文字行。錄兩份 layer：一份正常畫，一份畀藥丸折射
        // （唔可以同一 layer 又 plain 畫又加 renderEffect，會互相污染）。
        Row(
            Modifier.fillMaxSize()
                .offset { IntOffset(0, -(barExtraPx / 2f).roundToInt()) }
                .drawWithContent {
                navContentLayer.record { this@drawWithContent.drawContent() }
                navLensLayer.record { this@drawWithContent.drawContent() }
                drawLayer(navContentLayer)
            }
        ) {
            items.forEachIndexed { idx, item ->
                val sel = idx == selectedIndex
                val tint = if (sel) BRAND_PRIMARY_DARK else Color(0xFF636366)
                Box(Modifier.width(tabWidthDp).fillMaxHeight(),
                    contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // icon 上、文字下，置中對齊
                        val iconSize = 18.dp
                        val gap = 1.dp
                        val fontSize = 11.sp
                        Icon(item.icon, item.label, tint = tint,
                            modifier = Modifier.size(iconSize))
                        Spacer(Modifier.height(gap))
                        Text(item.label, fontSize = fontSize,
                            fontWeight = if (sel) FontWeight.SemiBold else FontWeight.Medium,
                            color = tint)
                    }
                }
            }
        }
        // z2：Liquid Glass 藥丸。脹高溢出條欄上下，唔 clip 邊；
        // 底唔透明遮住原 icon，折射副本喺上面，icon 唔會俾蒙住亦唔重影。
        val press = pressProgress
        Box(
            Modifier
                .offset { IntOffset(animatedOffset.roundToInt(), -barExtraPx.roundToInt()) }
                .width(tabWidthDp)
                .height(NAV_HEIGHT + with(density) { barExtraPx.toDp() })
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .graphicsLayer {
                    scaleX = LiquidGlassMath.pillScaleX(press, squash.value)
                    scaleY = LiquidGlassMath.pillScaleY(press, squash.value)
                }
                .shadow(
                    LiquidGlassMath.pillShadowDp(press).dp,
                    pillShape, clip = false
                )
        ) {
            Box(
                Modifier.fillMaxSize()
                    .clip(pillShape)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.White.copy(alpha = 0.96f), Color.White.copy(alpha = 0.88f))
                        )
                    )
                    .drawWithContent {
                        drawContent()
                        // 折射副本：layer 係成行 icon，平移對返藥丸位置零偏離，
                        // shader 再將取樣點向中心拉（邊緣拉多、中心拉少）。
                        // ★ shader coord 係 layer 座標，中心必須傳藥丸而家
                        // 位置嘅中心（animatedOffset+pad+一半），唔可以寫死
                        // 藥丸尺寸一半，否則右邊 tab 透鏡向第一格拉移晒位。
                        val strength = press.coerceIn(0f, 1.2f)
                        // withTransform lambda 冇 Density receiver，dp 要喺外面轉 px
                        val pillPadPx = 4.dp.toPx()
                        if (lensShader != null && strength > 0.01f) {
                            lensShader.setFloatUniform("size", pillInnerWidthPx, pillInnerHeightPx + barExtraPx)
                            lensShader.setFloatUniform(
                                "center",
                                LiquidGlassMath.lensCenterX(animatedOffset, pillPadPx, pillInnerWidthPx),
                                LiquidGlassMath.lensCenterY(pillPadPx, pillInnerHeightPx)
                            )
                            lensShader.setFloatUniform("strength", strength)
                            lensShader.setFloatUniform("fingerX", fingerNormX)
                            navLensLayer.renderEffect =
                                android.graphics.RenderEffect.createRuntimeShaderEffect(
                                    lensShader, "content"
                                ).asComposeRenderEffect()
                        } else {
                            navLensLayer.renderEffect = null
                        }
                        withTransform({
                            translate(
                                -(animatedOffset + pillPadPx),
                                barExtraPx / 2f - pillPadPx
                            )
                        }) {
                            drawLayer(navLensLayer)
                        }
                    }
            )
            // specular 高光：頂邊跟手指位置嘅光暈，㩒住變光；底邊反光
            Box(
                Modifier.fillMaxSize().clip(pillShape).background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = (0.10f + 0.32f * press).coerceIn(0f, 0.55f)),
                            Color.Transparent
                        ),
                        center = Offset(
                            (fingerNormX * 0.5f + 0.5f) * pillInnerWidthPx,
                            0f
                        ),
                        radius = pillInnerWidthPx * 0.75f
                    )
                )
            )
            Box(
                Modifier.fillMaxSize().clip(pillShape)
                    .background(
                        Brush.verticalGradient(
                            0f to Color.White.copy(alpha = (0.18f - 0.06f * press).coerceIn(0.05f, 0.25f)),
                            0.45f to Color.Transparent,
                            1f to Color.White.copy(alpha = (0.04f + 0.14f * press).coerceIn(0f, 0.25f))
                        )
                    )
                    .border(
                        (1f + 0.5f * press.coerceIn(0f, 1f)).dp,
                        Color.White.copy(alpha = (0.85f + 0.15f * press).coerceIn(0f, 1f)),
                        pillShape
                    )
            )
        }
        // z3：觸控層。㩒同一個 tab 照舊通知（記帳頁滾到頂），
        // 拖動切 tab、放手吸附照舊，另加 isPressed/fingerNormX 驅動液體效果。
        Box(Modifier.fillMaxSize().pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    val downX = down.position.x
                    val pid = down.id
                    isPressed = true
                    // ★ 㩒落第一下（單擊／長㩒都一樣）膠囊即刻移去㩒嗰格，
                    // 唔等放手、唔等長㩒判定：就算膠囊仲喺舊格脹縮緊，
                    // 目標即刻轉去新格，脹縮跟住移動中嘅膠囊，唔會停喺舊格做完先郁。
                    val downIndex = (downX / tabWidthPx).toInt().coerceIn(0, latestSize - 1)
                    bubbleOffset = downIndex * tabWidthPx
                    // 唔同格㩒落即通知切頁；同格唔喺㩒落通知，
                    // 免拖走膠囊之前先觸發記帳頁滾到頂，同格通知留返放手。
                    val notifiedOnDown = downIndex != latestSel
                    if (notifiedOnDown) latestOnChange(downIndex)
                    fingerNormX = ((downX - (downIndex * tabWidthPx + tabWidthPx / 2f)) /
                        (tabWidthPx / 2f)).coerceIn(-1f, 1f)
                    var dx = 0f; var dy = 0f; var dragged = false
                    while (true) {
                        val e = awaitPointerEvent()
                        val c = e.changes.firstOrNull { it.id == pid }
                        if (c == null || !c.pressed) {
                            if (!dragged) {
                                val i = (downX / tabWidthPx).toInt().coerceIn(0, latestSize - 1)
                                // 再撳同一個 Tab 都要通知（記帳頁用嚟滾到頂）；
                                // 唔同格㩒落嗰下已經通知咗，放手唔好重複通知。
                                if (!notifiedOnDown) latestOnChange(i)
                                bubbleOffset = i * tabWidthPx
                            } else {
                                val i = (bubbleOffset / tabWidthPx).roundToInt().coerceIn(0, latestSize - 1)
                                bubbleOffset = i * tabWidthPx
                                if (i != latestSel) latestOnChange(i)
                            }
                            stretchTarget = 0f
                            pullExtraTargetPx = 0f
                            isPullingVertical = false
                            isDragging = false
                            isPressed = false
                            break
                        }
                        fingerNormX = ((c.position.x - (animatedOffset + tabWidthPx / 2f)) /
                            (tabWidthPx / 2f)).coerceIn(-1f, 1f)
                        val d = c.positionChange().x; dx += d
                        dy += c.positionChange().y
                        // 上下拖：手指離開條欄範圍都照跟（pointer 仲追蹤緊），
                        // 高度跟手變、tanh 阻尼封頂；純上下拖唔觸發切頁/滾頂。
                        if (abs(dy) > vc.touchSlop) {
                            if (!isPullingVertical) { isPullingVertical = true; dragged = true }
                            val rawUpPx = -dy
                            pullExtraTargetPx = if (rawUpPx >= 0f) {
                                with(density) { 14.dp.toPx() } *
                                    tanh(rawUpPx / with(density) { 70.dp.toPx() })
                            } else {
                                -with(density) { 6.dp.toPx() } *
                                    tanh(-rawUpPx / with(density) { 50.dp.toPx() })
                            }
                            c.consume()
                        }
                        if (!dragged && abs(dx) > vc.touchSlop) {
                            dragged = true; isDragging = true; dragStartOffset = bubbleOffset
                        }
                        if (isDragging) {
                            bubbleOffset = (bubbleOffset + d).coerceIn(0f, maxOffset)
                            stretchTarget = ((bubbleOffset - dragStartOffset) / (tabWidthPx * 1.5f)).coerceIn(-1f, 1f)
                            c.consume()
                            val i = (bubbleOffset / tabWidthPx).roundToInt().coerceIn(0, latestSize - 1)
                            if (i != latestSel) latestOnChange(i)
                        }
                    }
                }
            }
        })
    }
}

// Liquid Glass 折射 shader（AGSL，Android 13+）。
// 取樣點向中心拉：k = strength*0.16*(0.35+0.65*r2)，同 LiquidGlassMath.lensPull 一致，
// 中心拉少、邊緣拉多 = 非均勻透鏡放大；RGB 取樣差極輕微色散；
// rim 高光頂邊最光、跟手指位置，㩒住變光。
private const val NAV_LENS_AGSL = """
uniform shader content;
uniform float2 size;
uniform float2 center;
uniform float strength;
uniform float fingerX;
half4 main(float2 coord) {
    // coord 係成行 layer 座標，center 係藥丸而家位置嘅中心（layer 座標），
    // size 只係藥丸尺寸，用嚟正規化距離。中心點取樣映射返中心，零偏離。
    float2 c = center;
    float2 d = (coord - c) / (size * 0.5);
    float r2 = clamp(dot(d, d), 0.0, 1.0);
    float k = strength * 0.16 * (0.35 + 0.65 * r2);
    float ca = strength * 0.006 * r2;
    half4 col;
    col.r = content.eval(c + (coord - c) * (1.0 - k - ca)).r;
    col.g = content.eval(c + (coord - c) * (1.0 - k)).g;
    col.b = content.eval(c + (coord - c) * (1.0 - k + ca)).b;
    col.a = content.eval(c + (coord - c) * (1.0 - k)).a;
    float rim = smoothstep(0.70, 1.0, sqrt(r2));
    float topLight = clamp(-d.y, 0.0, 1.0);
    float fingerLight = clamp(1.0 - abs(d.x - fingerX), 0.0, 1.0);
    float spec = rim * (0.06 + 0.30 * strength) * (0.40 + 0.60 * topLight) * (0.60 + 0.40 * fingerLight);
    col.rgb += half3(spec);
    col.a = max(col.a, half(spec));
    return col;
}
"""

// =========================================================
//  ★ NotificationAccessGuide
// =========================================================
@Composable
fun NotificationAccessGuide(context: Context) {
    var isGranted by remember { mutableStateOf<Boolean?>(null) }
    var showPantanalHint by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        isGranted = withContext(Dispatchers.IO) {
            NotificationManagerCompat
                .getEnabledListenerPackages(context)
                .contains(context.packageName)
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                scope.launch {
                    isGranted = withContext(Dispatchers.IO) {
                        NotificationManagerCompat
                            .getEnabledListenerPackages(context)
                            .contains(context.packageName)
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(showPantanalHint) {
        if (showPantanalHint) {
            Toast.makeText(context, "提示：如需使用流体云體驗，請確保在系統設定開啟「泛在服務」", Toast.LENGTH_LONG).show()
            showPantanalHint = false
        }
    }

    if (isGranted == false) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable {
                    try {
                        context.startActivity(
                            Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
                        )
                        if (OppoFluidCloudBridge.isPantanalSupported(context) &&
                            !OppoFluidCloudBridge.hasPantanalPermission(context)) {
                            showPantanalHint = true
                        }
                    } catch (_: Exception) { }
                },
            shape = RoundedCornerShape(12.dp),
            color = SURFACE_CARD,
            border = BorderStroke(0.5.dp, DIVIDER_COLOR)
        ) {
            Row(
                Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.NotificationsActive, contentDescription = "開啟通知", tint = BRAND_PRIMARY)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("開啟自動記賬功能",
                        fontWeight = FontWeight.Bold, fontSize = 14.sp,
                        color = BRAND_PRIMARY_DARK)
                    Text("點擊前往授權讀取通知，自動捕捉易乘碼消費",
                        fontSize = 12.sp, color = TEXT_SECONDARY)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TEXT_TERTIARY)
            }
        }
    }
}
fun formatTimeMin(min: Int): String {
    val h = min / 60
    val m = min % 60
    return "${pad2(h)}:${pad2(m)}"
}

private data class DayStat(val income: Double, val expense: Double, val isGroupDeleting: Boolean)

/** 置頂 Header 狀態快照：同一個 derived 一次過計晒，唔分開讀避免慢一拍。 */
private data class PinnedHeaderState(
    val key: String,
    val index: Int,
    val pushPx: Float,
    val pinRootY: Float,
    val nextHeaderRootY: Float?
)

@Composable
private fun TopModeCardSwapContainer(
    filterMode: Boolean,
    modeHeightProgressProvider: () -> Float,
    modifier: Modifier = Modifier,
    quickInputCard: @Composable () -> Unit,
    filterDeckCard: @Composable () -> Unit
) {
    val enterEasing = remember {
        androidx.compose.animation.core.CubicBezierEasing(0.12f, 0.88f, 0.22f, 1f)
    }

    var settledMode by remember { mutableStateOf(filterMode) }
    var leavingMode by remember { mutableStateOf<Boolean?>(null) }
    val swapProgress = remember { Animatable(1f) }

    // Frame 0 防閃：filterMode 剛變更、LaunchedEffect 未跑前已鎖定由 0f 開始
    val isPendingStart = filterMode != settledMode
    val effectiveLeavingMode: Boolean? = if (isPendingStart) settledMode else leavingMode
    val isSwapping = isPendingStart || effectiveLeavingMode != null

    val showQuickSlot = !filterMode || effectiveLeavingMode == false
    val showFilterSlot = filterMode || effectiveLeavingMode == true

    val splitPoint = 0.44f
    val currentHeightRef = remember { IntArray(1) { -1 } }
    val swapStartHeightRef = remember { IntArray(1) { -1 } }
    val swapStartProgressRef = remember { FloatArray(1) { if (filterMode) 1f else 0f } }

    LaunchedEffect(filterMode) {
        if (filterMode == settledMode && leavingMode == null) return@LaunchedEffect
        val prevMode = settledMode
        leavingMode = prevMode
        swapProgress.snapTo(0f)
        settledMode = filterMode
        swapProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 360,
                easing = androidx.compose.animation.core.LinearEasing
            )
        )
        leavingMode = null
    }

    androidx.compose.ui.layout.Layout(
        content = {
            // Slot 0 固定放快速輸入卡片
            Box(Modifier.fillMaxWidth()) {
                if (showQuickSlot) quickInputCard()
            }
            // Slot 1 固定放篩選卡片
            Box(Modifier.fillMaxWidth()) {
                if (showFilterSlot) filterDeckCard()
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .then(if (isSwapping) Modifier.clipToBounds() else Modifier)
    ) { measurables, constraints ->
        val loose = constraints.copy(minHeight = 0)
        val quickP = measurables[0].measure(loose)
        val filterP = measurables[1].measure(loose)

        val activeP = if (filterMode) filterP else quickP
        val leavingP = if (isSwapping) {
            if (filterMode) quickP else filterP
        } else {
            null
        }

        val toH = activeP.height
        var swapHp = 1f
        val containerH = if (!isSwapping) {
            toH
        } else {
            val curP = modeHeightProgressProvider().coerceIn(0f, 1f)
            val targetP = if (filterMode) 1f else 0f
            val fromH = if (isPendingStart) {
                val startH = currentHeightRef[0].takeIf { it >= 0 } ?: (leavingP?.height ?: toH)
                swapStartHeightRef[0] = startH
                swapStartProgressRef[0] = curP
                startH
            } else {
                swapStartHeightRef[0].takeIf { it >= 0 } ?: (leavingP?.height ?: toH)
            }
            val startP = swapStartProgressRef[0]
            val span = targetP - startP
            // 同 7 日支出 Bar 共用同一條進度曲線，完全同幀對沖高度差
            val hp = if (isPendingStart) {
                0f
            } else if (kotlin.math.abs(span) < 0.001f) {
                1f
            } else {
                ((curP - startP) / span).coerceIn(0f, 1f)
            }
            swapHp = hp
            (fromH + (toH - fromH) * hp).roundToInt().coerceAtLeast(0)
        }
        currentHeightRef[0] = containerH

        val gapPx = 14.dp.roundToPx()
        val width = constraints.maxWidth

        layout(width, containerH) {
            // 輸送帶式切換，方向跟切換方向：記賬→篩選向上行，篩選→記賬向下行，
            // 唔好永遠向上。進度同 7 日支出區共用同一條 modeHeightProgress 曲線
            val dir = if (filterMode) -1f else 1f
            val travel = ((leavingP?.height ?: toH) + gapPx).toFloat()
            if (leavingP != null && isSwapping) {
                leavingP.placeRelativeWithLayer(0, 0) {
                    translationY = dir * swapHp * travel
                    alpha = 1f
                }
            }
            activeP.placeRelativeWithLayer(0, 0) {
                translationY = if (!isSwapping) 0f else -dir * (1f - swapHp) * travel
                alpha = 1f
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
fun LedgerContent(
    isFirstShow: Boolean = false,
    loading: Boolean,
    filtered: List<Record>,
    groupedByDate: List<Pair<String, List<Record>>>,
    topNotes: List<Pair<String, Int>>,
    noteIconMap: Map<String, String>,
    noteCategoryMap: Map<String, String>,
    noteUsageCount: Map<String, Int> = emptyMap(),
    hasIncome: Boolean,
    hasExpense: Boolean,
    totalIncome: Double,
    totalExpense: Double,
    filterMode: Boolean,
    filterCategory: String?,
    onFilterCategoryChange: (String?) -> Unit,
    filterMonth: String?,
    onFilterMonthChange: (String?) -> Unit,
    filterStartTimeMin: Int,
    filterEndTimeMin: Int,
    onFilterTimeRangeChange: (Int, Int) -> Unit,
    availableMonths: List<String>,
    visibleCategories: List<String>,
    expandedId: String?,
    onExpandChange: (String?) -> Unit,
    isExactNoteFilter: Boolean,
    onQuickInputClick: (String) -> Unit,
    onCopyClick: (Record) -> Unit,
    onEditClick: (Record) -> Unit,
    onDeleteClick: (Record) -> Unit,
    onChangeIconClick: (Record) -> Unit,
    onFilterByName: (String) -> Unit,
    showKeyboard: Boolean,
    keyboardEditingRecord: Boolean = false,
    showFuture: Boolean,
    onShowFutureChange: (Boolean) -> Unit,
    onRefresh: () -> Unit = {},
    scrollToTopTrigger: Int,
    justAddedIds: Set<String>,
    deletingIds: Set<String>,
    afterSaveHint: AfterSaveHint?,
    afterSaveHintVisible: Boolean,
    keyboardProgressProvider: () -> Float,
    weeklyExpenses: List<WeeklyExpenseDay> = emptyList(),
    shouldPlayWeeklyIntro: Boolean = false,
    onWeeklyIntroFinished: () -> Unit = {},
    hiddenQuickNotes: Set<String> = emptySet(),
    onHideNote: (String) -> Unit = {},
    onUnhideNote: (String) -> Unit = {},
    quickInputScrollToFirstTrigger: Int = 0,
    /** 由其他頁 FAB 返嚟：首幀由隱藏狀態開始滑入 */
    headerEnterFromHidden: Boolean = false,
    onHeaderEnterConsumed: () -> Unit = {},
    /** 73.1：頁頂 inset（還款吧出現時 0，貼住吧底；收埋時狀態欄高） */
    topInsetDp: androidx.compose.ui.unit.Dp = 0.dp,
) {
    val listState = rememberLazyListState()
    // 進入篩選前記低記帳列表位置；退出篩選後還原，唔好碌返最頂。
    var savedLedgerScroll by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    var animateTopStats by remember { mutableStateOf(false) }
    LaunchedEffect(loading) {
        if (!loading) {
            delay(800)
            animateTopStats = true
        }
    }

    val density = LocalDensity.current
    // ★ 73.24 橫屏記賬頁：頂部三個資訊搬去左欄三粒泡泡卡，右欄收窄靠右；
    // 直屏完全唔郁（下面所有橫屏分支都以呢個旗標閘住）
    val isLandscapeLedger = rememberIsLandscapeWide()
    // ★ 跟手：收起總距離 = 快速輸入區實際完整高度 + 兩處間距收窄量（8→3dp ×2），
    // 令高度減少量同手指滑動距離 1:1。未量度到之前用 120dp 兜底。
    var quickInputFullHeightPx by remember { mutableFloatStateOf(with(density) { 72.dp.toPx() }) }
    val maxCollapsePx = remember(density, quickInputFullHeightPx) {
        quickInputFullHeightPx + with(density) { 10.dp.toPx() }
    }

    // 由其他頁撳 FAB 返記帳頁：頂部高度 0→滿（下面內容貼頂，再被一齊推落）
    val headerExpandProgress = remember {
        Animatable(if (headerEnterFromHidden) 0f else 1f)
    }
    var headerHiddenArmed by remember { mutableStateOf(false) }

    LaunchedEffect(headerEnterFromHidden) {
        if (!headerEnterFromHidden) {
            headerHiddenArmed = false
            if (headerExpandProgress.value < 0.999f) {
                headerExpandProgress.snapTo(1f)
            }
            return@LaunchedEffect
        }
        headerHiddenArmed = false
        headerExpandProgress.snapTo(0f)
        headerHiddenArmed = true
        delay(HEADER_KEYBOARD_EXPAND_DELAY_MS)
        headerExpandProgress.animateTo(
            1f,
            tween(HEADER_KEYBOARD_EXPAND_MS, easing = FastOutSlowInEasing)
        )
        onHeaderEnterConsumed()
    }
    // ★ 效能：headerP 改 provider，layout/draw 階段先讀
    val headerEnterState = rememberUpdatedState(headerEnterFromHidden && !headerHiddenArmed)
    val headerPProvider = remember {
        { if (headerEnterState.value) 0.45f else headerExpandProgress.value.coerceAtLeast(0.45f) }
    }
    var quickInputCollapseOffset by remember { mutableFloatStateOf(0f) }
    var isAutoAnimating by remember { mutableStateOf(false) }

    // ★ 同步進度（0f = 非篩選、1f = 篩選）：同時控制 7 日支出 Bar 摺疊同頂部雙卡高度過渡
    val modeHeightProgress = remember { Animatable(if (filterMode) 1f else 0f) }
    var settledFilterMode by remember { mutableStateOf(filterMode) }
    var isFilterModeTransitioning by remember { mutableStateOf(false) }
    val isFilterModeJustChanged = filterMode != settledFilterMode
    val isModeSwitching = isFilterModeJustChanged || isFilterModeTransitioning

    var isExitingFilter by remember { mutableStateOf(false) }
    var isFilterDeckExpanded by remember { mutableStateOf(true) }
    // 73.98：類別／日期 Chips 改成 accordion 狀態機。初始保留舊版「兩組都展開」。
    var filterDeckMode by rememberSaveable { mutableStateOf(FilterDeckMode.BOTH) }
    // 使用者在頂部主動收合後，不能在同一個頂部位置被滾動 idle 自動重開；
    // 必須先離開頂部，再真正從下方返回頂部。
    var userCollapsedFilterAtTop by rememberSaveable { mutableStateOf(false) }
    var hasLeftFilterTopAfterCollapse by rememberSaveable { mutableStateOf(false) }
    var hasManuallyScrolledInFilter by remember { mutableStateOf(false) }
    var manualExpandTime by remember { mutableLongStateOf(0L) }

    // 篩選區跟手逐段收起：滑幾多縮幾多，次序係類別/月份 chips → 時間軸 → pie 圖，
    // 一段縮完先到下一段。各段距離由實際量度高度決定。
    var filterCollapseOffsetPx by remember { mutableFloatStateOf(0f) }
    var deckCollapseSegPx by remember { mutableFloatStateOf(600f) }
    var timelineCollapseSegPx by remember { mutableFloatStateOf(240f) }
    var pieCollapseSegPx by remember { mutableFloatStateOf(480f) }
    val deckCollapseProgressProvider = remember {
        { (filterCollapseOffsetPx / deckCollapseSegPx.coerceAtLeast(1f)).coerceIn(0f, 1f) }
    }
    val timelineCollapseProgressProvider = remember {
        {
            ((filterCollapseOffsetPx - deckCollapseSegPx) /
                timelineCollapseSegPx.coerceAtLeast(1f)).coerceIn(0f, 1f)
        }
    }
    val pieCollapseProgressProvider = remember {
        {
            ((filterCollapseOffsetPx - deckCollapseSegPx - timelineCollapseSegPx) /
                pieCollapseSegPx.coerceAtLeast(1f)).coerceIn(0f, 1f)
        }
    }

    LaunchedEffect(filterMode) {
        val previousFilterMode = settledFilterMode
        val targetH = if (filterMode) 1f else 0f
        if (filterMode == settledFilterMode &&
            !isFilterModeTransitioning &&
            kotlin.math.abs(modeHeightProgress.value - targetH) < 0.001f
        ) {
            return@LaunchedEffect
        }
        if (filterMode && !previousFilterMode) {
            savedLedgerScroll = listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
        }
        isFilterModeTransitioning = true
        isExitingFilter = !filterMode
        hasManuallyScrolledInFilter = false
        settledFilterMode = filterMode

        try {
            if (!filterMode) {
                quickInputCollapseOffset = 0f
            } else {
                isFilterDeckExpanded = true
                filterDeckMode = FilterDeckMode.BOTH
                userCollapsedFilterAtTop = false
                hasLeftFilterTopAfterCollapse = false
                filterCollapseOffsetPx = 0f
                headerExpandProgress.snapTo(1f)
            }
            // 進入篩選先鎖最頂，確保動畫第 1 幀見到 7 日支出區；退出篩選保留原列表位置。
            if (filterMode) {
                listState.scrollToItem(0, 0)
            }

            val (duration, easing) = if (filterMode) {
                280 to FastOutSlowInEasing
            } else {
                // 對齊 TopModeCardSwapContainer（360ms），同快速記帳區同步起止
                360 to FastOutSlowInEasing
            }
            modeHeightProgress.animateTo(
                targetValue = targetH,
                animationSpec = tween(durationMillis = duration, easing = easing)
            )
            if (filterMode) {
                quickInputCollapseOffset = 0f
            } else {
                androidx.compose.runtime.withFrameNanos { }
                androidx.compose.runtime.withFrameNanos { }
                savedLedgerScroll?.let { (savedIndex, savedOffset) ->
                    try {
                        listState.scrollToItem(savedIndex, savedOffset)
                    } catch (_: Exception) {}
                }
                savedLedgerScroll = null
            }
        } catch (_: Exception) {
        } finally {
            isExitingFilter = false
            isFilterModeTransitioning = false
        }
    }

    // 篩選模式內切換條件時，等呢幀排版完先處理列表；退出篩選唔好強制碌返最頂。
    LaunchedEffect(filterMode, groupedByDate) {
        if (filterMode) {
            androidx.compose.runtime.withFrameNanos { }
            if (!listState.isScrollInProgress &&
                (listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 0)
            ) {
                try {
                    listState.scrollToItem(0, 0)
                } catch (_: Exception) {}
            }
        }
    }

    val singleCategory by remember(filterMode, filtered) {
        derivedStateOf {
            if (!filterMode || filtered.isEmpty()) null
            else {
                val firstCat = filtered[0].category
                if (filtered.all { it.category == firstCat }) firstCat else null
            }
        }
    }

    var cachedCategory by remember { mutableStateOf("飲食") }
    LaunchedEffect(singleCategory) { if (singleCategory != null) cachedCategory = singleCategory!! }
    val showCategoryChip = filterMode && singleCategory != null

    // ★ 非篩選模式：永遠用本月；篩選模式：跟 chip 月份（null = 全年）
    val currentMonthStr = remember { monthKeyFromTimestamp(System.currentTimeMillis()) }
    val statRecords = remember(filtered, filterMonth, filterMode, currentMonthStr) {
        when {
            !filterMode -> filtered.filter { monthKeyFromTimestamp(it.timestamp) == currentMonthStr }
            filterMonth == null -> filtered
            else -> filtered.filter { monthKeyFromTimestamp(it.timestamp) == filterMonth }
        }
    }

    val avgExpense = remember(statRecords, filterMode) {
        if (!filterMode) 0.0
        else {
            val exps = statRecords.filter { it.category != INCOME_CATEGORY && it.category != "還錢" }
            if (exps.isNotEmpty()) exps.sumOf { it.amount } / exps.size else 0.0
        }
    }
    // 篩選模式：平均消費時間（分上午／下午）
    val (avgMorningLabel, avgAfternoonLabel) = remember(statRecords, filterMode) {
        if (!filterMode) Pair<String?, String?>(null, null)
        else {
            val exps = statRecords.filter { it.category != INCOME_CATEGORY && it.category != "還錢" }
            var amSum = 0; var amCnt = 0
            var pmSum = 0; var pmCnt = 0
            for (r in exps) {
                val minOfDay = getTimestampMeta(r.timestamp).secOfDay / 60
                if (minOfDay < 12 * 60) {
                    amSum += minOfDay; amCnt++
                } else {
                    pmSum += minOfDay; pmCnt++
                }
            }
            val am = if (amCnt > 0) formatTimeMin(amSum / amCnt) else null
            val pm = if (pmCnt > 0) formatTimeMin(pmSum / pmCnt) else null
            Pair(am, pm)
        }
    }
    // 篩選模式：平均隔幾多日一次（首尾時間差 ÷ (筆數-1)）
    val avgIntervalLabel = remember(statRecords, filterMode) {
        if (!filterMode || statRecords.size < 2) null
        else {
            var minTs = Long.MAX_VALUE
            var maxTs = Long.MIN_VALUE
            for (r in statRecords) {
                if (r.timestamp < minTs) minTs = r.timestamp
                if (r.timestamp > maxTs) maxTs = r.timestamp
            }
            val avgDays = (maxTs - minTs).toDouble() / (statRecords.size - 1) / 86_400_000.0
            when {
                avgDays < 1.0 -> "${(avgDays * 24).let { if (it < 10) String.format("%.1f", it) else it.toInt().toString() }}小時"
                avgDays < 10.0 -> String.format("%.1f日", avgDays)
                else -> "${avgDays.toInt()}日"
            }
        }
    }
    val displayCount = if (filterMode) statRecords.size else null

    val filterPieVisible = filterMode && filterCategory == "飲食" && statRecords.isNotEmpty()
    val totalFilterCollapsePx = deckCollapseSegPx + timelineCollapseSegPx +
        if (filterPieVisible) pieCollapseSegPx else 0f
    val latestTotalFilterCollapsePx by rememberUpdatedState(totalFilterCollapsePx)
    // scrollDelta > 0 = 向上滑（收起），< 0 = 向下滑（展開）；回傳實際食咗幾多
    fun consumeFilterCollapse(scrollDelta: Float): Float {
        val total = latestTotalFilterCollapsePx
        return if (scrollDelta > 0f) {
            val c = minOf(scrollDelta, (total - filterCollapseOffsetPx).coerceAtLeast(0f))
            filterCollapseOffsetPx += c
            if (filterCollapseOffsetPx > 0f) hasManuallyScrolledInFilter = true
            c
        } else {
            val c = minOf(-scrollDelta, filterCollapseOffsetPx)
            filterCollapseOffsetPx -= c
            -c
        }
    }

    val isScrolledAway by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 20
        }
    }

    val atListTop by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset == 0
        }
    }

    val effectiveScrolledAway = isScrolledAway && !isExitingFilter && !isModeSwitching

    // 篩選區展開改由跟手滾動逐段控制，唔再自動彈返開
    LaunchedEffect(totalFilterCollapsePx) {
        if (filterCollapseOffsetPx > totalFilterCollapsePx) {
            filterCollapseOffsetPx = totalFilterCollapsePx
        }
    }

    val latestFilterMode by rememberUpdatedState(filterMode)
    val latestHasTopNotes by rememberUpdatedState(topNotes.isNotEmpty())
    val latestIsAutoAnimating by rememberUpdatedState(isAutoAnimating)
    val latestAtListTop by rememberUpdatedState(atListTop)
    val latestMaxCollapsePx by rememberUpdatedState(maxCollapsePx)
    val latestFilterDeckExpanded by rememberUpdatedState(isFilterDeckExpanded)
    val latestIsModeSwitching by rememberUpdatedState(isModeSwitching)
    val latestIsLandscapeLedger by rememberUpdatedState(isLandscapeLedger)

    val flingScope = rememberCoroutineScope()

    // 只有「曾經離開頂部、滾動停止後仍在頂部」才允許自動恢復篩選區。
    // 剛在頂部手動收合時，userCollapsedFilterAtTop 會阻止立刻重開；離開頂部後才解除。
    LaunchedEffect(atListTop, listState.isScrollInProgress, filterMode, isModeSwitching) {
        if (!filterMode || isModeSwitching) return@LaunchedEffect
        if (!atListTop) {
            hasLeftFilterTopAfterCollapse = true
            userCollapsedFilterAtTop = false
            return@LaunchedEffect
        }
        if (
            !listState.isScrollInProgress &&
            hasLeftFilterTopAfterCollapse &&
            !userCollapsedFilterAtTop &&
            filterCollapseOffsetPx > 0f
        ) {
            hasLeftFilterTopAfterCollapse = false
            flingScope.launch {
                Animatable(filterCollapseOffsetPx).animateTo(
                    0f,
                    spring(dampingRatio = 0.9f, stiffness = 500f)
                ) { filterCollapseOffsetPx = value }
            }
        }
    }
    val topScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (latestIsModeSwitching) return Offset.Zero
                val isManualDrag = source == androidx.compose.ui.input.nestedscroll.NestedScrollSource.Drag || source.toString() == "UserInput"

                if (latestFilterMode && isManualDrag) {
                    // 跟手逐段收起：向上滑先食嚟縮篩選區，縮晒先畀列表滾；
                    // 向下滑而且列表喺頂，先展開返篩選區
                    if (available.y < 0f) {
                        val c = consumeFilterCollapse(-available.y)
                        if (c > 0f) return Offset(0f, -c)
                    } else if (available.y > 0f && filterCollapseOffsetPx > 0f &&
                        listState.firstVisibleItemIndex == 0 &&
                        listState.firstVisibleItemScrollOffset == 0
                    ) {
                        val c = consumeFilterCollapse(-available.y)
                        if (c < 0f) return Offset(0f, -c)
                    }
                    return Offset.Zero
                }

                // 橫屏快速輸入唔做收起滾動：否則初段手指距離被 collapse 食咗，
                // 收到底之後列表先郁，7 日支出卡會突然跳上去。
                if (latestFilterMode || latestIsLandscapeLedger || !latestHasTopNotes || latestIsAutoAnimating) return Offset.Zero
                val delta = available.y
                // 快速輸入同7日支出一樣：碌到最頂先展開，中途向下拉唔即時顯示
                if (delta > 0f && !(listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset == 0)) return Offset.Zero
                val next = (quickInputCollapseOffset - delta).coerceIn(0f, latestMaxCollapsePx)
                val consumed = quickInputCollapseOffset - next
                quickInputCollapseOffset = next
                return Offset(0f, consumed)
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val isManualDrag = source == androidx.compose.ui.input.nestedscroll.NestedScrollSource.Drag || source.toString() == "UserInput"
                // 列表滾返到頂之後仲有向下滑餘量，拎嚟逐段展開返篩選區
                if (latestFilterMode && isManualDrag && available.y > 0f &&
                    filterCollapseOffsetPx > 0f
                ) {
                    val c = consumeFilterCollapse(-available.y)
                    if (c < 0f) return Offset(0f, -c)
                }
                // 快速下滑（fling）列表到頂後嘅餘量都要食：之前只食手拖，
                // fling 餘量被丟棄，列表停喺七日支出、快速輸入唔展開，要第二下。
                // 只有列表喺最頂先可以展開；離開頂部時唔好被向下滑餘量彈出。
                if (!latestFilterMode && latestAtListTop && available.y > 0f && quickInputCollapseOffset > 0f) {
                    val next = (quickInputCollapseOffset - available.y).coerceAtLeast(0f)
                    val used = quickInputCollapseOffset - next
                    quickInputCollapseOffset = next
                    return Offset(0f, used)
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                // 快速輸入只准碌到最頂先展開：中途向下滑 fling 唔准即刻展開，
                // 等列表 fling 到頂之後 onPostScroll 嘅餘量先展開，一次下拉到頂出晒
                // ★ 73.39 橫屏唔自動展開晒：fling 餘量經 onPostScroll 1:1 食，停邊就邊
                if (!latestIsLandscapeLedger && !latestFilterMode && available.y > 800f && quickInputCollapseOffset > 0f &&
                    listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset == 0) {
                    flingScope.launch { Animatable(quickInputCollapseOffset).animateTo(0f, spring(dampingRatio = 0.9f, stiffness = 500f)) { quickInputCollapseOffset = value } }
                }
                if (latestFilterMode && kotlin.math.abs(available.y) > 800f) {
                    val total = latestTotalFilterCollapsePx
                    val listAtTopForFling = latestAtListTop
                    // 向下 fling 只有已在頂部時才可展開；未到頂時把餘量交給列表，
                    // 不能靠 velocity/方向預先打開 Chips。真正到頂後由 idle/餘量邏輯處理。
                    val target = when {
                        available.y < 0f -> total
                        available.y > 0f && listAtTopForFling -> 0f
                        else -> filterCollapseOffsetPx
                    }
                    if (filterCollapseOffsetPx != target) {
                        flingScope.launch {
                            Animatable(filterCollapseOffsetPx).animateTo(
                                target, spring(dampingRatio = 0.9f, stiffness = 500f)
                            ) { filterCollapseOffsetPx = value }
                        }
                    }
                }
                return super.onPreFling(available)
            }
        }
    }

    val resumeLifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(resumeLifecycleOwner, filterMode) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                flingScope.launch {
                    modeHeightProgress.snapTo(if (filterMode) 1f else 0f)
                    headerExpandProgress.snapTo(1f)
                    if (!hasManuallyScrolledInFilter) filterCollapseOffsetPx = 0f
                    // 返入 App 快速輸入唔准中途彈出：喺最頂先展開，中途保持收起
                    quickInputCollapseOffset =
                        if (listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset == 0) 0f
                        else maxCollapsePx
                }
            }
        }
        resumeLifecycleOwner.lifecycle.addObserver(observer)
        onDispose { resumeLifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val scope = rememberCoroutineScope()

    // ★ 73.76 垂直完全跟手：移除「放手 settle」同「atListTop 閾值翻轉就 spring 去 0/max」
    // 兩個位置吸附 effect。滾動中由 topScrollConnection 嘅 onPreScroll/onPostScroll 1:1
    // 即時映射，自然 fling 由 onPreFling 處理；用家放手停喺邊就係邊，唔會因閾值 snap、
    // 閃現或突發展收。只有結構變化（面板實際高度重算令 maxCollapsePx 縮減、項目增減）
    // 時先做安全收窄，避免 offset 超過新上限；呢度只 clamp，唔會依滾動位置強制展開/收起。
    LaunchedEffect(maxCollapsePx, topNotes.isNotEmpty()) {
        if (quickInputCollapseOffset > maxCollapsePx) {
            quickInputCollapseOffset = maxCollapsePx
        }
    }

    // ★ 效能：收起進度改用 provider 傳遞，layout 階段先讀，唔再喺 composition 讀，
    // 避免每次滾動 delta 都重組成個 LedgerContent（第一下滾動卡住嘅主因）
    val maxCollapsePxState = rememberUpdatedState(maxCollapsePx)
    val collapseProgressProvider = remember {
        {
            val max = maxCollapsePxState.value
            if (max > 0f) (quickInputCollapseOffset / max).coerceIn(0f, 1f) else 0f
        }
    }
    val effectiveCollapseProgressProvider = remember(filterMode, isModeSwitching) {
        { if (!filterMode && isModeSwitching) 0f else collapseProgressProvider() }
    }
    val effectiveFilterDeckExpanded by remember(filterMode, isFilterModeJustChanged) {
        derivedStateOf {
            if (filterMode && isFilterModeJustChanged) true
            else deckCollapseProgressProvider() < 0.5f
        }
    }
    // ★ 效能：compact 只係布林開關，用 derivedStateOf 令佢翻轉嗰一刻先重組
    val effectiveCompact by remember(filterMode, isExitingFilter, isModeSwitching, hasManuallyScrolledInFilter, effectiveScrolledAway) {
        derivedStateOf {
            !isExitingFilter && !isModeSwitching && if (filterMode) {
                filterCollapseOffsetPx >= latestTotalFilterCollapsePx - 2f && effectiveScrolledAway
            } else {
                collapseProgressProvider() > 0.05f || effectiveScrolledAway
            }
        }
    }

    val weeklyIntroProgress = remember { Animatable(1f) }
    var weeklyIntroTriggered by remember { mutableStateOf(false) }

    // 永遠保留 Chart 組件（高度由 filterCollapseProgress 控制），避免退出篩選時先 dispose 再重新組成導致延遲閃現
    // 高度接近 0 時 Chart 內部 early-return Spacer，效果同隱藏
    val showWeeklyChart by remember(weeklyExpenses) {
        derivedStateOf {
            weeklyExpenses.isNotEmpty()
        }
    }

    LaunchedEffect(shouldPlayWeeklyIntro) {
        if (!shouldPlayWeeklyIntro || weeklyIntroTriggered) return@LaunchedEffect
        weeklyIntroTriggered = true
        if (!listState.isScrollInProgress) {
            weeklyIntroProgress.snapTo(0f)
            weeklyIntroProgress.animateTo(1f, tween(350, easing = FastOutSlowInEasing))
        } else {
            weeklyIntroProgress.snapTo(1f)
        }
        onWeeklyIntroFinished()
    }

    var activeFanRecord by remember { mutableStateOf<Record?>(null) }
    val fanMenuCenterState = remember { mutableStateOf(Offset.Zero) }
    val fanMenuTouchState = remember { mutableStateOf(Offset.Zero) }
    val configuration = LocalConfiguration.current
    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx() }
    val fanRadiusPx = remember(density) { with(density) { 105.dp.toPx() } }
    val fanHalfBtnPx = remember(density) { with(density) { 24.dp.toPx() } }
    val fanEdgeThreshold = fanRadiusPx + fanHalfBtnPx
    val fanMenuProgress = animateFloatAsState(if (activeFanRecord != null) 1f else 0f, spring(0.65f, Spring.StiffnessMediumLow))
    val minFanRadiusPx = remember(density) { with(density) { 16.dp.toPx() } }

    // ★ 73.31 handleFan* 唔准用 remember{} 包住：remember 會凍結第一次
    // composition 捕捉嘅 screenWidthPx。直屏開 App 再轉橫屏，放手判定
    // 用返直屏闊度計 arc（center.x 超過舊闊度 → 誤判貼右邊 → 成條弧
    // 轉 -80°），但 overlay 畫掣用即時闊度（0°），結果手指喺複製判
    // 篩選、編輯判刪除、篩選／刪除喺判定弧外冇反應。唔包 remember，
    // 每次 recomposition 都捕捉最新闊度；item 嗰邊用 rememberUpdatedState
    // 攞最新 lambda，高亮同放手用同一組 center/touch/arc/radius。
    val handleFanStart = { r: Record, offset: Offset -> activeFanRecord = r; fanMenuCenterState.value = offset; fanMenuTouchState.value = offset }
    val handleFanDrag = { rootPos: Offset -> fanMenuTouchState.value = rootPos }
    val latestOnCopy by rememberUpdatedState(onCopyClick)
    val latestOnEdit by rememberUpdatedState(onEditClick)
    val latestOnFilterByName by rememberUpdatedState(onFilterByName)
    val latestOnDelete by rememberUpdatedState(onDeleteClick)

    val handleFanEnd = {
        val center = fanMenuCenterState.value
        val arcCenterAngle = fanArcCenterAngle(center.x, screenWidthPx, fanEdgeThreshold)
        val hovered = getHoveredActionIndexWithCenter(center, fanMenuTouchState.value, minFanRadiusPx, arcCenterAngle, fanRadiusPx, with(density) { 56.dp.toPx() })
        val targetRecord = activeFanRecord
        activeFanRecord = null
        if (targetRecord != null && hovered != null) {
            scope.launch {
                delay(120)
                when (hovered) {
                    0 -> latestOnCopy(targetRecord)
                    1 -> latestOnEdit(targetRecord)
                    2 -> latestOnFilterByName(targetRecord.note)
                    3 -> latestOnDelete(targetRecord)
                }
            }
        }
    }

    LaunchedEffect(scrollToTopTrigger) {
        if (scrollToTopTrigger > 0) {
            try {
                if (listState.firstVisibleItemIndex > 5) listState.scrollToItem(3)
                listState.animateScrollToItem(0)
            } catch (_: Exception) {}
        }
    }

    LaunchedEffect(showKeyboard) {
        if (showKeyboard) {
            // 編輯現有項目保持原位嗰陣唔展開快速輸入，避免中途彈出；FAB／新增碌到最頂先展開
            if (quickInputCollapseOffset > 0f && !keyboardEditingRecord) {
                launch {
                    try {
                        isAutoAnimating = true
                        Animatable(quickInputCollapseOffset).animateTo(0f, spring(0.85f, 400f)) {
                            quickInputCollapseOffset = this.value
                        }
                    } finally {
                        isAutoAnimating = false
                    }
                }
            }
            // ★ 編輯現有項目開鍵盤：保持原位，唔碌返最頂（FAB／新增先碌頂）
            if (!keyboardEditingRecord) {
                try {
                    if (listState.firstVisibleItemIndex > 5) listState.scrollToItem(3)
                    listState.animateScrollToItem(0)
                } catch (_: Exception) {}
            }
        }
    }

    LaunchedEffect(showFuture) {
        try {
            if (showFuture) {
                if (listState.firstVisibleItemIndex > 5) listState.scrollToItem(3)
                listState.animateScrollToItem(0)
            } else {
                if (listState.firstVisibleItemIndex <= 3) listState.animateScrollToItem(0)
            }
        } catch (_: Exception) {}
    }

    val displayGroups = groupedByDate
    val isFanActive = activeFanRecord != null
    val activeFanId = activeFanRecord?.id

    val dayStats: Map<String, DayStat> = remember(displayGroups, deletingIds) {
        displayGroups.associate { (dateKey, records) ->
            var inc = 0.0; var exp = 0.0
            for (r in records) { if (r.id !in deletingIds) { if (r.category == INCOME_CATEGORY) { inc += r.amount } else if (r.category != "還錢") { exp += r.amount } } }
            dateKey to DayStat(inc, exp, records.size == 1 && records[0].id in deletingIds)
        }
    }

    // 關閉日期卡本身嘅 fadeIn/fadeOut，徹底消除進出篩選模式時嘅漸變閃動。
    // 快速 fling/回收時亦關閉 placement spring：否則舊位置動畫可能令日期 Header
    // 同所屬項目群短暫分離或疊蓋。真正新增/刪除仍由項目級動畫處理。
    val listPlacementSpec = if (
        isModeSwitching || listState.isScrollInProgress
    ) {
        null
    } else {
        spring<androidx.compose.ui.unit.IntOffset>(0.9f, 350f)
    }

    val currentYear = remember { getTimestampMeta(System.currentTimeMillis()).year }


    // 日期 Header 撳落去彈現代日期選擇器，跳去嗰日（冇記錄就跳最近嗰日）
    var dateJumpInitialKey by remember { mutableStateOf<String?>(null) }
    val headerIndexByDate: Map<String, Int> = remember(displayGroups, dayStats, currentYear) {
        val visibleDateKeys = displayGroups.mapNotNull { (dateKey, _) ->
            val stat = dayStats[dateKey]
            if (stat != null && stat.isGroupDeleting) null else dateKey
        }
        // Header、項目群同底部間距已合併為單一 date section，每個日期只佔一個 lazy item；
        // 年份分隔線仍係獨立 item，由純邏輯統一計算索引。
        DateSectionLayout.sectionIndices(
            dateKeys = visibleDateKeys,
            initialIndex = 2,
            currentYear = currentYear,
        )
    }
    if (dateJumpInitialKey != null) {
        val initialKey = dateJumpInitialKey!!
        val parsedInit = parseDateHeader(initialKey)
        val initialMillis = remember(initialKey) {
            if (parsedInit == null) System.currentTimeMillis() else {
                val cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
                cal.clear()
                cal.set(parsedInit.year, parsedInit.month - 1, parsedInit.day)
                cal.timeInMillis
            }
        }
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = initialMillis)
        if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // ★ 73.29 橫屏日期選擇器：淨用方向判斷，唔再要求闊度>=600dp
            // （73.28 用 rememberIsLandscapeWide，真機橫屏仍出舊直向彈窗）
            // ★ 73.28 橫屏日期選擇器重新設計：左邊大日期、右邊月曆格、
            // 底部取消／確定掣完整可見（原本直向 DatePicker 橫屏底部裁切㩒唔到）
            var selYear by remember(initialKey) { mutableIntStateOf(parsedInit?.year ?: currentYear) }
            var selMonth by remember(initialKey) { mutableIntStateOf(parsedInit?.month ?: 1) }
            var selDay by remember(initialKey) { mutableIntStateOf(parsedInit?.day ?: 1) }
            var viewYear by remember(initialKey) { mutableIntStateOf(selYear) }
            var viewMonth by remember(initialKey) { mutableIntStateOf(selMonth) }
            val daysInMonth = java.time.YearMonth.of(viewYear, viewMonth).lengthOfMonth()
            val firstDow = java.time.LocalDate.of(viewYear, viewMonth, 1).dayOfWeek.value % 7 // 0=日
            val selDowLabel = listOf("日", "一", "二", "三", "四", "五", "六")[
                java.time.LocalDate.of(selYear, selMonth, selDay).dayOfWeek.value % 7]
            Dialog(
                onDismissRequest = { dateJumpInitialKey = null },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Surface(
                    shape = RoundedCornerShape(28.dp), color = SURFACE_CARD,
                    modifier = Modifier.width(640.dp).height(360.dp)
                ) {
                    Column(Modifier.fillMaxSize().padding(20.dp)) {
                        Row(Modifier.weight(1f).fillMaxWidth()) {
                            // 左：大日期
                            Column(
                                Modifier.width(200.dp).fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text("跳去日期", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TEXT_SECONDARY)
                                Spacer(Modifier.height(12.dp))
                                Text("${selYear}年", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TEXT_SECONDARY)
                                Text("${selMonth}月${selDay}日", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = TEXT_PRIMARY)
                                Text("星期$selDowLabel", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = BRAND_PRIMARY)
                            }
                            Spacer(Modifier.width(16.dp))
                            // 右：月曆格
                            Column(Modifier.weight(1f).fillMaxHeight()) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = {
                                        if (viewMonth == 1) { viewMonth = 12; viewYear-- } else viewMonth--
                                    }) { Icon(Icons.Default.ChevronLeft, "上個月", tint = TEXT_PRIMARY) }
                                    Text("${viewYear}年${viewMonth}月", fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold, color = TEXT_PRIMARY,
                                        modifier = Modifier.weight(1f),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                                    IconButton(onClick = {
                                        if (viewMonth == 12) { viewMonth = 1; viewYear++ } else viewMonth++
                                    }) { Icon(Icons.Default.ChevronRight, "下個月", tint = TEXT_PRIMARY) }
                                }
                                Row(Modifier.fillMaxWidth()) {
                                    listOf("日", "一", "二", "三", "四", "五", "六").forEach {
                                        Text(it, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                            color = TEXT_SECONDARY, modifier = Modifier.weight(1f),
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                                    }
                                }
                                Spacer(Modifier.height(4.dp))
                                val cells = firstDow + daysInMonth
                                val rows = (cells + 6) / 7
                                Column(Modifier.weight(1f).fillMaxWidth()) {
                                    for (r in 0 until rows) {
                                        Row(Modifier.weight(1f).fillMaxWidth()) {
                                            for (c in 0 until 7) {
                                                val d = r * 7 + c - firstDow + 1
                                                Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) {
                                                    if (d in 1..daysInMonth) {
                                                        val selected = viewYear == selYear && viewMonth == selMonth && d == selDay
                                                        Surface(
                                                            onClick = { selYear = viewYear; selMonth = viewMonth; selDay = d },
                                                            shape = CircleShape,
                                                            color = if (selected) BRAND_PRIMARY else Color.Transparent,
                                                            modifier = Modifier.size(40.dp)
                                                        ) {
                                                            Box(contentAlignment = Alignment.Center) {
                                                                Text("$d", fontSize = 16.sp,
                                                                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Normal,
                                                                    color = if (selected) Color.White else TEXT_PRIMARY)
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // 底：取消／確定完整可見
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = { dateJumpInitialKey = null }) {
                                Text("取消", color = TEXT_SECONDARY, fontSize = 16.sp)
                            }
                            Spacer(Modifier.width(8.dp))
                            TextButton(onClick = {
                                val targetKey = "%04d-%02d-%02d".format(selYear, selMonth, selDay)
                                dateJumpInitialKey = null
                                val keys = headerIndexByDate.keys.sortedDescending()
                                val jumpKey = keys.firstOrNull { it <= targetKey } ?: keys.lastOrNull()
                                val jumpIndex = jumpKey?.let { headerIndexByDate[it] }
                                if (jumpIndex != null) {
                                    scope.launch {
                                        try { listState.scrollToItem(jumpIndex) } catch (_: Exception) {}
                                    }
                                }
                            }) { Text("跳去", color = BRAND_PRIMARY, fontWeight = FontWeight.Bold, fontSize = 16.sp) }
                        }
                    }
                }
            }
        } else DatePickerDialog(
            onDismissRequest = { dateJumpInitialKey = null },
            confirmButton = {
                TextButton(onClick = {
                    val sel = datePickerState.selectedDateMillis
                    dateJumpInitialKey = null
                    if (sel != null) {
                        val cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
                        cal.timeInMillis = sel
                        val targetKey = "%04d-%02d-%02d".format(
                            cal.get(java.util.Calendar.YEAR),
                            cal.get(java.util.Calendar.MONTH) + 1,
                            cal.get(java.util.Calendar.DAY_OF_MONTH)
                        )
                        val keys = headerIndexByDate.keys.sortedDescending()
                        val jumpKey = keys.firstOrNull { it <= targetKey } ?: keys.lastOrNull()
                        val jumpIndex = jumpKey?.let { headerIndexByDate[it] }
                        if (jumpIndex != null) {
                            scope.launch {
                                try { listState.scrollToItem(jumpIndex) } catch (_: Exception) {}
                            }
                        }
                    }
                }) { Text("跳去", color = BRAND_PRIMARY, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { dateJumpInitialKey = null }) { Text("取消", color = TEXT_SECONDARY) }
            },
            shape = RoundedCornerShape(28.dp),
            colors = DatePickerDefaults.colors(containerColor = SURFACE_CARD)
        ) {
            DatePicker(
                state = datePickerState,
                title = {
                    Text("跳去日期", modifier = Modifier.padding(start = 24.dp, top = 20.dp),
                        fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TEXT_SECONDARY)
                },
                headline = {
                    val sel = datePickerState.selectedDateMillis
                    val label = if (sel == null) "揀一日" else {
                        val cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
                        cal.timeInMillis = sel
                        "${cal.get(java.util.Calendar.YEAR)}年${cal.get(java.util.Calendar.MONTH) + 1}月${cal.get(java.util.Calendar.DAY_OF_MONTH)}日"
                    }
                    Text(label, modifier = Modifier.padding(start = 24.dp, bottom = 8.dp),
                        fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = TEXT_PRIMARY)
                },
                showModeToggle = false,
                colors = DatePickerDefaults.colors(
                    containerColor = SURFACE_CARD,
                    selectedDayContainerColor = BRAND_PRIMARY,
                    selectedDayContentColor = Color.White,
                    todayDateBorderColor = BRAND_PRIMARY,
                    todayContentColor = BRAND_PRIMARY
                )
            )
        }
    }

    // ===== 層次模型量度（71.4）：狀態欄 / TopStats / 日期 Header / 列表 =====
    // pin 位用 TopStats 底邊量度，唔用成個 header 底（快速輸入收起動畫會令 header 底移動，
    // 置頂 Header 跟住滾入 TopStats）；篩選頁 pin 喺成個 header 底（篩選區下面）
    var listTopInRoot by remember { mutableFloatStateOf(0f) }
    var listViewportTopInRoot by remember { mutableFloatStateOf(0f) }
    // 列表視口正常佈局後可以位於 root y=0（為咗伸到狀態欄後面），
    // 所以唔可以用座標係 0 判斷未初始化；要用首次 global position 回調。
    var listGeometryReady by remember { mutableStateOf(false) }
    var headerTopInRoot by remember { mutableFloatStateOf(0f) }
    var headerHeightPx by remember { mutableFloatStateOf(0f) }
    var topStatsBottomInRoot by remember { mutableFloatStateOf(0f) }
    var rootTopInRoot by remember { mutableFloatStateOf(0f) }
    var headerFullHeightPx by remember { mutableFloatStateOf(0f) }
    val headerEntries = remember(headerIndexByDate) {
        headerIndexByDate.entries.sortedBy { it.value }
    }
    // 置頂狀態：Triple(日期 key, pushPx, pinRootY)。全部用 root 座標計，
    // Header 去到 pin 位就停低，永遠得一個；下一個 Header 嚟先推走舊嗰個
    val pinnedState by remember(headerEntries, filterMode, isLandscapeLedger) {
        derivedStateOf {
            val info = listState.layoutInfo
            val visible = info.visibleItemsInfo
            if (visible.isEmpty() || headerEntries.isEmpty()) return@derivedStateOf null
            if (!DateSectionLayout.canResolvePinnedBand(
                    listGeometryReady = listGeometryReady,
                    isFilterMode = filterMode,
                    isLandscape = isLandscapeLedger,
                    headerHeightPx = headerHeightPx,
                    topStatsBottomInRoot = topStatsBottomInRoot,
                )
            ) {
                return@derivedStateOf null
            }
            val pinRootY = if (filterMode) {
                // 73.98：篩選模式統一 10dp 釘頂間距，避免彩色柱圖底同日期 Header 貼住；
                // 直屏/橫屏、pin band、contentPadding 與列表 translation 必須用同一數值。
                headerTopInRoot + headerHeightPx + with(density) { 10.dp.toPx() }
            } else if (isLandscapeLedger) {
                // ★ 73.24 橫屏：TopStats 已搬去左欄，右欄頂就係快速輸入；
                // 日期 Header 停右欄頂（root＋狀態欄 inset＋3dp），唔跟左欄底。
                // 唔靠量度 header 高：快速輸入收起時 header 高係 0，靠量度
                // 會令置頂 Header 消失。快速輸入收起／展開都停同一位。
                rootTopInRoot + with(density) { topInsetDp.toPx() + 3.dp.toPx() }
            } else {
                topStatsBottomInRoot + with(density) { 3.dp.toPx() }
            }
            val firstIdx = visible.first().index
            // 置頂判斷用 pin 線，唔用 firstVisibleItemIndex：視口伸到畫面最頂，
            // firstIdx 要等 Header 碌過狀態欄先變，期間舊 Header 已俾推走、
            // 模糊帶仲蓋住下一日真 Header，令佢淡到消失（71.5 真機）。
            // current = 最後一個頂部已到/過 pin 線嘅 Header（唔喺可見範圍兼 index
            // 細過 firstIdx 即已碌過視口頂，必然過咗 pin 線）
            val visibleByIndex = visible.associateBy { it.index }
            // 公式抽咗去 LayerMath（有 unit test 鎖死）：offset 必須加返
            // beforeContentPadding，漏加會提早切換變兩個 Header（71.6真機）
            val itemRootY = { offset: Int ->
                LayerMath.itemRootY(listViewportTopInRoot, info.beforeContentPadding, offset)
            }
            val currentPosition = LayerMath.pinnedHeaderPosition(
                headers = headerEntries.map { it.value to visibleByIndex[it.value]?.offset },
                firstVisibleIndex = firstIdx,
                listViewportTopInRoot = listViewportTopInRoot,
                beforeContentPadding = info.beforeContentPadding,
                pinRootY = pinRootY
            ) ?: return@derivedStateOf null
            val current = headerEntries[currentPosition]
            val next = headerEntries.firstOrNull { it.value > current.value }
            val nextVisible = if (next != null) visible.firstOrNull { it.index == next.value } else null
            val headerH = with(density) { 60.dp.toPx() }
            val nextRootY = if (nextVisible != null) itemRootY(nextVisible.offset) else null
            val push = if (nextRootY != null) {
                LayerMath.pushPx(nextRootY, pinRootY, headerH)
            } else 0f
            PinnedHeaderState(current.key, current.value, push, pinRootY, nextRootY)
        }
    }
    // 置頂 index 直接用 pinnedState 同一份快照，唔經多一層 derived，
    // 避免切換嗰幀隱藏慢一拍、兩個 Header 同時出（72.3 真機）
    val listContent: LazyListScope.() -> Unit = {
        var prevVisibleYear: Int? = null
        displayGroups.forEachIndexed { index, (dateKey, dayRecords) ->
            val stat = dayStats[dateKey] ?: DayStat(0.0, 0.0, false)
            if (!stat.isGroupDeleting) {
                val groupYear = dateKey.substringBefore("-").toIntOrNull()
                val showYearDivider = groupYear != null && (
                    (prevVisibleYear == null && groupYear != currentYear) ||
                    (prevVisibleYear != null && groupYear != prevVisibleYear)
                )
                if (showYearDivider && groupYear != null) {
                    item(
                        key = "year_divider_${groupYear}_${prevVisibleYear ?: "top"}",
                        contentType = "year_divider"
                    ) {
                        Box(
                            modifier = Modifier.animateItem(
                                fadeInSpec = null,
                                fadeOutSpec = null,
                                placementSpec = listPlacementSpec
                            )
                        ) {
                            YearSectionDivider(
                                year = groupYear,
                                isFutureYear = groupYear > currentYear
                            )
                        }
                    }
                }
                if (groupYear != null) prevVisibleYear = groupYear

                item(key = "date_section_$dateKey", contentType = "date_section") {
                    // Header、該日項目群同底部間距必須係同一個 Lazy section：
                    // 快速 fling 回收/預取或資料插入時，Header 同內容先唔會各自位移、
                    // 分離或互相疊蓋。section 級 placement 動畫只喺靜止/模式切換穩定時先容許。
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem(
                                fadeInSpec = null,
                                fadeOutSpec = null,
                                placementSpec = listPlacementSpec
                            )
                    ) {
                        // 置頂模糊由列表外 overlay 負責（避免遞迴繪製閃退），呢度係跟列表郁嘅普通 Header
                        // 置頂緊嗰日嘅真 Header 隱藏：唔准清晰重影透出 overlay／模糊副本，永遠得一個
                        Box(
                            modifier = Modifier.fillMaxWidth().height(60.dp)
                                // 直接讀 pinnedState（draw phase），唔經多一層 derived，避免隱藏慢一拍重影
                                .graphicsLayer {
                                    alpha = LayerMath.realHeaderAlphaByIndex(
                                        headerIndexByDate[dateKey], pinnedState?.index
                                    )
                                }
                                .background(SURFACE_BG)
                        ) {
                            DayHeader(dateKey = dateKey, income = stat.income, expense = stat.expense, listState = listState, onClick = { dateJumpInitialKey = dateKey })
                        }
                        // 頂部 10dp 係日期 Header 底到首張記錄卡嘅淨距；底部保留 4dp，
                        // 再由 section 末尾 10dp spacer 處理日期群組之間距。
                        Column(modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 4.dp).clip(RoundedCornerShape(34.dp)).background(SURFACE_CARD)) { // ★ 73.34 項目卡大圓角
                            val activeCount = if (deletingIds.isEmpty()) dayRecords.size else dayRecords.count { it.id !in deletingIds }
                            var renderedVisibleIdx = 0
                            for (r in dayRecords) {
                                val isRecDeleting = r.id in deletingIds
                                if (!isRecDeleting) renderedVisibleIdx++
                                val showDividerBelow = !isRecDeleting && renderedVisibleIdx < activeCount
                                key(r.id) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        AnimatedRecordItem(animateOnMount = r.id in justAddedIds, isDeleting = isRecDeleting) {
                                            SwipeableRecordItem(backgroundColor = SURFACE_CARD, record = r, isExpanded = expandedId == r.id, hasAnyExpanded = expandedId != null, onExpand = onExpandChange, onCopy = { onCopyClick(r) }, onEdit = { onEditClick(r) }, onFilter = { onFilterByName(r.note) }, onDelete = { onDeleteClick(r) }, onChangeIcon = { onChangeIconClick(r) }, onFanMenuStart = { _, offset -> handleFanStart(r, offset) }, onFanMenuDrag = handleFanDrag, onFanMenuEnd = handleFanEnd, isFanMenuActive = isFanActive, isOtherItem = isFanActive && activeFanId != r.id, isActiveItem = activeFanId == r.id)
                                        }
                                        if (afterSaveHint?.recordId == r.id) CategoryTotalHint(hint = afterSaveHint, visible = afterSaveHintVisible)
                                        if (showDividerBelow) HorizontalDivider(modifier = Modifier.padding(start = 76.dp, end = 16.dp), color = DIVIDER_COLOR, thickness = 0.5.dp)
                                    }
                                }
                            }
                        }
                        Spacer(
                            modifier = Modifier
                                .height(10.dp)
                        )
                    }
                }
            }
        }
    }

    val listBlurLayer = rememberGraphicsLayer()
    val topBlurLayer = rememberGraphicsLayer()
    val statusBlurLayer = rememberGraphicsLayer()
    // 73.8：置頂帶頂單一計算來源（offset / liveGeometry / 模糊對位 / 清晰列表裁剪共用）
    val statusInsetPxForPin = with(density) { topInsetDp.toPx() }
    val computePinnedBandTop: (PinnedHeaderState) -> Float = { state ->
        val freshPinRootY = if (filterMode) {
            headerTopInRoot + headerHeightPx + with(density) { 10.dp.toPx() }
        } else if (isLandscapeLedger) {
            // ★ 73.24 橫屏 pin 位同 pinnedState 同一公式（右欄頂）
            rootTopInRoot + statusInsetPxForPin + with(density) { 3.dp.toPx() }
        } else {
            topStatsBottomInRoot + with(density) { 3.dp.toPx() }
        }
        val minPinRootY = rootTopInRoot +
            statusInsetPxForPin +
            // ★ 73.24 橫屏冇 TopStats 喺右欄頂，下限唔再預 42dp chips 高
            with(density) { if (isLandscapeLedger && !filterMode) 3.dp.toPx() else 42.dp.toPx() }
        // ★ 73.29 橫屏篩選：帶頂用最新量度嘅 header 底，唔用
        // clampedPinRootY 嘅 max(舊快照,最新)——篩選區收起後舊快照
        // pin 位低好多，夾住帶頂落去下面，帶高俾下一個 Header 計到 0，
        // 置頂 Header 成個消失、真 Header 碌走俾裁一半（真機截圖）。
        if (isLandscapeLedger && filterMode) freshPinRootY
        else maxOf(
            LayerMath.clampedPinRootY(state.pinRootY, freshPinRootY),
            if (filterMode) 0f else minPinRootY
        )
    }
    // ★ 73.24 設定彈窗開關提上 root 層：橫屏左欄底嘅設定掣同直屏
    // TopStats 橫掃掣共用同一個狀態，彈窗本體照舊喺 header Column 入面
    var showTopSettingsSheet by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize().onGloballyPositioned { rootTopInRoot = it.positionInRoot().y }) {
        Column(Modifier.fillMaxSize()) {
            NotificationAccessGuide(context = LocalContext.current)

            val context = LocalContext.current
            var isNotificationGranted by remember { mutableStateOf(false) }
            var overlayCaptureEnabled by remember { mutableStateOf(isOverlayCapturePrefEnabled(context)) }
            var screenReadFabEnabled by remember { mutableStateOf(isScreenReadFabPrefEnabled(context)) }
            var voiceEdgeConfig by remember { mutableStateOf(loadVoiceEdgeGestureConfig(context)) }
            var showOcrSettingsSheet by remember { mutableStateOf(false) }
            var showVoiceGestureSettingsSheet by remember { mutableStateOf(false) }
            var noteAliasMap by remember { mutableStateOf(loadNoteAliases(context)) }
            var aliasDraftFrom by remember { mutableStateOf("") }
            var aliasDraftTo by remember { mutableStateOf("") }

            LaunchedEffect(Unit) {
                isNotificationGranted = kotlinx.coroutines.withContext(Dispatchers.IO) {
                    NotificationManagerCompat.getEnabledListenerPackages(context).contains(context.packageName)
                }
            }

            var futureBtnRevealed by rememberSaveable { mutableStateOf(false) }
            val futureBtnProgress = remember { Animatable(if (futureBtnRevealed) 1f else 0f) }
            val barScope = rememberCoroutineScope()
            var dragStartProgress by remember { mutableFloatStateOf(0f) }
            var totalDragPx by remember { mutableFloatStateOf(0f) }
            val revealDistancePx = with(density) { 56.dp.toPx() }

            LaunchedEffect(futureBtnRevealed) {
                futureBtnProgress.animateTo(if (futureBtnRevealed) 1f else 0f, spring(0.82f, 380f))
            }

            val topBarBgColor by animateColorAsState(
                // 縮細時大卡片透明，淨係留 chips 自己白色底；展開先有大卡片白底
                targetValue = Color.White.copy(alpha = if (effectiveCompact) 0f else 0.82f),
                animationSpec = tween(350, easing = FastOutSlowInEasing)
            )

            Column(
                modifier = Modifier
                    .zIndex(1f)
                    // ★ 73.24 橫屏 header（快速輸入／篩選區）收窄靠右，
                    // 左邊 196dp 讓畀泡泡卡左欄；模糊矩形跟住移，
                    // 同下面列表副本 X 對位零偏離（兩邊同起點）
                    .padding(
                        top = topInsetDp,
                        start = if (isLandscapeLedger) LANDSCAPE_LEDGER_RIGHT_START else 0.dp
                    )
                    .fillMaxWidth()
                    .onGloballyPositioned { headerTopInRoot = it.positionInRoot().y; headerHeightPx = it.size.height.toFloat() }
                    .drawBehind {
                        // 73.4：唔再用 firstVisibleItemIndex==0 做 early-return。
                        // 篩選模式收起由 filterCollapse 食滾動，列表可以停喺 index 0
                        // 但項目已經碌入頂部資訊／chips／數據條背後，early-return
                        // 令成段冇模糊，清晰圖標／名稱／金額透出（真機截圖）。
                        // 成段頂部區（資訊＋chips＋數據條）同一種模糊、冇罅位，
                        // 跟日期 Header 配方；頂部自己內容喺模糊層上面保持清晰。
                        // 內容俾下面自訂 layout 上移（animatedH-fullH）嗰陣，
                        // 模糊矩形要跟內容頂，唔好錨死 layout 頂留低上面一截冇模糊。
                        val top = minOf(0f, size.height - headerFullHeightPx)
                        // 模糊只畫喺頂部區自己範圍入面，唔准向下伸出遮住日期 Header 同項目；
                        // 日期 Header 嗰段由置頂 overlay 用同一配方接住，唔留罅
                        val bottom = size.height
                        topBlurLayer.renderEffect = getCachedBlurEffect(96) // 72.8 蒙到讀唔出字
                        with(drawContext.canvas) {
                            saveLayer(
                                androidx.compose.ui.geometry.Rect(0f, top, size.width, bottom),
                                androidx.compose.ui.graphics.Paint()
                            )
                            translate(0f, LayerMath.blurCopyTranslateY(listViewportTopInRoot, headerTopInRoot))
                            drawLayer(topBlurLayer)
                            translate(0f, -LayerMath.blurCopyTranslateY(listViewportTopInRoot, headerTopInRoot))
                            drawRect(
                                brush = Brush.verticalGradient(
                                    0f to Color.Black,
                                    0.98f to Color.Black,
                                    1f to Color.Black,
                                    startY = top,
                                    endY = bottom
                                ),
                                topLeft = androidx.compose.ui.geometry.Offset(0f, top),
                                size = androidx.compose.ui.geometry.Size(size.width, bottom - top),
                                blendMode = BlendMode.DstIn
                            )
                            restore()
                        }
                        drawRect(
                            brush = Brush.verticalGradient(
                                0f to SURFACE_BG.copy(alpha = 0.68f),
                                0.75f to SURFACE_BG.copy(alpha = 0.68f),
                                // 底邊唔好加濃：之前 0.82 將罅位模糊洗成實白，睇唔到模糊
                                1f to SURFACE_BG.copy(alpha = 0.68f),
                                startY = top,
                                endY = bottom
                            ),
                            topLeft = androidx.compose.ui.geometry.Offset(0f, top),
                            size = androidx.compose.ui.geometry.Size(size.width, bottom - top)
                        )
                    }
                    .graphicsLayer {
                        val p = headerPProvider().coerceIn(0f, 1f)
                        alpha = 1f
                    }
                    .layout { measurable, constraints ->
                        val loose = constraints.copy(
                            minHeight = 0,
                            maxHeight = Constraints.Infinity
                        )
                        val placeable = measurable.measure(loose)
                        val fullH = placeable.height
                        if (headerFullHeightPx != fullH.toFloat()) headerFullHeightPx = fullH.toFloat()
                        val animatedH = (fullH * headerPProvider().coerceIn(0f, 1f))
                            .roundToInt()
                            .coerceIn(0, fullH)
                        layout(
                            width = placeable.width.coerceIn(constraints.minWidth, constraints.maxWidth),
                            height = animatedH
                        ) {
                            placeable.placeRelative(0, animatedH - fullH)
                        }
                    }
            ) {
                // ★ 73.24 橫屏唔再喺頂部出 TopStats（三個資訊去咗左欄泡泡卡，
                // 固定大細、滾動唔縮細）；直屏原樣，連橫掃出眼／設定掣都照舊
                if (!isLandscapeLedger) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(top = if (effectiveCompact) 2.dp else 8.dp, bottom = 0.dp)
                        .onGloballyPositioned {
                            topStatsBottomInRoot = it.positionInRoot().y + it.size.height
                        }
                        .clip(RoundedCornerShape(34.dp)) // 同鍵盤面板 34dp 圓角一致（用戶手動調教）
                        .background(topBarBgColor)
                        .pointerInput(Unit) {
                            detectHorizontalDragGestures(
                                onDragStart = { dragStartProgress = futureBtnProgress.value; totalDragPx = 0f },
                                onDragEnd = { futureBtnRevealed = futureBtnProgress.value >= 0.45f },
                                onDragCancel = { futureBtnRevealed = futureBtnProgress.value >= 0.45f },
                                onHorizontalDrag = { change, dragAmount ->
                                    change.consume()
                                    totalDragPx += dragAmount
                                    val newP = (dragStartProgress - totalDragPx / revealDistancePx).coerceIn(0f, 1f)
                                    barScope.launch { futureBtnProgress.snapTo(newP) }
                                }
                            )
                        }
                ) {
                    val p = futureBtnProgress.value
                    val gap = 6.dp
                    val btnCount = 3
                    val reservedForBtns = if (p > 0.001f) 16.dp else 0.dp
                    val totalW = maxWidth - reservedForBtns
                    val slotCount = 3f + btnCount * p
                    val slotW = if (slotCount > 0f) (totalW - gap * (slotCount - 1f)) / slotCount else totalW
                    val statsWidth = if (p > 0.001f) slotW * 3f + gap * 2f else totalW
                    val singleBtnWidth = slotW * p

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = if (effectiveCompact) 0.dp else 8.dp,
                                vertical = if (effectiveCompact) 2.dp else 4.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.width(statsWidth)) {
                            TopStats(
                                hasIncome = hasIncome, hasExpense = hasExpense,
                                income = totalIncome, expense = totalExpense,
                                isFilterMode = filterMode,
                                filteredCount = displayCount,
                                showCategory = showCategoryChip, categoryName = cachedCategory,
                                selectedFilterCategory = filterCategory,
                                avgExpense = avgExpense,
                                avgMorningLabel = avgMorningLabel,
                                avgAfternoonLabel = avgAfternoonLabel,
                                avgIntervalLabel = avgIntervalLabel,
                                animateValues = animateTopStats,
                                isCompact = effectiveCompact
                            )
                        }

                        if (p > 0.001f) {
                            Spacer(Modifier.width(gap * p.coerceIn(0f, 1f)))
                            Box(Modifier.width(singleBtnWidth.coerceAtLeast(0.dp)).graphicsLayer { alpha = p }, contentAlignment = Alignment.Center) {
                                IconButton(onClick = { onShowFutureChange(!showFuture) }, modifier = Modifier.size(40.dp)) {
                                    Icon(
                                        if (showFuture) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        "顯示未來項目",
                                        tint = if (showFuture) BRAND_PRIMARY else TEXT_TERTIARY
                                    )
                                }
                            }
                            Spacer(Modifier.width(gap * p.coerceIn(0f, 1f)))
                            Box(Modifier.width(singleBtnWidth.coerceAtLeast(0.dp)).graphicsLayer { alpha = p }, contentAlignment = Alignment.Center) {
                                IconButton(onClick = { showTopSettingsSheet = true }, modifier = Modifier.size(40.dp)) {
                                    Icon(Icons.Default.Settings, "設定", tint = TEXT_SECONDARY)
                                }
                            }
                            Spacer(Modifier.width(gap * p.coerceIn(0f, 1f)))
                            Box(Modifier.width(singleBtnWidth.coerceAtLeast(0.dp)).graphicsLayer { alpha = p }, contentAlignment = Alignment.Center) {
                                IconButton(onClick = onRefresh, modifier = Modifier.size(40.dp)) {
                                    Icon(Icons.Default.Refresh, "檢查更新", tint = TEXT_SECONDARY)
                                }
                            }
                        }
                    }
                }
                } // 閉合 if (!isLandscapeLedger) TopStats

                // ===== 頂部設定彈窗 =====
                if (showTopSettingsSheet) {
                    AlertDialog(
                        onDismissRequest = { showTopSettingsSheet = false },
                        title = { Text("設定", fontWeight = FontWeight.Bold) },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                if (isNotificationGranted) {
                                    ListItem(
                                        headlineContent = { Text("消費浮窗提示", fontSize = 15.sp) },
                                        supportingContent = {
                                            Text(
                                                when {
                                                    !canDrawCaptureOverlay(context) -> "需要「顯示在其他應用之上」權限"
                                                    overlayCaptureEnabled -> "已開啟"
                                                    else -> "已關閉"
                                                },
                                                fontSize = 12.sp, color = TEXT_SECONDARY
                                            )
                                        },
                                        leadingContent = {
                                            Icon(
                                                Icons.Default.Layers, null,
                                                tint = when {
                                                    !canDrawCaptureOverlay(context) -> Color(0xFFF59E0B)
                                                    overlayCaptureEnabled -> BRAND_PRIMARY
                                                    else -> TEXT_TERTIARY
                                                }
                                            )
                                        },
                                        modifier = Modifier.clickable {
                                            if (!canDrawCaptureOverlay(context)) {
                                                try {
                                                    context.startActivity(
                                                        Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${context.packageName}"))
                                                    )
                                                } catch (_: Exception) {
                                                    try { context.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION)) } catch (_: Exception) {}
                                                }
                                            } else {
                                                overlayCaptureEnabled = !overlayCaptureEnabled
                                                setOverlayCapturePrefEnabled(context, overlayCaptureEnabled)
                                                if (!overlayCaptureEnabled) CaptureOverlayController.dismiss()
                                            }
                                        }
                                    )
                                }
                                ListItem(
                                    headlineContent = { Text("OCR 讀屏設定", fontSize = 15.sp) },
                                    supportingContent = {
                                        Text(
                                            when {
                                                !canDrawCaptureOverlay(context) || !ScreenReadBridge.isAccessibilityEnabled(context) -> "權限未齊"
                                                screenReadFabEnabled -> "懸浮掣已開 · 別名 ${noteAliasMap.size} 組"
                                                else -> "懸浮掣已關 · 別名 ${noteAliasMap.size} 組"
                                            },
                                            fontSize = 12.sp, color = TEXT_SECONDARY
                                        )
                                    },
                                    leadingContent = {
                                        Icon(
                                            Icons.Default.CropFree, null,
                                            tint = when {
                                                !canDrawCaptureOverlay(context) || !ScreenReadBridge.isAccessibilityEnabled(context) -> Color(0xFFF59E0B)
                                                screenReadFabEnabled -> BRAND_PRIMARY
                                                else -> TEXT_TERTIARY
                                            }
                                        )
                                    },
                                    trailingContent = { Icon(Icons.Default.ChevronRight, null, tint = TEXT_TERTIARY) },
                                    modifier = Modifier.clickable {
                                        showTopSettingsSheet = false
                                        noteAliasMap = loadNoteAliases(context)
                                        showOcrSettingsSheet = true
                                    }
                                )
                                ListItem(
                                    headlineContent = { Text("左下角語音手勢", fontSize = 15.sp) },
                                    supportingContent = {
                                        Text(
                                            when {
                                                !canDrawCaptureOverlay(context) -> "需要「顯示在其他應用之上」權限"
                                                voiceEdgeConfig.enabled -> "已開啟 · 靈敏度 ${voiceEdgeConfig.sensitivity}"
                                                else -> "已關閉 · 右上斜拉呼出語音記帳"
                                            },
                                            fontSize = 12.sp, color = TEXT_SECONDARY
                                        )
                                    },
                                    leadingContent = {
                                        Icon(
                                            Icons.Default.Mic, null,
                                            tint = when {
                                                !canDrawCaptureOverlay(context) -> Color(0xFFF59E0B)
                                                voiceEdgeConfig.enabled -> BRAND_PRIMARY
                                                else -> TEXT_TERTIARY
                                            }
                                        )
                                    },
                                    trailingContent = { Icon(Icons.Default.ChevronRight, null, tint = TEXT_TERTIARY) },
                                    modifier = Modifier.clickable {
                                        showTopSettingsSheet = false
                                        voiceEdgeConfig = loadVoiceEdgeGestureConfig(context)
                                        showVoiceGestureSettingsSheet = true
                                    }
                                )
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { showTopSettingsSheet = false }) { Text("關閉") }
                        }
                    )
                }

                // ===== OCR 設定（含名稱合併）=====
                if (showOcrSettingsSheet) {
                    AlertDialog(
                        onDismissRequest = { showOcrSettingsSheet = false },
                        title = { Text("OCR 讀屏設定", fontWeight = FontWeight.Bold) },
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 420.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("OCR 懸浮掣", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                        Text(
                                            if (!canDrawCaptureOverlay(context) || !ScreenReadBridge.isAccessibilityEnabled(context))
                                                "請先開 overlay 權限 + 無障礙服務"
                                            else "顯示喺其他 App 上面，撳掣讀金額",
                                            fontSize = 12.sp, color = TEXT_SECONDARY
                                        )
                                    }
                                    Switch(
                                        checked = screenReadFabEnabled && canDrawCaptureOverlay(context) && ScreenReadBridge.isAccessibilityEnabled(context),
                                        onCheckedChange = { on ->
                                            if (on) {
                                                if (!canDrawCaptureOverlay(context)) {
                                                    try {
                                                        context.startActivity(
                                                            Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${context.packageName}"))
                                                        )
                                                    } catch (_: Exception) {}
                                                    return@Switch
                                                }
                                                if (!ScreenReadBridge.isAccessibilityEnabled(context)) {
                                                    Toast.makeText(context, "請開啟「Ledger 讀屏」無障礙服務", Toast.LENGTH_LONG).show()
                                                    ScreenReadBridge.openAccessibilitySettings(context)
                                                    return@Switch
                                                }
                                            }
                                            screenReadFabEnabled = on
                                            setScreenReadFabPrefEnabled(context, on)
                                            try {
                                                if (on) ScreenReadFabController.refresh(context)
                                                else ScreenReadFabController.dismiss()
                                            } catch (_: Exception) {}
                                        }
                                    )
                                }

                                HorizontalDivider(color = DIVIDER_COLOR)

                                Text("名稱合併", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TEXT_PRIMARY)
                                Text("識別到別名時，自動改成統一名稱（例如 港鐵 → 地鐵）", fontSize = 12.sp, color = TEXT_SECONDARY)

                                Row(
                                    Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedTextField(
                                        value = aliasDraftFrom,
                                        onValueChange = { aliasDraftFrom = it },
                                        label = { Text("識別到", fontSize = 12.sp) },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        textStyle = TextStyle(fontSize = 14.sp)
                                    )
                                    Text("→", color = TEXT_SECONDARY, fontWeight = FontWeight.Bold)
                                    OutlinedTextField(
                                        value = aliasDraftTo,
                                        onValueChange = { aliasDraftTo = it },
                                        label = { Text("記錄為", fontSize = 12.sp) },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        textStyle = TextStyle(fontSize = 14.sp)
                                    )
                                }
                                Button(
                                    onClick = {
                                        val from = aliasDraftFrom.trim()
                                        val to = aliasDraftTo.trim()
                                        if (from.isBlank() || to.isBlank()) {
                                            Toast.makeText(context, "請填兩邊名稱", Toast.LENGTH_SHORT).show()
                                            return@Button
                                        }
                                        if (from == to) {
                                            Toast.makeText(context, "兩邊唔可以相同", Toast.LENGTH_SHORT).show()
                                            return@Button
                                        }
                                        setNoteAlias(context, from, to)
                                        noteAliasMap = loadNoteAliases(context)
                                        aliasDraftFrom = ""
                                        aliasDraftTo = ""
                                        Toast.makeText(context, "已加入：$from → $to", Toast.LENGTH_SHORT).show()
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(containerColor = BRAND_PRIMARY)
                                ) {
                                    Text("新增對應", fontWeight = FontWeight.Bold)
                                }

                                val groups = groupNoteAliases(noteAliasMap)
                                if (groups.isEmpty()) {
                                    Text("未有別名", fontSize = 13.sp, color = TEXT_TERTIARY, modifier = Modifier.padding(vertical = 8.dp))
                                } else {
                                    groups.forEach { (canonical, aliases) ->
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = SURFACE_ELEVATED,
                                            border = BorderStroke(0.5.dp, DIVIDER_COLOR),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(Modifier.padding(12.dp)) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Icon(Icons.Default.Link, null, tint = BRAND_PRIMARY, modifier = Modifier.size(18.dp))
                                                    Spacer(Modifier.width(6.dp))
                                                    Text(
                                                        "統一為「$canonical」",
                                                        fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TEXT_PRIMARY,
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                    IconButton(
                                                        onClick = {
                                                            removeAliasesForCanonical(context, canonical)
                                                            noteAliasMap = loadNoteAliases(context)
                                                        },
                                                        modifier = Modifier.size(32.dp)
                                                    ) {
                                                        Icon(Icons.Default.Delete, "刪除整組", tint = COLOR_EXPENSE, modifier = Modifier.size(18.dp))
                                                    }
                                                }
                                                Spacer(Modifier.height(8.dp))
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                    modifier = Modifier.horizontalScroll(rememberScrollState())
                                                ) {
                                                    aliases.forEach { alias ->
                                                        Surface(
                                                            shape = RoundedCornerShape(20.dp),
                                                            color = BRAND_PRIMARY_LIGHT,
                                                            border = BorderStroke(0.5.dp, BRAND_PRIMARY.copy(alpha = 0.35f)),
                                                            onClick = {
                                                                removeNoteAlias(context, alias)
                                                                noteAliasMap = loadNoteAliases(context)
                                                                Toast.makeText(context, "已移除別名「$alias」", Toast.LENGTH_SHORT).show()
                                                            }
                                                        ) {
                                                            Row(
                                                                Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                                verticalAlignment = Alignment.CenterVertically
                                                            ) {
                                                                Text(alias, fontSize = 13.sp, color = BRAND_PRIMARY_DARK, fontWeight = FontWeight.Medium)
                                                                Spacer(Modifier.width(4.dp))
                                                                Icon(Icons.Default.Close, null, tint = BRAND_PRIMARY_DARK, modifier = Modifier.size(14.dp))
                                                            }
                                                        }
                                                    }
                                                }
                                                Text("撳別名可移除", fontSize = 11.sp, color = TEXT_TERTIARY, modifier = Modifier.padding(top = 6.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { showOcrSettingsSheet = false }) { Text("完成") }
                        }
                    )
                }

                // ===== 左下角語音手勢設定 =====
                if (showVoiceGestureSettingsSheet) {
                    DisposableEffect(Unit) {
                        VoiceEdgeGestureController.refresh(context, previewHighlight = true)
                        onDispose {
                            VoiceEdgeGestureController.refresh(context, previewHighlight = false)
                        }
                    }

                    fun updateVoiceEdge(newConfig: VoiceEdgeGestureConfig) {
                        voiceEdgeConfig = newConfig
                        saveVoiceEdgeGestureConfig(context, newConfig)
                        VoiceEdgeGestureController.refresh(context, previewHighlight = true)
                    }

                    AlertDialog(
                        onDismissRequest = { showVoiceGestureSettingsSheet = false },
                        title = { Text("左下角語音手勢", fontWeight = FontWeight.Bold) },
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 440.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("啟用手勢", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                        Text(
                                            if (!canDrawCaptureOverlay(context))
                                                "請先開啟「顯示在其他應用之上」權限"
                                            else "喺左下角向右上方斜拉即可開咪記帳",
                                            fontSize = 12.sp, color = TEXT_SECONDARY
                                        )
                                    }
                                    Switch(
                                        checked = voiceEdgeConfig.enabled && canDrawCaptureOverlay(context),
                                        onCheckedChange = { on ->
                                            if (on && !canDrawCaptureOverlay(context)) {
                                                try {
                                                    context.startActivity(
                                                        Intent(
                                                            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                                            Uri.parse("package:${context.packageName}")
                                                        )
                                                    )
                                                } catch (_: Exception) {
                                                    try {
                                                        context.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
                                                    } catch (_: Exception) {}
                                                }
                                                return@Switch
                                            }
                                            updateVoiceEdge(voiceEdgeConfig.copy(enabled = on))
                                        }
                                    )
                                }

                                HorizontalDivider(color = DIVIDER_COLOR)

                                Column {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("靈敏度", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TEXT_PRIMARY)
                                        Text(
                                            voiceEdgeSensitivityLabel(voiceEdgeConfig.sensitivity),
                                            fontSize = 13.sp, color = BRAND_PRIMARY, fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Slider(
                                        value = voiceEdgeConfig.sensitivity.toFloat(),
                                        onValueChange = { v ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(sensitivity = v.roundToInt()))
                                        },
                                        valueRange = 1f..5f,
                                        steps = 3,
                                        colors = SliderDefaults.colors(
                                            thumbColor = BRAND_PRIMARY,
                                            activeTrackColor = BRAND_PRIMARY,
                                            inactiveTrackColor = DIVIDER_COLOR
                                        )
                                    )
                                }

                                Column {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("感應區寬度", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TEXT_PRIMARY)
                                        Text("${voiceEdgeConfig.zoneWidthDp} dp", fontSize = 13.sp, color = TEXT_SECONDARY)
                                    }
                                    Slider(
                                        value = voiceEdgeConfig.zoneWidthDp.toFloat(),
                                        onValueChange = { v ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(zoneWidthDp = v.roundToInt()))
                                        },
                                        valueRange = 16f..48f,
                                        colors = SliderDefaults.colors(
                                            thumbColor = BRAND_PRIMARY,
                                            activeTrackColor = BRAND_PRIMARY,
                                            inactiveTrackColor = DIVIDER_COLOR
                                        )
                                    )
                                }

                                Column {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("感應區高度", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TEXT_PRIMARY)
                                        Text("${voiceEdgeConfig.zoneHeightDp} dp", fontSize = 13.sp, color = TEXT_SECONDARY)
                                    }
                                    Slider(
                                        value = voiceEdgeConfig.zoneHeightDp.toFloat(),
                                        onValueChange = { v ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(zoneHeightDp = v.roundToInt()))
                                        },
                                        valueRange = 70f..200f,
                                        colors = SliderDefaults.colors(
                                            thumbColor = BRAND_PRIMARY,
                                            activeTrackColor = BRAND_PRIMARY,
                                            inactiveTrackColor = DIVIDER_COLOR
                                        )
                                    )
                                }

                                Column {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("離底位置", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TEXT_PRIMARY)
                                        Text("${voiceEdgeConfig.bottomOffsetDp} dp", fontSize = 13.sp, color = TEXT_SECONDARY)
                                    }
                                    Slider(
                                        value = voiceEdgeConfig.bottomOffsetDp.toFloat(),
                                        onValueChange = { v ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(bottomOffsetDp = v.roundToInt()))
                                        },
                                        valueRange = 0f..180f,
                                        colors = SliderDefaults.colors(
                                            thumbColor = BRAND_PRIMARY,
                                            activeTrackColor = BRAND_PRIMARY,
                                            inactiveTrackColor = DIVIDER_COLOR
                                        )
                                    )
                                }

                                HorizontalDivider(color = DIVIDER_COLOR)

                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("顯示微淡提示條", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                        Text("關閉後完全透明，唔影響其他 App 畫面", fontSize = 12.sp, color = TEXT_SECONDARY)
                                    }
                                    Switch(
                                        checked = voiceEdgeConfig.showHint,
                                        onCheckedChange = { on ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(showHint = on))
                                        }
                                    )
                                }

                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("觸發震動回饋", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                        Text("滑動成功開咪時輕微震一下", fontSize = 12.sp, color = TEXT_SECONDARY)
                                    }
                                    Switch(
                                        checked = voiceEdgeConfig.haptic,
                                        onCheckedChange = { on ->
                                            updateVoiceEdge(voiceEdgeConfig.copy(haptic = on))
                                        }
                                    )
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { showVoiceGestureSettingsSheet = false }) { Text("完成") }
                        }
                    )
                }

                // 收起快速輸入時同步收窄間距，令 TopStats 同下面日期貼近啲（展開時維持 8dp）
                // ★ 效能：高度喺 layout 階段先計，滾動時唔觸發重組
                // ★ 73.24 橫屏冇 TopStats 喺上面，快速輸入貼頂唔留呢截空位
                if (!isLandscapeLedger) Spacer(Modifier.layout { _, constraints ->
                    val h = androidx.compose.ui.unit.lerp(8.dp, 3.dp, effectiveCollapseProgressProvider()).roundToPx()
                    layout(constraints.maxWidth.coerceAtLeast(0), h) {}
                })

                // [2] 內容區塊（快速輸入／篩選區）— 獨立雙卡串行上下交叉切換，同 7 日 Bar 同頻對沖高度
// 篩選頁元素（pie 圖、棒形圖）上下滑：跟手逐段收起／展開 + 放手慣性 fling
    val filterElementDrag: (Float) -> Unit = { dragAmount ->
        val listAtTop = listState.firstVisibleItemIndex == 0 &&
            listState.firstVisibleItemScrollOffset == 0
        if (dragAmount > 0f && !listAtTop) {
            listState.dispatchRawDelta(-dragAmount)
        } else {
            val consumed = consumeFilterCollapse(-dragAmount)
            val remainder = -dragAmount - consumed
            if (remainder != 0f) listState.dispatchRawDelta(remainder)
        }
    }
    // ★ 73.12 快速輸入區上下滑：跟手 1:1 先收起／展開快速輸入，
    // 餘量轉交列表滾動（同列表自己滾、nestedScroll 同一套邏輯）；
    // 向下滑列表唔喺頂就直接滾返列表，唔中途彈出快速輸入
    val quickInputDrag: (Float) -> Unit = { dragAmount ->
        val listAtTop = listState.firstVisibleItemIndex == 0 &&
            listState.firstVisibleItemScrollOffset == 0
        if (dragAmount > 0f && !listAtTop) {
            listState.dispatchRawDelta(-dragAmount)
        } else {
            val next = (quickInputCollapseOffset - dragAmount)
                .coerceIn(0f, latestMaxCollapsePx)
            val consumed = quickInputCollapseOffset - next
            quickInputCollapseOffset = next
            val remainder = dragAmount - consumed
            if (remainder != 0f) listState.dispatchRawDelta(-remainder)
        }
    }
    val quickInputFling: (Float) -> Unit = { velocityY ->
        scope.launch {
            val decay = androidx.compose.animation.core.exponentialDecay<Float>(
                frictionMultiplier = 1.2f
            )
            var last = 0f
            Animatable(0f).animateDecay(
                initialVelocity = velocityY,
                animationSpec = decay
            ) {
                val delta = value - last
                last = value
                quickInputDrag(delta)
            }
        }
    }
    val filterElementFling: (Float) -> Unit = { velocityY ->
        scope.launch {
            val decay = androidx.compose.animation.core.exponentialDecay<Float>(
                frictionMultiplier = 1.2f
            )
            var last = 0f
            Animatable(0f).animateDecay(
                initialVelocity = -velocityY,
                animationSpec = decay
            ) {
                val value = this.value
                val delta = value - last
                last = value
                val listAtTop = listState.firstVisibleItemIndex == 0 &&
                    listState.firstVisibleItemScrollOffset == 0
                // 未到頂時不論 fling 方向都先交給列表；只有頂部的向下餘量可恢復篩選區。
                if (!listAtTop) {
                    listState.dispatchRawDelta(delta)
                } else {
                    val consumed = consumeFilterCollapse(delta)
                    val remainder = delta - consumed
                    if (remainder != 0f) listState.dispatchRawDelta(remainder)
                }
            }
        }
    }
                TopModeCardSwapContainer(
                    filterMode = filterMode,
                    modeHeightProgressProvider = { modeHeightProgress.value },
                    modifier = Modifier.fillMaxWidth(),
                    quickInputCard = {
                        Box(Modifier.clip(RoundedCornerShape(34.dp))) {
                        if (topNotes.isNotEmpty() || hiddenQuickNotes.isNotEmpty()) {
                            QuickInputSection(
                                topNotes = topNotes,
                                noteIconMap = noteIconMap,
                                noteCategoryMap = noteCategoryMap,
                                noteUsageCount = noteUsageCount,
                                maxRowsPerPage = if (rememberIsLandscapeWide()) 3 else 4, // ★ 73.37 橫屏最多3行
                                skipAppearAnimation = !isFirstShow || isModeSwitching,
                                collapseProgressProvider = effectiveCollapseProgressProvider,
                                onFullHeightPxChanged = { px -> quickInputFullHeightPx = px },
                                onExpandClick = {
                                    scope.launch {
                                        try {
                                            isAutoAnimating = true
                                            Animatable(quickInputCollapseOffset).animateTo(0f, spring(0.85f, 400f)) {
                                                quickInputCollapseOffset = this.value
                                            }
                                        } finally {
                                            isAutoAnimating = false
                                        }
                                    }
                                },
                                onClick = onQuickInputClick,
                                hiddenQuickNotes = hiddenQuickNotes,
                                onHideNote = onHideNote,
                                onUnhideNote = onUnhideNote,
                                scrollToFirstTrigger = quickInputScrollToFirstTrigger,
                                // 只限橫屏：豎屏保持原樣，唔加上下滑轉交
                                onVerticalDrag = if (rememberIsLandscapeWide()) quickInputDrag else { _ -> },
                                onVerticalFling = if (rememberIsLandscapeWide()) quickInputFling else { _ -> }
                            )
                        }
                        }
                    },
                    filterDeckCard = {
                        // 類別 chips 背後唔使成個大卡片：chips 直接浮喺模糊項目上面，內容清晰
                        // ★ 73.24 橫屏篩選：右欄左右 padding 收窄、chips 6 欄，
                        // 成個篩選區矮一截，高度畀返列表；直屏原樣
                        Column(Modifier.padding(
                            horizontal = if (isLandscapeLedger) 12.dp else 16.dp, vertical = 0.dp
                        )) {
                            FilterDeckArea(
                                columns = if (isLandscapeLedger) 6 else 4,
                                chipHeightDp = if (isLandscapeLedger) 32.dp else 34.dp,
                                categories = listOf(null) + visibleCategories,
                                selectedCategory = filterCategory,
                                months = availableMonths,
                                selectedMonth = filterMonth,
                                isExpanded = effectiveFilterDeckExpanded,
                                categoryExpanded = FilterDeckStateMachine.isCategoryExpanded(filterDeckMode),
                                dateExpanded = FilterDeckStateMachine.isDateExpanded(filterDeckMode),
                                collapseProgressProvider = deckCollapseProgressProvider,
                                onCollapseDistanceChanged = { px ->
                                    if (kotlin.math.abs(px - deckCollapseSegPx) > 1f) {
                                        deckCollapseSegPx = px
                                    }
                                },
                                onToggleExpand = {
                                    manualExpandTime = System.currentTimeMillis()
                                    scope.launch {
                                        Animatable(filterCollapseOffsetPx).animateTo(
                                            targetValue = 0f,
                                            animationSpec = spring(
                                                dampingRatio = 0.9f,
                                                stiffness = 700f
                                            )
                                        ) { filterCollapseOffsetPx = value }
                                    }
                                },
                                onToggleCategory = {
                                    manualExpandTime = System.currentTimeMillis()
                                    val nextMode = FilterDeckStateMachine.toggle(filterDeckMode, FilterDeckSection.CATEGORY)
                                    filterDeckMode = nextMode
                                    userCollapsedFilterAtTop = nextMode == FilterDeckMode.NONE
                                    scope.launch {
                                        Animatable(filterCollapseOffsetPx).animateTo(
                                            targetValue = 0f,
                                            animationSpec = spring(dampingRatio = 0.9f, stiffness = 700f)
                                        ) { filterCollapseOffsetPx = value }
                                    }
                                },
                                onToggleDate = {
                                    manualExpandTime = System.currentTimeMillis()
                                    val nextMode = FilterDeckStateMachine.toggle(filterDeckMode, FilterDeckSection.DATE)
                                    filterDeckMode = nextMode
                                    userCollapsedFilterAtTop = nextMode == FilterDeckMode.NONE
                                    scope.launch {
                                        Animatable(filterCollapseOffsetPx).animateTo(
                                            targetValue = 0f,
                                            animationSpec = spring(dampingRatio = 0.9f, stiffness = 700f)
                                        ) { filterCollapseOffsetPx = value }
                                    }
                                },
                                onCategorySelect = {
                                    onFilterCategoryChange(FilterDeckStateMachine.nextSelection(filterCategory, it))
                                },
                                onMonthSelect = {
                                    onFilterMonthChange(FilterDeckStateMachine.nextSelection(filterMonth, it))
                                }
                            )

                            Spacer(Modifier.height(if (isLandscapeLedger) 4.dp else 8.dp))
                            // 第二段：時間軸（chips 縮完先到佢，跟手逐格縮）
                            Column(
                                Modifier.fillMaxWidth()
                                    .collapseSection(timelineCollapseProgressProvider) { px ->
                                        if (kotlin.math.abs(px - timelineCollapseSegPx) > 1f) {
                                            timelineCollapseSegPx = px
                                        }
                                    }
                                    .padding(
                                        horizontal = 4.dp,
                                        vertical = if (isLandscapeLedger) 0.dp else 4.dp
                                    )
                            ) {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text("時間範圍", fontSize = if (isLandscapeLedger) 12.sp else 13.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.Medium, maxLines = 1, softWrap = false)
                                        Text("${formatTimeMin(filterStartTimeMin)} - ${formatTimeMin(filterEndTimeMin)}",
                                             fontSize = 13.sp, color = BRAND_PRIMARY, fontWeight = FontWeight.Bold)
                                    }

                                    var sliderValues by remember(filterStartTimeMin, filterEndTimeMin) { mutableStateOf(filterStartTimeMin.toFloat()..filterEndTimeMin.toFloat()) }

                                    androidx.compose.material3.RangeSlider(
                                        value = sliderValues,
                                        onValueChange = {
                                            sliderValues = it
                                            // ★ 拖緊嗰陣即時更新下面啲項目：只喺跨過 15 分鐘一格、數值真係變咗嗰陣先推去 filter，唔好每幀都重算
                                            val s = it.start.roundToInt()
                                            val e = it.endInclusive.roundToInt()
                                            if (s != filterStartTimeMin || e != filterEndTimeMin) {
                                                onFilterTimeRangeChange(s, e)
                                            }
                                        },
                                        onValueChangeFinished = { onFilterTimeRangeChange(sliderValues.start.roundToInt(), sliderValues.endInclusive.roundToInt()) },
                                        valueRange = 0f..1440f,
                                        steps = 95,
                                        colors = androidx.compose.material3.SliderDefaults.colors(
                                            thumbColor = BRAND_PRIMARY,
                                            activeTrackColor = BRAND_PRIMARY,
                                            inactiveTrackColor = DIVIDER_COLOR
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(
                                                horizontal = 12.dp,
                                                vertical = if (isLandscapeLedger) 0.dp else 4.dp
                                            )
                                    )
                            }

                            // 第三段：飲食 pie 圖（時間軸縮完先到佢）
                            // ★ 73.24 橫屏篩選：pie 同棒形圖左右並排（各佔一半闊），
                            // 唔再上下疊食高度；收起段邏輯不變（pie 跟手縮）。
                            // 直屏照舊上下疊。
                            val showPie = filterCategory == "飲食" && statRecords.isNotEmpty()
                            if (isLandscapeLedger && showPie && filtered.isNotEmpty()) {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        Modifier.weight(1f)
                                            .collapseSection(pieCollapseProgressProvider) { px ->
                                                if (kotlin.math.abs(px - pieCollapseSegPx) > 1f) {
                                                    pieCollapseSegPx = px
                                                }
                                            }
                                            .padding(horizontal = 4.dp)
                                    ) {
                                        FoodCountPieChart(
                                            records = statRecords,
                                            modifier = Modifier.fillMaxWidth(),
                                            onVerticalDrag = filterElementDrag,
                                            onVerticalFling = filterElementFling
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    FilterResultsBarChart(
                                        records = filtered,
                                        modifier = Modifier.weight(1f),
                                        onVerticalDrag = filterElementDrag,
                                        onVerticalFling = filterElementFling
                                    )
                                }
                            } else {
                                if (showPie) {
                                    Box(
                                        Modifier.fillMaxWidth()
                                            .collapseSection(pieCollapseProgressProvider) { px ->
                                                if (kotlin.math.abs(px - pieCollapseSegPx) > 1f) {
                                                    pieCollapseSegPx = px
                                                }
                                            }
                                            .padding(horizontal = 4.dp)
                                    ) {
                                        FoodCountPieChart(
                                            records = statRecords,
                                            modifier = Modifier.fillMaxWidth(),
                                            onVerticalDrag = filterElementDrag,
                                            onVerticalFling = filterElementFling
                                        )
                                    }
                                }

                                if (filtered.isNotEmpty()) {
                                    Spacer(Modifier.height(6.dp))
                                    FilterResultsBarChart(
                                        records = filtered,
                                        modifier = Modifier.fillMaxWidth(),
                                        onVerticalDrag = filterElementDrag,
                                        onVerticalFling = filterElementFling
                                    )
                                }
                            }
                        }
                    }
                )
            } // Column (header expand-from-top)

            // 同 sectionGap 一齊隨收起進度收窄：8dp → 3dp（layout 階段計，唔觸發重組）
            Spacer(Modifier.layout { _, constraints ->
                val h = (androidx.compose.ui.unit.lerp(8.dp, 3.dp, effectiveCollapseProgressProvider()) *
                    headerPProvider().coerceIn(0f, 1f)).roundToPx()
                layout(constraints.maxWidth.coerceAtLeast(0), h) {}
            })

            Box(
                Modifier.weight(1f).fillMaxWidth()
                    // ★ 73.24 橫屏列表（連近7日支出）同 header 一齊收窄靠右，
                    // 起點同 header／置頂帶／狀態欄模糊段一致，模糊副本零偏離
                    .padding(start = if (isLandscapeLedger) LANDSCAPE_LEDGER_RIGHT_START else 0.dp)
                    .layout { measurable, constraints ->
                        // 視口一路伸到畫面最頂：項目真係碌入狀態欄底，模糊副本覆蓋成段，
                        // 唔會因為副本唔夠高而拉伸邊緣像素（篩選頁狀態欄段拉伸根因）
                        val measured = headerTopInRoot + headerHeightPx - rootTopInRoot
                        val topGapPx = with(density) {
                            if (filterMode) 10.dp.toPx() else 8.dp.toPx()
                        }
                        val extra = if (measured > 0f) {
                            (measured + topGapPx).roundToInt()
                        } else {
                            maxOf(headerFullHeightPx * headerPProvider().coerceIn(0f, 1f), 72.dp.toPx()).roundToInt()
                        }
                        // ★ 73.15：maxHeight 係 Infinity 時 +extra 會溢出變負數
                        // constraints，measure 直接 throw。封頂保護。
                        val safeMaxH = if (constraints.maxHeight == androidx.compose.ui.unit.Constraints.Infinity)
                            constraints.maxHeight
                        else (constraints.maxHeight + extra).coerceAtLeast(constraints.maxHeight)
                        val placeable = measurable.measure(constraints.copy(maxHeight = safeMaxH))
                        layout(placeable.width, constraints.maxHeight) { placeable.placeRelative(0, -extra) }
                    }
                    .onGloballyPositioned { listTopInRoot = it.positionInRoot().y }
                    .nestedScroll(topScrollConnection)
                    .graphicsLayer {
                        val p = keyboardProgressProvider()
                        alpha = 1f - (p * 0.4f)
                        if (p > 0.02f && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                            renderEffect = getCachedBlurEffect(((p * 24f).roundToInt() * 2).coerceIn(2, 48))
                        } else { renderEffect = null }
                    }
            ) {
                if (loading) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = BRAND_PRIMARY) }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize()
                            .onGloballyPositioned {
                                listViewportTopInRoot = it.positionInRoot().y
                                listGeometryReady = true
                            }
                            .drawWithContent {
                            // 73.8：模糊副本先墊實 SURFACE_BG，避免卡片之間嘅透明罅位
                            // 經 Gaussian Blur 稀釋邊緣透明度、令後面清晰項目透出
                            listBlurLayer.record {
                                drawRect(SURFACE_BG)
                                this@drawWithContent.drawContent()
                            }
                            topBlurLayer.record {
                                drawRect(SURFACE_BG)
                                this@drawWithContent.drawContent()
                            }
                            statusBlurLayer.record {
                                drawRect(SURFACE_BG)
                                this@drawWithContent.drawContent()
                            }
                            // 73.8：記帳頁同篩選頁統一裁剪清晰列表，
                            // 頂部區同置頂日期 Header 後面只准出模糊副本，
                            // 唔會再因為清晰實體疊喺半透明遮罩後面而依然清晰；
                            // Header 下面 28dp 淡出段保留清晰列表做平滑過渡，
                            // 推走緊嘅下一個新 Header 全程唔會被裁。
                            val headerBottomInRoot = headerTopInRoot + headerHeightPx
                            val pinnedForClip = pinnedState
                            val clipBottomInRoot = if (pinnedForClip == null) {
                                headerBottomInRoot
                            } else {
                                val headerH = LayerMath.HEADER_HEIGHT_DP.dp.toPx()
                                val maxBand = LayerMath.PINNED_BAND_HEIGHT_DP.dp.toPx()
                                val bandTop = computePinnedBandTop(pinnedForClip)
                                val nextHeaderIndex = headerEntries.firstOrNull { it.value > pinnedForClip.index }?.value
                                val info = listState.layoutInfo
                                val nextVisible = if (nextHeaderIndex != null) {
                                    info.visibleItemsInfo.firstOrNull { it.index == nextHeaderIndex }
                                } else null
                                val nextRootY = if (nextVisible != null) {
                                    LayerMath.itemRootY(listViewportTopInRoot, info.beforeContentPadding, nextVisible.offset)
                                } else null
                                val bandH = LayerMath.pinnedBandHeightPx(nextRootY, bandTop, maxBand)
                                maxOf(
                                    headerBottomInRoot,
                                    LayerMath.pinnedHeaderClipBottomInRoot(bandTop, bandH, headerH)
                                )
                            }
                            val clipTop = (clipBottomInRoot - listViewportTopInRoot)
                                .coerceIn(0f, size.height)
                            clipRect(top = clipTop) { this@drawWithContent.drawContent() }
                        },
                        contentPadding = PaddingValues(start = 0.dp, end = 0.dp, top = with(density) {
                            val topGapDp = if (filterMode) 10.dp else 8.dp
                            val measured = headerTopInRoot + headerHeightPx - rootTopInRoot + topGapDp.toPx()
                            (if (measured > topGapDp.toPx()) measured else headerFullHeightPx).toDp()
                        }, bottom = NAV_HEIGHT + NAV_BOTTOM_PADDING + 80.dp)
                    ) {
                        // 固定保留 index 0 槽位（隱藏時用 1px 佔位），避免重插入時 LazyColumn 將視口推去 index 1
                        item(key = "weekly_chart", contentType = "weekly_chart") {
                            if (showWeeklyChart) {
                                WeeklyExpenseChart(
                                    data = weeklyExpenses,
                                    listState = listState,
                                    introProgress = weeklyIntroProgress.value,
                                    filterCollapseProgressProvider = { modeHeightProgress.value },
                                    // ★ 73.40 橫屏近7日支出跟手1:1：唔做卡內 scroll clip 縮高。
                                    // 列表本身已跟手指郁，卡內再按 scrollOffset 縮 visibleH
                                    // 係雙重計，滑少少就縮一大半、標題即刻冇咗。
                                    // 橫屏成張卡跟列表一齊郁，頂部遮擋交返列表 clip/模糊層。
                                    ignoreScrollClip = isLandscapeLedger || (isModeSwitching && !listState.isScrollInProgress),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                // ★ 73.79 只增加滾動內容中「近7日支出」卡底（週幾標籤）
                                // 到第一個日期 Header 頂部嘅淨間距；唔動置頂 Header、
                                // 摘要卡距離或列表 contentPadding。卡內已有 12dp 底 padding，
                                // 呢度係卡外額外 14dp（連同後面 1dp anchor，卡邊到日期約 15dp）。
                                Spacer(Modifier.height(14.dp))
                            } else {
                                Spacer(Modifier.height(0.dp))
                            }
                        }
                        item(key = "magic_top_anchor", contentType = "anchor") { Spacer(Modifier.height(1.dp)) }
                        if (displayGroups.isEmpty() && !showKeyboard) {
                            item(key = "__empty__", contentType = "empty") {
                                Box(Modifier.fillParentMaxWidth().padding(top = 80.dp), contentAlignment = Alignment.Center) {
                                    Text(if (filterMode) "冇符合篩選條件嘅記錄" else "仲未有記錄,撳右下角 + 新增", color = TEXT_SECONDARY)
                                }
                            }
                        } else {
                            listContent()
                        }
                    }
                }
            }
        }

        // ★ 73.24 橫屏左欄：三粒泡泡卡（結餘最大、收入、支出）直排成條
        // 左邊通道，固定大細、列表滾動唔縮細（唔跟直屏 compact 模式）。
        // 實色卡，列表唔會碌入佢後面，唔使模糊；z2 高過 header(1)，
        // 低過置頂日期 Header(90)／pie／全屏彈窗，互不重疊。
        if (isLandscapeLedger) {
            LandscapeStatsRail(
                income = totalIncome,
                expense = totalExpense,
                isFilterMode = filterMode,
                filteredCount = displayCount,
                selectedFilterCategory = filterCategory,
                filterMonth = filterMonth,
                currentMonthStr = currentMonthStr,
                avgExpense = avgExpense,
                avgMorningLabel = avgMorningLabel,
                avgAfternoonLabel = avgAfternoonLabel,
                avgIntervalLabel = avgIntervalLabel,
                filterTimeLabel = if (filterMode &&
                    (filterStartTimeMin > 0 || filterEndTimeMin < 1440)
                ) "${formatTimeMin(filterStartTimeMin)}-${formatTimeMin(filterEndTimeMin)}" else null,
                showFuture = showFuture,
                onToggleFuture = { onShowFutureChange(!showFuture) },
                onSettingsClick = { showTopSettingsSheet = true },
                onRefresh = onRefresh,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .zIndex(2f)
                    .width(LANDSCAPE_STATS_RAIL_WIDTH)
                    .fillMaxHeight()
                    // ★ 73.25 左邊留 12dp 呼吸位，泡泡卡／陰影唔貼邊唔裁切
                    .padding(start = 4.dp, top = topInsetDp + 6.dp, bottom = 10.dp) // ★ 73.37 左卡向左拉闊少少，右邊不動，鏡頭位由外層pad留
            )
        }

        // ===== 置頂日期 Header：root 層固定模糊帶（71.4）=====
        // 模糊帶固定喺 pin 位唔跟列表滾走；Header 停 TopStats 底永遠存在、永遠得一個；
        // 下一個 Header 嚟推走舊嗰個，舊嗰個喺帶頂裁走，唔准滾入 TopStats
        val pinned = pinnedState
        if (pinned != null) {
            val pinnedKey = pinned.key
            val headerHeightPxForBand = with(density) { LayerMath.HEADER_HEIGHT_DP.dp.toPx() }
            val maxBandPx = with(density) { LayerMath.PINNED_BAND_HEIGHT_DP.dp.toPx() }
            // ★ 72.8：帶高同 push 唔再用 composition 快照，改喺 layout 階段
            // 即時讀列表位置計。快照慢一拍嗰陣，下一個 Header 明明未埋身
            // （或者已經碌返落去），舊 Header 仲俾舊 push 推住縮入
            // TopStats 後面，停低都唔回復（72.7 真機 18 號 Header）。
            // layout 階段計：下一個 Header 頂未到 pin+60dp，push 必定 0，
            // Header 完整停喺 TopStats 底，唔縮細、唔穿入。
            val nextHeaderIndex = headerEntries.firstOrNull { it.value > pinned.index }?.value
            val liveGeometry = {
                val bandTop = computePinnedBandTop(pinned)
                val info = listState.layoutInfo
                val nextVisible = if (nextHeaderIndex != null) {
                    info.visibleItemsInfo.firstOrNull { it.index == nextHeaderIndex }
                } else null
                val nextRootY = if (nextVisible != null) {
                    LayerMath.itemRootY(listViewportTopInRoot, info.beforeContentPadding, nextVisible.offset)
                } else null
                // ★ 73.29 橫屏篩選：下一個 Header 位置計到去帶頂上面
                // （量度未更新）唔准令帶高變 0 消失，當佢未埋身處理
                val safeNextRootY = if (isLandscapeLedger && filterMode &&
                    nextRootY != null && nextRootY <= bandTop) null else nextRootY
                LayerMath.livePinnedGeometry(safeNextRootY, bandTop, headerHeightPxForBand, maxBandPx)
            }
            val pinnedStat = dayStats[pinnedKey] ?: DayStat(0.0, 0.0, false)
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    // z 最高（記賬頁內）：90 高過頂部 Column(1)/統計圖表/底部提示(20)，
                    // 只低過全屏彈窗(100/200)；帶頂喺 pin 位 clip 住，唔升過 pin 位遮 TopStats
                    .zIndex(90f)
                    // ★ 73.24 橫屏置頂帶淨覆蓋右欄，唔伸入左欄泡泡卡；
                    // 帶左邊同列表視口左邊同起點，模糊副本 X 零偏離
                    .padding(start = if (isLandscapeLedger) LANDSCAPE_LEDGER_RIGHT_START else 0.dp)
                    .fillMaxWidth()
                    .layout { measurable, constraints ->
                        val bandH = liveGeometry().first.roundToInt().coerceAtLeast(0)
                        val placeable = measurable.measure(
                            constraints.copy(minHeight = bandH, maxHeight = bandH)
                        )
                        layout(placeable.width, bandH) { placeable.placeRelative(0, 0) }
                    }
                    .offset {
                        // 帶頂用最新量度夾實：停 TopStats 底邊（篩選停成個 header 底），
                        // 量度更新嗰幀都唔准穿入統計／圖表區。
                        // 再加下限：量度未更新嗰幀 topStatsBottom 可能係舊細值，
                        // 帶頂唔准高過狀態欄底加縮細 chips 高度，唔准攝入 chips 行。
                        val bandTop = computePinnedBandTop(pinned)
                        IntOffset(0, (bandTop - rootTopInRoot).roundToInt())
                    }
                    .clipToBounds()
                    .drawBehind {
                        // 73.8：淡出位置用實際帶高 size.height 計（推走縮短時全濃到帶底），
                        // 副本平移對準 bandTop，唔用可能過時嘅 pinRootY
                        val bandTop = computePinnedBandTop(pinned)
                        val bandFadeStart = LayerMath.pinnedBlurFadeStartFraction(size.height, headerHeightPxForBand)
                        val blur = getCachedBlurEffect(96) // 72.8 蒙到讀唔出字
                        if (blur != null) {
                            listBlurLayer.renderEffect = blur
                            with(drawContext.canvas) {
                                saveLayer(
                                    androidx.compose.ui.geometry.Rect(0f, 0f, size.width, size.height),
                                    androidx.compose.ui.graphics.Paint()
                                )
                                withTransform({
                                    // 副本同實體零偏離：帶頂喺 bandTop，視口頂喺 listViewportTopInRoot
                                    translate(0f, LayerMath.blurCopyTranslateY(listViewportTopInRoot, bandTop))
                                }) {
                                    drawLayer(listBlurLayer)
                                }
                                // 模糊全濃只到 Header 底（60/88），淡出喺 Header 下面先開始，
                                // 唔准淡入 Header 本身令佢變模糊
                                drawRect(
                                    brush = Brush.verticalGradient(
                                        0f to Color.Black,
                                        bandFadeStart to Color.Black,
                                        1f to Color.Transparent
                                    ),
                                    blendMode = BlendMode.DstIn
                                )
                                restore()
                            }
                        }
                        val overlayAlpha = if (blur != null) 0.68f else 0.92f
                        drawRect(
                            brush = Brush.verticalGradient(
                                0f to SURFACE_BG.copy(alpha = overlayAlpha),
                                bandFadeStart to SURFACE_BG.copy(alpha = overlayAlpha),
                                1f to SURFACE_BG.copy(alpha = 0f)
                            )
                        )
                    }
            ) {
                Box(
                    Modifier.fillMaxWidth().height(60.dp)
                        .offset { IntOffset(0, liveGeometry().second.roundToInt()) }
                ) {
                    DayHeader(
                        dateKey = pinnedKey,
                        income = pinnedStat.income,
                        expense = pinnedStat.expense,
                        listState = listState,
                        onClick = { dateJumpInitialKey = pinnedKey }
                    )
                }
            }
        }

        // 狀態欄段：同頂部區同一模糊配方，畫喺列表上面，副本零偏離；
        // 列表喺最頂嗰陣唔畫，唔准有蒙層常駐
        // 73.1：狀態欄模糊段只喺頁面自己食 inset 嗰陣畫；還款吧出現時
        // 吧背景已蓋住狀態欄，呢段高跟 topInsetDp 收去 0，唔蒙 TopStats
        val statusInsetPx = with(density) { topInsetDp.toPx() }
        if (statusInsetPx > 0f) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    // ★ 73.24 橫屏狀態欄模糊段淨覆蓋右欄（左欄係實色卡，
                    // 後面冇滾動內容，唔使蒙）；X 起點同列表一致零偏離
                    .padding(start = if (isLandscapeLedger) LANDSCAPE_LEDGER_RIGHT_START else 0.dp)
                    .fillMaxWidth()
                    .height(topInsetDp)
                    .drawBehind {
                        // 73.4：同頂部區一樣唔 early-return，狀態欄段同頂部區
                        // 連貫一種模糊，唔留罅位斷層
                        statusBlurLayer.renderEffect = getCachedBlurEffect(96) // 72.8 蒙到讀唔出字
                        with(drawContext.canvas) {
                            saveLayer(
                                androidx.compose.ui.geometry.Rect(0f, 0f, size.width, size.height),
                                androidx.compose.ui.graphics.Paint()
                            )
                            translate(0f, LayerMath.blurCopyTranslateY(listViewportTopInRoot, rootTopInRoot))
                            drawLayer(statusBlurLayer)
                            translate(0f, -LayerMath.blurCopyTranslateY(listViewportTopInRoot, rootTopInRoot))
                            drawRect(
                                brush = Brush.verticalGradient(
                                    0f to Color.Black,
                                    1f to Color.Black
                                ),
                                blendMode = BlendMode.DstIn
                            )
                            restore()
                        }
                        drawRect(SURFACE_BG.copy(alpha = 0.68f))
                    }
            )
        }

        Box(
            modifier = Modifier.align(Alignment.BottomCenter)
                // ★ 73.24 橫屏底部漸變淨覆蓋右欄，唔蒙左欄泡泡卡底
                .padding(start = if (isLandscapeLedger) LANDSCAPE_LEDGER_RIGHT_START else 0.dp)
                .fillMaxWidth().height(200.dp)
                .background(Brush.verticalGradient(colorStops = arrayOf(
                    0.00f to SURFACE_BG.copy(alpha = 0f), 0.50f to SURFACE_BG.copy(alpha = 0f),
                    0.70f to SURFACE_BG.copy(alpha = 0.45f), 0.88f to SURFACE_BG.copy(alpha = 0.88f), 1.00f to SURFACE_BG
                )))
        )
        FanMenuOverlay(progressProvider = { fanMenuProgress.value }, centerProvider = { fanMenuCenterState.value }, touchProvider = { fanMenuTouchState.value })
    }
}

// ==========================================
// ★ TopStats & Helper Composables (零重組 GPU 優化版)
// ==========================================

enum class StatBlockType { CAT, INC, EXP, AVG, BAL, COUNT, TIME_AM, TIME_PM, INTERVAL }
private data class BlockGeometry(val x: Dp, val y: Dp, val w: Dp, val h: Dp)

@Composable
fun TopStats(
    hasIncome: Boolean, hasExpense: Boolean,
    income: Double, expense: Double,
    isFilterMode: Boolean = false, filteredCount: Int? = null,
    showCategory: Boolean = false, categoryName: String = "",
    selectedFilterCategory: String? = null,
    avgExpense: Double? = null,
    avgMorningLabel: String? = null,
    avgAfternoonLabel: String? = null,
    avgIntervalLabel: String? = null,
    animateValues: Boolean = false,
    isCompact: Boolean = false
) {
    val balance = income - expense
    val targetBalColor = if (balance >= 0) COLOR_INCOME else COLOR_EXPENSE

    val activeBlocks = remember(
        showCategory, income, expense, avgExpense, balance, isFilterMode, filteredCount,
        avgMorningLabel, avgAfternoonLabel, avgIntervalLabel, selectedFilterCategory
    ) {
        val list = mutableListOf<StatBlockType>()
        if (isFilterMode) {
            if ((filteredCount ?: 0) > 0) list.add(StatBlockType.COUNT)
            if (income != 0.0) list.add(StatBlockType.INC)
            if (expense != 0.0) list.add(StatBlockType.EXP)
            // 類別「全部」時資訊太多，唔顯示每項平均；揀咗類別先顯示
            if (selectedFilterCategory != null && (avgExpense ?: 0.0) > 0.0) list.add(StatBlockType.AVG)
            if (avgIntervalLabel != null) list.add(StatBlockType.INTERVAL)
            if (avgMorningLabel != null) list.add(StatBlockType.TIME_AM)
            if (avgAfternoonLabel != null) list.add(StatBlockType.TIME_PM)
        } else {
            if (showCategory) list.add(StatBlockType.CAT)
            if (income != 0.0) list.add(StatBlockType.INC)
            if (expense != 0.0) list.add(StatBlockType.EXP)
            if ((avgExpense ?: 0.0) > 0.0) list.add(StatBlockType.AVG)
            if (balance != 0.0) list.add(StatBlockType.BAL)
        }
        if (list.isEmpty() && isFilterMode) list.add(StatBlockType.COUNT)
        list
    }
    val isCurrentMonthEmpty = !isFilterMode && activeBlocks.isEmpty()

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = if (isCompact) 0.dp else 4.dp, bottom = if (isCompact) 2.dp else 4.dp)
    ) {
        val totalW = maxWidth

        val geoMapPair = remember(activeBlocks, totalW) {
            val nGapX = 6.dp
            val nGapY = 2.dp
            val nRowH = 52.dp
            val nMap = mutableMapOf<StatBlockType, BlockGeometry>()
            val nRows = when (activeBlocks.size) {
                0 -> emptyList()
                1, 2, 3 -> listOf(activeBlocks)
                4 -> listOf(activeBlocks.take(2), activeBlocks.drop(2))
                5 -> listOf(activeBlocks.take(3), activeBlocks.drop(3))
                6 -> listOf(activeBlocks.take(3), activeBlocks.drop(3))
                7 -> listOf(activeBlocks.take(4), activeBlocks.drop(4))
                8 -> listOf(activeBlocks.take(4), activeBlocks.drop(4))
                else -> listOf(activeBlocks.take(4), activeBlocks.drop(4))
            }
            nRows.forEachIndexed { rIdx, row ->
                val w = (totalW - nGapX * (row.size - 1).coerceAtLeast(0)) / row.size
                val y = (nRowH + nGapY) * rIdx
                row.forEachIndexed { cIdx, block ->
                    val x = (w + nGapX) * cIdx
                    nMap[block] = BlockGeometry(x, y, w, nRowH)
                }
            }

            val cGapX = 8.dp
            val cGapY = 8.dp
            val cRowH = 34.dp
            val cMap = mutableMapOf<StatBlockType, BlockGeometry>()

            val chunked = activeBlocks.chunked(3)
            chunked.forEachIndexed { rIdx, rowBlocks ->
                val cy = (cRowH + cGapY) * rIdx
                val itemW = (totalW - cGapX * 2) / 3
                val rowContentW = itemW * rowBlocks.size + cGapX * (rowBlocks.size - 1).coerceAtLeast(0)
                val startX = ((totalW - rowContentW) / 2).coerceAtLeast(0.dp)
                rowBlocks.forEachIndexed { cIdx, block ->
                    val cx = startX + (itemW + cGapX) * cIdx
                    cMap[block] = BlockGeometry(cx, cy, itemW, cRowH)
                }
            }
            Pair(nMap, cMap)
        }

        val nMap = geoMapPair.first
        val cMap = geoMapPair.second

        val nMaxY = nMap.values.maxOfOrNull { it.y + it.h } ?: 52.dp
        val cMaxY = cMap.values.maxOfOrNull { it.y + it.h } ?: 34.dp

        // ★ 唔用 `by` 解構，將 State 延遲到 layout / draw 階段先讀，避免整棵樹每幀重組
        val animHeightState = animateDpAsState(
            targetValue = if (isCompact) cMaxY else nMaxY,
            animationSpec = MASTER_SPRING_DP,
            label = "containerH"
        )
        val progressState = animateFloatAsState(
            targetValue = if (isCompact) 1f else 0f,
            animationSpec = MASTER_SPRING_FLOAT,
            label = "compactP"
        )
        val progressProvider = remember(progressState) { { progressState.value } }

        val allPossibleBlocks = remember {
            listOf(
                StatBlockType.COUNT, StatBlockType.CAT, StatBlockType.INC, StatBlockType.EXP,
                StatBlockType.AVG, StatBlockType.BAL, StatBlockType.TIME_AM, StatBlockType.TIME_PM,
                StatBlockType.INTERVAL
            )
        }

        Box(
            Modifier
                .fillMaxWidth()
                .layout { measurable, constraints ->
                    val hPx = animHeightState.value.roundToPx().coerceAtLeast(0)
                    val placeable = measurable.measure(
                        constraints.copy(minHeight = hPx, maxHeight = hPx)
                    )
                    layout(placeable.width, hPx) {
                        placeable.placeRelative(0, 0)
                    }
                }
        ) {
            androidx.compose.animation.AnimatedVisibility(
                visible = isCurrentMonthEmpty,
                enter = fadeIn(tween(250)) + scaleIn(spring(0.85f, 300f), initialScale = 0.92f),
                exit = fadeOut(tween(200)) + scaleOut(spring(0.85f, 300f), targetScale = 0.92f),
                modifier = Modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(10.dp)),
                        // chips 純透明：唔畫自己背景，模糊交由模糊層處理（72.6）
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "本月尚未有紀錄",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = TEXT_SECONDARY
                    )
                }
            }

            allPossibleBlocks.forEach { block ->
                val isVisible = activeBlocks.contains(block)

                var memNGeo by remember { mutableStateOf(BlockGeometry(0.dp, 0.dp, 0.dp, 0.dp)) }
                var memCGeo by remember { mutableStateOf(BlockGeometry(0.dp, 0.dp, 0.dp, 0.dp)) }

                LaunchedEffect(nMap[block]) { nMap[block]?.let { memNGeo = it } }
                LaunchedEffect(cMap[block]) { cMap[block]?.let { memCGeo = it } }

                val nGeo = nMap[block] ?: memNGeo
                val cGeo = cMap[block] ?: memCGeo
                val targetGeo = if (isCompact) cGeo else nGeo

                // ★ 單次彈簧動畫（移除原本 progress + animateDpAsState 嘅雙重動畫）
                val xState = animateDpAsState(targetGeo.x, MASTER_SPRING_DP, label = "x_$block")
                val yState = animateDpAsState(targetGeo.y, MASTER_SPRING_DP, label = "y_$block")
                val wState = animateDpAsState(targetGeo.w, MASTER_SPRING_DP, label = "w_$block")
                val hState = animateDpAsState(targetGeo.h, MASTER_SPRING_DP, label = "h_$block")

                androidx.compose.animation.AnimatedVisibility(
                    visible = isVisible,
                    enter = fadeIn(tween(250)) + scaleIn(spring(0.85f, 300f), initialScale = 0.7f),
                    exit = fadeOut(tween(200)) + scaleOut(spring(0.85f, 300f), targetScale = 0.7f),
                    modifier = Modifier.layout { measurable, _ ->
                        val wPx = wState.value.roundToPx().coerceAtLeast(0)
                        val hPx = hState.value.roundToPx().coerceAtLeast(0)
                        val placeable = measurable.measure(Constraints.fixed(wPx, hPx))
                        layout(wPx, hPx) {
                            placeable.placeRelative(
                                xState.value.roundToPx(),
                                yState.value.roundToPx()
                            )
                        }
                    }
                ) {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(10.dp))
                            // chips 純透明：唔畫自己背景，模糊交由模糊層處理（72.6）
                    ) {
                        when (block) {
                            StatBlockType.COUNT -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.Numbers,
                                iconColorNormal = BRAND_PRIMARY,
                                labelNormal = "筆數",
                                valueNormal = "${filteredCount ?: 0}",
                                valueColorNormal = BRAND_PRIMARY,
                                showDollar = false,
                                animateValues = animateValues,
                                isCount = true
                            )
                            StatBlockType.CAT -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = CATEGORY_STYLES[categoryName]?.icon ?: Icons.Default.Category,
                                iconColorNormal = CATEGORY_STYLES[categoryName]?.fgColor ?: TEXT_PRIMARY,
                                labelNormal = "類別",
                                valueNormal = categoryName,
                                valueColorNormal = TEXT_PRIMARY,
                                showDollar = false,
                                animateValues = animateValues
                            )
                            StatBlockType.INC -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.TrendingUp,
                                iconColorNormal = COLOR_INCOME,
                                labelNormal = "收入",
                                valueNormal = formatAmountNoDecimal(income),
                                valueColorNormal = COLOR_INCOME,
                                animateValues = animateValues
                            )
                            StatBlockType.EXP -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.TrendingDown,
                                iconColorNormal = COLOR_EXPENSE,
                                labelNormal = "支出",
                                valueNormal = formatAmountNoDecimal(expense),
                                valueColorNormal = COLOR_EXPENSE,
                                animateValues = animateValues
                            )
                            StatBlockType.AVG -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.Receipt,
                                iconColorNormal = Color(0xFFF59E0B),
                                labelNormal = when {
                                    !isFilterMode -> "均支"
                                    selectedFilterCategory == "飲食" -> "每餐平均"
                                    else -> "每項平均"
                                },
                                valueNormal = formatAmountNoDecimal(avgExpense ?: 0.0),
                                valueColorNormal = Color(0xFFF59E0B),
                                animateValues = animateValues
                            )
                            StatBlockType.BAL -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.AccountBalanceWallet,
                                iconColorNormal = targetBalColor,
                                labelNormal = "結餘",
                                valueNormal = formatAmountNoDecimal(balance),
                                valueColorNormal = targetBalColor,
                                animateValues = animateValues
                            )
                            StatBlockType.TIME_AM -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.WbSunny,
                                iconColorNormal = Color(0xFFF59E0B),
                                labelNormal = "上午均時",
                                valueNormal = avgMorningLabel ?: "--:--",
                                valueColorNormal = Color(0xFFF59E0B),
                                showDollar = false,
                                animateValues = animateValues
                            )
                            StatBlockType.TIME_PM -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.NightsStay,
                                iconColorNormal = Color(0xFF6366F1),
                                labelNormal = "下午均時",
                                valueNormal = avgAfternoonLabel ?: "--:--",
                                valueColorNormal = Color(0xFF6366F1),
                                showDollar = false,
                                animateValues = animateValues
                            )
                            StatBlockType.INTERVAL -> AnimatedStatBlock(
                                compactProgressProvider = progressProvider,
                                iconNormal = Icons.Default.Schedule,
                                iconColorNormal = Color(0xFF14B8A6),
                                labelNormal = "平均間隔",
                                valueNormal = avgIntervalLabel ?: "--",
                                valueColorNormal = Color(0xFF14B8A6),
                                showDollar = false,
                                animateValues = animateValues
                            )
                        }
                    }
                }
            }

            // 縮細模式欄間分隔線：每行三欄之間一截細細短短、淺淺色嘅豎線，
            // 跟縮細進度淡入；展開模式進度 0，完全唔畫，唔影響其他模式
            Box(
                Modifier
                    .fillMaxSize()
                    .drawBehind {
                        val p = progressProvider().coerceIn(0f, 1f)
                        if (p <= 0.01f || activeBlocks.size < 2) return@drawBehind
                        val cGapX = 8.dp.toPx()
                        val cGapY = 8.dp.toPx()
                        val cRowH = 34.dp.toPx()
                        val itemW = (size.width - cGapX * 2) / 3f
                        val lineH = 14.dp.toPx()
                        val lineColor = Color(0xFF9CA3AF).copy(alpha = 0.35f * p)
                        activeBlocks.chunked(3).forEachIndexed { rIdx, rowBlocks ->
                            if (rowBlocks.size < 2) return@forEachIndexed
                            val rowContentW = itemW * rowBlocks.size + cGapX * (rowBlocks.size - 1)
                            val startX = ((size.width - rowContentW) / 2f).coerceAtLeast(0f)
                            val cy = (cRowH + cGapY) * rIdx + cRowH / 2f
                            for (cIdx in 0 until rowBlocks.size - 1) {
                                val x = startX + itemW * (cIdx + 1) + cGapX * cIdx + cGapX / 2f
                                drawLine(
                                    color = lineColor,
                                    start = androidx.compose.ui.geometry.Offset(x, cy - lineH / 2f),
                                    end = androidx.compose.ui.geometry.Offset(x, cy + lineH / 2f),
                                    strokeWidth = 1.dp.toPx(),
                                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                                )
                            }
                        }
                    }
            )
        }
    }
}

// ★ 73.24 橫屏記賬頁左欄：三粒泡泡卡直排（結餘最大、收入、支出），
// 成條左邊通道。固定大細：用 weight 分成條高度，列表點滾都唔縮細，
// 唔跟直屏 TopStats 嘅 compact 縮細模式。篩選模式額外資訊（筆數／
// 平均／間隔／均時）用標題下面一行細字保留，唔另外加卡。
@Composable
private fun LandscapeStatsRail(
    income: Double,
    expense: Double,
    isFilterMode: Boolean,
    filteredCount: Int?,
    selectedFilterCategory: String?,
    filterMonth: String?,
    currentMonthStr: String,
    avgExpense: Double?,
    avgMorningLabel: String?,
    avgAfternoonLabel: String?,
    avgIntervalLabel: String?,
    filterTimeLabel: String? = null,
    showFuture: Boolean,
    onToggleFuture: () -> Unit,
    onSettingsClick: () -> Unit,
    onRefresh: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val balance = income - expense
    val balanceColor = if (balance >= 0) COLOR_INCOME else COLOR_EXPENSE

    fun monthLabel(key: String?): String {
        if (key.isNullOrBlank()) return "全年"
        val y = key.substringBefore("-")
        val m = key.substringAfter("-", "").trimStart('0')
        return if (y.length == 4 && m.isNotEmpty()) "${y}年${m}月" else key
    }
    val title = if (isFilterMode) {
        listOfNotNull(selectedFilterCategory, monthLabel(filterMonth)).joinToString(" · ")
    } else {
        monthLabel(currentMonthStr)
    }
    // 篩選模式額外資訊一行細字（同直屏 TopStats 篩選 blocks 同一套條件）
    val filterExtra = if (!isFilterMode) null else listOfNotNull(
        filteredCount?.takeIf { it > 0 }?.let { "${it}筆" },
        avgExpense?.takeIf { selectedFilterCategory != null && it > 0.0 }
            ?.let { "平均 \$${formatAmountNoDecimal(it)}" },
        avgIntervalLabel?.let { "間隔 $it" },
        avgMorningLabel?.let { "上午均時 $it" },
        avgAfternoonLabel?.let { "下午均時 $it" },
        filterTimeLabel?.let { "時間 $it" }
    ).joinToString(" · ").ifEmpty { null }

    Column(modifier = modifier) {
        // 標題行：月份／篩選條件 ＋ 眼（顯示未來）／設定兩個圓掣
        // ★ 73.25 隱藏／設定掣默認收埋：喺左欄頂部橫掃先顯示，
        // 再掃收返（同直屏掃 TopStats 一樣），唔長期霸位。
        // 篩選模式左上「篩選／年月」文字唔顯示，畀位資訊泡同泡泡卡。
        var railButtonsShown by remember { mutableStateOf(false) }
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 4.dp, end = 2.dp)
                .heightIn(min = if (railButtonsShown) 34.dp else 0.dp)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { change, drag ->
                        change.consume()
                        if (drag < -6f) railButtonsShown = true
                        else if (drag > 6f) railButtonsShown = false
                    }
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ★ 73.26 「本月總覽」同年月唔顯示，左欄頂唔留空位
            Spacer(Modifier.weight(1f))
            androidx.compose.animation.AnimatedVisibility(
                visible = railButtonsShown,
                enter = fadeIn(tween(180)) + androidx.compose.animation.expandHorizontally(tween(220)),
                exit = fadeOut(tween(150)) + androidx.compose.animation.shrinkHorizontally(tween(200))
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(34.dp).clip(CircleShape)
                            .background(SURFACE_CARD.copy(alpha = 0.82f))
                            .border(0.5.dp, DIVIDER_COLOR, CircleShape)
                            .clickable { onToggleFuture() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (showFuture) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            "顯示未來項目",
                            tint = if (showFuture) BRAND_PRIMARY else TEXT_TERTIARY,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier.size(34.dp).clip(CircleShape)
                            .background(SURFACE_CARD.copy(alpha = 0.82f))
                            .border(0.5.dp, DIVIDER_COLOR, CircleShape)
                            .clickable { onSettingsClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Settings, "設定",
                            tint = TEXT_SECONDARY, modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier.size(34.dp).clip(CircleShape)
                            .background(SURFACE_CARD.copy(alpha = 0.82f))
                            .border(0.5.dp, DIVIDER_COLOR, CircleShape)
                            .clickable { onRefresh() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Refresh, "檢查更新",
                            tint = TEXT_SECONDARY, modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
        // ★ 73.28 入／出篩選左欄卡片大小流暢無縫過渡：資訊泡
        // expand/shrink spring 動畫，三粒泡泡 weight 跟住平滑變大細，
        // 唔閃一下；退出時保留最後內容做收起動畫
        var lastFilterExtra by remember { mutableStateOf<String?>(null) }
        if (filterExtra != null) lastFilterExtra = filterExtra
        androidx.compose.animation.AnimatedVisibility(
            visible = filterExtra != null,
            enter = androidx.compose.animation.expandVertically(
                animationSpec = spring(dampingRatio = 0.9f, stiffness = 300f),
                expandFrom = Alignment.Top) + fadeIn(tween(200)),
            exit = androidx.compose.animation.shrinkVertically(
                animationSpec = spring(dampingRatio = 0.9f, stiffness = 340f),
                shrinkTowards = Alignment.Top) + fadeOut(tween(150))
        ) {
            // ★ 73.25 資訊泡分行排：一項一行（筆數／間隔／均時分開），
            // 左標籤右數值，唔再塞埋一串睇到亂
            Column(
                // ★ 73.27 左欄幾粒泡泡圓角統一 30dp（同結餘／收入／支出一樣）
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(30.dp))
                    .background(SURFACE_CARD)
                    .border(0.5.dp, DIVIDER_COLOR, RoundedCornerShape(30.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                // ★ 73.28 左標題同右數值顏色統一、深色啲（TEXT_PRIMARY），
                // 唔好標題淺色過數值
                (filterExtra ?: lastFilterExtra ?: "").split(" · ").forEach { item ->
                    val parts = item.split(" ", limit = 2)
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = if (parts.size > 1) parts[0] else item,
                            fontSize = 11.sp, fontWeight = FontWeight.Bold,
                            color = TEXT_PRIMARY, maxLines = 1,
                            modifier = Modifier.weight(1f)
                        )
                        if (parts.size > 1) Text(
                            text = parts[1],
                            fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                            color = TEXT_PRIMARY, maxLines = 1
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(6.dp))

        // ★ 73.38 結餘/收入/支出金額字體統一：按三者最長金額計同一字號
        val unifiedAmountSize = run {
            val maxLen = listOf(balance, income, expense).maxOf { formatAmountNoDecimal(it).length }
            22.sp * when { maxLen <= 5 -> 0.82f; maxLen <= 7 -> 0.66f; maxLen <= 9 -> 0.56f; else -> 0.48f }
        }
        // 結餘：最大粒，實色卡＋收入／支出比例條
        LandscapeStatBubble(
            icon = Icons.Default.AccountBalanceWallet,
            label = "結餘",
            amount = balance,
            amountColor = balanceColor,
            containerColor = SURFACE_CARD,
            iconContainerColor = balanceColor.copy(alpha = 0.12f),
            amountFontSize = unifiedAmountSize,
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Spacer(Modifier.height(6.dp))
        LandscapeStatBubble(
            icon = Icons.Default.TrendingUp,
            label = "收入",
            amount = income,
            amountColor = COLOR_INCOME,
            // ★ 73.27 實色底（唔用半透明）：半透明底俾泡泡自己嘅陰影
            // 透出嚟，外圈暗、內層淺，好似有個內層正方形 box。
            // 溝白做實色，成粒同一顏色、一層過，跟結餘泡泡一樣。
            containerColor = lerp(SURFACE_CARD, COLOR_INCOME, 0.16f),
            iconContainerColor = lerp(SURFACE_CARD, COLOR_INCOME, 0.28f),
            amountFontSize = unifiedAmountSize,
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Spacer(Modifier.height(6.dp))
        LandscapeStatBubble(
            icon = Icons.Default.TrendingDown,
            label = "支出",
            amount = expense,
            amountColor = COLOR_EXPENSE,
            // ★ 73.27 同收入：實色底，成粒同一顏色，冇內層 box
            containerColor = lerp(SURFACE_CARD, COLOR_EXPENSE, 0.16f),
            iconContainerColor = lerp(SURFACE_CARD, COLOR_EXPENSE, 0.28f),
            amountFontSize = unifiedAmountSize,
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
    }
}

@Composable
private fun LandscapeStatBubble(
    icon: ImageVector,
    label: String,
    amount: Double,
    amountColor: Color,
    containerColor: Color,
    iconContainerColor: Color,
    amountFontSize: TextUnit,
    modifier: Modifier = Modifier
) {
    val bubbleShape = RoundedCornerShape(30.dp)
    Row(
        modifier = modifier
            .shadow(2.dp, bubbleShape, clip = false)
            .clip(bubbleShape)
            .background(containerColor)
            .border(1.dp, Color.White.copy(alpha = 0.85f), bubbleShape)
            // ★ 73.25 橫屏高度有限：上下 padding 收窄，金額唔再俾
            // 泡泡底裁走／遮住，完整清晰顯示
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
        // ★ 73.35 一行：標籤左、數字右，唔再上下排俾底裁走
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(26.dp).clip(CircleShape)
                    .background(iconContainerColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = amountColor, modifier = Modifier.size(17.dp))
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = label,
                fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = TEXT_PRIMARY, maxLines = 1
            )
        }
        Spacer(Modifier.weight(1f))
        Column {
            val amountText = formatAmountNoDecimal(amount)
            val fittedSize = amountFontSize // ★ 73.38 三粒統一字號，唔再按各自長度縮
            OdometerAmountText(
                text = if (amountText.startsWith("-")) "-\$" + amountText.substring(1)
                       else "\$" + amountText,
                color = amountColor,
                fontSize = fittedSize,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

private data class OdometerToken(val key: String, val ch: Char)

private fun parseOdometerTokens(text: String): List<OdometerToken> {
    val firstDigitIdx = text.indexOfFirst { it.isDigit() }
    if (firstDigitIdx < 0) {
        return text.mapIndexed { i, c -> OdometerToken("raw_$i", c) }
    }
    val lastDigitIdx = text.indexOfLast { it.isDigit() }
    val prefix = text.substring(0, firstDigitIdx)
    val body = text.substring(firstDigitIdx, lastDigitIdx + 1)
    val suffix = text.substring(lastDigitIdx + 1)

    val result = mutableListOf<OdometerToken>()
    prefix.forEachIndexed { i, c -> result.add(OdometerToken("pre_$i", c)) }

    val dotIdx = body.indexOf('.')
    val intPart = if (dotIdx >= 0) body.substring(0, dotIdx) else body
    val decPart = if (dotIdx >= 0) body.substring(dotIdx + 1) else null

    val intTokens = mutableListOf<OdometerToken>()
    var digitPosFromRight = 0
    var sepCount = 0
    for (i in intPart.length - 1 downTo 0) {
        val c = intPart[i]
        if (c.isDigit()) {
            intTokens.add(OdometerToken("int_d_$digitPosFromRight", c))
            digitPosFromRight++
        } else {
            intTokens.add(OdometerToken("int_s_${digitPosFromRight}_${sepCount++}", c))
        }
    }
    intTokens.reverse()
    result.addAll(intTokens)

    if (decPart != null) {
        result.add(OdometerToken("dot", '.'))
        decPart.forEachIndexed { i, c -> result.add(OdometerToken("dec_$i", c)) }
    }

    suffix.forEachIndexed { i, c -> result.add(OdometerToken("suf_$i", c)) }
    return result
}

@Composable
private fun OdometerAmountText(
    text: String,
    color: Color,
    fontSize: androidx.compose.ui.unit.TextUnit,
    fontWeight: FontWeight = FontWeight.ExtraBold,
    modifier: Modifier = Modifier
) {
    val hasDigits = remember(text) { text.any { it.isDigit() } }
    if (!hasDigits) {
        Text(
            text = text,
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            maxLines = 1,
            softWrap = false,
            modifier = modifier
        )
        return
    }

    val tokens = remember(text) { parseOdometerTokens(text) }
    val baseStyle = remember(fontSize, fontWeight) {
        TextStyle(
            fontSize = fontSize,
            fontWeight = fontWeight,
            // ★ 73.25 lineHeight 留足，數字下半截唔俾裁切
            lineHeight = fontSize * 1.2f,
            fontFeatureSettings = "tnum"
        )
    }

    Row(
        modifier = modifier.animateContentSize(
            animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing)
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        tokens.forEach { token ->
            key(token.key) {
                if (token.ch.isDigit()) {
                    OdometerDigit(
                        digit = token.ch - '0',
                        style = baseStyle,
                        color = color
                    )
                } else {
                    Text(
                        text = token.ch.toString(),
                        style = baseStyle,
                        color = color,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
private fun OdometerDigit(
    digit: Int,
    style: TextStyle,
    color: Color
) {
    val clampedDigit = digit.coerceIn(0, 9)
    val anim = remember { Animatable(clampedDigit.toFloat()) }
    val rollEasing = remember {
        androidx.compose.animation.core.CubicBezierEasing(0.18f, 0.88f, 0.24f, 1f)
    }

    LaunchedEffect(clampedDigit) {
        val target = clampedDigit.toFloat()
        val dist = kotlin.math.abs(target - anim.value)
        if (dist < 0.001f) return@LaunchedEffect

        // 按實際格數順向／反向滾動（例如 3→5 順滾 2 格、7→5 反滾 2 格）
        val durationMs = (220 + (dist * 55f).roundToInt()).coerceIn(240, 620)
        anim.animateTo(
            targetValue = target,
            animationSpec = tween(durationMillis = durationMs, easing = rollEasing)
        )
    }

    val floorVal by remember {
        derivedStateOf {
            kotlin.math.floor(anim.value.coerceIn(0f, 9f).toDouble()).toInt()
        }
    }
    val upperDigit = floorVal.coerceIn(0, 9)
    val lowerDigit = (floorVal + 1).coerceIn(0, 9)

    Box(
        modifier = Modifier.graphicsLayer { clip = true },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "8",
            style = style,
            color = Color.Transparent,
            maxLines = 1,
            softWrap = false
        )
        Text(
            text = upperDigit.toString(),
            style = style,
            color = color,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.graphicsLayer {
                val frac = (anim.value.coerceIn(0f, 9f) - floorVal).coerceIn(0f, 1f)
                translationY = -frac * size.height
                alpha = if (frac >= 0.999f) 0f else 1f
            }
        )
        Text(
            text = lowerDigit.toString(),
            style = style,
            color = color,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.graphicsLayer {
                val frac = (anim.value.coerceIn(0f, 9f) - floorVal).coerceIn(0f, 1f)
                translationY = (1f - frac) * size.height
                alpha = if (frac <= 0.001f) 0f else 1f
            }
        )
    }
}

@Composable
private fun AnimatedStatBlock(
    compactProgressProvider: () -> Float,
    iconNormal: ImageVector,
    iconColorNormal: Color,
    labelNormal: String,
    valueNormal: String,
    valueColorNormal: Color,
    showDollar: Boolean = true,
    animateValues: Boolean = false,
    isCount: Boolean = false,
    modifier: Modifier = Modifier
) {
    val finalValueString = if (showDollar) {
        if (valueNormal.startsWith("-")) "-$" + valueNormal.substring(1) else "$" + valueNormal
    } else {
        valueNormal
    }

    androidx.compose.ui.layout.Layout(
        content = {
            Icon(
                iconNormal,
                null,
                tint = iconColorNormal,
                modifier = Modifier
                    .size(16.dp)
                    .graphicsLayer {
                        alpha = (1f - compactProgressProvider() * 2f).coerceIn(0f, 1f)
                    }
            )
            Text(
                text = labelNormal,
                fontSize = 11.sp,
                color = TEXT_PRIMARY,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.graphicsLayer {
                    val p = compactProgressProvider().coerceIn(0f, 1f)
                    // 筆數縮細時同圖示同步淡出隱藏「筆數」，其他 chips 照舊由淺灰過渡到深黑
                    alpha = if (isCount) {
                        0.62f * (1f - p * 2f).coerceIn(0f, 1f)
                    } else {
                        0.62f + 0.38f * p
                    }
                }
            )
            // ★ 固定 19.sp 排版一次，動畫期間由 GPU placeRelativeWithLayer 縮放，每位數字獨立雙向滾動
            OdometerAmountText(
                text = finalValueString,
                color = valueColorNormal,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold
            )
            if (isCount) {
                Text(
                    text = "筆",
                    color = valueColorNormal,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            } else {
                Spacer(Modifier.size(0.dp))
            }
        },
        modifier = modifier.fillMaxSize()
    ) { measurables, constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val iconP = measurables[0].measure(loose)
        val labelP = measurables[1].measure(loose)
        val valueP = measurables[2].measure(loose)
        val unitP = measurables[3].measure(loose)

        layout(constraints.maxWidth, constraints.maxHeight) {
            fun lerpI(a: Int, b: Int, p: Float) = (a + (b - a) * p).roundToInt()

            val p = compactProgressProvider().coerceIn(0f, 1f)
            // 19.sp -> 13.sp 嘅精確縮放比例
            val valueScale = 1f - (6f / 19f) * p
            val countReveal = if (isCount) ((p - 0.5f) * 2f).coerceIn(0f, 1f) else 0f

            val titleGapNormal = 4.dp.roundToPx()
            val topRowWNormal = iconP.width + titleGapNormal + labelP.width
            val topRowXNormal = (constraints.maxWidth - topRowWNormal) / 2
            val topRowHNormal = maxOf(iconP.height, labelP.height)
            val topRowYNormal = (constraints.maxHeight / 2) - topRowHNormal + 1.dp.roundToPx()

            val nIconX = topRowXNormal
            val nLabelX = nIconX + iconP.width + titleGapNormal
            val nIconY = topRowYNormal + (topRowHNormal - iconP.height) / 2
            val nLabelY = topRowYNormal + (topRowHNormal - labelP.height) / 2
            val nValueX = (constraints.maxWidth - valueP.width) / 2
            val nValueY = (constraints.maxHeight / 2) + 1.dp.roundToPx()

            val gapCompact = 6.dp.roundToPx()
            val scaledValW = (valueP.width * valueScale).roundToInt()
            val scaledUnitW = if (isCount) (unitP.width * valueScale * countReveal).roundToInt() else 0
            val cTotalW = if (isCount) {
                scaledValW + scaledUnitW
            } else {
                labelP.width + gapCompact + scaledValW
            }
            val cStartX = (constraints.maxWidth - cTotalW) / 2

            val cLabelX = if (isCount) nLabelX else cStartX
            val cIconX = if (isCount) nIconX else cLabelX
            val cLabelY = (constraints.maxHeight - labelP.height) / 2
            val cValueVisualLeft = if (isCount) cStartX else (cLabelX + labelP.width + gapCompact)
            val cValueX = cValueVisualLeft - (valueP.width - scaledValW) / 2
            val cValueY = (constraints.maxHeight - valueP.height) / 2

            val placedValueX = lerpI(nValueX, cValueX, p)
            val placedValueY = lerpI(nValueY, cValueY, p)

            iconP.placeRelative(lerpI(nIconX, cIconX, p), lerpI(nIconY, cLabelY, p))
            labelP.placeRelative(lerpI(nLabelX, cLabelX, p), lerpI(nLabelY, cLabelY, p))
            valueP.placeRelativeWithLayer(placedValueX, placedValueY) {
                scaleX = valueScale
                scaleY = valueScale
            }
            if (isCount && countReveal > 0.01f) {
                val unitScaledFullW = (unitP.width * valueScale).roundToInt()
                val actualValueVisualRight = placedValueX + (valueP.width + scaledValW) / 2
                val unitX = actualValueVisualRight - (unitP.width - unitScaledFullW) / 2
                val unitY = placedValueY + (valueP.height - unitP.height) / 2
                unitP.placeRelativeWithLayer(unitX, unitY) {
                    scaleX = valueScale
                    scaleY = valueScale
                    alpha = countReveal
                }
            }
        }
    }
}

private data class FilterMonthSlotInfo(
    val slotIndex: Int,
    val yearKey: String?,
    val isStackedInYear: Boolean,
    val isYearStackTop: Boolean,
    val stackLayer: Int,
    val inYearOrder: Int
)

private data class DeckChipKey(val isMonth: Boolean, val value: String?)

// 第一粒 chip delay=0，起步即全速；後面 chip 仍按 index 錯開 20ms。
// 用減速曲線，避免 ease-in-out 開頭斜率過低，令第一下好似停咗半秒先郁。
private val DeckEaseInOut = CubicBezierEasing(0.0f, 0.0f, 0.2f, 1f)

// 跟手逐段收起：高度 = 自然高度 × (1 - progress)，內容貼頂裁剪，進度喺 layout 階段先讀
private fun Modifier.collapseSection(
    progressProvider: () -> Float,
    onNaturalHeight: (Float) -> Unit
): Modifier = this
    .layout { measurable, constraints ->
        val placeable = measurable.measure(
            constraints.copy(minHeight = 0, maxHeight = androidx.compose.ui.unit.Constraints.Infinity)
        )
        onNaturalHeight(placeable.height.toFloat())
        val progress = progressProvider().coerceIn(0f, 1f)
        val h = (placeable.height * (1f - progress)).toInt().coerceAtLeast(0)
        layout(placeable.width, h) {
            placeable.placeRelative(0, 0)
        }
    }
    .clipToBounds()
    .graphicsLayer {
        alpha = (1f - progressProvider().coerceIn(0f, 1f) * 1.2f).coerceIn(0f, 1f)
    }

@Composable
fun FilterDeckArea(
    categories: List<String?>,
    selectedCategory: String?,
    months: List<String>,
    selectedMonth: String?,
    isExpanded: Boolean,
    categoryExpanded: Boolean = isExpanded,
    dateExpanded: Boolean = isExpanded,
    onToggleExpand: () -> Unit,
    onToggleCategory: () -> Unit = onToggleExpand,
    onToggleDate: () -> Unit = onToggleExpand,
    onCategorySelect: (String?) -> Unit,
    onMonthSelect: (String?) -> Unit,
    collapseProgressProvider: () -> Float = { if (isExpanded) 0f else 1f },
    onCollapseDistanceChanged: (Float) -> Unit = {},
    // ★ 73.24 橫屏篩選最佳化：右欄闊、高度矜貴，chips 6 欄一排
    // 少啲行、矮少少；直屏預設 4 欄 34dp 完全唔郁
    columns: Int = 4,
    chipHeightDp: androidx.compose.ui.unit.Dp = 34.dp
) {
    val gap = 6.dp
    val chipH = chipHeightDp
    val currentYearStr = remember { getTimestampMeta(System.currentTimeMillis()).year.toString() }
    var expandedOtherYears by remember { mutableStateOf(emptySet<String>()) }

    // 日期組完全收合時，將非當年月份重設返預設堆疊狀態。
    LaunchedEffect(dateExpanded) {
        if (!dateExpanded && expandedOtherYears.isNotEmpty()) {
            expandedOtherYears = emptySet()
        }
    }

    val safeCategories = remember(categories) { categories.distinct() }
    val monthList = remember(months) { listOf<String?>(null) + months.distinct() }

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val totalWidth = maxWidth
        val chipW = ((totalWidth - gap * (columns - 1)) / columns).coerceAtLeast(0.dp)

        val catRows = (safeCategories.size + columns - 1) / columns

        val monthLayout = remember(monthList, selectedMonth, expandedOtherYears, currentYearStr) {
            val firstMonthByYear = mutableMapOf<String, String>()
            for (m in monthList) {
                val yr = m?.substringBefore("-")?.takeIf { it.length == 4 } ?: continue
                if (yr != currentYearStr && yr !in firstMonthByYear) {
                    firstMonthByYear[yr] = m
                }
            }

            val topMonthByYear = mutableMapOf<String, String>()
            for ((yr, firstM) in firstMonthByYear) {
                val selYr = selectedMonth?.substringBefore("-")
                topMonthByYear[yr] = if (selYr == yr && selectedMonth != null) selectedMonth else firstM
            }

            var nextSlot = 0
            val yearStackSlot = mutableMapOf<String, Int>()
            val yearTotalSeen = mutableMapOf<String, Int>()
            val yearNonTopSeen = mutableMapOf<String, Int>()

            val infos = monthList.map { m ->
                val yr = m?.substringBefore("-")?.takeIf { it.length == 4 }
                val isOtherYear = yr != null && yr != currentYearStr
                val isStacked = isOtherYear && yr !in expandedOtherYears
                if (!isStacked) {
                    FilterMonthSlotInfo(
                        slotIndex = nextSlot++,
                        yearKey = yr,
                        isStackedInYear = false,
                        isYearStackTop = false,
                        stackLayer = 0,
                        inYearOrder = 0
                    )
                } else {
                    val slot = yearStackSlot.getOrPut(yr!!) { nextSlot++ }
                    val order = yearTotalSeen[yr] ?: 0
                    yearTotalSeen[yr] = order + 1
                    val isTop = (m == topMonthByYear[yr])
                    val layer = if (isTop) {
                        0
                    } else {
                        val nt = yearNonTopSeen[yr] ?: 0
                        yearNonTopSeen[yr] = nt + 1
                        (nt % 2) + 1
                    }
                    FilterMonthSlotInfo(
                        slotIndex = slot,
                        yearKey = yr,
                        isStackedInYear = true,
                        isYearStackTop = isTop,
                        stackLayer = layer,
                        inYearOrder = order
                    )
                }
            }
            infos to nextSlot
        }

        val monthSlotInfos = monthLayout.first
        val totalMonthSlots = monthLayout.second
        val monthRows = (totalMonthSlots + columns - 1) / columns

        // ★ 73.30 年份收起唔再露層次邊，唔使再預多 2dp 畀後面嗰層
        val catGridHeightDp = (catRows * (chipH + gap).value).dp
        val monthGridHeightDp = (monthRows * (chipH + gap).value).dp
        val catSectionHeightDp = if (categoryExpanded) catGridHeightDp else chipH
        val monthSectionHeightDp = if (dateExpanded) monthGridHeightDp else chipH
        val naturalHeightDp = when {
            categoryExpanded && dateExpanded -> catGridHeightDp + 8.dp + monthGridHeightDp
            categoryExpanded -> catGridHeightDp + 8.dp + chipH
            dateExpanded -> chipH + 8.dp + monthGridHeightDp
            else -> chipH
        }
        val collapsedHeight = chipH + 8.dp
        val density = LocalDensity.current
        LaunchedEffect(naturalHeightDp, collapsedHeight) {
            onCollapseDistanceChanged(
                with(density) { (naturalHeightDp - collapsedHeight).toPx() }
            )
        }

        // ── Chips 重排動畫：單一共享進度驅動全部 Chip ──
        // 目標位置（dp 浮點座標）：類別 + 月份一齊計，全部同步移動
        val catDeckX = if (columns > 4) 0f else (totalWidth.value / 4) - (chipW.value / 2)
        val monthDeckX = if (columns > 4) totalWidth.value - chipW.value else (totalWidth.value * 3 / 4) - (chipW.value / 2)
        val monthStartY = catSectionHeightDp.value + 8f
        // 類別展開時，收合嘅日期觸發列要排喺類別網格下方；類別收合時兩個觸發列並排頂部。
        val collapsedMonthY = if (categoryExpanded) catGridHeightDp.value + 8f else 0f

        val expandedPositions = remember(
            safeCategories, monthList, monthSlotInfos,
            selectedCategory, selectedMonth, chipW, totalWidth, catRows, columns,
            categoryExpanded, monthStartY
        ) {
            val map = mutableMapOf<DeckChipKey, Offset>()
            safeCategories.forEachIndexed { idx, cat ->
                val col = idx % columns
                val row = idx / columns
                map[DeckChipKey(false, cat)] =
                    Offset(col * (chipW + gap).value, row * (chipH + gap).value)
            }
            monthList.forEachIndexed { idx, m ->
                val slotInfo = monthSlotInfos[idx]
                val col = slotInfo.slotIndex % columns
                val row = slotInfo.slotIndex / columns
                // ★ 73.30 堆疊改箭嘴：年份收起唔再露層次邊，後面月份完全藏喺面嗰張後面
                val yearStaggerX = 0f
                val yearStaggerY = 0f
                map[DeckChipKey(true, m)] = Offset(
                    col * (chipW + gap).value + yearStaggerX,
                    monthStartY + row * (chipH + gap).value + yearStaggerY
                )
            }
            map.toMap()
        }
        val collapsedCatPositions = remember(
            safeCategories, catDeckX
        ) {
            val map = mutableMapOf<DeckChipKey, Offset>()
            safeCategories.forEach { cat ->
                map[DeckChipKey(false, cat)] = Offset(catDeckX, 0f)
            }
            map.toMap()
        }
        val collapsedMonthPositions = remember(
            monthList, monthDeckX, collapsedMonthY
        ) {
            val map = mutableMapOf<DeckChipKey, Offset>()
            monthList.forEach { m ->
                map[DeckChipKey(true, m)] = Offset(monthDeckX, collapsedMonthY)
            }
            map.toMap()
        }
        val targetPositions = remember(
            expandedPositions, collapsedCatPositions, collapsedMonthPositions,
            categoryExpanded, dateExpanded
        ) {
            buildMap {
                safeCategories.forEach { cat ->
                    val key = DeckChipKey(false, cat)
                    put(key, if (categoryExpanded) expandedPositions.getValue(key) else collapsedCatPositions.getValue(key))
                }
                monthList.forEach { m ->
                    val key = DeckChipKey(true, m)
                    put(key, if (dateExpanded) expandedPositions.getValue(key) else collapsedMonthPositions.getValue(key))
                }
            }
        }
        val targetHeightF = naturalHeightDp.value

        // 畫面實際顯示位置只由動畫迴圈更新：目標改變嗰一幀仍然顯示舊位置（即起始位），唔會跳去中途
        var displayedPositions by remember { mutableStateOf(targetPositions) }
        var displayedAlphas by remember { mutableStateOf(targetPositions.keys.associateWith { 1f }) }
        var displayedHeightF by remember { mutableFloatStateOf(targetHeightF) }

        LaunchedEffect(targetPositions, targetHeightF) {
            val startPositions = displayedPositions
            val startAlphas = displayedAlphas
            val startHeight = displayedHeightF
            val allKeys = startPositions.keys + targetPositions.keys
            fun deckAnchor(key: DeckChipKey) =
                if (key.isMonth) Offset(monthDeckX, 0f) else Offset(catDeckX, 0f)
            // 新 Chip 由牌堆錨點出發行完整路線；消失嘅 Chip 返去牌堆錨點並淡出，唔會突然彈走
            val startMap = allKeys.associateWith { k -> startPositions[k] ?: deckAnchor(k) }
            val endMap = allKeys.associateWith { k -> targetPositions[k] ?: deckAnchor(k) }
            val startAlphaMap = allKeys.associateWith { k -> startAlphas[k] ?: 0f }
            fun isSelectedDeckKey(k: DeckChipKey): Boolean =
                if (k.isMonth) k.value == selectedMonth else k.value == selectedCategory
            fun endAlphaFor(k: DeckChipKey): Float = when {
                k !in targetPositions -> 0f
                // 手動收合某一組時，只保留該組已選觸發列；其他 chips 用動畫淡出。
                !k.isMonth && !categoryExpanded && !isSelectedDeckKey(k) -> 0f
                k.isMonth && !dateExpanded && !isSelectedDeckKey(k) -> 0f
                else -> 1f
            }
            val endAlphaMap = allKeys.associateWith { endAlphaFor(it) }
            if (startMap == endMap && startAlphaMap == endAlphaMap && startHeight == targetHeightF) {
                displayedPositions = targetPositions
                displayedAlphas = endAlphaMap
                displayedHeightF = targetHeightF
                return@LaunchedEffect
            }
            // 第 0 幀：全部 Chip 釘喺各自嘅起始位置，之後先連續插值
            displayedPositions = startMap
            displayedAlphas = startAlphaMap
            displayedHeightF = startHeight
            // ★ 73.54 逐個 delay 再收細：每粒只錯開 20ms，避免堆疊展開時後面 chips 遲滯過明顯。
            val orderMap = allKeys.withIndex().associate { (i, k) -> k to i }
            val perChipDelayMs = 20
            val staggerTotalMs = 280 + (allKeys.size - 1).coerceIn(0, 10) * perChipDelayMs
            Animatable(0f).animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = staggerTotalMs, easing = DeckEaseInOut)
            ) {
                val elapsedMs = value * staggerTotalMs
                fun chipProgress(k: DeckChipKey): Float {
                    val delayMs = (orderMap[k] ?: 0).coerceAtMost(10) * perChipDelayMs
                    return ((elapsedMs - delayMs) / 280f).coerceIn(0f, 1f)
                }
                displayedPositions = allKeys.associateWith { k ->
                    val from = startMap.getValue(k)
                    val to = endMap.getValue(k)
                    val p = chipProgress(k)
                    Offset(lerp(from.x, to.x, p), lerp(from.y, to.y, p))
                }
                displayedAlphas = allKeys.associateWith { k ->
                    lerp(startAlphaMap.getValue(k), endAlphaMap.getValue(k), chipProgress(k))
                }
                displayedHeightF = lerp(startHeight, targetHeightF, value)
            }
            displayedPositions = targetPositions
            displayedAlphas = endAlphaMap
            displayedHeightF = targetHeightF
        }

        Box(
            Modifier
                .fillMaxWidth()
                .layout { measurable, constraints ->
                    // 高度跟手：展開高度同收起高度之間按收起進度插值
                    val progress = collapseProgressProvider().coerceIn(0f, 1f)
                    val hDp = lerp(displayedHeightF, collapsedHeight.value, progress) // ★ 73.40 高度跟動畫，唔跳
                    val hPx = hDp.dp.roundToPx().coerceAtLeast(0)
                    val placeable = measurable.measure(
                        constraints.copy(minHeight = hPx, maxHeight = hPx)
                    )
                    layout(placeable.width, hPx) {
                        placeable.placeRelative(0, 0)
                    }
                }
        ) {
            // 觸發列本身已經可點擊；不再用全屏覆蓋層，避免遮擋單組展開時嘅 chip 選擇。

            // 類別 Chips（包括動畫期間退場緊嘅舊 Chip，等佢行完先消失）
            val renderedCats = (safeCategories + displayedPositions.keys
                .filter { !it.isMonth }
                .map { it.value })
                .distinct()
            renderedCats.forEach { cat ->
                key("cat_" + (cat ?: "__all__")) {
                    val chipKey = DeckChipKey(false, cat)
                    val isCurrent = chipKey in targetPositions
                    val pos = displayedPositions[chipKey] ?: targetPositions[chipKey] ?: Offset(catDeckX, 0f)
                    val alpha = displayedAlphas[chipKey] ?: 1f
                    val isSelected = cat == selectedCategory
                    val idx = safeCategories.indexOf(cat)
                    val expPos = expandedPositions[chipKey]
                    val collPos = collapsedCatPositions[chipKey]
                    // 已選取 Chip 全程最高層級（100），移動全程繪製喺所有 Chip 之上，唔會被遮擋
                    val z = when {
                        isSelected -> 100f
                        isCurrent -> 1f - idx * 0.01f
                        else -> 0.5f
                    }
                    Box(
                        Modifier
                            .zIndex(z)
                            .graphicsLayer {
                                // 跟手逐段收起：位置按進度喺展開位同牌堆位之間插值
                                val progress = collapseProgressProvider().coerceIn(0f, 1f)
                                val px = if (collPos != null)
                                    lerp(pos.x, collPos.x, progress) else pos.x
                                val py = if (collPos != null)
                                    lerp(pos.y, collPos.y, progress) else pos.y
                                translationX = px.dp.toPx()
                                translationY = py.dp.toPx()
                                // 非已選收起時淡走，唔留堆疊層次
                                this.alpha = alpha * if (isSelected) 1f else (1f - progress)
                            }
                            .width(chipW)
                            .height(chipH)
                    ) {
                        AnimatedFilterChip(
                            selected = isSelected,
                            label = cat ?: "全部",
                            showArrow = isSelected && (!categoryExpanded || !isExpanded),
                            arrowExpanded = categoryExpanded && isExpanded,
                            // ★ 73.30 篩選類別 chips 前面加對應 icon（跟返 CATEGORY_STYLES，
                            // 「全部」用 Category）；月份 chips 唔加
                            icon = cat?.let { CATEGORY_STYLES[it]?.icon } ?: Icons.Default.Category,
                            iconTint = cat?.let { CATEGORY_STYLES[it]?.fgColor },
                            fillWidth = true,
                            onClick = {
                                if (isCurrent) {
                                    when {
                                        !categoryExpanded || !isExpanded -> onToggleCategory()
                                        isSelected -> onToggleCategory()
                                        else -> onCategorySelect(cat)
                                    }
                                }
                            }
                        )
                    }
                }
            }

            // 月份 Chips
            val renderedMonths = (monthList + displayedPositions.keys
                .filter { it.isMonth }
                .map { it.value })
                .distinct()
            renderedMonths.forEach { m ->
                key("mon_" + (m ?: "__all__")) {
                    val chipKey = DeckChipKey(true, m)
                    val isCurrent = chipKey in targetPositions
                    val idx = monthList.indexOf(m)
                    val slotInfo = if (idx >= 0) monthSlotInfos[idx] else null
                    val pos = displayedPositions[chipKey] ?: targetPositions[chipKey] ?: Offset(monthDeckX, 0f)
                    val alpha = displayedAlphas[chipKey] ?: 1f
                    val isSelected = m == selectedMonth
                    val expPos = expandedPositions[chipKey]
                    val collPos = collapsedMonthPositions[chipKey]
                    val z = when {
                        isSelected -> 90f
                        slotInfo != null && dateExpanded && slotInfo.isStackedInYear -> {
                            if (slotInfo.isYearStackTop) 5f else (4f - slotInfo.inYearOrder * 0.01f)
                        }
                        isCurrent -> 1f - idx * 0.01f
                        else -> 0.5f
                    }

                    // 非當年月份堆疊時一律只顯示「xxxx年」（例如 2027年），展開後先顯示月份
                    val chipLabel = when {
                        m == null -> "全年"
                        slotInfo != null && dateExpanded && slotInfo.isStackedInYear && slotInfo.yearKey != null -> "${slotInfo.yearKey}年"
                        else -> formatMonthLabel(m)
                    }

                    Box(
                        Modifier
                            .zIndex(z)
                            .graphicsLayer {
                                // 跟手逐段收起：位置按進度喺展開位同牌堆位之間插值
                                val progress = collapseProgressProvider().coerceIn(0f, 1f)
                                val px = if (collPos != null)
                                    lerp(pos.x, collPos.x, progress) else pos.x
                                val py = if (collPos != null)
                                    lerp(pos.y, collPos.y, progress) else pos.y
                                translationX = px.dp.toPx()
                                translationY = py.dp.toPx()
                                // 非已選收起淡走；年份堆疊後面月份完全唔露邊
                                this.alpha = alpha * when {
                                    slotInfo != null && dateExpanded && slotInfo.isStackedInYear ->
                                        if (slotInfo.isYearStackTop) 1f else 0f
                                    isSelected -> 1f
                                    else -> (1f - progress)
                                }
                            }
                            .width(chipW)
                            .height(chipH)
                    ) {
                        AnimatedFilterChip(
                            selected = isSelected,
                            label = chipLabel,
                            showArrow = isSelected && (
                                !dateExpanded || !isExpanded ||
                                    (dateExpanded && slotInfo?.isStackedInYear == true && slotInfo.isYearStackTop)
                            ),
                            arrowExpanded = dateExpanded && isExpanded &&
                                slotInfo?.isStackedInYear != true,
                            fillWidth = true,
                            onClick = {
                                if (isCurrent && slotInfo != null) {
                                    when {
                                        !dateExpanded || !isExpanded -> onToggleDate()
                                        slotInfo.isStackedInYear && slotInfo.yearKey != null -> {
                                            expandedOtherYears = expandedOtherYears + slotInfo.yearKey
                                        }
                                        isSelected -> onToggleDate()
                                        else -> onMonthSelect(m)
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

// 🟢 核心：全局統一嘅物理彈簧，保證高度、位置、大小、內部排版「完美同步」
private val MASTER_SPRING_DP = spring<Dp>(dampingRatio = 0.85f, stiffness = 300f)
private val MASTER_SPRING_FLOAT = spring<Float>(dampingRatio = 0.85f, stiffness = 300f)

@Composable
fun WeeklyExpenseChart(
    data: List<WeeklyExpenseDay>,
    listState: LazyListState,
    introProgress: Float,
    filterCollapseProgressProvider: () -> Float = { 0f },
    ignoreScrollClip: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val chartHeight = 178.dp
    val horizontalPadding = 16.dp
    val innerPadding = 12.dp
    val titleGap = 4.dp
    val labelRowHeight = 20.dp

    val density = LocalDensity.current
    val chartHeightPx = remember(density) { with(density) { chartHeight.toPx() } }

    val maxAmount = remember(data) {
        data.maxOfOrNull { it.amount }?.coerceAtLeast(0.0001) ?: 0.0001
    }
    val totalAmount = remember(data) { data.sumOf { it.amount } }
    // ★ 73.14 柱高永遠按 7 日最大支出嗰條設為最高（頂滿），其他按比例；
    // 左邊數字軸頂＝最大支出實際數值、中間一半、底 0，同柱頂對齊
    val axisMax = if (maxAmount <= 0.001) 100.0 else maxAmount
    fun axisLabel(v: Double): String = when {
        v >= 1000 -> {
            val k = kotlin.math.round(v / 100.0) / 10.0
            if (k == k.toInt().toDouble()) "${k.toInt()}K" else "${k}K"
        }
        else -> kotlin.math.round(v).toInt().toString()
    }

    val latestIgnoreScrollClip by rememberUpdatedState(ignoreScrollClip)
    // 滾動偏移：只反映「用戶手動滾動」造成的裁切。橫屏唔用卡內裁切時，
    // 唔好讀 listState.layoutInfo，避免每幀滾動都觸發 chart 重組／量度。
    val scrollOffsetPxState = remember(listState, chartHeightPx, latestIgnoreScrollClip) {
        derivedStateOf {
            if (latestIgnoreScrollClip) return@derivedStateOf 0f
            val info = listState.layoutInfo.visibleItemsInfo
                .firstOrNull { it.key == "weekly_chart" }
            if (info == null) 0f
            else (-info.offset).toFloat().coerceIn(0f, chartHeightPx)
        }
    }

    // ★ 當前選中柱 index（null = 無選中）
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(data) { selectedIndex = null }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .layout { measurable, constraints ->
                val collapsed = filterCollapseProgressProvider().coerceIn(0f, 1f)
                val rawBoxH = (chartHeightPx * (1f - collapsed)).roundToInt().coerceAtLeast(0)
                if (rawBoxH <= 0) {
                    // 保留 1px 佔位（唔繪製），防止 LazyColumn 跳過 index 0 鎖去 index 1
                    layout(constraints.maxWidth, 1) {}
                } else if (latestIgnoreScrollClip) {
                    // 橫屏由 LazyColumn 視口負責遮頂；卡內保持完整高度、貼頂放置，
                    // 唔再按列表 offset 縮 visibleH 或將內容向下推。
                    val placeable = measurable.measure(
                        constraints.copy(minHeight = rawBoxH, maxHeight = rawBoxH)
                    )
                    layout(constraints.maxWidth, rawBoxH) {
                        placeable.placeRelative(0, 0)
                    }
                } else {
                    val scrollOff = scrollOffsetPxState.value
                    val visibleH = (rawBoxH - scrollOff).roundToInt().coerceIn(0, rawBoxH)
                    if (visibleH <= 0) {
                        layout(constraints.maxWidth, rawBoxH) {}
                    } else {
                        val placeable = measurable.measure(
                            constraints.copy(minHeight = visibleH, maxHeight = visibleH)
                        )
                        layout(constraints.maxWidth, rawBoxH) {
                            placeable.placeRelative(0, rawBoxH - visibleH)
                        }
                    }
                }
            }
            .padding(horizontal = horizontalPadding)
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(34.dp)) // ★ 73.34 同上面卡片大圓角一致
                .background(SURFACE_CARD.copy(alpha = 0.82f))
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .layout { measurable, constraints ->
                        val fullH = chartHeightPx.roundToInt()
                        val placeable = measurable.measure(
                            constraints.copy(minHeight = fullH, maxHeight = fullH)
                        )
                        val containerH = if (constraints.hasBoundedHeight) {
                            constraints.maxHeight.coerceAtLeast(0)
                        } else {
                            fullH
                        }
                        // 退出篩選時 y=0 由頂部露出標題；平時手動向上捲動維持貼底收縮
                        val y = if (latestIgnoreScrollClip) 0 else (containerH - fullH)
                        layout(placeable.width, containerH) {
                            placeable.placeRelative(0, y)
                        }
                    }
                    .padding(horizontal = innerPadding, vertical = innerPadding)
            ) {
                    // ── 標題行
                    Row(
                        Modifier.fillMaxWidth().wrapContentHeight(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "近 7 日支出",
                            fontSize = 13.sp,
                            // ★ 明確加大 lineHeight，俾中文字有足夠高度
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = TEXT_PRIMARY,
                            // ★ 移除 includeFontPadding，用返系統預設，避免內部裁切
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            text = "合計 $${formatAmountNoDecimal(totalAmount)}",
                            fontSize = 12.sp,
                            // ★ 同樣加大 lineHeight
                            lineHeight = 18.sp,
                            color = TEXT_SECONDARY,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                    Spacer(Modifier.height(titleGap))

                    // ── 柱體區（含浮標層）：左邊數字軸上中下三個數，bar 區縮窄唔遮
                    Row(Modifier.fillMaxWidth().weight(1f)) {
                    Column(
                        Modifier.width(36.dp).fillMaxHeight().padding(end = 4.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(axisLabel(axisMax), fontSize = 10.sp, color = TEXT_SECONDARY, maxLines = 1)
                        Text(axisLabel(axisMax / 2), fontSize = 10.sp, color = TEXT_SECONDARY, maxLines = 1)
                        Text("0", fontSize = 10.sp, color = TEXT_SECONDARY, maxLines = 1)
                    }
                    BoxWithConstraints(
                        Modifier.weight(1f).fillMaxHeight()
                    ) {
                        val areaWPx = with(density) { maxWidth.toPx() }
                        val selIdx = selectedIndex

                        // 記住最後選中嘅位置 + 金額，令淡出動畫穩定
                        var lastCxRatio by remember { mutableFloatStateOf(0.5f) }
                        var lastAmountText by remember { mutableStateOf("") }
                        LaunchedEffect(selIdx) {
                            if (selIdx != null && selIdx in data.indices) {
                                lastCxRatio = (selIdx + 0.5f) / data.size
                                lastAmountText = "$${formatAmountNoDecimal(data[selIdx].amount)}"
                            }
                        }
                        // 水平平滑跟隨
                        val animatedCxRatio by animateFloatAsState(
                            targetValue = lastCxRatio,
                            animationSpec = spring(dampingRatio = 0.85f, stiffness = 400f),
                            label = "weeklyBubbleCx"
                        )
                        // 透明度淡入淡出
                        val bubbleAlpha by animateFloatAsState(
                            targetValue = if (selIdx != null && selIdx in data.indices) 1f else 0f,
                            animationSpec = tween(160, easing = FastOutSlowInEasing),
                            label = "weeklyBubbleAlpha"
                        )

                        // 柱體 Row
                        Row(
                            Modifier
                                .fillMaxSize()
                                .pointerInput(data.size) {
                                    if (data.isEmpty()) return@pointerInput
                                    awaitEachGesture {
                                        val down = awaitFirstDown(requireUnconsumed = false)
                                        val w = size.width.toFloat()
                                        val h = size.height.toFloat()
                                        if (w <= 0f) return@awaitEachGesture
                                        val cw = w / data.size

                                        val downIdx = (down.position.x / cw).toInt()
                                        if (downIdx in data.indices) selectedIndex = downIdx

                                        var dragging = false
                                        while (true) {
                                            val event = awaitPointerEvent()
                                            val change = event.changes
                                                .firstOrNull { it.id == down.id } ?: break

                                            if (!change.pressed || change.isConsumed) {
                                                selectedIndex = null
                                                break
                                            }

                                            val pos = change.position
                                            val totalDx = abs(pos.x - down.position.x)
                                            val totalDy = abs(pos.y - down.position.y)

                                            if (!dragging && totalDx > viewConfiguration.touchSlop && totalDx > totalDy) {
                                                dragging = true
                                            }

                                            if (dragging) change.consume()

                                            if (pos.x < 0f || pos.x > w || pos.y < 0f || pos.y > h) {
                                                selectedIndex = null
                                            } else {
                                                selectedIndex = (pos.x / cw).toInt().coerceIn(0, data.size - 1)
                                            }
                                        }
                                    }
                                },
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.Bottom
                        ) {
                            val anySelected = selIdx != null
                            data.forEachIndexed { idx, day ->
                                WeeklyExpenseBarBody(
                                    day = day,
                                    maxAmount = axisMax,
                                    introProgress = introProgress,
                                    isSelected = selIdx == idx,
                                    isAnySelected = anySelected,
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                )
                            }
                        }

                        // ★ 浮標層
                        Box(
                            modifier = Modifier
                                .graphicsLayer { alpha = bubbleAlpha }
                                .layout { measurable, outerConstraints ->
                                    val placeable = measurable.measure(
                                        outerConstraints.copy(
                                            minWidth = 0,
                                            maxWidth = Constraints.Infinity
                                        )
                                    )
                                    layout(outerConstraints.maxWidth, placeable.height) {
                                        val cx = areaWPx * animatedCxRatio
                                        val maxLeft = (outerConstraints.maxWidth - placeable.width).coerceAtLeast(0)
                                        val x = (cx - placeable.width / 2f).roundToInt().coerceIn(0, maxLeft)
                                        placeable.placeRelative(x, 0)
                                    }
                                }
                        ) {
                            Box(
                                Modifier
                                    .widthIn(min = 40.dp)
                                    .height(22.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(BRAND_PRIMARY_DARK)
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = lastAmountText,
                                    fontSize = 10.sp,
                                    lineHeight = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFDFDFD),
                                    maxLines = 1,
                                    softWrap = false,
                                    letterSpacing = (-0.3).sp
                                )
                            }
                        }
                    }
                    }

                    // ── 日期行（左邊留返數字軸闊度對齊 bar）
                    Row(
                        Modifier.fillMaxWidth().padding(start = 36.dp).heightIn(min = labelRowHeight),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        data.forEach { day ->
                            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                                Text(
                                    text = day.weekdayChar,
                                    fontSize = 11.sp,
                                    // ★ 設定充足嘅行高，移除 includeFontPadding
                                    lineHeight = 16.sp,
                                    color = if (day.isToday) BRAND_PRIMARY_DARK else TEXT_SECONDARY,
                                    fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                        }
                    }
                }
            }
        }
    }
}

private val PARTICLE_COLORS = listOf(
    BRAND_PRIMARY, BRAND_PRIMARY_DARK, Color(0xFF818CF8), Color(0xFFFBBF24), Color(0xFF34D399)
)

@Composable
fun AnimatedRecordItem(
    animateOnMount: Boolean,
    isDeleting: Boolean = false,
    content: @Composable () -> Unit
) {
    var everDeleting by remember { mutableStateOf(isDeleting) }
    LaunchedEffect(animateOnMount, isDeleting) {
        when {
            animateOnMount -> everDeleting = false
            isDeleting -> everDeleting = true
        }
    }

    if (!animateOnMount && !everDeleting) {
        Box(Modifier.fillMaxWidth().height(72.dp)) { content() }
        return
    }

    val density = LocalDensity.current
    val maxHeightPx = remember(density) { with(density) { 72.dp.toPx() } }
    val heightAnim = remember { Animatable(if (animateOnMount) 0f else maxHeightPx) }
    val scaleAnim = remember { Animatable(if (animateOnMount) 0.85f else 1f) }
    val alphaAnim = remember { Animatable(if (animateOnMount) 0f else 1f) }
    val translateYAnim = remember { Animatable(if (animateOnMount) 40f else 0f) }

    LaunchedEffect(animateOnMount, isDeleting) {
        if (isDeleting) {
            launch {
                translateYAnim.animateTo(16f,
                    spring(dampingRatio = 0.85f, stiffness = 220f))
            }
            launch { alphaAnim.animateTo(0f, tween(320, easing = FastOutSlowInEasing)) }
            delay(260)
            launch {
                heightAnim.animateTo(0f, spring(dampingRatio = 1f, stiffness = 250f))
            }
            launch {
                scaleAnim.animateTo(0.85f,
                    spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow))
            }
        } else if (animateOnMount) {
            delay(30)
            launch {
                heightAnim.animateTo(maxHeightPx,
                    spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow))
            }
            launch {
                scaleAnim.animateTo(1f,
                    spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow))
            }
            launch { alphaAnim.animateTo(1f, tween(300, easing = FastOutSlowInEasing)) }
            launch {
                translateYAnim.animateTo(0f,
                    spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow))
            }
        }
    }

    val heightDp = with(density) { heightAnim.value.toDp() }

    Box(Modifier.fillMaxWidth().height(heightDp).clipToBounds()) {
        Box(
            modifier = Modifier.fillMaxWidth().height(72.dp).graphicsLayer {
                alpha = alphaAnim.value
                scaleX = scaleAnim.value
                scaleY = scaleAnim.value
                translationY = translateYAnim.value
            }
        ) { content() }

        if (isDeleting) {
            val particleProgress = remember { Animatable(0f) }
            LaunchedEffect(Unit) {
                particleProgress.animateTo(1f, tween(550, easing = FastOutSlowInEasing))
            }
            val particles = remember {
                val random = Random(42)
                List(60) { Triple(random.nextFloat(), random.nextFloat(), (random.nextFloat() - 0.5f) * 280f) }
            }
            Canvas(modifier = Modifier.matchParentSize()) {
                val prog = particleProgress.value
                if (prog <= 0f) return@Canvas
                val w = size.width
                val h = 72.dp.toPx()
                particles.forEachIndexed { idx, (rx, ry, angle) ->
                    val startX = rx * w
                    val startY = ry * h
                    val dist = prog * 300f
                    val rad = Math.toRadians(angle.toDouble())
                    val px = startX + dist * kotlin.math.cos(rad).toFloat()
                    val py = startY + dist * kotlin.math.sin(rad).toFloat() - prog * 100f
                    val pAlpha = (1f - prog).coerceIn(0f, 1f)
                    val pRadius = (1.6.dp.toPx() * (1f - prog * 0.4f)).coerceAtLeast(0.5f)
                    drawCircle(
                        color = PARTICLE_COLORS[idx % PARTICLE_COLORS.size].copy(alpha = pAlpha),
                        radius = pRadius, center = Offset(px, py)
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryTotalHint(hint: AfterSaveHint, visible: Boolean) {
    val isIncome = hint.category == INCOME_CATEGORY
    val bgColor = if (isIncome) Color(0xFFD1FAE5) else Color(0xFFFEE2E2)
    val fgColor = if (isIncome) COLOR_INCOME else COLOR_EXPENSE
    val icon = if (isIncome) Icons.Default.TrendingUp else Icons.Default.TrendingDown

    val prefixText = if (isIncome) {
        "今個月「${hint.category}」共收入 "
    } else {
        "今個月「${hint.category}」共支出 "
    }
    val amountText = remember(hint.recordId, hint.monthTotal) {
        formatAmount(hint.monthTotal)
    }
    val dotIndex = remember(amountText) { amountText.indexOf('.') }
    val integerPart = remember(amountText, dotIndex) {
        if (dotIndex >= 0) amountText.substring(0, dotIndex) else amountText
    }
    val decimalPart = remember(amountText, dotIndex) {
        if (dotIndex >= 0) amountText.substring(dotIndex) else ""
    }
    val digitCount = remember(integerPart) {
        integerPart.count { it.isDigit() }
    }
    val digitScales = remember(hint.recordId, digitCount) {
        List(digitCount) { Animatable(1f) }
    }
    val maxScale = 3.6f

    LaunchedEffect(hint.recordId, visible) {
        if (!visible || digitScales.isEmpty()) return@LaunchedEffect
        digitScales.forEach { it.snapTo(1f) }
        delay(200)
        for (anim in digitScales) {
            anim.animateTo(
                targetValue = maxScale,
                animationSpec = tween(durationMillis = 120, easing = FastOutSlowInEasing)
            )
            anim.animateTo(
                targetValue = 1.0f,
                animationSpec = tween(durationMillis = 130, easing = FastOutSlowInEasing)
            )
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(250)) + expandVertically(tween(250), expandFrom = Alignment.Top),
        exit = fadeOut(tween(250)) + shrinkVertically(tween(250), shrinkTowards = Alignment.Top),
        modifier = Modifier.zIndex(10f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .background(bgColor, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = fgColor, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                text = prefixText,
                fontSize = 12.sp,
                color = fgColor,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                softWrap = false
            )
            var currentDigitIdx = 0
            integerPart.forEach { ch ->
                if (ch.isDigit()) {
                    val idx = currentDigitIdx++
                    val scale = digitScales[idx].value
                    val isEnlarged = scale > 1.05f
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.zIndex(if (isEnlarged) 2f else 0f)
                    ) {
                        Text(
                            text = ch.toString(),
                            fontSize = 12.sp,
                            color = Color.Transparent,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = ch.toString(),
                            fontSize = 12.sp,
                            color = fgColor,
                            fontWeight = if (isEnlarged) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                                transformOrigin = TransformOrigin(0.5f, 0.55f)
                            }
                        )
                    }
                } else {
                    Text(
                        text = ch.toString(),
                        fontSize = 12.sp,
                        color = fgColor,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
            if (decimalPart.isNotEmpty()) {
                Text(
                    text = decimalPart,
                    fontSize = 12.sp,
                    color = fgColor,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CalendarContent(
    calendarUi: CalendarUiState,
    prevCalendarUi: CalendarUiState = CalendarUiState(),
    nextCalendarUi: CalendarUiState = CalendarUiState(),
    currentMonthKey: String,
    onMonthChange: (String) -> Unit,
    filterCategory: String?,
    onFilterCategoryChange: (String?) -> Unit,
    onCopyClick: (Record) -> Unit,
    onEditClick: (Record) -> Unit,
    onFilterClick: (Record) -> Unit,
    onDeleteClick: (Record) -> Unit,
    onChangeIconClick: (Record) -> Unit,
    onAddClick: () -> Unit,
    deletingIds: Set<String> = emptySet(),
    justAddedIds: Set<String> = emptySet(),
    isActive: Boolean = true,
    bannerActive: Boolean = false
) {
    // 狀態鎖 (State Lock) 攔截唔匹配嘅過期數據
    var safeUiState by remember { mutableStateOf(calendarUi) }
    var safeMonthKey by remember { mutableStateOf(currentMonthKey) }
    // 本地月份數據快取：滑動預覽見過嘅月份，切換嗰下即刻有數據，唔會空白零點幾秒
    val calendarUiLocalCache = remember { mutableMapOf<String, CalendarUiState>() }
    LaunchedEffect(calendarUi, prevCalendarUi, nextCalendarUi) {
        listOf(calendarUi, prevCalendarUi, nextCalendarUi).forEach { ui ->
            if (ui.monthKey.isNotEmpty()) calendarUiLocalCache[ui.monthKey] = ui
        }
        if (calendarUiLocalCache.size > 24) {
            calendarUiLocalCache.keys.take(calendarUiLocalCache.size - 24)
                .forEach { calendarUiLocalCache.remove(it) }
        }
    }

    LaunchedEffect(currentMonthKey, calendarUi) {
        if (calendarUi.monthKey == currentMonthKey || calendarUi.monthKey.isEmpty()) {
            safeUiState = calendarUi
            safeMonthKey = currentMonthKey
        }
    }

    var animateValues by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(800); animateValues = true }

    // 今日要跟住真實日期走：過午夜自動更新，唔可以 remember 一次就用到底
    // （2026-12-19 00:13 真機：已過十二點去到 19 號，仲係 18 號金色）
    var today by remember { mutableStateOf(Calendar.getInstance()) }
    val todayKey = monthKeyFromTimestamp(today.timeInMillis)
    // 前景時瞓到下一個午夜先醒，唔密密 polling；醒咗更新今日再計下一個午夜
    LaunchedEffect(Unit) {
        while (true) {
            delay(LayerMath.millisUntilNextMidnight(System.currentTimeMillis()))
            today = Calendar.getInstance()
        }
    }
    // 返入 App（resume）即時刷新今日，唔等午夜定時
    val todayLifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(todayLifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) today = Calendar.getInstance()
        }
        todayLifecycleOwner.lifecycle.addObserver(observer)
        onDispose { todayLifecycleOwner.lifecycle.removeObserver(observer) }
    }

    var monthDirection by remember { mutableIntStateOf(1) }
    // 由月曆手勢「真正 commit」嘅月份 key 登記。滑動中標題已跟手移動（直屏），
    // 或月份已隨 grid settle（週滑跨月／橫屏），當 currentMonthKey 落到登記 key
    // 時，標題動畫會消費登記並跳過 arrow／程式切月用嘅 roll，避免 settle 後
    // 因為 StateFlow 時序、重組或舊動畫狀態重播。
    //
    // 用集合而非單一 key＋計時器：連續快滑時中間月份可能被 StateFlow 合併，
    // 單 key 會漏寫；每個 key 只會被標題 effect 消費一次，並有容量上限兜底。
    // 注意：新手勢 down 唔可以 blanket clear 未消費嘅 key——上一個 commit 嘅
    // currentMonthKey 可能仲未發射，clear 會令延遲到達嘅月份誤播 roll。
    // 程序化切月（arrow／today）因為一定想播動畫，先主動 clear。
    val swipeCommittedTitleKeys = remember { mutableStateListOf<String>() }
    fun markSwipeTitleCommitted(key: String) {
        if (key !in swipeCommittedTitleKeys) {
            swipeCommittedTitleKeys.add(key)
            while (swipeCommittedTitleKeys.size > 8) swipeCommittedTitleKeys.removeAt(0)
        }
    }
    /** 標題動畫消費一個 swipe commit key；命中並移除返 true。 */
    fun consumeSwipeTitleKey(key: String): Boolean {
        val hit = key in swipeCommittedTitleKeys
        if (hit) swipeCommittedTitleKeys.remove(key)
        return hit
    }
    // 月曆格仔左右滑切換月份：完全跟手，過一半先跳去下一個月，唔過一半退返原位
    var monthSwipeOffsetPx by remember { mutableFloatStateOf(0f) }
    var monthSwipeWidthPx by remember { mutableFloatStateOf(0f) }
    // 一行星期狀態滑動中：切星期唔切月，標題／統計唔跟住滾
    var swipeWeekMode by remember { mutableStateOf(false) }
    LaunchedEffect(safeMonthKey) { monthSwipeOffsetPx = 0f }
    var displayMode by remember { mutableIntStateOf(0) }

    // 默認選中今日（如果係當月）；只係初始值，之後用戶揀邊日唔受今日更新影響
    val initSelDay = remember { if (currentMonthKey == todayKey) today.get(Calendar.DAY_OF_MONTH) else null }
    val initFirstOff = remember {
        val c = Calendar.getInstance()
        val p = currentMonthKey.split("-")
        if (p.size == 2) c.set(p[0].toInt(), p[1].toInt() - 1, 1)
        c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0); c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0)
        c.get(Calendar.DAY_OF_WEEK) - 1
    }
    val initTotalRows = if (initSelDay != null) {
        val p = currentMonthKey.split("-")
        val c2 = Calendar.getInstance()
        if (p.size == 2) c2.set(p[0].toInt(), p[1].toInt() - 1, 1)
        val dim = c2.getActualMaximum(Calendar.DAY_OF_MONTH)
        (initFirstOff + dim + 6) / 7
    } else 0
    val initRow = if (initSelDay != null) ((initFirstOff + initSelDay!! - 1) / 7).coerceIn(0, (initTotalRows - 1).coerceAtLeast(0)) else null
    val initCol = if (initSelDay != null) ((initFirstOff + initSelDay!! - 1) % 7) else null

    var selectedDay by remember { mutableStateOf(initSelDay) }
    var selectedRowIdx by remember { mutableStateOf(initRow) }
    var selectedColIdx by remember { mutableStateOf(initCol) }
    var detailExpandedId by remember { mutableStateOf<String?>(null) }

    // 月曆明細：長按扇形選單
    var activeFanRecord by remember { mutableStateOf<Record?>(null) }
    val fanMenuCenterState = remember { mutableStateOf(Offset.Zero) }
    val fanMenuTouchState = remember { mutableStateOf(Offset.Zero) }
    val densityCal = LocalDensity.current
    val configurationCal = LocalConfiguration.current
    val screenWidthPxCal = with(densityCal) { configurationCal.screenWidthDp.dp.toPx() }
    val fanRadiusPxCal = remember(densityCal) { with(densityCal) { 105.dp.toPx() } }
    val fanHalfBtnPxCal = remember(densityCal) { with(densityCal) { 24.dp.toPx() } }
    val fanEdgeThresholdCal = fanRadiusPxCal + fanHalfBtnPxCal
    val fanMenuProgressCal = animateFloatAsState(
        if (activeFanRecord != null) 1f else 0f,
        spring(0.65f, Spring.StiffnessMediumLow),
        label = "calFan"
    )
    val minFanRadiusPxCal = remember(densityCal) { with(densityCal) { 16.dp.toPx() } }
    val scopeCal = rememberCoroutineScope()
    val latestOnCopyCal by rememberUpdatedState(onCopyClick)
    val latestOnEditCal by rememberUpdatedState(onEditClick)
    val latestOnFilterCal by rememberUpdatedState(onFilterClick)
    val latestOnDeleteCal by rememberUpdatedState(onDeleteClick)
    // ★ 73.31 同記賬頁：唔包 remember{}，唔凍結舊方向 screenWidthPxCal，
    // 放手判定同 overlay 高亮用同一組最新參數。
    val handleFanStartCal = { r: Record, offset: Offset ->
        activeFanRecord = r
        fanMenuCenterState.value = offset
        fanMenuTouchState.value = offset
    }
    val handleFanDragCal = { rootPos: Offset -> fanMenuTouchState.value = rootPos }
    val handleFanEndCal = {
        val center = fanMenuCenterState.value
        val arcCenterAngle = fanArcCenterAngle(center.x, screenWidthPxCal, fanEdgeThresholdCal)
        val hovered = getHoveredActionIndexWithCenter(
            center, fanMenuTouchState.value, minFanRadiusPxCal,
            arcCenterAngle, fanRadiusPxCal, with(densityCal) { 56.dp.toPx() }
        )
        val targetRecord = activeFanRecord
        activeFanRecord = null
        if (targetRecord != null && hovered != null) {
            scopeCal.launch {
                delay(120)
                when (hovered) {
                    0 -> latestOnCopyCal(targetRecord)
                    1 -> latestOnEditCal(targetRecord)
                    2 -> latestOnFilterCal(targetRecord)
                    3 -> latestOnDeleteCal(targetRecord)
                }
            }
        }
    }

    var cachedSelectedDay by remember { mutableIntStateOf(initSelDay ?: 1) }
    var cachedSelectedRowIdx by remember { mutableIntStateOf(initRow ?: 0) }
    var cachedSelectedCol by remember { mutableIntStateOf(initCol ?: 0) }

    var collapseP by remember { mutableFloatStateOf(0f) }
    var detailDragActive by remember { mutableStateOf(false) }
    var prevMonthKeyForPeek by remember { mutableStateOf(currentMonthKey) }
    var chromeOffsetPx by remember { mutableFloatStateOf(0f) }
    var isSettling by remember { mutableStateOf(false) }
    var topSectionHeightPx by remember { mutableFloatStateOf(0f) }
    var collapsedInCurrentGesture by remember { mutableStateOf(false) }

    fun currentChromeP(): Float {
        val range = topSectionHeightPx.coerceAtLeast(1f)
        return (chromeOffsetPx / range).coerceIn(0f, 1f)
    }

    val detailScrollState = rememberScrollState()
    val bodyScrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    LaunchedEffect(safeMonthKey, displayMode) {
        bodyScrollState.scrollTo(0)
    }

    LaunchedEffect(detailScrollState.isScrollInProgress) {
        if (!detailScrollState.isScrollInProgress) {
            collapsedInCurrentGesture = false
        }
    }

    val headerHeightDp = 32.dp
    val headerHeightPx = remember(density) { with(density) { headerHeightDp.toPx() } }
    val triangleHeightDp = 11.dp
    val handleBarHeightDp = 20.dp
    val minDetailHeightPx = remember(density) { with(density) { 72.dp.toPx() } }
    val fabTopPaddingPx = remember(density) {
        with(density) { (NAV_HEIGHT + NAV_BOTTOM_PADDING + 56.dp + 20.dp).toPx() }
    }

    val curCal = remember(safeMonthKey) {
        val parts = safeMonthKey.split("-")
        Calendar.getInstance().apply {
            set(parts[0].toInt(), parts[1].toInt() - 1, 1)
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }
    }
    val year = curCal.get(Calendar.YEAR)
    val month = curCal.get(Calendar.MONTH) + 1
    val daysInMonth = curCal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val isCurrentMonth = safeMonthKey == todayKey

    val isLandscapeCal = rememberIsLandscapeWide()
    val recordsByDay = safeUiState.recordsByDay
    val maxAbsNet = safeUiState.maxAbsNet
    val totalNet = safeUiState.totalNet
    val avgPerItem = safeUiState.avgPerItem
    val avgPerDay = safeUiState.avgPerDay
    val visibleCategories = safeUiState.visibleCategories

    val firstDayOffset = remember(curCal) {
        val first = curCal.clone() as Calendar
        first.set(Calendar.DAY_OF_MONTH, 1)
        first.get(Calendar.DAY_OF_WEEK) - 1
    }
    val totalRows = (firstDayOffset + daysInMonth + 6) / 7
    val gridSpacingPx = remember(density) { with(density) { 6.dp.toPx() } }

    val rowHeightsPx = remember(totalRows, firstDayOffset, daysInMonth, recordsByDay, displayMode, density) {
        val heights = FloatArray(totalRows)
        for (rowIdx in 0 until totalRows) {
            var maxItems = 0
            for (col in 0 until 7) {
                val day = rowIdx * 7 + col - firstDayOffset + 1
                if (day in 1..daysInMonth) {
                    val c = recordsByDay[day]?.size ?: 0
                    if (c > maxItems) maxItems = c
                }
            }
            val contentHeightDp = when (displayMode) {
                0 -> 52f
                1 -> maxOf(56f, 34f + maxItems * 16f)
                2 -> {
                    val iconRows = (maxItems + 2) / 3
                    maxOf(52f, 30f + iconRows * 21f)
                }
                else -> 52f
            }
            val contentHeightPx = with(density) { contentHeightDp.dp.toPx() }
            val cellMaxScale = 1.06f
            val verticalPadPx = maxOf(
                with(density) { 4.dp.toPx() },
                contentHeightPx * (cellMaxScale - 1f) / 2f + with(density) { 2.dp.toPx() }
            )
            heights[rowIdx] = contentHeightPx + verticalPadPx * 2f
        }
        heights
    }

    // ★ 73.12 橫屏月曆一版塞晒所有格仔：按可用高度除行數自適應每格高度，
    // 唔使滾動先睇晒下面格仔。可用高度 = 螢幕高 - 標題行 - 星期行 - 邊距；
    // 豎屏 scale=1 完全唔改。詳情展開時照舊收起剩選中嗰行。
    // 73.19 Joash 明講：淨金額模式先一版塞晒唔使滑；項目/圖標模式
    // 格仔自然高度完整展開，唔逼埋，允許上下滑動睇更多日期
    val landscapeGridScale = if (!isLandscapeCal || totalRows <= 0 || displayMode != 0) 1f else {
        // ★ 73.20 金額模式最底行仲係睇唔晒（真機截圖底行切咗一半）：
        // 舊公式只扣60dp，低估咗狀態欄／頂部安全區＋底部邊距實際佔位，
        // 而且行距6dp唔跟scale縮，計入總高會令每行分多咗。
        // 改扣星期行32＋頂部36＋底12，行距先扣走再除行高總和，
        // 每行再壓縮矮啲，成個月一版完整睇晒、唔使滾動
        // ★ 73.40 有banner：扣星期32+banner/狀態欄76+底20，壓縮每行保底行完整；
        // 冇banner：扣少啲（32+48+16）格仔鬆返，兩種情況底行都完整show
        val availDp = (configurationCal.screenHeightDp - if (bannerActive) 128 else 96).coerceAtLeast(100)
        val rowsBaseDp = with(density) { rowHeightsPx.sum().toDp().value }
        val spacingDp = 6f * (totalRows - 1).coerceAtLeast(0)
        if (rowsBaseDp > 0f) ((availDp - spacingDp) / rowsBaseDp).coerceIn(0.3f, 1.8f) else 1f
    }

    val fullGridHeightPx = remember(rowHeightsPx, totalRows, gridSpacingPx) {
        if (totalRows <= 0) 0f
        else rowHeightsPx.sum() + gridSpacingPx * (totalRows - 1).coerceAtLeast(0)
    }

    val rowOffsetsPx = remember(rowHeightsPx, totalRows, gridSpacingPx) {
        val offsets = FloatArray(totalRows)
        var cur = 0f
        for (i in 0 until totalRows) {
            offsets[i] = cur
            cur += rowHeightsPx[i] + if (i < totalRows - 1) gridSpacingPx else 0f
        }
        offsets
    }

    fun selRowOf(day: Int?): Int {
        if (day == null) return 0
        return ((firstDayOffset + day - 1) / 7).coerceIn(0, (totalRows - 1).coerceAtLeast(0))
    }

    fun collapseRangeForDay(day: Int?): Float {
        val row = selRowOf(day)
        if (row !in rowHeightsPx.indices) return 0f
        return (fullGridHeightPx - rowHeightsPx[row]).coerceAtLeast(0f)
    }

    fun chromeRangePx(): Float = topSectionHeightPx.coerceAtLeast(1f)

    fun applyDragUp(px: Float): Float {
        detailDragActive = true
        if (px <= 0f || selectedDay == null) return 0f
        var left = px
        var consumed = 0f
        if (collapseP < 0.999f && left > 0f) {
            val range = collapseRangeForDay(selectedDay).coerceAtLeast(1f)
            val newP = (collapseP + left / range).coerceIn(0f, 1f)
            val used = (newP - collapseP) * range
            collapseP = newP
            consumed += used
            left -= used
        }
        if (collapseP >= 0.999f && left > 0f) {
            val range = chromeRangePx()
            val visualDelta = left
            val newOffset = (chromeOffsetPx + visualDelta).coerceIn(0f, range)
            val visualUsed = newOffset - chromeOffsetPx
            chromeOffsetPx = newOffset
            consumed += visualUsed.coerceAtMost(left)
        }
        return consumed
    }

    fun applyDragDown(px: Float): Float {
        detailDragActive = true
        if (px <= 0f || selectedDay == null) return 0f
        var consumed = 0f
        // 先還原階段2：上方類別 chips 同 top stats 滑返落嚟
        if (chromeOffsetPx > 0.001f) {
            val newOffset = (chromeOffsetPx - px).coerceAtLeast(0f)
            val used = chromeOffsetPx - newOffset
            chromeOffsetPx = newOffset
            consumed += used
            if (newOffset <= 0.001f) {
                chromeOffsetPx = 0f
                collapsedInCurrentGesture = true
            }
            return consumed
        }
        if (collapsedInCurrentGesture) return 0f
        // 再還原階段1：展開返成個月曆格仔
        if (collapseP > 0.001f) {
            val range = collapseRangeForDay(selectedDay).coerceAtLeast(1f)
            val newP = (collapseP - px / range).coerceIn(0f, 1f)
            val used = (collapseP - newP) * range
            collapseP = newP
            consumed += used
        }
        return consumed
    }

    fun animateCollapseTo(target: Float) {
        detailDragActive = false
        isSettling = true
        val start = collapseP
        scope.launch {
            try {
                Animatable(start).animateTo(
                    target.coerceIn(0f, 1f),
                    spring(dampingRatio = 1f, stiffness = 2000f)
                ) { collapseP = value }
            } finally {
                isSettling = false
            }
        }
    }

    fun animateChromeTo(target: Float) {
        isSettling = true
        val range = chromeRangePx()
        val start = chromeOffsetPx
        val end = target.coerceIn(0f, 1f) * range
        scope.launch {
            try {
                Animatable(start).animateTo(
                    end,
                    spring(dampingRatio = 1f, stiffness = 1200f)
                ) { chromeOffsetPx = value }
            } finally {
                isSettling = false
            }
        }
    }

    fun snapAfterDrag() {
        detailDragActive = false
        val chromeMax = chromeRangePx()
        if (chromeOffsetPx > 0.01f && chromeOffsetPx < chromeMax - 1f) {
            if (currentChromeP() >= 0.45f) animateChromeTo(1f) else animateChromeTo(0f)
            return
        }
        if (collapseP > 0.01f && collapseP < 0.99f) {
            if (collapseP >= 0.5f) animateCollapseTo(1f) else animateCollapseTo(0f)
        }
    }

    val handleDismiss: () -> Unit = {
        collapsedInCurrentGesture = false
        if (selectedDay != null || collapseP > 0.01f || chromeOffsetPx > 0.01f) {
            scope.launch {
                isSettling = true
                try {
                    val c0 = chromeOffsetPx
                    if (c0 > 0.01f) {
                        Animatable(c0).animateTo(0f, spring(dampingRatio = 0.9f, stiffness = 380f)) {
                            chromeOffsetPx = value
                        }
                    }
                    chromeOffsetPx = 0f
                    val s0 = collapseP
                    Animatable(s0).animateTo(0f, spring(dampingRatio = 0.9f, stiffness = 380f)) {
                        collapseP = value
                    }
                } finally {
                    isSettling = false
                    collapseP = 0f
                    chromeOffsetPx = 0f
                    detailExpandedId = null
                    val newMonthToday = if (currentMonthKey == todayKey) today.get(Calendar.DAY_OF_MONTH) else null
                    if (newMonthToday != null) {
                        val parts = currentMonthKey.split("-")
                        val cal = Calendar.getInstance()
                        if (parts.size == 2) cal.set(parts[0].toInt(), parts[1].toInt() - 1, 1)
                        val fdOff = cal.get(Calendar.DAY_OF_WEEK) - 1
                        val dim = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
                        val tRows = (fdOff + dim + 6) / 7
                        val newRow = ((fdOff + newMonthToday - 1) / 7).coerceIn(0, (tRows - 1).coerceAtLeast(0))
                        val newCol = ((fdOff + newMonthToday - 1) % 7)
                        selectedDay = newMonthToday
                        selectedRowIdx = newRow
                        selectedColIdx = newCol
                        cachedSelectedDay = newMonthToday
                        cachedSelectedRowIdx = newRow
                        cachedSelectedCol = newCol
                    } else {
                        selectedDay = null
                        selectedRowIdx = null
                        selectedColIdx = null
                    }
                }
            }
        }
    }

    val handleBackStep: () -> Unit = {
        scope.launch {
            if (isSettling) return@launch
            when {
                chromeOffsetPx > 0.05f -> {
                    animateChromeTo(0f)
                    if (collapseP < 0.99f) animateCollapseTo(1f)
                }
                collapseP > 0.05f -> {
                    animateCollapseTo(0f)
                }
                selectedDay != null -> {
                    selectedDay = null
                    selectedRowIdx = null
                    selectedColIdx = null
                    detailExpandedId = null
                }
            }
        }
    }

    // 切換月份保留當日詳情嗰截（peek）：唔好成個消失，選中日夾到新月份範圍
    LaunchedEffect(currentMonthKey) {
        if (prevMonthKeyForPeek == currentMonthKey) return@LaunchedEffect
        prevMonthKeyForPeek = currentMonthKey
        val sel = selectedDay
        if (sel != null) {
            val parts = currentMonthKey.split("-")
            if (parts.size == 2) {
                val cal = Calendar.getInstance()
                cal.set(parts[0].toInt(), parts[1].toInt() - 1, 1)
                val fdOff = cal.get(Calendar.DAY_OF_WEEK) - 1
                val dim = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
                val tRows = (fdOff + dim + 6) / 7
                val newDay = sel.coerceIn(1, dim)
                val newRow = ((fdOff + newDay - 1) / 7).coerceIn(0, (tRows - 1).coerceAtLeast(0))
                val newCol = (fdOff + newDay - 1) % 7
                selectedDay = newDay
                selectedRowIdx = newRow
                selectedColIdx = newCol
                cachedSelectedDay = newDay
                cachedSelectedRowIdx = newRow
                cachedSelectedCol = newCol
                detailExpandedId = null
            }
        }
    }
    BackHandler(
        enabled = isActive && (selectedDay != null || collapseP > 0.01f || chromeOffsetPx > 0.01f)
    ) { handleBackStep() }

    val detailNestedConnection = object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            if (selectedDay == null || isSettling) return Offset.Zero
            val chromeMax = chromeRangePx()
            if (available.y < 0f) {
                if (chromeOffsetPx < chromeMax - 0.5f) {
                    val used = applyDragUp(-available.y)
                    return Offset(0f, -used)
                }
                if (detailScrollState.value <= 0) {
                    val used = applyDragUp(-available.y)
                    return Offset(0f, -used)
                }
                return Offset.Zero
            }
            return Offset.Zero
        }

        override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
            if (selectedDay == null || isSettling) return Offset.Zero
            if (available.y > 0f && detailScrollState.value <= 0) {
                val used = applyDragDown(available.y)
                return Offset(0f, used)
            }
            return Offset.Zero
        }

        override suspend fun onPreFling(available: Velocity): Velocity {
            if (selectedDay == null) return Velocity.Zero
            val chromeMax = chromeRangePx()
            when {
                available.y < -400f -> {
                    if (chromeOffsetPx >= chromeMax - 1f && detailScrollState.value > 0) {
                        return Velocity.Zero
                    }
                    if (collapseP < 0.99f) animateCollapseTo(1f)
                    else if (chromeOffsetPx < chromeMax - 1f) animateChromeTo(1f)
                    else return Velocity.Zero
                }
                available.y > 400f -> {
                    if (detailScrollState.value > 0) return Velocity.Zero
                    if (chromeOffsetPx > 0.01f) {
                        animateChromeTo(0f)
                        collapsedInCurrentGesture = true
                    } else if (!collapsedInCurrentGesture && collapseP > 0.05f) {
                        animateCollapseTo(0f)
                    }
                }
                else -> snapAfterDrag()
            }
            return available
        }
    }

    // 左右滑切換月份手勢（未選日同已選日兩個格仔狀態共用）
    // 用 Initial pass 自訂偵測：入頁動畫／上下捲動／格仔點擊都搶唔走橫滑，
    // 橫向一過細門檻就即刻 claim，唔使等系統 drag 判定
    val latestSafeMonthKey by rememberUpdatedState(safeMonthKey)
    val latestPrevUi by rememberUpdatedState(prevCalendarUi)
    val latestNextUi by rememberUpdatedState(nextCalendarUi)
    val latestOnMonthChange by rememberUpdatedState(onMonthChange)
    val latestSelectedDay by rememberUpdatedState(selectedDay)
    val latestCollapseP by rememberUpdatedState(collapseP)
    val latestLandscapeCalState = rememberUpdatedState(isLandscapeCal)
    var monthSettleJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    // 未完成嘅切月：動畫未播完就再滑，要即刻落實，唔可以俾取消食咗
    val pendingMonthTarget = remember { arrayOf<String?>(null) }
    val pendingWeekTarget = remember { arrayOf<CalendarWeekMath.Ymd?>(null) }

    // 一行星期狀態切星期落實：選中日 ±7 日，跨月先轉月份，詳情跟住換日
    fun applyWeekShift(target: CalendarWeekMath.Ymd) {
        if (target.monthKey != latestSafeMonthKey) {
            val ui = when (target.monthKey) {
                latestPrevUi.monthKey -> latestPrevUi
                latestNextUi.monthKey -> latestNextUi
                else -> calendarUiLocalCache[target.monthKey]
            }
            if (ui != null) safeUiState = ui
            monthDirection = if (target.monthKey > latestSafeMonthKey) 1 else -1
            // 週滑跨月都係手勢 commit（applyWeekShift 只由 settle／中斷 pending 分支調用）：
            // 登記後由標題 effect 消費，唔好當成程序化切月喺 settle 後重播 roll。
            // 同月份嘅週滑唔會入呢個分支，標題本來就唔變。
            markSwipeTitleCommitted(target.monthKey)
            safeMonthKey = target.monthKey
            latestOnMonthChange(target.monthKey)
        }
        selectedDay = target.day
        selectedRowIdx = CalendarWeekMath.rowIndexInMonth(target)
        selectedColIdx = CalendarWeekMath.colIndex(target)
        cachedSelectedDay = target.day
        cachedSelectedRowIdx = CalendarWeekMath.rowIndexInMonth(target)
        cachedSelectedCol = CalendarWeekMath.colIndex(target)
        detailExpandedId = null
        scope.launch { detailScrollState.scrollTo(0) }
    }
    val monthSwipeGesture = Modifier.pointerInput(Unit) {
        val velocityTracker = androidx.compose.ui.input.pointer.util.VelocityTracker()
        val touchSlop = viewConfiguration.touchSlop
        awaitPointerEventScope {
            while (true) {
                val down = awaitFirstDown(
                    requireUnconsumed = false,
                    pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                )
                // 新手勢開始：唔好 blanket clear swipeCommittedTitleKeys。上一個
                // commit 嘅 currentMonthKey 可能仲未經 StateFlow 發射，清空會令
                // 延遲到達嘅月份被當成程序化切月而重播 roll。已消費嘅 key 會自行
                // 移除，殘留嘅合併月份由容量上限同程序化切月 clear 兜底。
                val pending = pendingMonthTarget[0]
                if (pending != null) {
                    pendingMonthTarget[0] = null
                    markSwipeTitleCommitted(pending)
                    calendarUiLocalCache[pending]?.let { safeUiState = it }
                    safeMonthKey = pending
                    monthSwipeOffsetPx = 0f
                    latestOnMonthChange(pending)
                }
                val pendingWeek = pendingWeekTarget[0]
                if (pendingWeek != null) {
                    pendingWeekTarget[0] = null
                    applyWeekShift(pendingWeek)
                    monthSwipeOffsetPx = 0f
                    swipeWeekMode = false
                }
                // 落手嗰刻定規則：豎屏一行星期＋詳情全展開先切星期；
                // 橫屏成個月顯示，左右滑跟手一次切一個月（滑到邊切到邊，
                // 預覽/門檻/吸附同豎屏一樣，只係單位由星期變月份）
                val weekMode = !latestLandscapeCalState.value && CalendarWeekMath.isWeekSwipeState(
                    latestSelectedDay != null, latestCollapseP
                )
                val weekStartDay = latestSelectedDay
                monthSettleJob?.cancel()
                velocityTracker.resetTracking()
                velocityTracker.addPosition(down.uptimeMillis, down.position)
                var totalDx = 0f
                var totalDy = 0f
                var claimed = false
                var cancelled = false
                while (true) {
                    val event = awaitPointerEvent(
                        pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    )
                    val change = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (!change.pressed) break
                    val delta = change.position - change.previousPosition
                    velocityTracker.addPosition(change.uptimeMillis, change.position)
                    if (!claimed) {
                        totalDx += delta.x
                        totalDy += delta.y
                        if (kotlin.math.abs(totalDx) > touchSlop * 0.6f &&
                            kotlin.math.abs(totalDx) > kotlin.math.abs(totalDy)
                        ) {
                            claimed = true
                            swipeWeekMode = weekMode
                            val w = monthSwipeWidthPx.coerceAtLeast(1f)
                            monthSwipeOffsetPx = totalDx.coerceIn(-w, w)
                            // 滑過一半即刻更新上方數字／Chips，唔等落地（切星期唔郁統計）
                            if (!weekMode && monthSwipeOffsetPx < -w / 2f) safeUiState = latestNextUi
                            else if (!weekMode && monthSwipeOffsetPx > w / 2f) safeUiState = latestPrevUi
                            change.consume()
                        } else if (kotlin.math.abs(totalDy) > touchSlop * 1.5f &&
                            kotlin.math.abs(totalDy) > kotlin.math.abs(totalDx) * 1.5f
                        ) {
                            cancelled = true
                            break
                        }
                    } else {
                        change.consume()
                        val w = monthSwipeWidthPx.coerceAtLeast(1f)
                        monthSwipeOffsetPx = (monthSwipeOffsetPx + delta.x).coerceIn(-w, w)
                    }
                }
                if (claimed && !cancelled) {
                    val w = monthSwipeWidthPx.coerceAtLeast(1f)
                    val off = monthSwipeOffsetPx
                    val velocityX = velocityTracker.calculateVelocity().x
                    val flingThreshold = 320f
                    val shortSwipeDistance = w * 0.16f
                    val shortSwipeVelocity = 160f
                    monthSettleJob = scope.launch {
                        val commitNext = off < -w / 2f || velocityX < -flingThreshold || (off < -shortSwipeDistance && velocityX < -shortSwipeVelocity)
                        val commitPrev = off > w / 2f || velocityX > flingThreshold || (off > shortSwipeDistance && velocityX > shortSwipeVelocity)
                        if (weekMode && weekStartDay != null && (commitNext || commitPrev)) {
                            // 切星期：選中日 ±7 日（例 13-19 右滑去 6-12），唔係切月同一日
                            val parts = latestSafeMonthKey.split("-")
                            val target = CalendarWeekMath.shiftWeeks(
                                parts[0].toInt(), parts[1].toInt(), weekStartDay,
                                if (commitNext) 1 else -1
                            )
                            pendingWeekTarget[0] = target
                            androidx.compose.animation.core.animate(monthSwipeOffsetPx, if (commitNext) -w else w, animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f)) { v, _ -> monthSwipeOffsetPx = v }
                            applyWeekShift(target)
                            pendingWeekTarget[0] = null
                            monthSwipeOffsetPx = 0f
                            swipeWeekMode = false
                        } else if (weekMode) {
                            androidx.compose.animation.core.animate(monthSwipeOffsetPx, 0f, animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f)) { v, _ -> monthSwipeOffsetPx = v }
                            swipeWeekMode = false
                        } else when {
                            commitNext -> {
                                pendingMonthTarget[0] = shiftMonthKey(latestSafeMonthKey, 1)
                                androidx.compose.animation.core.animate(monthSwipeOffsetPx, -w, animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f)) { v, _ -> monthSwipeOffsetPx = v }
                                monthDirection = 1
                                val targetKey = shiftMonthKey(latestSafeMonthKey, 1)
                                if (latestNextUi.monthKey == targetKey) {
                                    safeUiState = latestNextUi
                                } else {
                                    calendarUiLocalCache[targetKey]?.let { safeUiState = it }
                                }
                                // 連續滑時預載未必追得切，月份一定要即刻推進，
                                // 唔好等數據到先跳，否則會不斷停喺同一個月
                                safeMonthKey = targetKey
                                pendingMonthTarget[0] = null
                                monthSwipeOffsetPx = 0f
                                markSwipeTitleCommitted(targetKey)
                                latestOnMonthChange(targetKey)
                            }
                            commitPrev -> {
                                pendingMonthTarget[0] = shiftMonthKey(latestSafeMonthKey, -1)
                                androidx.compose.animation.core.animate(monthSwipeOffsetPx, w, animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f)) { v, _ -> monthSwipeOffsetPx = v }
                                monthDirection = -1
                                val targetKey = shiftMonthKey(latestSafeMonthKey, -1)
                                if (latestPrevUi.monthKey == targetKey) {
                                    safeUiState = latestPrevUi
                                } else {
                                    calendarUiLocalCache[targetKey]?.let { safeUiState = it }
                                }
                                safeMonthKey = targetKey
                                pendingMonthTarget[0] = null
                                monthSwipeOffsetPx = 0f
                                markSwipeTitleCommitted(targetKey)
                                latestOnMonthChange(targetKey)
                            }
                            else -> androidx.compose.animation.core.animate(monthSwipeOffsetPx, 0f, animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f)) { v, _ -> monthSwipeOffsetPx = v }
                        }
                    }
                }
            }
        }
    }

    BoxWithConstraints(Modifier.fillMaxSize().background(SURFACE_BG)) {
        // ★ 73.15 橫屏詳情右邊：默認唔顯示，click 日期先動畫讓出右半，
        // bar 可左右拉調整（0.3–0.7，默認平均 0.5）
        val detailFracState = remember { mutableFloatStateOf(0.78f) } // ★ 73.34 詳情默認最大闊（clamp 到格仔完整顯示上限）
        var detailFrac by detailFracState
        // ★ 73.17 bar 下限：左邊格仔最窄都要每格金額完整顯示。
        // 按今個月最長金額字串（日淨額＋每筆金額，11sp Black 最大字）
        // 實測文字闊度計每格最小闊，再推詳情比例上限，拉 bar 唔可以
        // 窄過呢個下限。格內 padding 4dp＋邊框＋4dp 安全邊。
        val longestAmountText = remember(recordsByDay) {
            var longest = "-999"
            for (entry in recordsByDay) { val recs = entry.value
                var inc = 0.0; var exp = 0.0
                for (r in recs) {
                    if (r.category == INCOME_CATEGORY) inc += r.amount else exp += r.amount
                    val t = compactAmount(if (r.category == INCOME_CATEGORY) r.amount else -r.amount)
                    if (t.length > longest.length) longest = t
                }
                val netText = compactAmount(inc - exp)
                if (netText.length > longest.length) longest = netText
            }
            longest
        }
        // 11sp Black 每字約 7dp（數字/負號/K/M），加 padding 安全邊
        val minCellWidthDp = (longestAmountText.length * 7 + 10).dp
        // 格仔區最小闊 = 7 格 + 6x6dp 間距 + 兩邊 3dp padding
        val minGridWidthDp = minCellWidthDp * 7f + 42.dp
        // 詳情比例上限：容器 - 左欄148 - 右邊12 - 格仔最小闊
        val maxDetailFrac = if (maxWidth > 0.dp)
            ((maxWidth - 164.dp - minGridWidthDp).value / maxWidth.value).coerceIn(0.15f, 0.78f) // ★ 73.38 明細預設最闊完整，唔切字切icon
        else 0.7f
        val minDetailFrac = minOf(0.3f, maxDetailFrac)
        LaunchedEffect(maxDetailFrac) {
            if (detailFracState.floatValue > maxDetailFrac)
                detailFracState.floatValue = maxDetailFrac
        }
        val detailOpenedState = remember { mutableStateOf(false) }
        var detailOpened by detailOpenedState
        // ★ 無論首次開啟、轉頁返來，定直屏／橫屏切換，只要明細仍開住，
        // 都要自動返去最大闊度；手動拖細後切頁或轉向，亦唔好保留細闊度。
        LaunchedEffect(isActive, isLandscapeCal, detailOpened, selectedDay, maxDetailFrac) {
            if (!isActive || selectedDay == null) return@LaunchedEffect
            if (isLandscapeCal) {
                if (detailOpened) detailFracState.floatValue = maxDetailFrac
            } else {
                collapseP = 0f
                chromeOffsetPx = 0f
            }
        }
        val detailAnim by animateFloatAsState(
            targetValue = if (isLandscapeCal && detailOpened && selectedDay != null) detailFrac else 0f,
            animationSpec = spring(dampingRatio = 0.9f, stiffness = 320f), label = "calDetailFrac")
        // ★ 73.24 橫屏詳情顯示時左邊成組動態收窄讓位：進度直接由
        // detailAnim 推（詳情開到默認一半 = 1），同詳情／格仔同一條
        // spring 同幀郁，拉 bar 改詳情闊度都跟手，唔跳；關閉自動回復。
        val calLeftShrinkP = if (isLandscapeCal) (detailAnim * 2f).coerceIn(0f, 1f) else 0f
        val containerHeightPx = constraints.maxHeight.toFloat()
        val bottomLimitPx = containerHeightPx - fabTopPaddingPx

        Column(
            Modifier.fillMaxSize().then(
                // ★ 73.13 橫屏月曆左欄設計：左 148dp 放類別堆疊＋Toggle＋資訊，
                // 右 76dp 留畀 FAB，格仔用晒中間垂直空間；直屏唔改
                // ★ 73.24 詳情開時左欄收窄 36dp，格仔起點同步推左用返啲位
                if (isLandscapeCal) Modifier.padding(
                    start = 160.dp - 32.dp * calLeftShrinkP,
                    end = 28.dp + maxWidth * detailAnim // ★ 73.37 格同詳情間距收窄
                )
                else Modifier
            )
        ) {
            // ===== 月份導航（橫屏搬左欄，格仔頂到最頂）=====
            if (!isLandscapeCal) Box(Modifier.fillMaxWidth().background(SURFACE_BG).zIndex(30f).padding(horizontal = 10.dp, vertical = 10.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        onClick = { monthDirection = -1; swipeCommittedTitleKeys.clear(); onMonthChange(shiftMonthKey(currentMonthKey, -1)) },
                        modifier = Modifier.size(32.dp), shape = CircleShape, color = SURFACE_CARD, border = BorderStroke(0.5.dp, DIVIDER_COLOR)
                    ) { Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.ChevronLeft, "上個月", tint = TEXT_PRIMARY, modifier = Modifier.size(20.dp)) } }
                    Spacer(Modifier.width(4.dp))
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {
                            if (currentMonthKey != todayKey) {
                                monthDirection = if (todayKey > currentMonthKey) 1 else -1
                                swipeCommittedTitleKeys.clear()
                                onMonthChange(todayKey)
                            }
                        }
                    ) {
                        // ★ 73.84 跨年時年份跟月份／日曆同一條翻頁進度連續滑動；
                        // 同年份內切月（例如 12→11）保持靜態，位移量與月份三頁 roll 完全共用。
                        val titleStepPx = with(density) { 74.dp.toPx() }
                        val titleRoll = remember { Animatable(0f) }
                        LaunchedEffect(currentMonthKey) {
                            if (consumeSwipeTitleKey(currentMonthKey)) {
                                // 滑動提交：標題已跟手移到定位，消費登記，唔好再由舊月份重播 roll。
                                titleRoll.snapTo(0f)
                            } else if (monthDirection != 0) {
                                titleRoll.snapTo(-monthDirection * titleStepPx)
                                titleRoll.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
                            }
                        }
                        val titleShiftPx = if (!swipeWeekMode && monthSwipeWidthPx > 0f)
                            monthSwipeOffsetPx / monthSwipeWidthPx * titleStepPx else 0f
                        // ★ 73.84 翻頁中凍結年份基準月：程序化箭嘴/今日跳月時 safeMonthKey
                        // 會等背景 calendarUi 計算先翻，若途中跟住翻會令年份重算/重播；
                        // 標題歸位（titleRoll 停、offset 歸零）後先同步到最新月。
                        var yearAnchorKey by remember { mutableStateOf(safeMonthKey) }
                        val titleYearAtRest = !titleRoll.isRunning &&
                            kotlin.math.abs(monthSwipeOffsetPx) < 0.5f && !swipeWeekMode
                        LaunchedEffect(titleYearAtRest, safeMonthKey) {
                            if (titleYearAtRest) yearAnchorKey = safeMonthKey
                        }
                        // ★ 73.84 年份只跟「本次實際切換方向」嘅跨年頁面：
                        // 12 月常駐窗口雖含下年 1 月，但 12→11（同年）唔應播年份動畫。
                        // 用實際翻頁進度包住中心嘅兩個月頁判斷，同年即回傳靜態單一年份。
                        val titleScrollQ = ((titleShiftPx + titleRoll.value) / titleStepPx).coerceIn(-1.2f, 1.2f)
                        val anchorYear = yearAnchorKey.substringBefore("-").toIntOrNull() ?: year
                        val prevYear = shiftMonthKey(yearAnchorKey, -1).substringBefore("-").toIntOrNull() ?: anchorYear
                        val nextYear = shiftMonthKey(yearAnchorKey, 1).substringBefore("-").toIntOrNull() ?: anchorYear
                        val yearPages = calendarYearRollPages(
                            prevYear = prevYear,
                            baseYear = anchorYear,
                            nextYear = nextYear,
                            scrollQ = titleScrollQ,
                            stepPx = titleStepPx,
                        )
                        Box(
                            Modifier
                                .width(74.dp)
                                .clipToBounds(),
                            contentAlignment = Alignment.Center
                        ) {
                            yearPages.forEach { page ->
                                Text(
                                    "${page.year}年",
                                    fontSize = 11.sp, lineHeight = 12.sp, color = TEXT_PRIMARY, fontWeight = FontWeight.Medium,
                                    modifier = Modifier
                                        .graphicsLayer { alpha = page.alpha }
                                        .offset { IntOffset(page.offsetPx.roundToInt(), 0) }
                                )
                            }
                        }
                        // 月份標題跟住格仔滑動實時同步：上／今／下個月一齊移
                        Box(
                            Modifier
                                .width(74.dp)
                                .height(32.dp)
                                .clipToBounds(),
                            contentAlignment = Alignment.Center
                        ) {
                            // titleStepPx／titleRoll／titleShiftPx 已上提至年份標題，年份與月份共用同一翻頁進度。
                            for (delta in -1..1) {
                                val key = shiftMonthKey(safeMonthKey, delta)
                                val m = key.split("-").getOrNull(1)?.toIntOrNull() ?: month
                                Text(
                                    "${m}月",
                                    fontSize = 28.sp, lineHeight = 30.sp,
                                    fontWeight = FontWeight.Bold, color = TEXT_PRIMARY,
                                    modifier = Modifier.offset {
                                        IntOffset((titleShiftPx + titleRoll.value + delta * titleStepPx).roundToInt(), 0)
                                    }
                                )
                            }
                        }
                    }
                    Spacer(Modifier.width(4.dp))
                    Surface(
                        onClick = { monthDirection = 1; swipeCommittedTitleKeys.clear(); onMonthChange(shiftMonthKey(currentMonthKey, 1)) },
                        modifier = Modifier.size(32.dp), shape = CircleShape, color = SURFACE_CARD, border = BorderStroke(0.5.dp, DIVIDER_COLOR)
                    ) { Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.ChevronRight, "下個月", tint = TEXT_PRIMARY, modifier = Modifier.size(20.dp)) } }
                    Spacer(Modifier.weight(1f))
                    if (!isLandscapeCal)                     SegmentedModeControl(displayMode = displayMode, onModeChange = { displayMode = it })
                }
            }

            // ★ 未選日子：只有當內容超出安全可視高度（有格仔顯示唔晒）時，先開啟上下滑動
            if (selectedDay == null) {
                BoxWithConstraints(
                    Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    val viewportHeightPx = constraints.maxHeight.toFloat()
                    val safeBottomClearancePx = with(density) {
                        (NAV_HEIGHT + NAV_BOTTOM_PADDING + 16.dp).toPx()
                    }
                    var naturalContentHeightPx by remember { mutableFloatStateOf(0f) }
                    val needsBodyScroll = !isLandscapeCal &&
                        naturalContentHeightPx > (viewportHeightPx - safeBottomClearancePx + 1f)

                    LaunchedEffect(needsBodyScroll) {
                        if (!needsBodyScroll && bodyScrollState.value != 0) {
                            bodyScrollState.scrollTo(0)
                        }
                    }

                    Column(
                        Modifier
                            .fillMaxSize()
                            // ★ 73.23 橫屏金額模式零垂直滾動：連 verticalScroll
                            // 都唔掛，唔留 overscroll 餘量；項目/圖標照舊
                            .then(
                                if (isLandscapeCal && displayMode == 0) Modifier
                                else Modifier.verticalScroll(bodyScrollState, enabled = needsBodyScroll)
                            )
                    ) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .onSizeChanged { sz ->
                                    if (sz.height > 0) {
                                        naturalContentHeightPx = sz.height.toFloat()
                                    }
                                }
                        ) {
                            if (!isLandscapeCal) Column(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)
                            ) {
                                Spacer(Modifier.height(4.dp))
                                // ★ 73.36 詳情拉上：chips跟手堆疊到已選底下，統計卡跟住收起；
                                // 過一半吸附縮晒、未過彈返，唔停中間
                                val calCollapsePx = with(LocalDensity.current) { 190.dp.toPx() }
                                val calCollapseP = (bodyScrollState.value / calCollapsePx).coerceIn(0f, 1f)
                                LaunchedEffect(bodyScrollState.isScrollInProgress) {
                                    if (!bodyScrollState.isScrollInProgress && calCollapseP > 0.01f && calCollapseP < 0.99f) {
                                        bodyScrollState.animateScrollTo(
                                            if (calCollapseP > 0.5f) calCollapsePx.toInt() else 0)
                                    }
                                }
                                AnimatedCalendarCategoryChips(
                                    visibleCategories = visibleCategories,
                                    filterCategory = filterCategory,
                                    onFilterCategoryChange = onFilterCategoryChange,
                                    collapseProgress = calCollapseP,
                                    onExpandRequest = { scope.launch { bodyScrollState.animateScrollTo(0) } }
                                )
                                Spacer(Modifier.height((14 * (1f - calCollapseP)).dp))
                                Row(
                                    Modifier.fillMaxWidth()
                                        .height((64 * (1f - calCollapseP)).dp)
                                        .graphicsLayer { alpha = 1f - calCollapseP },
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    AnimatedInfoChip(
                                        label = "總計",
                                        valueText = "$${formatAmountNoDecimal(abs(totalNet))}",
                                        modifier = Modifier.weight(1f),
                                        valueFontSize = 16.sp,
                                        valueColor = if (totalNet >= 0) COLOR_INCOME else COLOR_EXPENSE
                                    )
                                    AnimatedInfoChip(
                                        label = "平均每項",
                                        valueText = "$${formatAmountNoDecimal(avgPerItem)}",
                                        modifier = Modifier.weight(1f),
                                        valueFontSize = 16.sp
                                    )
                                    AnimatedInfoChip(
                                        label = "日均支出",
                                        valueText = "$${formatAmountNoDecimal(avgPerDay)}",
                                        modifier = Modifier.weight(1f),
                                        valueFontSize = 16.sp
                                    )
                                }
                                Spacer(Modifier.height(10.dp))
                            }

                            // 星期標題
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(headerHeightDp)
                                    .background(SURFACE_BG)
                            ) {
                                Row(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = if (isLandscapeCal) 7.dp else 13.dp)
                                        .fillMaxHeight(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CALENDAR_WEEKDAY_HEADERS.forEach { w ->
                                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                                            Text(
                                                text = w,
                                                fontSize = 12.sp,
                                                color = TEXT_PRIMARY,
                                                fontWeight = FontWeight.SemiBold,
                                                style = TextStyle(
                                                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                                                )
                                            )
                                        }
                                    }
                                }
                            }


                            // 星期標題 + 格仔：左右滑跟手切換月份
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .clipToBounds()
                                    .onSizeChanged { monthSwipeWidthPx = it.width.toFloat() }
                                    .then(monthSwipeGesture)
                            ) {
                            // 相鄰月份預覽（滑動時由側邊跟住入嚟）
                            if (monthSwipeOffsetPx != 0f && monthSwipeWidthPx > 0f) {
                                val previewKey = shiftMonthKey(safeMonthKey, if (monthSwipeOffsetPx < 0f) 1 else -1)
                                val pParts = previewKey.split("-")
                                val pCal = Calendar.getInstance().apply {
                                    set(pParts[0].toInt(), pParts[1].toInt() - 1, 1)
                                    set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
                                    set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
                                }
                                val pOffset = pCal.get(Calendar.DAY_OF_WEEK) - 1
                                val pDays = pCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                                val pRows = (pOffset + pDays + 6) / 7
                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .offset {
                                            IntOffset(
                                                (monthSwipeOffsetPx + if (monthSwipeOffsetPx < 0f) monthSwipeWidthPx else -monthSwipeWidthPx).roundToInt(),
                                                0
                                            )
                                        }
                                ) {
                                    Column(Modifier.fillMaxWidth().padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)) {
                                        for (r in 0 until pRows) {
                                            CalendarRow(
                                                rowIdx = r,
                                                firstDayOffset = pOffset,
                                                daysInMonth = pDays,
                                                today = today,
                                                isCurrentMonth = previewKey == todayKey,
                                                recordsByDay = (if (monthSwipeOffsetPx < 0f) nextCalendarUi else prevCalendarUi).recordsByDay,
                                                displayMode = displayMode,
                                                maxAbsNet = (if (monthSwipeOffsetPx < 0f) nextCalendarUi else prevCalendarUi).maxAbsNet,
                                                selectedDay = null,
                                                selectedCol = null,
                                                animateValues = false,
                                                heightFraction = landscapeGridScale,
                                                onCellClick = { _, _ -> }
                                            )
                                            if (r < pRows - 1) Spacer(Modifier.height(6.dp))
                                        }
                                    }
                                }
                            }
                            Column(
                                Modifier
                                    .fillMaxWidth()
                                    .offset { IntOffset(monthSwipeOffsetPx.roundToInt(), 0) }
                            ) {
                            // 日曆格仔：自然高度
                            Column(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)
                            ) {
                                for (rowIdx in 0 until totalRows) {
                                    CalendarRow(
                                        rowIdx = rowIdx,
                                        firstDayOffset = firstDayOffset,
                                        daysInMonth = daysInMonth,
                                        today = today,
                                        isCurrentMonth = isCurrentMonth,
                                        recordsByDay = recordsByDay,
                                        displayMode = displayMode,
                                        maxAbsNet = maxAbsNet,
                                        selectedDay = null,
                                        selectedCol = null,
                                        animateValues = animateValues,
                                        heightFraction = landscapeGridScale,
                                        onCellClick = { day, col ->
                                            val rowOfDay = ((firstDayOffset + day - 1) / 7)
                                                .coerceIn(0, (totalRows - 1).coerceAtLeast(0))
                                            selectedDay = day; detailOpened = true
                                            selectedRowIdx = rowOfDay
                                            selectedColIdx = col
                                            cachedSelectedDay = day
                                            cachedSelectedRowIdx = rowOfDay
                                            cachedSelectedCol = col
                                            detailExpandedId = null
                                            chromeOffsetPx = 0f
                                            scope.launch {
                                                bodyScrollState.scrollTo(0)
                                                detailScrollState.scrollTo(0)
                                            }
                                            animateCollapseTo(1f)
                                        }
                                    )
                                    if (rowIdx < totalRows - 1) {
                                        Spacer(Modifier.height(6.dp))
                                    }
                                }
                            }
                            }
                            }
                        }

                        if (needsBodyScroll) {
                            Spacer(Modifier.height(NAV_HEIGHT + NAV_BOTTOM_PADDING + 100.dp))
                        }
                    }
                }
            } else {
                // ★ 73.39 明細完全展開都留當前類別掣：chips 拎出滑走區，
                // 跟 chrome 進度堆疊淨已選（其他疊喺已選底下）；㩒已選展開返，
                // chips 高度動畫令下面界面自動移位讓位。統計卡照舊滑走。
                if (!isLandscapeCal) Column(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) {
                    Spacer(Modifier.height(4.dp))
                    AnimatedCalendarCategoryChips(
                        visibleCategories = visibleCategories,
                        filterCategory = filterCategory,
                        onFilterCategoryChange = onFilterCategoryChange,
                        collapseProgress = currentChromeP(),
                        onExpandRequest = { animateChromeTo(0f) }
                    )
                }
                // ===== 統計區：階段2（chromeOffsetPx）向上滑走 =====
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clipToBounds()
                        .layout { measurable, constraints ->
                            val placeable = measurable.measure(
                                constraints.copy(minHeight = 0, maxHeight = Constraints.Infinity)
                            )
                            val fullH = placeable.height
                            val translate = if (selectedDay != null) {
                                chromeOffsetPx.coerceIn(0f, fullH.toFloat())
                            } else 0f
                            val visibleH = (fullH - translate).roundToInt().coerceIn(0, fullH)
                            layout(placeable.width, visibleH) {
                                placeable.placeRelative(0, -translate.roundToInt())
                            }
                        }
                ) {
                    if (!isLandscapeCal) Column(
                        Modifier
                            .fillMaxWidth()
                            .onSizeChanged { sz ->
                                if (sz.height > 0) {
                                    topSectionHeightPx = sz.height.toFloat()
                                }
                            }
                            .padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)
                    ) {
                        Spacer(Modifier.height(14.dp))
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AnimatedInfoChip(
                                label = "總計",
                                valueText = "$${formatAmountNoDecimal(abs(totalNet))}",
                                modifier = Modifier.weight(1f),
                                valueFontSize = 16.sp,
                                valueColor = if (totalNet >= 0) COLOR_INCOME else COLOR_EXPENSE
                            )
                            AnimatedInfoChip(
                                label = "平均每項",
                                valueText = "$${formatAmountNoDecimal(avgPerItem)}",
                                modifier = Modifier.weight(1f),
                                valueFontSize = 16.sp
                            )
                            AnimatedInfoChip(
                                label = "日均支出",
                                valueText = "$${formatAmountNoDecimal(avgPerDay)}",
                                modifier = Modifier.weight(1f),
                                valueFontSize = 16.sp
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                    }
                }

                // ===== 日曆 + 當日明細 =====
                Box(Modifier.fillMaxWidth().weight(1f).clipToBounds()) {
                    val p = if (selectedDay != null && !isLandscapeCal) collapseP.coerceIn(0f, 1f) else 0f
                    val selRow = if (selectedDay != null) {
                        ((firstDayOffset + selectedDay!! - 1) / 7).coerceIn(0, (totalRows - 1).coerceAtLeast(0))
                    } else {
                        0
                    }
                    val selRowH = rowHeightsPx.getOrElse(selRow) { 0f }
                    val collapseRange = (fullGridHeightPx - selRowH).coerceAtLeast(0f)
                    val minDetailPeekH = with(density) { 100.dp.toPx() }
                    val maxGridForDetail = (containerHeightPx - headerHeightPx - minDetailPeekH - fabTopPaddingPx).coerceAtLeast(selRowH)

                    val requiredBaseScroll = if (selRow in rowOffsetsPx.indices) {
                        val rowTop = rowOffsetsPx[selRow]
                        val rowBottom = rowTop + selRowH
                        if (rowBottom > maxGridForDetail) rowBottom - maxGridForDetail else 0f
                    } else 0f

                    val splitGridScrollState = rememberScrollState(initial = if (isLandscapeCal) 0 else requiredBaseScroll.roundToInt())
                    // ★ 73.16 橫屏詳情打開照顯示晒成個月格仔，唔跟直屏收剩一行星期：
                    // 格高 = 縮放後全格高度，唔受 maxGridForDetail 上限截斷
                    val visibleGridH = if (isLandscapeCal) {
                        val spacingTotal = gridSpacingPx * (totalRows - 1).coerceAtLeast(0)
                        val naturalH = (fullGridHeightPx - spacingTotal) * landscapeGridScale + spacingTotal
                        if (displayMode == 0) naturalH else {
                            // 項目/圖標：容器高用晒做可視區，超出上下滑
                            val availH = (containerHeightPx - headerHeightPx -
                                with(density) { 28.dp.toPx() }).coerceAtLeast(0f)
                            minOf(naturalH, availH)
                        }
                    } else ((fullGridHeightPx - collapseRange * p).coerceAtLeast(selRowH)).coerceAtMost(maxGridForDetail)
                    // 切月時格仔行數變（5/6 行），當日詳情跟住上下移動要有動畫：
                    // 快彈簧即時跟手、唔慢半拍（stiffness 900）；拖緊詳情／收起動畫進行中就 snap
                    // 跟手指同 collapseP 1:1，唔好加多一層滯後
                    val animatedVisibleGridH by animateFloatAsState(
                        targetValue = visibleGridH,
                        animationSpec = if (detailDragActive || isSettling) snap()
                            else spring(dampingRatio = 1f, stiffness = 900f),
                        label = "monthGridH"
                    )

                    val actualScroll = splitGridScrollState.value.toFloat()
                    val targetTranslation = actualScroll * (1f - p) + (rowOffsetsPx.getOrNull(selRow) ?: 0f) * p
                    val correction = actualScroll - targetTranslation

                    Column(Modifier.fillMaxSize()) {
                        // 星期標題
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(headerHeightDp)
                                .background(SURFACE_BG)
                        ) {
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = if (isLandscapeCal) 7.dp else 13.dp)
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CALENDAR_WEEKDAY_HEADERS.forEach { w ->
                                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                                        Text(
                                            text = w,
                                            fontSize = 12.sp,
                                            color = TEXT_PRIMARY,
                                            fontWeight = FontWeight.SemiBold,
                                            style = TextStyle(
                                                platformStyle = PlatformTextStyle(includeFontPadding = false)
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        // 日曆
                        // ★ 73.23 橫屏金額模式完全禁止上下移動，少少都唔得
                        val needsSplitGridScroll = !(isLandscapeCal && displayMode == 0) &&
                            fullGridHeightPx * landscapeGridScale > visibleGridH + 1f
                        LaunchedEffect(needsSplitGridScroll) {
                            if (!needsSplitGridScroll && splitGridScrollState.value != 0) {
                                splitGridScrollState.scrollTo(0)
                            }
                        }
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)
                                .height(with(density) { animatedVisibleGridH.toDp().coerceAtLeast(0.dp) })
                                .clipToBounds()
                                .onSizeChanged { monthSwipeWidthPx = it.width.toFloat() }
                                .then(monthSwipeGesture)
                        ) {
                            // 一行星期狀態：相鄰星期預覽（上／下星期嗰行跟住手指入嚟）
                            if (swipeWeekMode && monthSwipeOffsetPx != 0f && monthSwipeWidthPx > 0f && selectedDay != null) {
                                val deltaWeeks = if (monthSwipeOffsetPx < 0f) 1 else -1
                                val target = CalendarWeekMath.shiftWeeks(year, month, selectedDay!!, deltaWeeks)
                                val tCal = Calendar.getInstance().apply {
                                    set(target.year, target.month - 1, 1)
                                    set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
                                    set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
                                }
                                val tOffset = tCal.get(Calendar.DAY_OF_WEEK) - 1
                                val tDays = tCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                                val tUi = when (target.monthKey) {
                                    safeMonthKey -> safeUiState
                                    prevCalendarUi.monthKey -> prevCalendarUi
                                    nextCalendarUi.monthKey -> nextCalendarUi
                                    else -> calendarUiLocalCache[target.monthKey] ?: CalendarUiState()
                                }
                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .offset {
                                            IntOffset(
                                                (monthSwipeOffsetPx + if (monthSwipeOffsetPx < 0f) monthSwipeWidthPx else -monthSwipeWidthPx).roundToInt(),
                                                0
                                            )
                                        }
                                ) {
                                    CalendarRow(
                                        rowIdx = CalendarWeekMath.rowIndexInMonth(target),
                                        firstDayOffset = tOffset,
                                        daysInMonth = tDays,
                                        today = today,
                                        isCurrentMonth = target.monthKey == todayKey,
                                        recordsByDay = tUi.recordsByDay,
                                        displayMode = displayMode,
                                        maxAbsNet = tUi.maxAbsNet,
                                        selectedDay = target.day,
                                        selectedCol = CalendarWeekMath.colIndex(target),
                                        animateValues = false,
                                        heightFraction = landscapeGridScale,
                                        onCellClick = { _, _ -> }
                                    )
                                }
                            }
                            // 相鄰月份預覽（預載數據，滑動時即刻顯示）
                            if (!swipeWeekMode && monthSwipeOffsetPx != 0f && monthSwipeWidthPx > 0f) {
                                val previewKey = shiftMonthKey(safeMonthKey, if (monthSwipeOffsetPx < 0f) 1 else -1)
                                val previewUi = if (monthSwipeOffsetPx < 0f) nextCalendarUi else prevCalendarUi
                                val pParts = previewKey.split("-")
                                val pCal = Calendar.getInstance().apply {
                                    set(pParts[0].toInt(), pParts[1].toInt() - 1, 1)
                                    set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
                                    set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
                                }
                                val pOffset = pCal.get(Calendar.DAY_OF_WEEK) - 1
                                val pDays = pCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                                val pRows = (pOffset + pDays + 6) / 7
                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .offset {
                                            IntOffset(
                                                (monthSwipeOffsetPx + if (monthSwipeOffsetPx < 0f) monthSwipeWidthPx else -monthSwipeWidthPx).roundToInt(),
                                                0
                                            )
                                        }
                                ) {
                                    for (r in 0 until pRows) {
                                        CalendarRow(
                                            rowIdx = r,
                                            firstDayOffset = pOffset,
                                            daysInMonth = pDays,
                                            today = today,
                                            isCurrentMonth = previewKey == todayKey,
                                            recordsByDay = previewUi.recordsByDay,
                                            displayMode = displayMode,
                                            maxAbsNet = previewUi.maxAbsNet,
                                            selectedDay = null,
                                            selectedCol = null,
                                            animateValues = false,
                                            heightFraction = landscapeGridScale,
                                            onCellClick = { _, _ -> }
                                        )
                                        if (r < pRows - 1) Spacer(Modifier.height(6.dp))
                                    }
                                }
                            }
                            Column(
                                Modifier
                                    .fillMaxWidth()
                                    // ★ 73.23 橫屏金額模式唔掛 verticalScroll，零 overscroll
                                    .then(
                                        if (isLandscapeCal && displayMode == 0) Modifier
                                        else Modifier.verticalScroll(
                                            splitGridScrollState,
                                            enabled = p < 0.01f && needsSplitGridScroll
                                        )
                                    )
                                    .offset { IntOffset(monthSwipeOffsetPx.roundToInt(), correction.roundToInt()) }
                                    .padding(bottom = if (!needsSplitGridScroll) 0.dp else if (isLandscapeCal) 12.dp else 88.dp)
                            ) {
                                for (rowIdx in 0 until totalRows) {
                                    val isSel = selectedDay != null && rowIdx == selRow
                                    CalendarRow(
                                        rowIdx = rowIdx,
                                        firstDayOffset = firstDayOffset,
                                        daysInMonth = daysInMonth,
                                        today = today,
                                        isCurrentMonth = isCurrentMonth,
                                        recordsByDay = recordsByDay,
                                        displayMode = displayMode,
                                        maxAbsNet = maxAbsNet,
                                        selectedDay = selectedDay,
                                        selectedCol = if (isSel) selectedColIdx else null,
                                        collapseP = p, selRow = selRow,
                                        animateValues = animateValues,
                                        heightFraction = landscapeGridScale,
                                        onCellClick = { day, col ->
                                            val rowOfDay = ((firstDayOffset + day - 1) / 7)
                                                .coerceIn(0, (totalRows - 1).coerceAtLeast(0))
                                            if (selectedDay == day) {
                                                when {
                                                    collapseP > 0.05f && collapseP < 0.95f -> {
                                                        if (collapseP >= 0.5f) animateCollapseTo(1f) else animateCollapseTo(0f)
                                                    }
                                                    collapseP >= 0.95f && chromeOffsetPx > 0.05f -> animateChromeTo(0f)
                                                    collapseP >= 0.95f -> animateCollapseTo(0f)
                                                    else -> animateCollapseTo(1f)
                                                }
                                            } else {
                                                selectedDay = day; detailOpened = true
                                                selectedRowIdx = rowOfDay
                                                selectedColIdx = col
                                                cachedSelectedDay = day
                                                cachedSelectedRowIdx = rowOfDay
                                                cachedSelectedCol = col
                                                detailExpandedId = null
                                                chromeOffsetPx = 0f
                                                scope.launch { detailScrollState.scrollTo(0) }
                                                animateCollapseTo(1f)
                                            }
                                        }
                                    )
                                    if (rowIdx < totalRows - 1) {
                                        Spacer(Modifier.height(6.dp))
                                    }
                                }
                            }
                        }

                        // 當日明細（橫屏改右邊 panel，見下）
                        if (selectedDay != null && !isLandscapeCal) {
                            Column(
                                Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .padding(bottom = NAV_HEIGHT + NAV_BOTTOM_PADDING + 56.dp + 20.dp)
                            ) {
                                val triangleProgress = ((p - 0.65f) / 0.35f).coerceIn(0f, 1f)
                                if (triangleProgress > 0.01f) {
                                    TrianglePointer(
                                        colIndex = cachedSelectedCol,
                                        color = SURFACE_CARD.copy(alpha = triangleProgress),
                                        triangleHeight = triangleHeightDp * triangleProgress
                                    )
                                }
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                        .padding(horizontal = if (isLandscapeCal) 4.dp else 10.dp)
                                        .padding(bottom = 4.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SURFACE_CARD)
                                ) {
                                    Column(Modifier.fillMaxSize()) {
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .height(handleBarHeightDp)
                                                .pointerInput(selRow) {
                                                    detectVerticalDragGestures(
                                                        onDragStart = { collapsedInCurrentGesture = false },
                                                        onDragEnd = { snapAfterDrag() },
                                                        onVerticalDrag = { change, dragAmount ->
                                                            change.consume()
                                                            if (isSettling) return@detectVerticalDragGestures
                                                            if (dragAmount < 0f) applyDragUp(-dragAmount)
                                                            else applyDragDown(dragAmount)
                                                        }
                                                    )
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Box(
                                                Modifier
                                                    .width(36.dp)
                                                    .height(4.dp)
                                                    .clip(RoundedCornerShape(2.dp))
                                                    .background(TEXT_TERTIARY.copy(alpha = 0.45f))
                                            )
                                        }
                                        Column(
                                            Modifier
                                                .fillMaxSize()
                                                .nestedScroll(detailNestedConnection)
                                                .verticalScroll(detailScrollState)
                                        ) {
                                            DayDetailPanel(
                                                dateKey = "$year-${pad2(month)}-${pad2(cachedSelectedDay)}",
                                                records = recordsByDay[cachedSelectedDay] ?: emptyList(),
                                                expandedId = detailExpandedId,
                                                onExpandChange = { detailExpandedId = it },
                                                onCopy = onCopyClick,
                                                onEdit = onEditClick,
                                                onFilter = onFilterClick,
                                                onDelete = onDeleteClick,
                                                onChangeIcon = onChangeIconClick,
                                                onDismiss = {
                                                    scope.launch {
                                                        isSettling = true
                                                        try {
                                                            if (chromeOffsetPx > 0.01f) {
                                                                Animatable(chromeOffsetPx).animateTo(0f, spring(dampingRatio = 0.9f, stiffness = 380f)) { chromeOffsetPx = value }
                                                            }
                                                            chromeOffsetPx = 0f
                                                            Animatable(collapseP).animateTo(0f, spring(dampingRatio = 0.9f, stiffness = 380f)) { collapseP = value }
                                                        } finally {
                                                            isSettling = false
                                                        }
                                                    }
                                                },
                                                deletingIds = deletingIds,
                                                justAddedIds = justAddedIds,
                                                onFanMenuStart = handleFanStartCal,
                                                onFanMenuDrag = handleFanDragCal,
                                                onFanMenuEnd = handleFanEndCal,
                                                activeFanRecord = activeFanRecord
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (isLandscapeCal && detailOpened && detailAnim > 0.01f && selectedDay != null) {
            val containerWidthPx = with(density) { maxWidth.toPx() }
            Box(Modifier.align(Alignment.CenterEnd).fillMaxHeight()
                .padding(end = 12.dp, top = 8.dp, bottom = 12.dp)
                .width(maxWidth * detailAnim)) {
                Row(Modifier.fillMaxSize()) {
                    // ★ 73.16 bar 絕對跟手：pointerInput 固定 key，唔好用 detailAnim
                    // 做 key——拖緊每幀 detailAnim 變、重組取消手勢，畫少少就斷。
                    // 比例用成個容器闊度計，手指移幾多、bar 移幾多，1:1。
                    Box(Modifier.offset(x = (-8).dp).width(10.dp).fillMaxHeight() // ★ 73.38 拖動bar收窄，置中喺日曆同明細中間，唔遮內容
                        .pointerInput(Unit) {
                            detectHorizontalDragGestures(
                                onHorizontalDrag = { change, drag ->
                                    change.consume()
                                    if (containerWidthPx > 0f) detailFracState.floatValue =
                                        (detailFracState.floatValue - drag / containerWidthPx)
                                            .coerceIn(minDetailFrac, maxDetailFrac)
                                }
                            )
                        }, contentAlignment = Alignment.Center) {
                        Box(Modifier.width(3.dp).height(56.dp).clip(RoundedCornerShape(2.dp))
                            .background(TEXT_TERTIARY.copy(alpha = 0.45f)))
                    }
                    Box(Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(12.dp))
                        .background(SURFACE_CARD)) {
                        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                            DayDetailPanel(
                                dateKey = "$year-${pad2(month)}-${pad2(cachedSelectedDay)}",
                                records = recordsByDay[cachedSelectedDay] ?: emptyList(),
                                expandedId = detailExpandedId,
                                onExpandChange = { detailExpandedId = it },
                                onCopy = onCopyClick, onEdit = onEditClick,
                                onFilter = onFilterClick, onDelete = onDeleteClick,
                                onChangeIcon = onChangeIconClick,
                                onDismiss = { detailOpened = false; selectedDay = null },
                                deletingIds = deletingIds, justAddedIds = justAddedIds,
                                onFanMenuStart = handleFanStartCal,
                                onFanMenuDrag = handleFanDragCal,
                                onFanMenuEnd = handleFanEndCal,
                                activeFanRecord = activeFanRecord
                            )
                        }
                    }
                }
            }
        }

        FanMenuOverlay(
            progressProvider = { fanMenuProgressCal.value },
            centerProvider = { fanMenuCenterState.value },
            touchProvider = { fanMenuTouchState.value }
        )

        if (isLandscapeCal) {
            var calDeckExpanded by remember { mutableStateOf(false) }
            // ★ 73.24 詳情開時左邊成組收窄（140→104dp）兼向左移少少
            // （start 8→2dp），全部跟 calLeftShrinkP 連續郁，關閉回復原闊
            val deckChipWidth = (138f - 32f * calLeftShrinkP).dp // ★ 73.38 左欄移左收窄少少，留鏡頭位
            Column(
                Modifier.align(Alignment.TopStart).width(156.dp - 32.dp * calLeftShrinkP)
                    .fillMaxHeight()
                    .padding(start = 4.dp, end = 10.dp, top = 0.dp, bottom = 12.dp) // ★ 左欄整組再貼左少少，月份同星期行保持對齊
            ) {
                // ★ 73.15 月份拍齊左欄頂，格仔頂到最頂
                // ★ 73.38 橫屏月曆唔顯示左右箭嘴（滑動切月）；月份切換標題方向滑動動畫
                // 橫屏標題用 AnimatedContent，唔會經直屏 titleRoll effect 消費，
                // 所以呢度獨立消費 swipe commit 登記，避免 settle 後重播 slide。
                LaunchedEffect(currentMonthKey) {
                    consumeSwipeTitleKey(currentMonthKey)
                }
                Row(Modifier.fillMaxWidth().height(32.dp), verticalAlignment = Alignment.CenterVertically) {
                    AnimatedContent(
                        targetState = currentMonthKey,
                        transitionSpec = {
                            // 手勢 commit 嘅月份：grid 已跟手／settle，標題唔好再播
                            // 程式切換用嘅 slide；其餘（arrow／today／jump）保留原動畫。
                            if (targetState in swipeCommittedTitleKeys) {
                                EnterTransition.None togetherWith ExitTransition.None
                            } else {
                                (slideInHorizontally(tween(300, easing = FastOutSlowInEasing)) { monthDirection * it } + fadeIn(tween(200)))
                                    .togetherWith(slideOutHorizontally(tween(300, easing = FastOutSlowInEasing)) { -monthDirection * it } + fadeOut(tween(180)))
                            }
                        },
                        label = "landscapeMonthTitle",
                        modifier = Modifier.weight(1f)
                    ) { key ->
                        val parts = key.split("-")
                        val y = parts.getOrNull(0)?.toIntOrNull() ?: year
                        val m = parts.getOrNull(1)?.toIntOrNull() ?: month
                        Text("${y}年${m}月", fontSize = (16f - 1f * calLeftShrinkP).sp, softWrap = false,
                            fontWeight = FontWeight.Bold, color = TEXT_PRIMARY, maxLines = 1,
                            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                    }
                }
                Spacer(Modifier.height(10.dp))
                // ★ 73.30 堆疊改箭嘴：收起淨留已選一張，右邊箭嘴，唔再露層次邊
                val deckKeys = listOf<String?>(null) + visibleCategories
                Box(Modifier.fillMaxWidth().height(40.dp)) {
                    CalendarFilterChip(
                        modifier = Modifier.width(deckChipWidth),
                        selected = true,
                        label = filterCategory ?: "全部",
                        showArrow = true,
                        arrowExpanded = calDeckExpanded,
                        onClick = { calDeckExpanded = !calDeckExpanded }
                    )
                }
                // ★ 73.15 堆疊展開流暢動畫（跟篩選頁一樣 expand+fade spring）
                androidx.compose.animation.AnimatedVisibility(
                    visible = calDeckExpanded,
                    enter = androidx.compose.animation.expandVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 320f),
                        expandFrom = Alignment.Top) + fadeIn(tween(220)),
                    exit = androidx.compose.animation.shrinkVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f),
                        shrinkTowards = Alignment.Top) + fadeOut(tween(160))
                ) {
                    // ★ 73.15 橫屏閃退修：Column 入面 verticalScroll 冇 weight
                    // 會以無限高度量度，Compose 直接 throw
                    // "Vertically scrollable component was measured with an
                    // infinity maximum height constraints"——㩒開堆疊即閃。
                    // weight(1f, fill=false) 畀佢有限高度，內容少就縮細。
                    Column(
                        Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(max = 180.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        deckKeys.forEachIndexed { idx, cat ->
                            StaggerExpandItem(idx) { CalendarFilterChip(
                                modifier = Modifier.width(deckChipWidth), // ★ 73.34 展開闊度同掣一樣
                                selected = filterCategory == cat,
                                label = cat ?: "全部",
                                onClick = {
                                    onFilterCategoryChange(cat)
                                    calDeckExpanded = false
                                }
                            ) }
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                // ★ 73.30 金額／項目／圖標收起淨留已選一張，右邊箭嘴，唔再堆疊露邊
                var modeDeckExpanded by remember { mutableStateOf(false) }
                val currentMode = SEGMENTED_MODES.firstOrNull { it.third == displayMode }
                    ?: SEGMENTED_MODES.first()
                Box(Modifier.fillMaxWidth().height(40.dp)) {
                    Surface(
                        onClick = { modeDeckExpanded = !modeDeckExpanded },
                        shape = RoundedCornerShape(14.dp),
                        color = BRAND_PRIMARY,
                        modifier = Modifier.width(deckChipWidth).height(40.dp)
                    ) {
                        // ★ 73.38 同交通chip統一：箭嘴貼真右邊，icon+文字成組中心=(總闊-箭嘴佔位)/2
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Row(Modifier.fillMaxWidth().padding(end = 21.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically) {
                                Icon(currentMode.second, currentMode.first,
                                    tint = Color(0xFFFDFDFD),
                                    modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(currentMode.first, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFDFDFD))
                            }
                            val modeArrowRotation by animateFloatAsState(
                                targetValue = if (modeDeckExpanded) 180f else 0f,
                                animationSpec = tween(220, easing = FastOutSlowInEasing),
                                label = "modeDeckArrow"
                            )
                            Icon(Icons.Default.KeyboardArrowDown, "展開",
                                tint = Color(0xFFFDFDFD),
                                modifier = Modifier.align(Alignment.CenterEnd)
                                    .padding(end = 3.dp).size(18.dp)
                                    .graphicsLayer { rotationZ = modeArrowRotation })
                        }
                    }
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = modeDeckExpanded,
                    enter = androidx.compose.animation.expandVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 320f),
                        expandFrom = Alignment.Top) + fadeIn(tween(220)),
                    exit = androidx.compose.animation.shrinkVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f),
                        shrinkTowards = Alignment.Top) + fadeOut(tween(160))
                ) {
                    Column(Modifier.fillMaxWidth().padding(top = 8.dp)) {
                        SEGMENTED_MODES.forEachIndexed { idx, (label, icon, mode) ->
                            val selected = displayMode == mode
                            StaggerExpandItem(idx) { Surface(
                                onClick = { displayMode = mode; modeDeckExpanded = false },
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) BRAND_PRIMARY else SURFACE_CARD,
                                border = if (selected) null else BorderStroke(0.5.dp, DIVIDER_COLOR),
                                modifier = Modifier.width(deckChipWidth).height(40.dp)
                            ) {
                                Row(Modifier.fillMaxSize().padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                                    Icon(icon, label,
                                        tint = if (selected) Color(0xFFFDFDFD) else TEXT_SECONDARY,
                                        modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(label, fontSize = 15.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center,
                                        color = if (selected) Color(0xFFFDFDFD) else TEXT_SECONDARY)
                                }
                            } }
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Spacer(Modifier.weight(1f))
                // ★ 73.24 詳情開時下方總計／平均跟左欄一齊收窄：
                // 字體細一級、單行唔換行，關閉回復
                Text(
                    "總計 $${formatAmountNoDecimal(abs(totalNet))}",
                    fontSize = (13f - 1f * calLeftShrinkP).sp, fontWeight = FontWeight.Bold,
                    color = if (totalNet >= 0) COLOR_INCOME else COLOR_EXPENSE,
                    maxLines = 1, softWrap = false
                )
                Text(
                    "平均每項 $${formatAmountNoDecimal(avgPerItem)}",
                    fontSize = (12f - 1f * calLeftShrinkP).sp, color = TEXT_SECONDARY,
                    maxLines = 1, softWrap = false
                )
                Text(
                    "日均支出 $${formatAmountNoDecimal(avgPerDay)}",
                    fontSize = (12f - 1f * calLeftShrinkP).sp, color = TEXT_SECONDARY,
                    maxLines = 1, softWrap = false
                )
            }
        }

        // ★ 73.17 頁內 FAB 完全拎走：只留全局一粒，唔再雙重假印
    }
}

@Composable
fun TrianglePointer(
    colIndex: Int, color: Color = SURFACE_CARD,
    triangleWidth: Dp = 22.dp, triangleHeight: Dp = 11.dp,
) {
    // ★ 增加 SURFACE_BG 底色：完美填補並遮擋 Z 軸後方嘅下一行日期，視覺上三角喺格仔正下方彈出
    BoxWithConstraints(Modifier.fillMaxWidth().height(triangleHeight).background(SURFACE_BG)) {
        val gridPad = 10.dp
        val rowPad = 3.dp
        val spacing = 6.dp
        val cellWidth = (maxWidth - gridPad * 2 - rowPad * 2 - spacing * 6) / 7
        val targetX = gridPad + rowPad + (cellWidth + spacing) * colIndex + cellWidth / 2 - triangleWidth / 2

        val animatedX by animateDpAsState(
            targetValue = targetX,
            animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 300f),
            label = "triangleX"
        )
        Canvas(Modifier.offset(x = animatedX).size(triangleWidth, triangleHeight)) {
            val path = Path().apply {
                moveTo(size.width / 2f, 0f) // 頂點朝上，剛好對準上面嘅 Row 底部
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }
            drawPath(path, color)
        }
    }
}

private fun Float?.orZero(): Float = this ?: 0f

@Composable
fun SwipeableRecordItem(
    modifier: Modifier = Modifier,
    backgroundColor: Color = SURFACE_CARD,
    record: Record,
    expandedId: String? = null,
    isExpanded: Boolean = expandedId == record.id,
    hasAnyExpanded: Boolean = expandedId != null,
    onExpand: (String?) -> Unit,
    onCopy: (Record) -> Unit,
    onEdit: (Record) -> Unit,
    onFilter: (Record) -> Unit,
    onDelete: (Record) -> Unit,
    onChangeIcon: (Record) -> Unit,
    /** 月曆日詳情等頁面都可開啟右滑改圖標；預設 true，僅特殊不需要橫向手勢嘅容器先關閉。 */
    enableSwipe: Boolean = true,
    /** 長按優先：例如月曆開當日 pie；null 則用扇形選單 */
    onLongPressOverride: ((Record) -> Unit)? = null,
    onFanMenuStart: (Record, Offset) -> Unit = { _, _ -> },
    onFanMenuDrag: (Offset) -> Unit = {},
    onFanMenuEnd: () -> Unit = {},
    isFanMenuActive: Boolean = false,
    isOtherItem: Boolean = false,
    isActiveItem: Boolean = false
) {
    val density = LocalDensity.current
    val haptic = LocalHapticFeedback.current
    val bw = 56.dp; val bh = 44.dp; val gap = 6.dp
    val bwPx = remember(density) { with(density) { bw.toPx() } }
    val edgePx = remember(density) { with(density) { 8.dp.toPx() } }
    val maxRight = bwPx + edgePx
    // ★ 73.82 已展開時向左滑收合嘅最小拖距（鬆手吸附用），避免輕微誤觸就關閉
    val closeSlopPx = remember(density) { with(density) { 10.dp.toPx() } }

    var targetOffset by remember { mutableFloatStateOf(0f) }
    var startOffset by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }
    val layoutCoordsHolder = remember { arrayOf<androidx.compose.ui.layout.LayoutCoordinates?>(null) }

    val animatedOffset by animateFloatAsState(
        targetValue = targetOffset,
        animationSpec = if (isDragging) snap() else SWIPE_SPRING,
        label = "swipeOffset"
    )

    val offsetX = if (isDragging) targetOffset else animatedOffset
    val needsLayer = isFanMenuActive || isActiveItem || isOtherItem

    val itemAlpha by animateFloatAsState(
        targetValue = if (isOtherItem) 0.35f else 1f,
        animationSpec = tween(300),
        label = "itemAlpha"
    )
    val itemScale by animateFloatAsState(
        targetValue = when {
            isActiveItem -> 1.03f
            isOtherItem -> 0.95f
            else -> 1f
        },
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessMediumLow),
        label = "itemScale"
    )

    LaunchedEffect(isExpanded) { if (!isExpanded && targetOffset != 0f) targetOffset = 0f }

    val rightProgress = if (maxRight == 0f) 0f else (offsetX / maxRight).coerceIn(0f, 1f)

    // ★ 73.44 項目詳情永遠顯示類別·時間（精確名稱篩選都唔再隱藏類別）
    val metaText = remember(record.category, record.timestamp) {
        "${record.category}·${formatRecordTime(record.timestamp)}"
    }
    val amtText = remember(record.amount, record.category) { displayAmount(record) }
    val amtColor = remember(record.category) { amountColor(record.category) }
    val headlineText = remember(record.note) { record.note.ifBlank { "(無名稱)" } }

    val latestRecord by rememberUpdatedState(record)
    val latestOnExpand by rememberUpdatedState(onExpand)
    val latestOnChangeIcon by rememberUpdatedState(onChangeIcon)
    val latestOnFanStart by rememberUpdatedState(onFanMenuStart)
    val latestOnFanDrag by rememberUpdatedState(onFanMenuDrag)
    val latestOnFanEnd by rememberUpdatedState(onFanMenuEnd)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .zIndex(if (isActiveItem) 10f else 0f)
            .then(
                if (needsLayer) Modifier.graphicsLayer {
                    scaleX = itemScale; scaleY = itemScale; alpha = itemAlpha
                } else Modifier
            )
            .background(backgroundColor)
            .onPlaced { coords -> layoutCoordsHolder[0] = coords }
            .then(
                if (enableSwipe) {
                    Modifier.pointerInput(record.id) {
                        detectHorizontalDragGestures(
                            onDragStart = {
                                isDragging = true
                                startOffset = targetOffset
                                latestOnExpand(latestRecord.id)
                            },
                            onDragEnd = {
                                isDragging = false
                                val hasIcon = latestRecord.iconUrl.isNotBlank()
                                // 73.86 吸附/收合門檻抽成共用純函式，主列表同月曆一致。
                                val settle = SwipeableItemGesture.settleOnRelease(
                                    startOffset = startOffset,
                                    targetOffset = targetOffset,
                                    maxRight = maxRight,
                                    closeSlopPx = closeSlopPx,
                                    hasIcon = hasIcon,
                                )
                                targetOffset = settle.offset
                                if (settle.offset == 0f) latestOnExpand(null)
                                if (settle.triggerIconAction) latestOnChangeIcon(latestRecord)
                            },
                            onDragCancel = { isDragging = false; targetOffset = 0f; latestOnExpand(null) },
                            onHorizontalDrag = { c, d ->
                                c.consume()
                                // ★ 73.82 已展開/展開中向左跟手收合；未展開時向左不越過 0，
                                // 亦唔會彈出任何左側操作鍵。跟手規則抽成共用純函式。
                                targetOffset = SwipeableItemGesture.followDrag(
                                    current = targetOffset,
                                    delta = d,
                                    maxRight = maxRight,
                                )
                            })
                    }
                } else Modifier
            )
            .pointerInput("longPress_${record.id}", onLongPressOverride) {
                if (onLongPressOverride != null) {
                    detectTapGestures(
                        onLongPress = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onLongPressOverride.invoke(latestRecord)
                        }
                    )
                } else {
                    detectDragGesturesAfterLongPress(
                        onDragStart = { localOffset ->
                            // 長按門檻完成後、pie 開始展開先給一次確認震動；
                            // onDragCancel/onDragEnd 不會經過這裡，未達門檻也不會觸發。
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            // ★ 73.25 用 localToRoot 絕對座標（計埋 scale／偏移），
                            // 唔用 boundsInRoot.topLeft＋local 估算
                            val rootOffset = layoutCoordsHolder[0]?.localToRoot(localOffset)
                                ?: localOffset
                            latestOnFanStart(latestRecord, rootOffset)
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            // ★ 73.25 每下都報手指絕對 root 位置，唔累加 dragAmount：
                            // 累加會受 item scale（1.03）／列表移動影響逐漸漂移，
                            // 橫屏滑去篩選位都判咗刪除就係咁嚟
                            val rootPos = layoutCoordsHolder[0]?.localToRoot(change.position)
                            if (rootPos != null) latestOnFanDrag(rootPos)
                        },
                        onDragEnd = { latestOnFanEnd() },
                        onDragCancel = { latestOnFanEnd() }
                    )
                }
            }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { if (hasAnyExpanded) onExpand(null) }
    ) {
        if (rightProgress > 0.005f) {
            Row(
                Modifier.matchParentSize()
                    .offset {
                        val overscroll = if (offsetX > maxRight) (offsetX - maxRight).roundToInt() else 0
                        IntOffset(overscroll, 0)
                    }
                    .padding(start = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(gap, Alignment.Start),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnimatedActionButton(Icons.Default.Image, "改圖標",
                    iconTint = Color(0xFF10B981), width = bw, height = bh,
                    progress = rightProgress, delay = 0f
                ) { targetOffset = 0f; onExpand(null); onChangeIcon(record) }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .offset { IntOffset(offsetX.roundToInt(), 0) }
                .background(backgroundColor)
                .padding(start = 16.dp, end = 16.dp),
            // ★ 73.39 項目全部垂直置中：icon/名/詳情/金額一齊置中，唔靠底
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ★ 73.36 icon加大到同名+詳情文字欄一樣高：名頂=icon頂、詳情底=icon底
            val rowDensity = LocalDensity.current
            var textColHeight by remember { mutableStateOf(40.dp) }
            IconView(record.iconUrl, record.note, size = textColHeight)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f).onSizeChanged {
                val h = with(rowDensity) { it.height.toDp() }
                if (h > 0.dp && h != textColHeight) textColHeight = h
            }) {
                Text(headlineText, fontSize = NOTE_FONT_SIZE,
                    fontWeight = FontWeight.SemiBold, color = TEXT_PRIMARY,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(2.dp))
                Text(metaText, fontSize = META_FONT_SIZE, color = TEXT_SECONDARY,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Spacer(Modifier.width(8.dp))
            Text(amtText, color = amtColor, fontSize = AMOUNT_FONT_SIZE, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun AnimatedActionButton(
    icon: ImageVector, label: String, iconTint: Color,
    width: Dp, height: Dp, progress: Float, delay: Float,
    onClick: () -> Unit,
) {
    if (progress < 0.01f) {
        Spacer(Modifier.width(width).height(height))
        return
    }
    val p = ((progress - delay) / (1f - delay).coerceAtLeast(0.001f)).coerceIn(0f, 1f)
    val alpha = (p * 1.4f).coerceIn(0f, 1f)
    val scale = 0.6f + 0.4f * p

    Box(
        Modifier
            .width(width).height(height)
            .graphicsLayer { this.alpha = alpha; scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(14.dp))
            .background(iconTint.copy(alpha = 0.12f))
            .clickable(enabled = progress > 0.2f) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, label, tint = iconTint, modifier = Modifier.size(24.dp))
    }
}

@Composable
fun DayDetailPanel(
    dateKey: String, records: List<Record>,
    expandedId: String?, onExpandChange: (String?) -> Unit,
    onCopy: (Record) -> Unit, onEdit: (Record) -> Unit,
    onFilter: (Record) -> Unit, onDelete: (Record) -> Unit,
    onChangeIcon: (Record) -> Unit, onDismiss: () -> Unit,
    deletingIds: Set<String> = emptySet(),
    justAddedIds: Set<String> = emptySet(),
    onFanMenuStart: (Record, Offset) -> Unit = { _, _ -> },
    onFanMenuDrag: (Offset) -> Unit = {},
    onFanMenuEnd: () -> Unit = {},
    activeFanRecord: Record? = null
) {
    val (income, expense, sortedRecords) = remember(records) {
        var inc = 0.0
        var exp = 0.0
        for (r in records) {
            if (r.category == INCOME_CATEGORY) inc += r.amount else exp += r.amount
        }
        Triple(inc, exp, records.sortedByDescending { it.timestamp })
    }
    val headerText = remember(dateKey) { formatDateHeader(dateKey) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SURFACE_CARD)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(headerText, fontSize = 13.sp, maxLines = 1, softWrap = false,
                    fontWeight = FontWeight.Bold, color = TEXT_PRIMARY)
                Spacer(Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (income > 0) {
                        Text("收 $${formatAmountNoDecimal(income)}", fontSize = 12.sp,
                            color = COLOR_INCOME, fontWeight = FontWeight.Bold)
                    }
                    if (income > 0 && expense > 0) Spacer(Modifier.width(10.dp))
                    if (expense > 0) {
                        Text("支 $${formatAmountNoDecimal(expense)}", fontSize = 12.sp,
                            color = COLOR_EXPENSE, fontWeight = FontWeight.Bold)
                    }
                }
            }
            IconButton(onClick = onDismiss) {
                Icon(Icons.Default.Close, "關閉", tint = TEXT_SECONDARY)
            }
        }
        HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)

        val isFanActive = activeFanRecord != null
        val activeFanId = activeFanRecord?.id

        sortedRecords.forEachIndexed { idx, r ->
            key(r.id) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    AnimatedRecordItem(
                        animateOnMount = r.id in justAddedIds,
                        isDeleting = r.id in deletingIds
                    ) {
                        SwipeableRecordItem(
                            backgroundColor = SURFACE_CARD,
                            record = r,
                            isExpanded = expandedId == r.id,
                            hasAnyExpanded = expandedId != null,
                            onExpand = onExpandChange,
                            onCopy = { onCopy(r) },
                            onEdit = { onEdit(r) },
                            onFilter = { onFilter(r) },
                            onDelete = { onDelete(r) },
                            onChangeIcon = { onChangeIcon(r) },
                            // 73.86 月曆日詳情都支援右滑顯示單個「改圖標」入口，
                            // 並繼承 #153 左滑收合；未展開時不會出現舊左滑 4 鍵。
                            enableSwipe = true,
                            onFanMenuStart = { _, offset -> onFanMenuStart(r, offset) },
                            onFanMenuDrag = onFanMenuDrag,
                            onFanMenuEnd = onFanMenuEnd,
                            isFanMenuActive = isFanActive,
                            isOtherItem = isFanActive && activeFanId != r.id,
                            isActiveItem = activeFanId == r.id
                        )
                    }
                    if (idx < sortedRecords.lastIndex && r.id !in deletingIds) {
                        HorizontalDivider(
                            modifier = Modifier.padding(start = 76.dp, end = 16.dp),
                            color = DIVIDER_COLOR,
                            thickness = 0.5.dp
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(6.dp))
    }
}

private val KEYBOARD_ROWS = listOf(
    listOf("1", "2", "3"), listOf("4", "5", "6"),
    listOf("7", "8", "9"), listOf(".", "0", "backspace")
)
private val CHUNKED_CATEGORIES = CATEGORIES.chunked(2)

@OptIn(ExperimentalLayoutApi::class, ExperimentalComposeUiApi::class)
// 鍵盤㩒落反饋：縮細少少、放手彈返；冇水波紋、唔變色；disabled 唔會有 pressed 狀態
@Composable
private fun Modifier.keyboardPressClickable(
    enabled: Boolean = true,
    pressedScale: Float = 0.96f,
    onClick: () -> Unit
): Modifier {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed && enabled) pressedScale else 1f,
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "kbPress"
    )
    return graphicsLayer { scaleX = scale; scaleY = scale }
        .clickable(interactionSource = src, indication = null, enabled = enabled) { onClick() }
}

// 鍵盤面板專用灰：比 SURFACE_ELEVATED (0xFFE9E9EF) 淺一級；只用喺鍵盤，唔影響其他頁
private val KEYBOARD_GREY = Color(0xFFF2F2F7)

@OptIn(ExperimentalLayoutApi::class, ExperimentalComposeUiApi::class)
@Composable
fun LedgerKeyboardPanel(
    state: KeyboardState, onStateChange: (KeyboardState) -> Unit,
    onDismiss: () -> Unit, onConfirm: () -> Unit, onNext: () -> Unit,
    allNoteNames: List<String>, noteCategoryMap: Map<String, String>,
    noteIconMap: Map<String, String> = emptyMap(),
    nameFlashTrigger: Int, showKeyboard: Boolean = true,
    imeOpen: Boolean = false,
    imeProgress: Float = 0f,
    imeTargetOpen: Boolean = false,
    modifier: Modifier = Modifier
) {
    val ctx = LocalContext.current
    val isLandscapePanel = rememberIsLandscapeWide()
    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val haptic = LocalHapticFeedback.current
    val panelScope = rememberCoroutineScope()
    val latestState by rememberUpdatedState(state)
    val latestOnStateChange by rememberUpdatedState(onStateChange)
    var noteFieldFocused by remember { mutableStateOf(false) }
    var selectRateOnInput by remember { mutableStateOf(false) }
    // 揀建議後短暫忽略 TextField onValueChange（IME composing 強制 commit 會蓋掉）
    var suppressNoteInputUntil by remember { mutableLongStateOf(0L) }
    var pendingSuggestionNote by remember { mutableStateOf<String?>(null) }
    val rateMemory = remember(ctx) {
        ExchangeRateMemory(SharedPreferencesExchangeRateStore(ctx))
    }
    var previousRatePair by remember { mutableStateOf(state.category to state.currency) }

    // 只喺使用者切換分類/幣別時帶入記憶值；初次組裝、編輯舊記錄、使用者正在輸入時都唔覆寫。
    LaunchedEffect(state.category, state.currency) {
        val currentPair = state.category to state.currency
        val pairChanged = currentPair != previousRatePair
        previousRatePair = currentPair
        if (!pairChanged) return@LaunchedEffect

        val current = latestState
        val resolvedRate = ExchangeRateSelection.onCurrencyOrCategoryChanged(
            memory = rateMemory,
            category = current.category,
            sourceCurrency = current.currency,
            currentRateText = current.exchangeRateText,
            userEditedThisSession = current.rateManuallyEdited,
            rateLockedFromRecord = current.rateLockedFromRecord,
            editingRecordId = current.editingRecordId
        ) ?: return@LaunchedEffect
        if (resolvedRate != current.exchangeRateText) {
            latestOnStateChange(current.copy(exchangeRateText = resolvedRate))
        }
    }

    // 🟢 已固定為 34.dp
    val panelShape = RoundedCornerShape(34.dp)

    // 系統輸入法控制器：收返系統鍵盤時用（喺面板頂層聲明，俾數字鍵盤顯示區同 IME 監聽共用）
    val keyboardController = LocalSoftwareKeyboardController.current

    fun clearNoteFocusSafely() {
        keyboardController?.hide()
        if (noteFieldFocused) {
            noteFieldFocused = false
            runCatching { focusManager.clearFocus(force = false) }
        }
    }

    // 73.32 橫屏：IME 一開始收（target 變 0）就切返數字鍵盤，
    // 高度跟 inset 比例同步展開，唔使等完全收晒先彈返出嚟
    var prevImeTargetOpenPanel by remember { mutableStateOf(imeTargetOpen) }
    LaunchedEffect(imeTargetOpen, isLandscapePanel) {
        if (isLandscapePanel && prevImeTargetOpenPanel && !imeTargetOpen) {
            val cur = latestState
            if (cur.focusedField == "note" || cur.editingNote) {
                clearNoteFocusSafely()
                latestOnStateChange(cur.copy(focusedField = "amount", editingNote = false))
            }
        }
        prevImeTargetOpenPanel = imeTargetOpen
    }

    // 🟢 系統輸入法（IME）隱藏後自動改返顯示數字鍵盤
    LaunchedEffect(imeOpen) {
        val cur = latestState
        if (!imeOpen && (cur.focusedField == "note" || cur.editingNote)) {
            clearNoteFocusSafely()
            latestOnStateChange(cur.copy(focusedField = "amount", editingNote = false))
        }
    }

    fun applySuggestionNote(picked: String) {
        val cat = noteCategoryMap[picked]
        val now = android.os.SystemClock.uptimeMillis()
        suppressNoteInputUntil = now + 400L
        pendingSuggestionNote = picked
        val s0 = latestState
        latestOnStateChange(
            s0.copy(
                noteText = picked,
                category = cat ?: s0.category,
                editingNote = false,
                focusedField = "amount"
            )
        )
        clearNoteFocusSafely()
        // 等 IME 強制 commit「SU」完成後，再寫一次真正選中嘅名稱（保留用戶其後切換嘅欄位）
        panelScope.launch {
            delay(100)
            val s1 = latestState
            latestOnStateChange(
                s1.copy(
                    noteText = picked,
                    category = cat ?: s1.category,
                    editingNote = false
                )
            )
            delay(120)
            val s2 = latestState
            latestOnStateChange(
                s2.copy(
                    noteText = picked,
                    category = cat ?: s2.category,
                    editingNote = false
                )
            )
            pendingSuggestionNote = null
        }
    }

    LaunchedEffect(state.noteText) {
        if (state.noteText.isNotBlank()) {
            val lastCat = noteCategoryMap[state.noteText]
            val cur = latestState
            if (lastCat != null && lastCat != cur.category) {
                // 只改 category，保留當前 noteText
                latestOnStateChange(cur.copy(noteText = cur.noteText, category = lastCat))
            }
        }
    }

    LaunchedEffect(state.focusedField) {
        if (state.focusedField != "rate") {
            selectRateOnInput = false
        }
        if (state.focusedField == "amount" || state.focusedField == "rate") {
            if (noteFieldFocused) {
                noteFieldFocused = false
                runCatching { focusManager.clearFocus(force = false) }
            }
        }
    }

    // 建議列表顯示條件：唔單靠 focus（IME 收起瞬間 focus 會丟，唔好即刻拆掉建議）
    val showNoteSuggestions =
        noteFieldFocused || state.editingNote || state.focusedField == "note"

    val panelScrollState = rememberScrollState()
    LaunchedEffect(state.editingNote, state.noteText, noteFieldFocused) {
        if (state.editingNote || noteFieldFocused) {
            kotlinx.coroutines.delay(80)
            runCatching { panelScrollState.animateScrollTo(panelScrollState.maxValue) }
        }
    }

    Box(
        modifier = modifier
            .clip(panelShape)
            .background(SURFACE_CARD)
            .pointerInput(Unit) { detectTapGestures { } }
    ) {
        Column(
            Modifier.fillMaxWidth()
                .verticalScroll(panelScrollState)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
        ) {
            // ★ 73.36 橫屏重新設計：最左日期時間欄，中間金額/名稱/類別+數字鍵，
            // 右邊收起/下一步直欄；高度一屏完整唔切底。直屏原佈局。
            @Composable
        fun DateTimeSurfaces() {
            val dateText = remember(state.timestamp) { formatDatePart(state.timestamp) }
            val timeText = remember(state.timestamp) { formatTimePart(state.timestamp) }
                Surface(
                    modifier = (if (isLandscapePanel) Modifier.fillMaxWidth().height(52.dp) else Modifier.fillMaxWidth(0.58f).fillMaxHeight())
                        .clip(RoundedCornerShape(14.dp))
                        .keyboardPressClickable() {
                            val cal = Calendar.getInstance().apply { timeInMillis = state.timestamp }
                            DatePickerDialog(ctx, { _, y, m, d ->
                                cal.set(Calendar.YEAR, y)
                                cal.set(Calendar.MONTH, m)
                                cal.set(Calendar.DAY_OF_MONTH, d)
                                onStateChange(state.copy(timestamp = cal.timeInMillis))
                            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH),
                                cal.get(Calendar.DAY_OF_MONTH)).show()
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = KEYBOARD_GREY
                ) {
                    Row(Modifier.fillMaxSize().padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Event, null, tint = BRAND_PRIMARY, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(dateText, fontSize = 14.sp,
                            color = TEXT_PRIMARY, fontWeight = FontWeight.Medium,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
                Surface(
                    modifier = (if (isLandscapePanel) Modifier.fillMaxWidth().height(52.dp) else Modifier.fillMaxWidth().fillMaxHeight())
                        .clip(RoundedCornerShape(14.dp))
                        .keyboardPressClickable() {
                            val cal = Calendar.getInstance().apply { timeInMillis = state.timestamp }
                            TimePickerDialog(ctx, { _, h, mi ->
                                cal.set(Calendar.HOUR_OF_DAY, h)
                                cal.set(Calendar.MINUTE, mi)
                                cal.set(Calendar.SECOND, 0)
                                cal.set(Calendar.MILLISECOND, 0)
                                onStateChange(state.copy(timestamp = cal.timeInMillis))
                            }, cal.get(Calendar.HOUR_OF_DAY),
                                cal.get(Calendar.MINUTE), true).show()
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = KEYBOARD_GREY
                ) {
                    Row(Modifier.fillMaxSize().padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Schedule, null, tint = BRAND_PRIMARY, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(timeText, fontSize = 14.sp,
                            color = TEXT_PRIMARY, fontWeight = FontWeight.Medium)
                    }
                }
            }
            @Composable
            fun DateTimeSection() {

            // ★ 73.36 橫屏日期時間最左直欄；直屏橫排原樣
            if (isLandscapePanel) Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                DateTimeSurfaces()
            } else Row(
                modifier = Modifier.fillMaxWidth().height(48.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DateTimeSurfaces()
            }
        }
        
            @Composable
            fun AmountSection() {
            val isTransportContext = state.noteText == "地鐵" || state.noteText == "巴士"

            androidx.compose.animation.AnimatedVisibility(
                visible = isTransportContext,
                enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                exit = shrinkVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeOut()
            ) {
                Column(Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text("乘車工具", fontSize = 13.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.weight(1f))

                        Surface(shape = RoundedCornerShape(12.dp), color = KEYBOARD_GREY) {
                            Row(Modifier.padding(4.dp)) {
                                val isBus = state.noteText == "巴士"

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (!isBus) BRAND_PRIMARY else Color.Transparent)
                                        .keyboardPressClickable() {
                                            onStateChange(state.copy(noteText = "地鐵", category = "交通", focusedField = "amount"))
                                        }
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                ) {
                                    Text("🚇 地鐵", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                        color = if (!isBus) Color(0xFFFDFDFD) else TEXT_SECONDARY)
                                }

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (isBus) BRAND_PRIMARY else Color.Transparent)
                                        .keyboardPressClickable() {
                                            onStateChange(state.copy(noteText = "巴士", category = "交通", focusedField = "amount"))
                                        }
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                ) {
                                    Text("🚌 巴士", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                        color = if (isBus) Color(0xFFFDFDFD) else TEXT_SECONDARY)
                                }
                            }
                        }
                    }
                }
            }

            androidx.compose.animation.AnimatedVisibility(
                visible = state.category == "旅遊",
                enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                exit = shrinkVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeOut()
            ) {
                Column(Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = RoundedCornerShape(12.dp), color = KEYBOARD_GREY) {
                            Row(Modifier.padding(4.dp)) {
                                val isHKD = state.currency == "HKD"
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (isHKD) BRAND_PRIMARY else Color.Transparent)
                                        .keyboardPressClickable() { onStateChange(state.copy(currency = "HKD", focusedField = "amount")) }
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                ) {
                                    Text("HKD", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                        color = if (isHKD) Color(0xFFFDFDFD) else TEXT_SECONDARY)
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (!isHKD) BRAND_PRIMARY else Color.Transparent)
                                        .keyboardPressClickable() { onStateChange(state.copy(currency = "JPY", focusedField = "amount")) }
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                ) {
                                    Text("JPY", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                        color = if (!isHKD) Color(0xFFFDFDFD) else TEXT_SECONDARY)
                                }
                            }
                        }

                        androidx.compose.animation.AnimatedVisibility(
                            visible = state.currency == "JPY",
                            enter = fadeIn() + slideInHorizontally { it / 2 },
                            exit = fadeOut() + slideOutHorizontally { it / 2 }
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("匯率 ", fontSize = 12.sp, color = TEXT_SECONDARY)
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (state.focusedField == "rate") BRAND_PRIMARY_LIGHT
                                            else KEYBOARD_GREY)
                                        .border(1.dp,
                                            if (state.focusedField == "rate") BRAND_PRIMARY else Color.Transparent,
                                            RoundedCornerShape(8.dp))
                                        .keyboardPressClickable() {
                                            clearNoteFocusSafely()
                                            selectRateOnInput = true
                                            val cur = latestState
                                            latestOnStateChange(
                                                cur.copy(focusedField = "rate", editingNote = false)
                                            )
                                        }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        state.exchangeRateText.ifEmpty { "0" },
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = BRAND_PRIMARY,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                val jpyAmt = state.amountText.toDoubleOrNull() ?: 0.0
                                val rate = state.exchangeRateText.toDoubleOrNull() ?: 0.0
                                val hkd = (jpyAmt * rate).takeIf { it.isFinite() && it >= 0.0 } ?: 0.0
                                Text(
                                    "≈ $${formatAmount(hkd)}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TEXT_PRIMARY,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            Surface(Modifier.fillMaxWidth().height(if (isLandscapePanel) 60.dp else 76.dp),
                shape = RoundedCornerShape(16.dp), color = KEYBOARD_GREY) {
                Box(
                    Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .border(2.dp,
                            if (state.focusedField == "amount" && state.currency == "JPY") BRAND_PRIMARY_LIGHT
                            else Color.Transparent,
                            RoundedCornerShape(16.dp))
                        .keyboardPressClickable() {
                            clearNoteFocusSafely()
                            onStateChange(state.copy(focusedField = "amount", editingNote = false))
                        }
                        .padding(start = 22.dp, end = 12.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Text(
                        text = if (state.category == "旅遊" && state.currency == "JPY") "¥" else "$",
                        fontSize = 24.sp, color = TEXT_TERTIARY, fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )

                    val showText = if (state.amountText.isEmpty()) "0" else state.amountText
                    val highlightColor = if (state.selectAmountOnInput) Color(0xFFDBEAFE)
                                         else Color.Transparent

                    Box(
                        modifier = Modifier.padding(end = 44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(highlightColor)
                            .padding(horizontal = 10.dp, vertical = 2.dp)
                    ) {
                        AnimatedAmount(
                            text = showText,
                            color = if (state.amountText.isEmpty()) TEXT_TERTIARY else TEXT_PRIMARY,
                            fontSize = 38.sp, fontWeight = FontWeight.Bold
                        )
                    }

                    if (state.amountText.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .keyboardPressClickable() {
                                    onStateChange(state.copy(amountText = "", selectAmountOnInput = false, focusedField = "amount"))
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "清除金額",
                                tint = TEXT_TERTIARY,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            }
            @Composable
            fun NumericSection() {
            val noteSuggestions = remember(state.noteText, allNoteNames) {
                filterNoteSuggestions(state.noteText, allNoteNames)
            }

            // 73.32 橫屏：量度兩種模式高度，容器高 = 跟 IME inset 進度插值，
            // 系統鍵盤推上幾多、數字鍵盤就縮幾多；收鍵盤反向同步展開。直屏保持原本 spring。
            var suggestionsModeHeightPx by remember { mutableIntStateOf(0) }
            val densityPanel = LocalDensity.current
            // 數字鍵盤 Column 固定 190.dp；建議區真高由下面無限高度量度回報
            val numericModeHeightPx = with(densityPanel) { (if (isLandscapePanel) 196.dp else 190.dp).roundToPx() } // ★ 73.36 橫屏數字鍵近方形
            // 首次未量到建議高之前用數字鍵盤高做容器，唔好第一幀先縮咗先
            val syncedHeightDp = if (isLandscapePanel &&
                (showNoteSuggestions || imeProgress > 0f)) {
                val hPx = androidx.compose.ui.util.lerp(
                    numericModeHeightPx.toFloat(),
                    (if (suggestionsModeHeightPx > 0) suggestionsModeHeightPx
                     else numericModeHeightPx).toFloat(),
                    imeProgress.coerceIn(0f, 1f)
                )
                with(densityPanel) { hPx.toDp() }
            } else null
            Box(
                Modifier.fillMaxWidth()
                    .then(if (syncedHeightDp != null) Modifier.height(syncedHeightDp) else Modifier)
                    .clipToBounds()
            ) {
                androidx.compose.animation.AnimatedContent(
                    targetState = showNoteSuggestions,
                    contentAlignment = Alignment.BottomCenter,
                    transitionSpec = {
                        (fadeIn(tween(180)) + scaleIn(initialScale = 0.96f, animationSpec = tween(180)))
                            .togetherWith(fadeOut(tween(120)) + scaleOut(targetScale = 0.96f, animationSpec = tween(120)))
                            .using(
                                SizeTransform(clip = true) { _, _ ->
                                    // 橫屏高度由 IME 進度驅動，唔再獨立 spring；直屏原樣
                                    if (isLandscapePanel) snap()
                                    else spring(dampingRatio = 0.85f, stiffness = 360f)
                                }
                            )
                    },
                    label = "keyboard_or_suggestions",
                ) { showSuggestions ->
                    if (showSuggestions) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                // 73.32 橫屏：用無限高度量度建議區真高（唔受同步容器高夾住），
                                // 實際佔位跟容器高、內容貼底，高度先可以跟 IME 比例插值
                                .then(
                                    if (!isLandscapePanel) Modifier
                                    else Modifier.layout { measurable, constraints ->
                                        val placeable = measurable.measure(
                                            constraints.copy(minHeight = 0, maxHeight = Int.MAX_VALUE)
                                        )
                                        if (placeable.height > 0 &&
                                            placeable.height != suggestionsModeHeightPx) {
                                            suggestionsModeHeightPx = placeable.height
                                        }
                                        val layoutH = if (constraints.hasBoundedHeight)
                                            placeable.height.coerceAtMost(constraints.maxHeight)
                                        else placeable.height
                                        layout(placeable.width, layoutH) {
                                            placeable.place(0, layoutH - placeable.height)
                                        }
                                    }
                                )
                                .then(
                                    if (isLandscapePanel) Modifier
                                    else Modifier.animateContentSize(
                                        animationSpec = spring(dampingRatio = 0.85f, stiffness = 360f),
                                        alignment = Alignment.BottomCenter
                                    )
                                )
                        ) {
                            if (noteSuggestions.isEmpty()) {
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .height(44.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (state.noteText.isBlank()) "輸入名稱以搜尋項目" else "搵唔到相關項目",
                                        color = TEXT_SECONDARY,
                                        fontSize = 14.sp
                                    )
                                }
                            } else {
                                BoxWithConstraints(Modifier.fillMaxWidth()) {
                                    val maxChipWidth = maxWidth
                                    val suggestScroll = rememberScrollState()
                                    FlowRow(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(max = 190.dp)
                                            .verticalScroll(suggestScroll),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        noteSuggestions.forEach { s ->
                                            key(s) {
                                                // pointerInteropFilter：系統 IME 開啟時仍收到原生 touch，唔會第一下只收鍵盤
                                                var pressed by remember { mutableStateOf(false) }
                                                val iconUrl = noteIconMap[s] ?: ""
                                                val chipBgColor = rememberIconMutedBgColor(iconUrl)
                                                Surface(
                                                    modifier = Modifier
                                                        .height(44.dp)
                                                        .widthIn(max = maxChipWidth)
                                                        .clip(RoundedCornerShape(12.dp))
                                                        .pointerInteropFilter { ev ->
                                                            when (ev.actionMasked) {
                                                                MotionEvent.ACTION_DOWN -> {
                                                                    pressed = true
                                                                    true
                                                                }
                                                                MotionEvent.ACTION_UP -> {
                                                                    if (pressed) {
                                                                        pressed = false
                                                                        applySuggestionNote(s)
                                                                    }
                                                                    true
                                                                }
                                                                MotionEvent.ACTION_CANCEL -> {
                                                                    pressed = false
                                                                    true
                                                                }
                                                                else -> true
                                                            }
                                                        },
                                                    shape = RoundedCornerShape(12.dp),
                                                    color = if (pressed) BRAND_PRIMARY_LIGHT else chipBgColor
                                                ) {
                                                    Row(
                                                        Modifier.padding(horizontal = 10.dp).fillMaxHeight(),
                                                        horizontalArrangement = Arrangement.Center,
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        IconView(iconUrl, s, size = 18.dp)
                                                        Spacer(Modifier.width(6.dp))
                                                        Text(
                                                            s,
                                                            fontSize = 13.sp,
                                                            color = TEXT_PRIMARY,
                                                            fontWeight = FontWeight.Medium,
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .height(if (isLandscapePanel) 196.dp else 190.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            KEYBOARD_ROWS.forEach { row ->
                                Row(
                                    Modifier.fillMaxWidth().weight(1f),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    row.forEach { key ->
                                        val isBackspace = key == "backspace"
                                        var clearedByLongPress by remember { mutableStateOf(false) }
                                        val longClearModifier = if (isBackspace) {
                                            Modifier.pointerInput(Unit) {
                                                awaitEachGesture {
                                                    awaitFirstDown(
                                                        requireUnconsumed = false,
                                                        pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                                                    )
                                                    clearedByLongPress = false
                                                    val clearJob = panelScope.launch {
    delay(550L) // 由 2000L 改為 550L（0.55 秒）
    clearedByLongPress = true
    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    val cur = latestState
    if (cur.focusedField == "rate") {
        selectRateOnInput = false
        latestOnStateChange(
            cur.copy(
                exchangeRateText = "",
                rateManuallyEdited = true
            )
        )
    } else {
        latestOnStateChange(
            cur.copy(
                amountText = "",
                selectAmountOnInput = false,
                focusedField = "amount",
                editingNote = false
            )
        )
    }
}
                                                    waitForUpOrCancellation(
                                                        pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                                                    )
                                                    clearJob.cancel()
                                                }
                                            }
                                        } else {
                                            Modifier
                                        }

                                        KeyboardKey(key, {
                                            if (isBackspace && clearedByLongPress) {
                                                clearedByLongPress = false
                                                return@KeyboardKey
                                            }
                                            val editingRate = state.focusedField == "rate"
                                            if (!editingRate && state.focusedField != "amount") {
                                                onStateChange(state.copy(focusedField = "amount", editingNote = false))
                                            }
                                            when (key) {
                                                "backspace" -> {
                                                    if (!editingRate) {
                                                        val t = state.amountText
                                                        onStateChange(state.copy(
                                                            amountText = if (t.isEmpty()) t else t.dropLast(1),
                                                            selectAmountOnInput = false,
                                                            focusedField = "amount",
                                                            editingNote = false))
                                                    } else {
                                                        selectRateOnInput = false
                                                        val t = state.exchangeRateText
                                                        onStateChange(state.copy(
                                                            exchangeRateText = if (t.isEmpty()) t else t.dropLast(1),
                                                            rateManuallyEdited = true
                                                        ))
                                                    }
                                                }
                                                "." -> {
                                                    if (!editingRate) {
                                                        val t = state.amountText
                                                        if (!t.contains("."))
                                                            onStateChange(state.copy(
                                                                amountText = if (t.isEmpty()) "0." else "$t.",
                                                                selectAmountOnInput = false,
                                                                focusedField = "amount",
                                                                editingNote = false))
                                                    } else {
                                                        val base = if (selectRateOnInput) "" else state.exchangeRateText
                                                        selectRateOnInput = false
                                                        if (!base.contains(".") && base.length < 10) {
                                                            onStateChange(state.copy(
                                                                exchangeRateText = if (base.isEmpty()) "0." else "$base.",
                                                                rateManuallyEdited = true
                                                            ))
                                                        }
                                                    }
                                                }
                                                else -> {
                                                    if (!editingRate) {
                                                        val base = if (state.selectAmountOnInput) "" else state.amountText
                                                        val dotIdx = base.indexOf(".")
                                                        val newT = if (dotIdx >= 0) {
                                                            if (base.length - dotIdx - 1 >= 2 && state.currency != "JPY") base
                                                            else "$base$key"
                                                        } else {
                                                            if (base.length >= 9) base else "$base$key"
                                                        }
                                                        onStateChange(state.copy(
                                                            amountText = newT,
                                                            selectAmountOnInput = false,
                                                            focusedField = "amount",
                                                            editingNote = false))
                                                    } else {
                                                        val base = if (selectRateOnInput) "" else state.exchangeRateText
                                                        selectRateOnInput = false
                                                        val newT = if (base.length >= 10) base else "$base$key"
                                                        onStateChange(
                                                            state.copy(
                                                                exchangeRateText = newT,
                                                                rateManuallyEdited = true
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        }, Modifier.weight(1f).fillMaxHeight().then(longClearModifier))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            }
            @Composable
            fun NameCategorySection() {
            val catChipWidth = 110.dp
            val catChipHeight = 44.dp
            val catChipCorner = 14.dp
            val catChipShape = RoundedCornerShape(catChipCorner)
            val catIconSize = 17.dp
            val catGap = 4.dp
            val catFontSize = 14.sp

            Row(
                Modifier.fillMaxWidth().height(catChipHeight),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                val glowAlpha = remember { Animatable(0f) }
                LaunchedEffect(nameFlashTrigger) {
                    if (nameFlashTrigger > 0) {
                        try {
                            glowAlpha.snapTo(0f)
                            glowAlpha.animateTo(1f, tween(80))
                            glowAlpha.animateTo(0f, tween(420))
                        } catch (_: Exception) {}
                    }
                }
                val glowShape = RoundedCornerShape(14.dp)

                // 完全匹配已有項目時顯示圖標：無圖標唔佔位；有就動畫讓位 + 由中心向外揭示
                val matchedIconUrl = remember(state.noteText, noteIconMap) {
                    val key = state.noteText.trim()
                    if (key.isEmpty()) "" else (noteIconMap[key] ?: "")
                }
                val hasMatchedIcon = matchedIconUrl.isNotBlank()
                val iconReveal by animateFloatAsState(
                    targetValue = if (hasMatchedIcon) 1f else 0f,
                    animationSpec = spring(dampingRatio = 0.72f, stiffness = 380f),
                    label = "noteIconReveal"
                )
                val iconSlotWidth by animateDpAsState(
                    targetValue = if (hasMatchedIcon) 30.dp else 0.dp,
                    animationSpec = spring(dampingRatio = 0.85f, stiffness = 320f),
                    label = "noteIconSlot"
                )
                val iconGlow by animateFloatAsState(
                    targetValue = if (hasMatchedIcon) 1f else 0f,
                    animationSpec = tween(320, easing = FastOutSlowInEasing),
                    label = "noteIconGlow"
                )

                Box(
                    Modifier.weight(1f).fillMaxHeight()
                        .clip(glowShape)
                        .drawWithContent {
                            drawContent()
                            val a = glowAlpha.value
                            if (a > 0.01f) {
                                val radius = CornerRadius(14.dp.toPx())
                                drawRoundRect(
                                    color = BRAND_PRIMARY_LIGHT.copy(alpha = a * 0.25f),
                                    cornerRadius = radius
                                )
                                drawRoundRect(
                                    color = BRAND_PRIMARY.copy(alpha = a),
                                    cornerRadius = radius,
                                    style = Stroke(width = 2.5.dp.toPx())
                                )
                            }
                        }
                ) {
                    if (state.editingNote || state.noteText.isNotBlank()) {
                        var tfValue by remember {
                            mutableStateOf(
                                TextFieldValue(
                                    text = state.noteText,
                                    selection = TextRange(0, state.noteText.length)
                                )
                            )
                        }
                        val focusReq = remember { FocusRequester() }

                        LaunchedEffect(state.editingNote) {
                            if (state.editingNote) {
                                runCatching { focusReq.requestFocus() }
                            }
                        }
                        LaunchedEffect(state.noteText) {
                            if (state.noteText != tfValue.text) {
                                tfValue = TextFieldValue(
                                    text = state.noteText,
                                    selection = TextRange(0, state.noteText.length)
                                )
                            }
                        }

                        Row(
                            Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(14.dp))
                                .background(KEYBOARD_GREY)
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // 圖標槽：闊度 0→30dp 推開文字；圓形視窗由中心向外揭示（非放大圖標）
                            Box(
                                modifier = Modifier
                                    .width(iconSlotWidth)
                                    .fillMaxHeight(),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (iconReveal > 0.01f && matchedIconUrl.isNotBlank()) {
                                    val iconFull = 22.dp
                                    Box(
                                        modifier = Modifier
                                            .size(iconFull * iconReveal)
                                            .clip(CircleShape)
                                            .drawBehind {
                                                // 輕微光暈，增強「magic」感
                                                if (iconGlow > 0.05f) {
                                                    drawCircle(
                                                        color = BRAND_PRIMARY.copy(alpha = 0.22f * iconGlow),
                                                        radius = size.minDimension * 0.72f
                                                    )
                                                }
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        // 固定尺寸；外層圓形裁切由小變大 → 由中心見到完整圖標
                                        IconView(
                                            iconUrl = matchedIconUrl,
                                            name = state.noteText,
                                            size = iconFull
                                        )
                                    }
                                }
                            }

                            BasicTextField(
                                value = tfValue,
                                onValueChange = { nv ->
                                    val now = android.os.SystemClock.uptimeMillis()
                                    // IME composing 強制 commit：忽略，並保持建議名稱
                                    if (now < suppressNoteInputUntil) {
                                        val keep = pendingSuggestionNote ?: state.noteText
                                        if (nv.text != keep) {
                                            tfValue = TextFieldValue(
                                                text = keep,
                                                selection = TextRange(keep.length, keep.length)
                                            )
                                        }
                                        return@BasicTextField
                                    }
                                    tfValue = nv
                                    onStateChange(state.copy(noteText = nv.text, editingNote = true))
                                },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 15.sp, color = TEXT_PRIMARY),
                                cursorBrush = SolidColor(BRAND_PRIMARY),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                keyboardActions = KeyboardActions(onDone = { onConfirm() }),
                                decorationBox = { inner ->
                                    Box(
                                        Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        if (tfValue.text.isEmpty()) {
                                            Text("名稱", fontSize = 15.sp, color = TEXT_TERTIARY)
                                        }
                                        inner()
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .focusRequester(focusReq)
                                    .onFocusChanged { fi ->
                                        noteFieldFocused = fi.isFocused
                                        if (fi.isFocused) {
                                            onStateChange(state.copy(editingNote = true, focusedField = "note"))
                                        }
                                    }
                            )

                            if (state.noteText.isNotEmpty()) {
                                Spacer(Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "清除",
                                    tint = TEXT_SECONDARY,
                                    modifier = Modifier
                                        .size(18.dp)
                                        .keyboardPressClickable() {
                                            tfValue = TextFieldValue("")
                                            onStateChange(state.copy(noteText = "", editingNote = true))
                                            runCatching { focusReq.requestFocus() }
                                            keyboardController?.show()
                                        }
                                )
                            }
                        }

                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(14.dp))
                                .background(KEYBOARD_GREY)
                                .keyboardPressClickable { onStateChange(state.copy(editingNote = true)) }
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier.width(iconSlotWidth),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (iconReveal > 0.01f && matchedIconUrl.isNotBlank()) {
                                    val iconFull = 22.dp
                                    Box(
                                        modifier = Modifier
                                            .size(iconFull * iconReveal)
                                            .clip(CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        IconView(matchedIconUrl, state.noteText, size = iconFull)
                                    }
                                }
                            }
                            Text(
                                if (state.noteText.isBlank()) "輸入名稱" else state.noteText,
                                maxLines = 1,
                                fontSize = 15.sp,
                                color = if (state.noteText.isBlank()) TEXT_TERTIARY else TEXT_PRIMARY
                            )
                        }
                    }
                }

                val currentStyle = CATEGORY_STYLES[state.category]
                val menuVisibleState = remember { MutableTransitionState(false) }
                val hostView = androidx.compose.ui.platform.LocalView.current

                val buttonCoordsHolder = remember {
                    arrayOf<androidx.compose.ui.layout.LayoutCoordinates?>(null)
                }
                var flyingCat by remember { mutableStateOf<String?>(null) }
                var flyingWasSelected by remember { mutableStateOf(false) }
                var flyingStartRect by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
                var flyingEndRect by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
                var flyingTriggerId by remember { mutableIntStateOf(0) }

                val oldChipAlpha = remember { Animatable(1f) }

                LaunchedEffect(showKeyboard) {
                    if (!showKeyboard) {
                        menuVisibleState.targetState = false
                        flyingCat = null
                        oldChipAlpha.snapTo(1f)
                        selectRateOnInput = false
                    }
                }

                // 兜底保護：任何途徑中斷飛行都確保原位 Chip 還原可見
                LaunchedEffect(flyingCat) {
                    if (flyingCat == null && oldChipAlpha.value < 0.999f) {
                        oldChipAlpha.snapTo(1f)
                    }
                }

                Box(Modifier.fillMaxHeight()) {
                    Row(
                        modifier = Modifier
                            .width(catChipWidth)
                            .height(catChipHeight)
                            .onGloballyPositioned { buttonCoordsHolder[0] = it }
                            .graphicsLayer { alpha = oldChipAlpha.value }
                            .clip(catChipShape)
                            .background(KEYBOARD_GREY)
                            .keyboardPressClickable {
                                if (flyingCat != null) {
                                    val pending = flyingCat!!
                                    flyingCat = null
                                    panelScope.launch { oldChipAlpha.snapTo(1f) }
                                    latestOnStateChange(
                                        latestState.copy(
                                            category = pending,
                                            currency = "HKD",
                                            focusedField = "amount"
                                        )
                                    )
                                }
                                menuVisibleState.targetState = true
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (currentStyle != null) {
                            Icon(
                                currentStyle.icon, null, tint = currentStyle.fgColor,
                                modifier = Modifier.size(catIconSize)
                            )
                            Spacer(Modifier.width(catGap))
                        }
                        Text(
                            state.category,
                            maxLines = 1,
                            fontSize = catFontSize,
                            fontWeight = FontWeight.Medium,
                            color = TEXT_PRIMARY
                        )
                    }

                    if (menuVisibleState.currentState || menuVisibleState.targetState) {
                        androidx.compose.ui.window.Popup(
                            popupPositionProvider = CategoryMenuPositionProvider,
                            onDismissRequest = { menuVisibleState.targetState = false },
                            properties = PopupProperties(focusable = true)
                        ) {
                            val popupView = androidx.compose.ui.platform.LocalView.current
                            val chipCoordsMap = remember {
                                HashMap<String, androidx.compose.ui.layout.LayoutCoordinates>()
                            }
                            val staggerMs = 25
                            val rowEnterDur = 200

                            androidx.compose.animation.AnimatedVisibility(
                                visibleState = menuVisibleState,
                                enter = fadeIn(tween(100, easing = LinearEasing)) +
                                    scaleIn(
                                        initialScale = 0.92f,
                                        animationSpec = tween(220, easing = LinearOutSlowInEasing)
                                    ),
                                exit = fadeOut(tween(140, easing = FastOutLinearInEasing)) +
                                    scaleOut(
                                        targetScale = 0.92f,
                                        animationSpec = tween(140, easing = FastOutLinearInEasing)
                                    )
                            ) {
                                var isReady by remember { mutableStateOf(false) }
                                LaunchedEffect(menuVisibleState.targetState) {
                                    isReady = menuVisibleState.targetState
                                }

                                Column(
                                    modifier = Modifier
                                        .width(catChipWidth * 2 + 28.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(SURFACE_CARD)
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    CHUNKED_CATEGORIES.forEachIndexed { rowIdx, pair ->
                                        key(rowIdx) {
                                            val enterDelay = rowIdx * staggerMs

                                            val rowAlpha by animateFloatAsState(
                                                targetValue = if (isReady) 1f else 0f,
                                                animationSpec = if (isReady) {
                                                    tween(rowEnterDur, enterDelay, LinearOutSlowInEasing)
                                                } else {
                                                    tween(130, 0, FastOutLinearInEasing)
                                                },
                                                label = "rowAlpha_$rowIdx"
                                            )

                                            val rowScale by animateFloatAsState(
                                                targetValue = if (isReady) 1f else 0.85f,
                                                animationSpec = if (isReady) {
                                                    tween(rowEnterDur, enterDelay, LinearOutSlowInEasing)
                                                } else {
                                                    tween(130, 0, FastOutLinearInEasing)
                                                },
                                                label = "rowScale_$rowIdx"
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .graphicsLayer {
                                                        alpha = rowAlpha
                                                        scaleX = rowScale
                                                        scaleY = rowScale
                                                    },
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                pair.forEach { cat ->
                                                    val s = CATEGORY_STYLES[cat]
                                                    val sel = cat == state.category

                                                    Row(
                                                        Modifier
                                                            .weight(1f)
                                                            .height(catChipHeight)
                                                            .onGloballyPositioned { chipCoordsMap[cat] = it }
                                                            .graphicsLayer {
                                                                // 飛緊嗰粒喺選單內隱藏，避免重影
                                                                alpha = if (flyingCat == cat) 0f else 1f
                                                            }
                                                            .clip(catChipShape)
                                                            .background(
                                                                if (sel) (s?.fgColor ?: BRAND_PRIMARY)
                                                                else (s?.bgColor ?: KEYBOARD_GREY)
                                                            )
                                                            .keyboardPressClickable() {
                                                                if (flyingCat != null) return@keyboardPressClickable
                                                                val cCoords = chipCoordsMap[cat]?.takeIf { it.isAttached }
                                                                val bCoords = buttonCoordsHolder[0]?.takeIf { it.isAttached }
                                                                if (cCoords != null && bCoords != null) {
                                                                    val pLoc = IntArray(2)
                                                                    popupView.getLocationOnScreen(pLoc)
                                                                    val cBounds = cCoords.boundsInRoot()
                                                                    val startR = androidx.compose.ui.geometry.Rect(
                                                                        left = pLoc[0] + cBounds.left,
                                                                        top = pLoc[1] + cBounds.top,
                                                                        right = pLoc[0] + cBounds.right,
                                                                        bottom = pLoc[1] + cBounds.bottom
                                                                    )

                                                                    val hLoc = IntArray(2)
                                                                    hostView.getLocationOnScreen(hLoc)
                                                                    val bBounds = bCoords.boundsInRoot()
                                                                    val endR = androidx.compose.ui.geometry.Rect(
                                                                        left = hLoc[0] + bBounds.left,
                                                                        top = hLoc[1] + bBounds.top,
                                                                        right = hLoc[0] + bBounds.right,
                                                                        bottom = hLoc[1] + bBounds.bottom
                                                                    )

                                                                    flyingCat = cat
                                                                    flyingWasSelected = sel
                                                                    flyingStartRect = startR
                                                                    flyingEndRect = endR
                                                                    flyingTriggerId++
                                                                    menuVisibleState.targetState = false
                                                                } else {
                                                                    latestOnStateChange(
                                                                        latestState.copy(
                                                                            category = cat,
                                                                            currency = "HKD",
                                                                            focusedField = "amount"
                                                                        )
                                                                    )
                                                                    menuVisibleState.targetState = false
                                                                }
                                                            },
                                                        horizontalArrangement = Arrangement.Center,
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        if (s != null) {
                                                            Icon(
                                                                s.icon, null,
                                                                tint = if (sel) Color(0xFFFDFDFD) else s.fgColor,
                                                                modifier = Modifier.size(catIconSize)
                                                            )
                                                            Spacer(Modifier.width(catGap))
                                                        }
                                                        Text(
                                                            cat,
                                                            fontSize = catFontSize,
                                                            color = if (sel) Color(0xFFFDFDFD)
                                                            else (s?.fgColor ?: TEXT_PRIMARY),
                                                            fontWeight = if (sel) FontWeight.SemiBold
                                                            else FontWeight.Medium,
                                                            maxLines = 1
                                                        )
                                                    }
                                                }
                                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 頂層飛行交接層：同尺寸直接平滑飛落目標掣，零縮水
                    val activeCat = flyingCat
                    val startR = flyingStartRect
                    val endR = flyingEndRect
                    if (activeCat != null && startR != null && endR != null) {
                        val densityFly = LocalDensity.current
                        androidx.compose.ui.window.Popup(
                            popupPositionProvider = object : PopupPositionProvider {
                                override fun calculatePosition(
                                    anchorBounds: IntRect,
                                    windowSize: IntSize,
                                    layoutDirection: LayoutDirection,
                                    popupContentSize: IntSize
                                ): IntOffset = IntOffset.Zero
                            },
                            properties = PopupProperties(
                                focusable = false,
                                clippingEnabled = false,
                                dismissOnBackPress = false,
                                dismissOnClickOutside = false
                            )
                        ) {
                            val flyView = androidx.compose.ui.platform.LocalView.current
                            var flyOrigin by remember { mutableStateOf<IntOffset?>(null) }
                            val flightProgress = remember(flyingTriggerId) { Animatable(0f) }

                            val hasOrigin = flyOrigin != null
                            LaunchedEffect(flyingTriggerId, hasOrigin) {
                                if (!hasOrigin) return@LaunchedEffect
                                flightProgress.snapTo(0f)
                                oldChipAlpha.snapTo(1f) // 確保可見，避免上一輪殘留

                                // 🟢 淡出改成獨立協程：唔阻塞飛入（原本串行等 130ms 先飛）
                                launch {
                                    oldChipAlpha.animateTo(
                                        targetValue = 0f,
                                        animationSpec = tween(
                                            durationMillis = 130,
                                            easing = FastOutLinearInEasing
                                        )
                                    )
                                }

                                // 🟢 即刻開始飛入（同淡出同時進行）→ 一撳即飛
                                flightProgress.animateTo(
                                    targetValue = 1f,
                                    animationSpec = spring(
                                        dampingRatio = 0.84f,
                                        stiffness = 380f,
                                        visibilityThreshold = 0.002f
                                    )
                                )

                                // 落地後更新狀態 → 等原位切好新類別 → 還原顯示 → 收走飛行層
                                latestOnStateChange(
                                    latestState.copy(
                                        category = activeCat,
                                        currency = "HKD",
                                        focusedField = "amount"
                                    )
                                )
                                androidx.compose.runtime.withFrameNanos { }
                                oldChipAlpha.snapTo(1f)
                                androidx.compose.runtime.withFrameNanos { }
                                flyingCat = null
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .onGloballyPositioned { coords ->
                                        val loc = IntArray(2)
                                        flyView.getLocationOnScreen(loc)
                                        val r = coords.boundsInRoot()
                                        flyOrigin = IntOffset(
                                            (loc[0] + r.left).roundToInt(),
                                            (loc[1] + r.top).roundToInt()
                                        )
                                    }
                            ) {
                                val origin = flyOrigin
                                if (origin != null) {
                                    val p = flightProgress.value
                                    val pClamped = p.coerceIn(0f, 1f)
                                    val lift = kotlin.math.sin(pClamped * kotlin.math.PI).toFloat()

                                    val startX = startR.left - origin.x
                                    val startY = startR.top - origin.y
                                    val endX = endR.left - origin.x
                                    val endY = endR.top - origin.y

                                    val curX = startX + (endX - startX) * p
                                    val curY = startY + (endY - startY) * p
                                    val curW = with(densityFly) {
                                        (startR.width + (endR.width - startR.width) * pClamped).toDp()
                                    }
                                    val curH = with(densityFly) {
                                        (startR.height + (endR.height - startR.height) * pClamped).toDp()
                                    }

                                    val flyStyle = CATEGORY_STYLES[activeCat]
                                    val startBg = if (flyingWasSelected) (flyStyle?.fgColor ?: BRAND_PRIMARY)
                                                  else (flyStyle?.bgColor ?: KEYBOARD_GREY)
                                    val curBg = androidx.compose.ui.graphics.lerp(startBg, KEYBOARD_GREY, pClamped)
                                    val startIconTint = if (flyingWasSelected) Color(0xFFFDFDFD)
                                                        else (flyStyle?.fgColor ?: TEXT_PRIMARY)
                                    val curIconTint = androidx.compose.ui.graphics.lerp(
                                        startIconTint,
                                        flyStyle?.fgColor ?: TEXT_PRIMARY,
                                        pClamped
                                    )
                                    val startTextColor = if (flyingWasSelected) Color(0xFFFDFDFD)
                                                         else (flyStyle?.fgColor ?: TEXT_PRIMARY)
                                    val curTextColor = androidx.compose.ui.graphics.lerp(
                                        startTextColor,
                                        TEXT_PRIMARY,
                                        pClamped
                                    )

                                    Row(
                                        modifier = Modifier
                                            .offset { IntOffset(curX.roundToInt(), curY.roundToInt()) }
                                            .size(curW, curH)
                                            .shadow((6f * lift).dp, catChipShape)
                                            .clip(catChipShape)
                                            .background(curBg),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (flyStyle != null) {
                                            Icon(
                                                flyStyle.icon, null,
                                                tint = curIconTint,
                                                modifier = Modifier.size(catIconSize)
                                            )
                                            Spacer(Modifier.width(catGap))
                                        }
                                        Text(
                                            activeCat,
                                            fontSize = catFontSize,
                                            color = curTextColor,
                                            fontWeight = FontWeight.Medium,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            }
            @Composable
        fun BottomButtons() {
                Surface(
                    modifier = (if (isLandscapePanel) Modifier.fillMaxWidth().fillMaxHeight(0.33f) else Modifier.fillMaxWidth(0.33f).fillMaxHeight())
                        .clip(RoundedCornerShape(14.dp))
                        .keyboardPressClickable { onDismiss() },
                    shape = RoundedCornerShape(14.dp), color = KEYBOARD_GREY
                ) {
                    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.KeyboardArrowDown, null, modifier = Modifier.size(20.dp), tint = TEXT_PRIMARY)
                        Spacer(Modifier.width(4.dp))
                        Text("收起", fontSize = 15.sp, color = TEXT_PRIMARY)
                    }
                }
                val nextEnabled = state.amountText.isNotEmpty() && state.amountText != "0"
                Surface(
                    modifier = (if (isLandscapePanel) Modifier.fillMaxWidth().fillMaxHeight() else Modifier.fillMaxWidth().fillMaxHeight())
                        .clip(RoundedCornerShape(14.dp))
                        .keyboardPressClickable(enabled = nextEnabled) {
                            if (state.noteText.isBlank()) onNext() else onConfirm()
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = if (nextEnabled) BRAND_PRIMARY else KEYBOARD_GREY
                ) {
                    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(20.dp),
                            tint = if (nextEnabled) Color(0xFFFDFDFD) else TEXT_TERTIARY)
                        Spacer(Modifier.width(4.dp))
                        Text(when {
                            state.noteText.isBlank() -> "下一步"
                            state.editingRecordId != null -> "更新"
                            else -> "入帳"
                        }, fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                            color = if (nextEnabled) Color(0xFFFDFDFD) else TEXT_TERTIARY)
                    }
                }
            }
            @Composable
            fun BottomSection() {
            // ★ 73.36 橫屏收起/下一步右邊直欄；直屏底行原樣
            if (isLandscapePanel) Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                BottomButtons()
            } else Row(Modifier.fillMaxWidth().height(58.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BottomButtons()
            }
        }
        
            if (isLandscapePanel) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(Modifier.width(168.dp)) { DateTimeSection() } // ★ 73.38 日期完整顯示唔切
                    Column(Modifier.weight(1f)) {
                        AmountSection()
                        Spacer(Modifier.height(6.dp))
                        Box(Modifier.fillMaxWidth()) { NumericSection() } // ★ 73.38 數字鍵加闊用盡空間，左右唔留白
                        Spacer(Modifier.height(6.dp))
                        NameCategorySection()
                    }
                    Column(Modifier.width(84.dp).height(316.dp)) { BottomSection() }
                }
            } else {
                DateTimeSection()
                Spacer(Modifier.height(10.dp))
                AmountSection()
                Spacer(Modifier.height(10.dp))
                NumericSection()
                Spacer(Modifier.height(10.dp))
                NameCategorySection()
                Spacer(Modifier.height(10.dp))
                BottomSection()
            }
        }
    }
}

@Composable
fun KeyboardKey(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.94f else 1f,
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "ks")
    Box(modifier.clip(RoundedCornerShape(14.dp)).background(KEYBOARD_GREY)
        .graphicsLayer { scaleX = scale; scaleY = scale }
        .clickable(interactionSource = src, indication = null) { onClick() },
        contentAlignment = Alignment.Center) {
        if (label == "backspace")
            Icon(Icons.Default.Backspace, "退格", modifier = Modifier.size(22.dp), tint = TEXT_SECONDARY)
        else Text(label, fontSize = 22.sp, fontWeight = FontWeight.Medium, color = TEXT_PRIMARY)
    }
}
@Composable
fun AnimatedFilterChip(
    selected: Boolean, label: String, onClick: () -> Unit,
    modifier: Modifier = Modifier, fillWidth: Boolean = false,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    iconTint: Color? = null,
    showArrow: Boolean = false,
    arrowExpanded: Boolean = false,
) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.9f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "cs"
    )
    val arrowRotation by animateFloatAsState(
        targetValue = if (arrowExpanded) 180f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "filterArrowRotation"
    )
    val bgColor = if (selected) BRAND_PRIMARY else SURFACE_ELEVATED
    val textColor = if (selected) Color(0xFFFDFDFD) else Color.Black
    val fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal

    Surface(
        onClick = onClick,
        modifier = modifier.height(34.dp).graphicsLayer { scaleX = scale; scaleY = scale },
        shape = RoundedCornerShape(12.dp), color = bgColor,
        interactionSource = src
    ) {
        // ★ 73.38 箭嘴貼真右邊；文字區右邊預留箭嘴闊，文字中心=(總闊-箭嘴闊)/2，唔重疊
        Box(
            modifier = if (fillWidth) Modifier.fillMaxWidth() else Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.then(if (showArrow) Modifier.padding(end = 19.dp) else Modifier),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // ★ 73.36 箭嘴等寬左佔位，icon+文字+箭嘴成組視覺置中
                if (icon != null) {
                    Icon(icon, contentDescription = null,
                        // 已選取底色深，icon 跟文字白色；未選用類別色
                        tint = if (selected) textColor else (iconTint ?: textColor),
                        modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                }
                Text(label, textAlign = TextAlign.Center, fontSize = 13.sp, maxLines = 1,
                    softWrap = false,
                    color = textColor, fontWeight = fontWeight,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)))
            }
            if (showArrow) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = if (arrowExpanded) "收合" else "展開",
                    tint = textColor,
                    modifier = Modifier.align(Alignment.CenterEnd)
                        .padding(end = 3.dp).size(16.dp)
                        .graphicsLayer { rotationZ = arrowRotation })
            }
        }
    }
}

@Composable
private fun StaggerExpandItem(index: Int, content: @Composable () -> Unit) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(index * 45L); shown = true } // ★ 73.37 逐個delay明顯
    val a by animateFloatAsState(if (shown) 1f else 0f, tween(220), label = "stagger")
    Box(Modifier.graphicsLayer { alpha = a; translationY = (1f - a) * 14.dp.toPx(); scaleX = 0.92f + 0.08f*a; scaleY = 0.92f + 0.08f*a }) { content() }
}

@Composable
fun CalendarFilterChip(
    selected: Boolean, label: String, onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showArrow: Boolean = false,
    arrowExpanded: Boolean = false,
) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.92f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "calendarChipPress"
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) BRAND_PRIMARY else SURFACE_ELEVATED,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "calendarChipBg"
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) Color(0xFFFDFDFD) else Color.Black,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "calendarChipText"
    )
    val fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium

    Surface(
        onClick = onClick,
        modifier = modifier
            .height(40.dp)
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            },
        shape = RoundedCornerShape(12.dp),
        color = bgColor,
        interactionSource = src
    ) {
        // ★ 73.47 同模式掣統一：40dp 高、icon 18dp、icon 文字間距 8dp，內容置中
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Row(modifier = Modifier.fillMaxWidth()
                    .then(if (showArrow) Modifier.padding(end = 21.dp) else Modifier),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {
            Icon(CATEGORY_STYLES[label]?.icon ?: Icons.Default.Category, null,
                tint = if (selected) Color(0xFFFDFDFD) else (CATEGORY_STYLES[label]?.fgColor ?: TEXT_PRIMARY),
                modifier = Modifier.size(18.dp)) // ★ 類別 icon 喺前面
            Spacer(Modifier.width(8.dp))
            Text(
                label,
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                maxLines = 1,
                color = textColor,
                fontWeight = fontWeight,
                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
            )
            }
            if (showArrow) {
                val arrowRotation by animateFloatAsState(
                    targetValue = if (arrowExpanded) 180f else 0f,
                    animationSpec = tween(220, easing = FastOutSlowInEasing),
                    label = "calendarChipArrow"
                )
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "展開",
                    tint = textColor,
                    modifier = Modifier.align(Alignment.CenterEnd)
                        .padding(end = 3.dp).size(18.dp)
                        .graphicsLayer { rotationZ = arrowRotation })
            }
        }
    }
}

@Composable
fun AnimatedCalendarCategoryChips(
    visibleCategories: List<String>,
    filterCategory: String?,
    onFilterCategoryChange: (String?) -> Unit,
    collapseProgress: Float = 0f,
    onExpandRequest: () -> Unit = {},
) {
    val targetKeys = remember(visibleCategories) { listOf<String?>(null) + visibleCategories }
    val cols = 5
    val rowCount = (targetKeys.size + cols - 1) / cols
    val fullHeight = if (rowCount == 0) 0.dp else (40.dp * rowCount) + (6.dp * (rowCount - 1)) + 2.dp
    val p = collapseProgress.coerceIn(0f, 1f)
    val height = fullHeight + (42.dp - fullHeight) * p
    val chipMoveSpec = spring<Float>(dampingRatio = 0.88f, stiffness = 360f)
    BoxWithConstraints(Modifier.fillMaxWidth().height(height)) {
        val gap = 4.dp
        val chipW = (maxWidth - gap * (cols - 1)) / cols
        val selX = (maxWidth - chipW) / 2 // ★ 73.42 縮埋移去中間，唔淨上移
        targetKeys.forEachIndexed { idx, cat ->
            key(cat) {
                // ★ 73.53 切換月份導致類別排序／位置改變時，每粒 chip 按自身 key
                // 保留上一個位置，用 spring 滑到新格；收起堆疊進度仍跟手即時更新。
                val span = 1f + (targetKeys.size - 1).coerceAtLeast(0) * 0.036f // ★73.42派卡delay同篩選45ms一致
                val pi = (p * span - idx * 0.036f).coerceIn(0f, 1f)
                val gx = (chipW + gap) * (idx % cols)
                val gy = 46.dp * (idx / cols)
                val x = gx + (selX - gx) * pi
                val y = gy * (1f - pi)
                val animX by animateFloatAsState(x.value, animationSpec = chipMoveSpec, label = "calendarChipX")
                val animY by animateFloatAsState(y.value, animationSpec = chipMoveSpec, label = "calendarChipY")
                val selected = filterCategory == cat
                Box(
                    Modifier.offset(x = animX.dp, y = animY.dp).width(chipW).height(40.dp)
                        .zIndex(if (selected) 10f else 1f)
                        .graphicsLayer { alpha = if (selected) 1f else 1f - pi * 0.25f }
                ) {
                    CalendarFilterChip(
                        modifier = Modifier.fillMaxSize(),
                        selected = selected,
                        label = cat ?: "全部",
                        onClick = {
                            // ★ 73.36 堆疊狀態㩒已選chip展開返所有chips（同篩選一樣）
                            if (p > 0.5f && selected) onExpandRequest()
                            else onFilterCategoryChange(if (selected) null else cat)
                        }
                    )
                }
            }
        }
    }
}

private val DIGIT_SLIDE_ENTER = spring<IntOffset>(dampingRatio = 0.65f, stiffness = 450f)
private val DIGIT_SLIDE_EXIT = spring<IntOffset>(dampingRatio = 0.7f, stiffness = 400f)
private val DIGIT_FLOAT_ENTER = spring<Float>(dampingRatio = 0.65f, stiffness = 450f)
private val DIGIT_FLOAT_EXIT = spring<Float>(dampingRatio = 0.7f, stiffness = 400f)
private val DIGIT_SIZE_SPRING = spring<IntSize>(dampingRatio = 0.75f, stiffness = 350f)

// ★ 精簡：原 SmartElement 整個函數從未調用，直接刪除

@Composable
fun DayHeader(
    dateKey: String, income: Double, expense: Double,
    listState: LazyListState? = null,
    onClick: (() -> Unit)? = null
    // ★ 精簡：移除 prevDateKey/prevIncome/prevExpense/nextDateKey/nextIncome/nextExpense 六個死參數
) {
    val parsed = parseDateHeader(dateKey)
    val currentYear = remember { getTimestampMeta(System.currentTimeMillis()).year }
    // ★ 73.74 自然日期格式「X月X日」，不再用超大日子數字置左、月份另排
    val dateText = if (parsed != null) "${parsed.month}月${parsed.day}日" else dateKey
    // 次要資訊：週幾；今日唔再喺下方重複「今日」（相對日期 chip 已顯示）
    val weekText = parsed?.let { "週${it.weekdayChar}" } ?: ""
    val incStr = if (income > 0) "+$${formatAmountNoDecimal(income)}" else ""
    val expStr = if (expense > 0) "-$${formatAmountNoDecimal(expense)}" else ""
    val isToday = parsed?.dayTag == "今日"
    val relativeTag = parsed?.dayTag
    val tagBgColor = if (isToday) BRAND_PRIMARY_LIGHT else SURFACE_ELEVATED
    val tagFgColor = if (isToday) BRAND_PRIMARY_DARK else TEXT_SECONDARY
    val showYearBadge = parsed != null && parsed.year != currentYear
    val isFutureYear = parsed != null && parsed.year > currentYear

    Row(
        modifier = Modifier.fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 左邊日期 block：weight(1f) 可收縮，金額固定喺右，兩者唔會重疊
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = dateText,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isToday) BRAND_PRIMARY else TEXT_PRIMARY,
                    letterSpacing = (-0.3).sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )

                // 相對日期 chip 緊貼日期文字右側（日期 block 內），唔再放中間或下方
                if (relativeTag != null) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(tagBgColor)
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = relativeTag,
                            fontSize = 10.5.sp,
                            lineHeight = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = tagFgColor,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                if (onClick != null) {
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        Icons.Default.KeyboardArrowDown,
                        "跳去日期",
                        tint = TEXT_SECONDARY,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // 次要資訊：週幾＋年份（低對比小字），唔同主行爭位
            if (weekText.isNotEmpty() || showYearBadge) {
                Spacer(modifier = Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (weekText.isNotEmpty()) {
                        Text(
                            weekText,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TEXT_SECONDARY,
                            maxLines = 1
                        )
                    }
                    if (showYearBadge && parsed != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        YearBadge(year = parsed.year, isFutureYear = isFutureYear)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
            if (income > 0) {
                Column(horizontalAlignment = Alignment.End) {
                    Text("收入", fontSize = 10.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(2.dp))
                    Text(incStr, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = COLOR_INCOME, maxLines = 1)
                }
            }
            if (expense > 0) {
                Column(horizontalAlignment = Alignment.End) {
                    Text("支出", fontSize = 10.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(2.dp))
                    Text(expStr, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = COLOR_EXPENSE, maxLines = 1)
                }
            }
        }
    }
}

@Composable
fun YearBadge(year: Int, isFutureYear: Boolean) {
    val bgColor = if (isFutureYear) BRAND_PRIMARY_LIGHT else SURFACE_ELEVATED
    val fgColor = if (isFutureYear) BRAND_PRIMARY_DARK else TEXT_SECONDARY
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .padding(horizontal = 6.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${year}年",
            fontSize = 11.sp,
            lineHeight = 13.sp,
            fontWeight = FontWeight.Bold,
            color = fgColor,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
fun YearSectionDivider(year: Int, isFutureYear: Boolean) {
    val lineColor = if (isFutureYear) BRAND_PRIMARY.copy(alpha = 0.35f) else DIVIDER_COLOR
    val textColor = if (isFutureYear) BRAND_PRIMARY_DARK else TEXT_SECONDARY
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = lineColor, thickness = 0.5.dp)
        Text(
            text = "${year}年",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = lineColor, thickness = 0.5.dp)
    }
}
@Composable
fun IconSourceOption(icon: ImageVector, label: String, tint: Color = TEXT_PRIMARY, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
            .clickable { onClick() }.padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = tint, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Text(label, color = tint, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun rememberIconMutedBgColor(iconUrl: String): Color {
    val ctx = LocalContext.current
    var extracted by remember(iconUrl) {
        mutableStateOf(if (iconUrl.isBlank()) null else dominantColorCache[iconUrl])
    }

    LaunchedEffect(iconUrl) {
        if (iconUrl.isBlank()) {
            extracted = null
            return@LaunchedEffect
        }
        dominantColorCache[iconUrl]?.let {
            extracted = it
            return@LaunchedEffect
        }
        val computed = withContext(Dispatchers.IO) {
            try {
                val request = ImageRequest.Builder(ctx)
                    .data(iconUrl).allowHardware(false).build()
                val result = ctx.imageLoader.execute(request)
                when (val d = result.drawable) {
                    is android.graphics.drawable.BitmapDrawable -> getDominantMutedColor(d.bitmap)
                    is android.graphics.drawable.ColorDrawable -> {
                        val c = d.color
                        if (android.graphics.Color.alpha(c) > 0 &&
                            android.graphics.Color.red(c)   < 240 &&
                            android.graphics.Color.green(c) < 240 &&
                            android.graphics.Color.blue(c)  < 240) {
                            val hsv = FloatArray(3)
                            android.graphics.Color.colorToHSV(c, hsv)
                            hsv[1] = (hsv[1] * 0.42f).coerceAtMost(0.45f)
                            hsv[2] = 0.96f
                            Color(android.graphics.Color.HSVToColor(hsv))
                        } else null
                    }
                    else -> null
                }
            } catch (_: Exception) { null }
        }
        if (computed != null) {
            dominantColorCache[iconUrl] = computed
            extracted = computed
        }
    }

    return extracted ?: SURFACE_ELEVATED
}

@Composable
fun QuickInputChip(
    name: String,
    iconUrl: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null
) {
    val bgColor = rememberIconMutedBgColor(iconUrl)

    Surface(
        modifier = modifier
            .height(36.dp)
            .clip(CircleShape)
            .then(
                if (onLongClick != null) {
                    Modifier.pointerInput(Unit) {
                        detectTapGestures(
                            onLongPress = { onLongClick() },
                            onTap = { onClick() }
                        )
                    }
                } else {
                    Modifier.clickable { onClick() }
                }
            ),
        shape = CircleShape,
        color = bgColor,
        shadowElevation = 0.dp
    ) {
        Row(Modifier.padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically) {
            IconView(iconUrl, name, size = 18.dp)
            Spacer(Modifier.width(6.dp))
            Text(
                text = name,
                fontSize = 13.sp,
                color = TEXT_PRIMARY,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
        }
    }
}

private data class PlacedChip(
    val name: String, val targetW: Float, val targetX: Float, val targetY: Float
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun QuickInputSection(
    topNotes: List<Pair<String, Int>>,
    noteIconMap: Map<String, String>,
    noteCategoryMap: Map<String, String>,
    noteUsageCount: Map<String, Int> = emptyMap(),
    maxRowsPerPage: Int = 4,
    skipAppearAnimation: Boolean = false,
    collapseProgressProvider: () -> Float = { 0f },
    onFullHeightPxChanged: (Float) -> Unit = {},
    onExpandClick: () -> Unit = {},
    onClick: (String) -> Unit,
    hiddenQuickNotes: Set<String> = emptySet(),
    onHideNote: (String) -> Unit = {},
    onUnhideNote: (String) -> Unit = {},
    scrollToFirstTrigger: Int = 0,
    // ★ 73.12 上下滑轉交外層列表：橫屏快速輸入佔大半版，
    // 喺 chips 區上下滑要帶動成個列表，唔好畀橫滑 Pager 食晒
    onVerticalDrag: (Float) -> Unit = {},
    onVerticalFling: (Float) -> Unit = {},
) {
    // ★ 旅遊模式狀態（獨立檔案＋同步 commit，殺 App 重開都會 keep 住）
    val context = androidx.compose.ui.platform.LocalContext.current
    val quickModePrefs = remember(context) {
        context.applicationContext.getSharedPreferences(
            "ledger_quick_mode_prefs",
            android.content.Context.MODE_PRIVATE
        )
    }
    var travelModeOn by remember {
        mutableStateOf(quickModePrefs.getBoolean("quick_input_travel_mode", false))
    }

    // ★ 一般模式：用 topNotes（最多約 30，時間匹配 + 使用次數）
    // ★ 旅遊模式：用晒所有「旅遊」類別項目，按使用次數大→小，唔受 top 30 限制
    val visibleTopNotes = remember(
        topNotes, hiddenQuickNotes, travelModeOn, noteCategoryMap, noteUsageCount
    ) {
        if (travelModeOn) {
            noteCategoryMap.entries
                .filter { (name, cat) ->
                    cat == "旅遊" && name.isNotBlank() && name !in hiddenQuickNotes
                }
                .map { (name, _) -> name to (noteUsageCount[name] ?: 0) }
                .sortedByDescending { it.second }
        } else {
            topNotes.filter { it.first !in hiddenQuickNotes }
        }
    }

    if (visibleTopNotes.isEmpty() && hiddenQuickNotes.isEmpty() && !travelModeOn) return

    val topNoteNames = remember(visibleTopNotes) { visibleTopNotes.map { it.first } }
    // 旅遊模式顯示全部旅遊項目；一般模式維持最多 30
    val items = remember(topNoteNames, travelModeOn) {
        if (travelModeOn) topNoteNames.map { it to 0 }
        else topNoteNames.take(30).map { it to 0 }
    }

    var showManageDialog by remember { mutableStateOf(false) }
    var longPressTarget by remember { mutableStateOf<String?>(null) }
    var manageRevealProgress by remember { mutableFloatStateOf(0f) }
    val manageRevealAnim = remember { Animatable(0f) }
    val canHideMore = visibleTopNotes.size > 1
    val hiddenList = remember(topNotes, hiddenQuickNotes) {
        topNotes.map { it.first }.filter { it in hiddenQuickNotes }
    }
    val scope = rememberCoroutineScope()

    val density = LocalDensity.current
    val gapDp = 8.dp
    val verticalGapDp = 8.dp
    val chipHeightDp = 36.dp
    val panelVPaddingDp = 14.dp
    val indicatorSpaceDp = 20.dp

    val gapPx = remember(density) { with(density) { gapDp.toPx() } }
    val verticalGapPx = remember(density) { with(density) { verticalGapDp.toPx() } }
    val chipHeightPx = remember(density) { with(density) { chipHeightDp.toPx() } }
    val baseItemPx = remember(density) { with(density) { 44.dp.toPx() } + 12f }

    val textMeasurer = androidx.compose.ui.text.rememberTextMeasurer()
    val textStyle = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Medium)
    // ★ 73.13：callback 用 rememberUpdatedState，pointerInput key 固定。
    // 73.12 將每幀新 lambda 做 key，重組即重啟偵測、取消進行中手勢，
    // 滑少少就停，要不停再滑——「好難滑」主因。
    val latestQuickDrag by rememberUpdatedState(onVerticalDrag)
    val latestQuickFling by rememberUpdatedState(onVerticalFling)
    val isLandscapeWide = rememberIsLandscapeWide()

    Box(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 0.dp)
        .then(
            // 只限橫屏；豎屏完全原樣，連手勢都唔加。
            // 橫屏快速輸入係唯一滑動位：Initial pass 搶先方向鎖，
            // 低門檻（約 6dp）一認上下即 consume 轉交列表跟手 1:1，
            // 連鎖定前累積距離一併交，唔食距離；橫向先鎖就放手畀
            // HorizontalPager 換頁；唔郁／㩒／長按唔 consume，chip 照常。
            if (!isLandscapeWide) Modifier
            else Modifier.pointerInput(Unit) {
                val lockPx = minOf(viewConfiguration.touchSlop * 0.35f, 6.dp.toPx())
                awaitEachGesture {
                    val down = awaitFirstDown(
                        requireUnconsumed = false,
                        pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    )
                    val velocityTracker =
                        androidx.compose.ui.input.pointer.util.VelocityTracker()
                    velocityTracker.addPosition(down.uptimeMillis, down.position)
                    var lockedVertical = false
                    var aborted = false
                    while (true) {
                        val event = awaitPointerEvent(
                            androidx.compose.ui.input.pointer.PointerEventPass.Initial
                        )
                        val change = event.changes.firstOrNull { it.id == down.id }
                            ?: break
                        if (!change.pressed) {
                            if (lockedVertical) {
                                change.consume()
                                val vy = velocityTracker.calculateVelocity().y
                                if (kotlin.math.abs(vy) > 300f) latestQuickFling(vy)
                            }
                            break
                        }
                        velocityTracker.addPosition(change.uptimeMillis, change.position)
                        if (lockedVertical) {
                            val dy = change.positionChange().y
                            change.consume()
                            if (dy != 0f) latestQuickDrag(dy)
                        } else if (!aborted) {
                            val total = change.position - down.position
                            val adx = kotlin.math.abs(total.x)
                            val ady = kotlin.math.abs(total.y)
                            when {
                                ady > lockPx && ady > adx * 1.15f -> {
                                    lockedVertical = true
                                    change.consume()
                                    if (total.y != 0f) latestQuickDrag(total.y)
                                }
                                adx > lockPx && adx >= ady -> aborted = true
                            }
                        }
                    }
                }
            }
        )
    ) {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val contentWidthPx = with(density) { (maxWidth - 28.dp).toPx() }

            val pagesWithChips = remember(items, contentWidthPx, gapPx, maxRowsPerPage, chipHeightPx, verticalGapPx, baseItemPx) {
                val intrinsicRows = mutableListOf<MutableList<Pair<String, Float>>>()
                var currentRow = mutableListOf<Pair<String, Float>>()
                var currentRowWidth = 0f

                for (item in items) {
                    val name = item.first
                    val textW = noteTextWidthCache.getOrPut(name) {
                        textMeasurer.measure(name, textStyle).size.width.toFloat()
                    }

                    val itemPx = (baseItemPx + textW).coerceAtMost(contentWidthPx)

                    val needed = if (currentRow.isEmpty()) itemPx else currentRowWidth + gapPx + itemPx
                    if (currentRow.isNotEmpty() && needed > contentWidthPx) {
                        intrinsicRows.add(currentRow)
                        currentRow = mutableListOf()
                        currentRowWidth = 0f
                    }
                    currentRow.add(name to itemPx)
                    currentRowWidth = if (currentRow.size == 1) itemPx else currentRowWidth + gapPx + itemPx
                }
                if (currentRow.isNotEmpty()) intrinsicRows.add(currentRow)

                val perfectlyFilledRows = intrinsicRows.map { row ->
                    val n = row.size
                    val spacingTotal = (n - 1).coerceAtLeast(0) * gapPx
                    val intrinsicSum = row.fold(0f) { acc, p -> acc + p.second }
                    val extra = contentWidthPx - intrinsicSum - spacingTotal
                    if (extra <= 0f) {
                        row.map { (name, w) -> name to w }
                    } else {
                        val perItem = extra / n
                        row.map { (name, w) -> name to (w + perItem) }
                    }
                }

                perfectlyFilledRows.chunked(maxRowsPerPage).map { rowsInPage ->
                    val chips = mutableListOf<PlacedChip>()
                    rowsInPage.forEachIndexed { rowIdx, rowChips ->
                        val y = rowIdx * (chipHeightPx + verticalGapPx)
                        var x = 0f
                        rowChips.forEach { (name, w) ->
                            chips.add(PlacedChip(name, w, x, y))
                            x += w + gapPx
                        }
                    }
                    chips
                }
            }

            // ★ 73.76 恢復分頁式 HorizontalPager：滑動後自動吸附到最近一頁，
            // 圓點跟隨 currentPage；不再用自由 horizontalScroll 停在任意 offset。
            val pagerState = rememberPagerState(
                pageCount = { pagesWithChips.size.coerceAtLeast(1) }
            )

            LaunchedEffect(pagesWithChips.size) {
                val maxPage = (pagesWithChips.size - 1).coerceAtLeast(0)
                if (pagerState.currentPage > maxPage) pagerState.scrollToPage(maxPage)
            }

            LaunchedEffect(scrollToFirstTrigger) {
                if (scrollToFirstTrigger <= 0) return@LaunchedEffect
                if (pagerState.currentPage != 0 || pagerState.currentPageOffsetFraction != 0f) {
                    pagerState.animateScrollToPage(
                        page = 0,
                        animationSpec = spring(dampingRatio = 0.85f, stiffness = 300f)
                    )
                }
                if (manageRevealProgress > 0f) {
                    manageRevealAnim.snapTo(manageRevealProgress)
                    manageRevealAnim.animateTo(0f, spring(dampingRatio = 0.8f, stiffness = 400f)) {
                        manageRevealProgress = value
                    }
                }
            }

            val manageButtonWidthDp = 136.dp
            val manageButtonWidthPx = with(density) { manageButtonWidthDp.toPx() }

            val nestedScrollConnection = remember {
                object : NestedScrollConnection {
                    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                        if (available.x < 0 && manageRevealProgress > 0f) {
                            val consume = available.x.coerceAtLeast(-manageRevealProgress * manageButtonWidthPx)
                            manageRevealProgress = ((manageRevealProgress * manageButtonWidthPx + consume) / manageButtonWidthPx).coerceIn(0f, 1f)
                            return Offset(consume, 0f)
                        }
                        return Offset.Zero
                    }
                    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                        if (pagerState.currentPage == 0 && available.x > 0f && source == NestedScrollSource.UserInput) {
                            val consume = available.x.coerceAtMost((1f - manageRevealProgress) * manageButtonWidthPx)
                            manageRevealProgress = ((manageRevealProgress * manageButtonWidthPx + consume) / manageButtonWidthPx).coerceIn(0f, 1f)
                            return Offset(consume, 0f)
                        }
                        return Offset.Zero
                    }
                }
            }

            LaunchedEffect(pagerState.isScrollInProgress) {
                if (!pagerState.isScrollInProgress) {
                    val target = if (manageRevealProgress >= 0.45f) 1f else 0f
                    manageRevealAnim.snapTo(manageRevealProgress)
                    manageRevealAnim.animateTo(target, spring(dampingRatio = 0.8f, stiffness = 400f)) {
                        manageRevealProgress = value
                    }
                }
            }

            val hasIndicator = pagesWithChips.size > 1

            // ★ 73.76 Pager 吸附換頁時，高度唔跟「當前頁行數」即時漲縮（否則滑動中會閃現/變形）。
            // 統一用所有分頁入面最多嘅行數，只喺內容本身增減導致 maxRowCount 改變時先順滑動畫；
            // 代價係行數較少嘅分頁底部會留空，換取換頁全程高度固定、無突發漲縮。
            val maxRowCount = remember(pagesWithChips) {
                pagesWithChips.maxOfOrNull { pageChips ->
                    if (pageChips.isEmpty()) 1 else {
                        val maxY = pageChips.maxOf { it.targetY }
                        ((maxY / (chipHeightPx + verticalGapPx)).roundToInt() + 1)
                    }
                } ?: 1
            }

            val targetHeightDp = remember(maxRowCount, hasIndicator) {
                chipHeightDp * maxRowCount +
                verticalGapDp * (maxRowCount - 1).coerceAtLeast(0) +
                panelVPaddingDp * 2 +
                (if (hasIndicator) indicatorSpaceDp else 0.dp)
            }

            val animatedHeight by animateDpAsState(
                targetValue = targetHeightDp,
                animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
                label = "quickPanelHeight"
            )

            // ★ 跟手：將完整高度回報俾外層，令收起距離同手指滑動 1:1
            LaunchedEffect(targetHeightDp) {
                onFullHeightPxChanged(with(density) { targetHeightDp.toPx() })
            }

            // 摺疊時高度收到 0，唔留「展開快速輸入」掣位；列表可一路滑到 Top Stats 後便
            // ★ 效能：高度喺 layout 階段先計；內容永遠以完整高度量度一次（量度結果可快取），
            // 收起時只改 layout 高度 + 裁切，Pager/Chips 唔使每幀重新排版
            val collapsedHeight = 0.dp

            Box(
                Modifier
                    .fillMaxWidth()
                    // 圓角同背景放喺 layout 外層：裁切跟收起中嘅實際高度，
                    // 卡片底部圓角任何展開／收起狀態都保留，唔會俾內容切走
                    .clip(RoundedCornerShape(34.dp)) // 同鍵盤面板 34dp 圓角一致
                    .background(SURFACE_CARD.copy(alpha = 0.82f))
                    .layout { measurable, constraints ->
                        val fullH = animatedHeight.roundToPx().coerceAtLeast(0)
                        val p = collapseProgressProvider().coerceIn(0f, 1f)
                        val h = androidx.compose.ui.unit.lerp(animatedHeight, collapsedHeight, p)
                            .roundToPx().coerceAtLeast(0)
                        val placeable = measurable.measure(
                            constraints.copy(minHeight = fullH, maxHeight = fullH)
                        )
                        layout(placeable.width, h) {
                            placeable.placeRelative(0, 0)
                        }
                    }
                    .graphicsLayer {
                        // ★ 棒型圖式純高度壓縮（由上往下收），唔用蒙糊／淡出
                        transformOrigin = TransformOrigin(0.5f, 0f)
                        renderEffect = null
                        alpha = 1f
                        scaleY = 1f
                    }
                    .nestedScroll(nestedScrollConnection)
            ) {
                // 內容保持清晰；高度由 finalHeight 統一壓縮
                val mainAlpha = 1f
                val mainScale = 1f
                val revealPx = manageRevealProgress * manageButtonWidthPx

                // ★ 從左側拉出嘅選單（包含旅遊與管理）
                if (manageRevealProgress > 0.01f) {
                    Box(
                        Modifier
                            .align(Alignment.CenterStart)
                            .offset { IntOffset((-manageButtonWidthPx + revealPx).roundToInt(), 0) }
                            .width(manageButtonWidthDp)
                            .fillMaxHeight()
                            // 稍微加大 vertical padding
                            .padding(vertical = 6.dp, horizontal = 6.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(BRAND_PRIMARY_LIGHT),
                        contentAlignment = Alignment.Center
                    ) {
                        // ★ 效能：alpha/高度喺 layout+draw 階段先計，收起時唔觸發重組
                        val actionTextAlphaProvider = { (1f - collapseProgressProvider() * 2.5f).coerceIn(0f, 1f) }

                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // --- 旅遊掣 ---
                            Column(
                                modifier = Modifier.weight(1f).fillMaxHeight()
                                    .clickable {
                                        val nextMode = !travelModeOn
                                        travelModeOn = nextMode
                                        quickModePrefs.edit()
                                            .putBoolean("quick_input_travel_mode", nextMode)
                                            .commit()
                                    },
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    if (travelModeOn) Icons.Default.Flight else Icons.Default.FlightTakeoff,
                                    "旅遊",
                                    tint = if (travelModeOn) Color(0xFF10B981) else BRAND_PRIMARY_DARK,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.layout { _, constraints ->
                                    layout(constraints.maxWidth.coerceAtLeast(0), (2.dp * actionTextAlphaProvider()).roundToPx()) {}
                                })
                                Text(
                                    "旅遊",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (travelModeOn) Color(0xFF10B981) else BRAND_PRIMARY_DARK,
                                    // ★ 移除字體默認 Padding，防止內部裁切
                                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                                    modifier = Modifier
                                        .layout { measurable, constraints ->
                                            // ★ 加大文字高度到 18.dp，確保字腳唔會被裁切
                                            val h = (18.dp * actionTextAlphaProvider()).roundToPx()
                                            val placeable = measurable.measure(constraints.copy(minHeight = h, maxHeight = h))
                                            layout(placeable.width, h) { placeable.placeRelative(0, 0) }
                                        }
                                        .graphicsLayer { alpha = actionTextAlphaProvider() }
                                )
                            }

                            // --- 分隔線 ---
                            Box(Modifier.width(1.dp).height(24.dp).background(BRAND_PRIMARY_DARK.copy(alpha = 0.2f)))

                            // --- 管理掣 ---
                            Column(
                                modifier = Modifier.weight(1f).fillMaxHeight()
                                    .clickable {
                                        showManageDialog = true
                                        scope.launch {
                                            manageRevealAnim.animateTo(0f, spring(dampingRatio = 0.8f, stiffness = 400f)) {
                                                manageRevealProgress = value
                                            }
                                        }
                                    },
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Settings, "管理", tint = BRAND_PRIMARY_DARK, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.layout { _, constraints ->
                                    layout(constraints.maxWidth.coerceAtLeast(0), (2.dp * actionTextAlphaProvider()).roundToPx()) {}
                                })
                                Text(
                                    "管理",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BRAND_PRIMARY_DARK,
                                    // ★ 移除字體默認 Padding
                                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                                    modifier = Modifier
                                        .layout { measurable, constraints ->
                                            // ★ 加大文字高度到 18.dp，確保字腳唔會被裁切
                                            val h = (18.dp * actionTextAlphaProvider()).roundToPx()
                                            val placeable = measurable.measure(constraints.copy(minHeight = h, maxHeight = h))
                                            layout(placeable.width, h) { placeable.placeRelative(0, 0) }
                                        }
                                        .graphicsLayer { alpha = actionTextAlphaProvider() }
                                )
                            }
                        }
                    }
                }

                if (mainAlpha > 0.01f) {
                    Box(Modifier
                        .fillMaxSize()
                        .offset { IntOffset(revealPx.roundToInt(), 0) }
                        .graphicsLayer {
                            alpha = mainAlpha
                            scaleX = mainScale
                            scaleY = mainScale
                            transformOrigin = TransformOrigin(0.5f, 0f)
                        }
                    ) {
                        // ★ 73.76 恢復分頁式 HorizontalPager：滑動後自動吸附到最近一頁，
                        // 圓點跟隨 currentPage；每頁視口寬度一致，chip 座標同舊版。
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.Top
                        ) { page ->
                            if (pagesWithChips.isEmpty()) {
                                // 旅遊模式無項目提示
                                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text("暫時冇旅遊相關項目", color = TEXT_SECONDARY, fontSize = 13.sp)
                                }
                            } else {
                                val chips = pagesWithChips.getOrNull(page) ?: emptyList()
                                    key(chips) {
                                // ★ 移動中嘅 chip 永遠置頂：記住上一輪順序，計每隻 chip 向前移咗幾多格
                                // 向前移得愈多，zIndex 愈高，確保升上第一位嗰隻唔會畀其他 chip 遮住
                                var prevChipOrder by remember { mutableStateOf<List<String>>(emptyList()) }
                                val forwardBoost = remember(chips) {
                                    val prev = prevChipOrder
                                    chips.mapIndexed { newIdx, chip ->
                                        val oldIdx = prev.indexOf(chip.name)
                                        chip.name to if (oldIdx == -1) 0f else (oldIdx - newIdx).coerceAtLeast(0).toFloat()
                                    }.toMap()
                                }
                                LaunchedEffect(chips) { prevChipOrder = chips.map { it.name } }
                                Box(Modifier.fillMaxWidth()
                                    .padding(start = 14.dp, end = 14.dp, top = panelVPaddingDp)) {
                                    chips.forEach { chip ->
                                        key(chip.name) {
                                            val animX = animateFloatAsState(chip.targetX, spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 320f), label="x")
                                            val animY = animateFloatAsState(chip.targetY, spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 320f), label="y")
                                            val animW = animateFloatAsState(chip.targetW, spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 320f), label="w")

                                            // ★ 仲未移/縮到目標位 = 移動中，zIndex 升起置頂；移定之後還原 0f
                                            val isMoving = kotlin.math.abs(animX.value - chip.targetX) > 0.5f ||
                                                kotlin.math.abs(animY.value - chip.targetY) > 0.5f ||
                                                kotlin.math.abs(animW.value - chip.targetW) > 0.5f

                                            var appear by remember { mutableStateOf(skipAppearAnimation) }
                                            LaunchedEffect(Unit) {
                                                if (!skipAppearAnimation) appear = true
                                            }
                                            val scale by animateFloatAsState(if (appear) 1f else 0.6f, spring(0.65f, 400f), label="s")
                                            val alpha by animateFloatAsState(if (appear) 1f else 0f, tween(250), label="a")

                                            Box(
                                                Modifier
                                                    .zIndex(if (isMoving) 10f + (forwardBoost[chip.name] ?: 0f) else 0f)
                                                    .offset { IntOffset(animX.value.roundToInt(), animY.value.roundToInt()) }
                                                    .layout { measurable, constraints ->
                                                        val w = animW.value.roundToInt()
                                                        val placeable = measurable.measure(constraints.copy(minWidth = w, maxWidth = w))
                                                        layout(w, placeable.height) { placeable.placeRelative(0, 0) }
                                                    }
                                                    .height(chipHeightDp)
                                                    .graphicsLayer { scaleX = scale; scaleY = scale; this.alpha = alpha }
                                            ) {
                                                QuickInputChip(
                                                    name = chip.name,
                                                    iconUrl = noteIconMap[chip.name] ?: "",
                                                    modifier = Modifier.fillMaxSize(),
                                                    onClick = { onClick(chip.name) },
                                                    onLongClick = { longPressTarget = chip.name }
                                                )
                                            }
                                        }
                                    }
                                }
                                    } // key(chips)
                            } // else
                        } // HorizontalPager

                        if (hasIndicator) {
                            Row(Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                val safeCurrent = pagerState.currentPage.coerceIn(
                                    0, (pagesWithChips.size - 1).coerceAtLeast(0)
                                )
                                repeat(pagesWithChips.size) { i ->
                                    val isSelected = safeCurrent == i
                                    Box(Modifier
                                        .size(if (isSelected) 6.dp else 4.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) BRAND_PRIMARY else DIVIDER_COLOR))
                                }
                            }
                        }
                    }
                }

                // 已移除「展開快速輸入」掣：摺疊時整區淡出收埋，向下滑動仍會由 nestedScroll 即刻展開
            }
        }
    }

    // ===== 長按隱藏選單 =====
    if (longPressTarget != null) {
        val targetName = longPressTarget!!
        AlertDialog(
            onDismissRequest = { longPressTarget = null },
            title = { Text("快速項目", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Text("「$targetName」", color = TEXT_SECONDARY, fontSize = 14.sp)
                    Spacer(Modifier.height(12.dp))
                    Surface(
                        onClick = {
                            if (canHideMore) {
                                onHideNote(targetName)
                                longPressTarget = null
                            }
                        },
                        enabled = canHideMore,
                        shape = RoundedCornerShape(12.dp),
                        color = if (canHideMore) SURFACE_ELEVATED else SURFACE_ELEVATED.copy(alpha = 0.5f)
                    ) {
                        Row(
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.VisibilityOff, "隱藏",
                                tint = if (canHideMore) COLOR_EXPENSE else TEXT_TERTIARY,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                if (canHideMore) "隱藏呢個項目" else "至少保留一項（無法隱藏）",
                                color = if (canHideMore) TEXT_PRIMARY else TEXT_TERTIARY,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { longPressTarget = null }) { Text("取消") }
            },
            shape = RoundedCornerShape(20.dp),
            containerColor = SURFACE_CARD
        )
    }

    // ===== 管理隱藏項目彈窗 =====
    if (showManageDialog) {
        AlertDialog(
            onDismissRequest = { showManageDialog = false },
            title = { Text("隱藏的常用項目", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
            text = {
                if (hiddenList.isEmpty()) {
                    Box(Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
                        Text("暫時沒有隱藏項目", color = TEXT_SECONDARY, fontSize = 15.sp)
                    }
                } else {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .heightIn(max = 320.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        hiddenList.forEach { name ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = SURFACE_ELEVATED,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconView(iconUrl = noteIconMap[name] ?: "", name = name, size = 28.dp)
                                    Spacer(Modifier.width(12.dp))
                                    Text(
                                        name,
                                        modifier = Modifier.weight(1f),
                                        fontSize = 15.sp,
                                        color = TEXT_PRIMARY,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    TextButton(
                                        onClick = { onUnhideNote(name) },
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Text("復原", color = BRAND_PRIMARY, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showManageDialog = false }) {
                    Text("完成", fontWeight = FontWeight.Bold)
                }
            },
            shape = RoundedCornerShape(20.dp),
            containerColor = SURFACE_CARD
        )
    }
}

@Composable
fun AnimatedInfoChip(
    label: String, valueText: String,
    modifier: Modifier = Modifier,
    valueFontSize: TextUnit = 16.sp,
    valueColor: Color = TEXT_PRIMARY,
) {
    Surface(modifier = modifier, shape = RoundedCornerShape(12.dp), color = SURFACE_ELEVATED) {
        Column(
            Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(label, fontSize = 10.sp, lineHeight = 12.sp, color = Color.Black, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(2.dp))
            Box(contentAlignment = Alignment.Center) {
                AnimatedAmount(
                    text = valueText,
                    color = valueColor,
                    fontSize = valueFontSize,
                    fontWeight = FontWeight.Bold,
                    animateChanges = true
                )
            }
        }
    }
}

private val CALENDAR_CELL_SHAPE = RoundedCornerShape(12.dp)
private val CELL_SHADOW_COLOR = Color(0x1A000000)

@Composable
fun CalendarRow(
    rowIdx: Int, firstDayOffset: Int, daysInMonth: Int, today: Calendar,
    isCurrentMonth: Boolean, recordsByDay: Map<Int, List<Record>>,
    displayMode: Int, maxAbsNet: Double,
    selectedDay: Int?, selectedCol: Int?,
    animateValues: Boolean = false,
    heightFraction: Float = 1f,
    collapseP: Float = 0f,
    selRow: Int = -1,
    onCellClick: (day: Int, col: Int) -> Unit,
) {
    val spacing = 6.dp
    val maxItemsInRow = remember(rowIdx, firstDayOffset, daysInMonth, recordsByDay) {
        var maxItems = 0
        for (col in 0 until 7) {
            val day = rowIdx * 7 + col - firstDayOffset + 1
            if (day in 1..daysInMonth) {
                val c = recordsByDay[day]?.size ?: 0
                if (c > maxItems) maxItems = c
            }
        }
        maxItems
    }

    val targetContentHeight: Dp = when (displayMode) {
        0 -> 52.dp
        1 -> (34 + maxItemsInRow * 16).dp.coerceAtLeast(56.dp)
        2 -> {
            val iconRows = (maxItemsInRow + 2) / 3
            (30 + iconRows * 21).dp.coerceAtLeast(52.dp)
        }
        else -> 52.dp
    }
    val contentHeight by animateDpAsState(
        targetValue = targetContentHeight,
        animationSpec = tween(250, easing = FastOutSlowInEasing),
        label = "calendarRowContentHeight"
    )

    val cellMaxScale = 1.06f
    val verticalPad = (contentHeight * (cellMaxScale - 1f) / 2f + 2.dp).coerceAtLeast(4.dp)
    val horizontalPad = 3.dp

    val baseRowHeight = contentHeight + verticalPad * 2
    val frac = heightFraction.coerceIn(0f, 2f)
    val rowHeight = baseRowHeight * frac

    val todayDayOfMonth = remember(today) { today.get(Calendar.DAY_OF_MONTH) }
    val latestOnCellClick by rememberUpdatedState(onCellClick)

    if (rowHeight < 0.5.dp) return

    Row(
        Modifier
            .fillMaxWidth()
            .height(rowHeight)
            .clipToBounds()
            // ★ 73.16 唔好用 heightFraction 做 alpha：橫屏 scale<1 會令成格半透明灰晒
            // （圖標/項目模式最明顯），格仔內容要清晰冇嘢遮
            .padding(horizontal = horizontalPad),
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (col in 0 until 7) {
            val cellIdx = rowIdx * 7 + col
            val dayOfMonth = cellIdx - firstDayOffset + 1
            val rowDist = if (selRow >= 0) kotlin.math.abs(rowIdx - selRow) else 0
            val localP = if (rowDist == 0) 0f else ((collapseP - (rowDist * 7 + col) * 0.012f) / 0.7f).coerceIn(0f, 1f)
            Box(Modifier.weight(1f).fillMaxHeight().padding(vertical = verticalPad).graphicsLayer {
                alpha = 1f - localP * 0.85f
                val sc = 1f - localP * 0.08f; scaleX = sc; scaleY = sc
                translationY = localP * (if (rowIdx < selRow) 6.dp.toPx() else -6.dp.toPx())
            }) {
                if (dayOfMonth in 1..daysInMonth) {
                    val dayRecords = recordsByDay[dayOfMonth] ?: emptyList()
                    val onClick = remember(dayOfMonth, col) {
                        { latestOnCellClick(dayOfMonth, col) }
                    }
                    CalendarDayCell(
                        day = dayOfMonth,
                        isToday = isCurrentMonth && dayOfMonth == todayDayOfMonth,
                        isSelected = selectedDay == dayOfMonth,
                        records = dayRecords,
                        displayMode = displayMode,
                        maxAbsNet = maxAbsNet,
                        onClick = onClick,
                        animateValues = animateValues,
                        contentScale = frac
                    )
                }
            }
        }
    }
}

@Immutable
private data class DayCellSummary(
    val net: Double, val absNet: Double, val compactNet: String,
    val sortedAsc: List<Record>, val chunked3: List<List<Record>>
)

@Composable
fun CalendarDayCell(
    day: Int, isToday: Boolean, isSelected: Boolean,
    records: List<Record>, displayMode: Int, maxAbsNet: Double, onClick: () -> Unit,
    animateValues: Boolean = false,
    contentScale: Float = 1f,
) {
    val hasRecords = records.isNotEmpty()

    val summary = remember(records) {
        if (records.isEmpty()) {
            DayCellSummary(0.0, 0.0, "", emptyList(), emptyList())
        } else {
            var inc = 0.0; var exp = 0.0
            for (r in records) {
                if (r.category == INCOME_CATEGORY) inc += r.amount else exp += r.amount
            }
            val net = inc - exp
            val absNet = abs(net)
            val sorted = records.sortedBy { it.timestamp }
            DayCellSummary(
                net = net, absNet = absNet,
                compactNet = if (absNet > 0) compactAmount(net) else "",
                sortedAsc = sorted, chunked3 = records.chunked(3)
            )
        }
    }

    val net = summary.net
    val absNet = summary.absNet

    val targetBgColor = when {
        isSelected -> BRAND_PRIMARY_LIGHT
        hasRecords && net > 0 -> CELL_BG_POS
        hasRecords && net < 0 -> CELL_BG_NEG
        else -> SURFACE_CARD
    }

    val bgColorState = remember(targetBgColor) { mutableStateOf(targetBgColor) }
    val selectionScaleState = animateFloatAsState(
        targetValue = if (isSelected) 1.06f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "selScale_$day"
    )

    val targetBarRatio = if (maxAbsNet > 0.0 && hasRecords && absNet > 0.0)
        (absNet / maxAbsNet).toFloat().coerceIn(0f, 1f)
    else 0f

    val barRatioState = remember(targetBarRatio) { mutableFloatStateOf(targetBarRatio) }
    val barColorState = remember(net >= 0) { mutableStateOf(if (net >= 0) CELL_BAR_POS else CELL_BAR_NEG) }

    // ★ 73.17 動態格高：高度夠正常闊高，唔夠就壓扁（收窄日期同金額
    // 距離、細字、去 font padding），金額永遠完整顯示唔畀格底 cut。
    val cellDensity = LocalDensity.current
    var cellHeightDp by remember { mutableStateOf(52.dp) }
    val cellCompact = cellHeightDp < 46.dp
    val cellVeryCompact = cellHeightDp < 36.dp
    val borderWidth = if (isSelected) 2.dp else 0.5.dp
    val borderColor = if (isSelected) BRAND_PRIMARY else DIVIDER_COLOR
    val elevation = if (hasRecords || isToday || isSelected) 1.dp else 0.dp

    Box(
        Modifier
            .fillMaxSize()
            .onSizeChanged { cellHeightDp = with(cellDensity) { it.height.toDp() } }
            .graphicsLayer {
                val s = selectionScaleState.value
                scaleX = s
                scaleY = s
            }
            .shadow(
                elevation, CALENDAR_CELL_SHAPE, clip = false,
                ambientColor = CELL_SHADOW_COLOR, spotColor = CELL_SHADOW_COLOR
            )
            .clip(CALENDAR_CELL_SHAPE)
            .drawBehind {
                drawRect(color = bgColorState.value)
                if (displayMode == 0) {
                    val ratio = barRatioState.value
                    if (ratio > 0.001f) {
                        val barH = size.height * ratio
                        drawRect(
                            color = barColorState.value.copy(alpha = 0.75f),
                            topLeft = Offset(0f, size.height - barH),
                            size = Size(size.width, barH)
                        )
                    }
                }
            }
            .border(width = borderWidth, color = borderColor, shape = CALENDAR_CELL_SHAPE)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 2.dp, vertical = if (cellCompact) 1.dp else 3.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                "$day",
                fontSize = if (cellVeryCompact) 10.5.sp else if (cellCompact) 11.5.sp else 13.sp, // ★ 73.40 日期收窄少少
                lineHeight = if (cellVeryCompact) 11.sp else if (cellCompact) 12.sp else 14.sp,
                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                fontWeight = FontWeight.Black,
                color = if (isToday || isSelected) BRAND_PRIMARY_DARK else TEXT_PRIMARY,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(if (cellVeryCompact) 0.dp else if (cellCompact) 0.5.dp else 2.dp)) // ★ 73.43 金額上少少唔貼底

            when (displayMode) {
                0 -> {
                    if (absNet > 0) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(
                                    bottom = when {
                                        cellCompact -> 0.25.dp
                                        contentScale < 0.99f -> 0.5.dp
                                        else -> 1.dp
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            AnimatedAmount(
                                text = summary.compactNet,
                                color = if (net >= 0) COLOR_INCOME else COLOR_EXPENSE,
                                fontSize = if (cellVeryCompact) 9.5.sp else if (cellCompact) 10.5.sp else 11.sp, // ★ 73.40 金額收窄少少完整show
                                fontWeight = FontWeight.Black,
                                animateChanges = false,
                                tightLineHeight = true,
                                modifier = Modifier.offset(y = (-1).dp)
                            )
                        }
                    }
                }
                1 -> {
                    // ★ 73.25 項目模式選日後保留原本項目列表，唔變「X筆 金額」（直橫屏一樣）
                        summary.sortedAsc.forEach { r ->
                            Row(Modifier.fillMaxWidth().height(((if (cellCompact) 13f else 16f) * contentScale.coerceIn(0.55f, 1.4f)).dp)) {
                                FadedText(
                                    text = r.note.ifBlank { "(無)" },
                                    color = TEXT_PRIMARY,
                                    fontSize = (9f * contentScale.coerceIn(0.7f, 1.25f)).sp,
                                    fontWeight = FontWeight.Medium,
                                    fadeWidth = 6.dp,
                                    modifier = Modifier.weight(1f).alignByBaseline()
                                )
                                Spacer(Modifier.width(4.dp))
                                val compactRecAmt = remember(r.amount, r.category) {
                                    if (r.category == INCOME_CATEGORY) compactAmount(r.amount)
                                    else compactAmount(-r.amount)
                                }
                                Text(
                                    text = compactRecAmt,
                                    fontSize = (9f * contentScale.coerceIn(0.7f, 1.25f)).sp,
                                    lineHeight = 11.sp,
                                    color = amountColor(r.category),
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.alignByBaseline()
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                }
                2 -> {
                    summary.chunked3.forEach { row ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .height(((if (cellCompact) 14f else 18f) * contentScale.coerceIn(0.55f, 1.4f)).dp)
                                .padding(horizontal = 1.dp),
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            row.forEach { r ->
                                IconViewAdaptive(
                                    iconUrl = r.iconUrl,
                                    name = r.note,
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                )
                            }
                            repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                        }
                        Spacer(Modifier.height(2.dp))
                    }
                }
            }
        }
    }
}

private val CALENDAR_WEEKDAY_HEADERS = listOf("日", "一", "二", "三", "四", "五", "六")

private val SEGMENTED_MODES = listOf(
    Triple("金額", Icons.Default.AttachMoney, 0),
    Triple("項目", Icons.Default.List, 1),
    Triple("圖標", Icons.Default.Apps, 2)
)

/**
 * Liquid Glass 分段 Toggle（同導航欄藥丸同一套，最高級樣式）：
 * 藥丸透鏡折射底下 icon/文字、㩒落先 squash 壓扁再膨脹溢出、
 * 高光跟手指、放手彈返；中心對位零偏離（shader center 傳藥丸
 * 而家位置中心，跟 PR #81 標準）。唔係簡單放大，唔加 ripple 變色。
 * z0 玻璃膠囊底、z1 選項行（錄 layer 畀折射+正常畫）、
 * z2 藥丸（唔透明底+折射副本+高光）、z3 觸控層。
 */
@Composable
fun LiquidGlassSegmentedControl(
    labels: List<String>,
    icons: List<androidx.compose.ui.graphics.vector.ImageVector?>,
    selectedIndex: Int,
    onIndexChange: (Int) -> Unit,
    itemWidth: Dp,
    itemHeight: Dp,
    itemGap: Dp = 0.dp,
    containerPadding: Dp = 3.dp,
    fontSize: androidx.compose.ui.unit.TextUnit = 12.sp
) {
    val density = LocalDensity.current
    val itemWidthPx = with(density) { itemWidth.toPx() }
    val itemHeightPx = with(density) { itemHeight.toPx() }
    val pitchPx = itemWidthPx + with(density) { itemGap.toPx() }
    val maxOffset = pitchPx * (labels.size - 1)
    val vc = LocalViewConfiguration.current
    val latestSel by rememberUpdatedState(selectedIndex)
    val latestOnChange by rememberUpdatedState(onIndexChange)
    val latestSize by rememberUpdatedState(labels.size)
    var bubbleOffset by remember { mutableFloatStateOf(selectedIndex * pitchPx) }
    var isDragging by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }
    var fingerNormX by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(selectedIndex) { if (!isDragging) bubbleOffset = selectedIndex * pitchPx }
    val animatedOffset by animateFloatAsState(
        bubbleOffset,
        if (isDragging) spring(stiffness = 900f, dampingRatio = 0.9f)
        else spring(stiffness = Spring.StiffnessMediumLow, dampingRatio = Spring.DampingRatioNoBouncy),
        label = "liquidSegBubble"
    )
    val pressProgress by animateFloatAsState(
        targetValue = if (isPressed || isDragging) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 420f),
        label = "liquidSegPress"
    )
    val squash = remember { Animatable(0f) }
    LaunchedEffect(isPressed) {
        if (isPressed) {
            squash.snapTo(0f)
            squash.animateTo(-1f, tween(durationMillis = 55))
            squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
        } else {
            squash.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 500f))
        }
    }
    val contentLayer = rememberGraphicsLayer()
    val lensLayer = rememberGraphicsLayer()
    val lensShader = remember {
        if (Build.VERSION.SDK_INT >= 33) android.graphics.RuntimeShader(NAV_LENS_AGSL) else null
    }
    val capsule = RoundedCornerShape(percent = 50)
    Box(
        Modifier
            .background(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.62f), Color.White.copy(alpha = 0.38f))
                ), capsule
            )
            .border(1.dp, Color.White.copy(alpha = 0.85f), capsule)
            .padding(containerPadding)
    ) {
        Box {
            // z1：選項行，錄兩份 layer（一份正常畫，一份畀藥丸折射）
            Row(
                Modifier.drawWithContent {
                    contentLayer.record { this@drawWithContent.drawContent() }
                    lensLayer.record { this@drawWithContent.drawContent() }
                    drawLayer(contentLayer)
                },
                horizontalArrangement = Arrangement.spacedBy(itemGap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                labels.forEachIndexed { idx, label ->
                    val closeness = (1f - abs(animatedOffset / pitchPx - idx)).coerceIn(0f, 1f)
                    // 非選中文字用近黑 TEXT_PRIMARY，唔用灰色（用戶 2026-12-20）
                    val tint = androidx.compose.ui.graphics.lerp(
                        TEXT_PRIMARY, BRAND_PRIMARY_DARK, closeness
                    )
                    Row(
                        Modifier.width(itemWidth).height(itemHeight),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val icon = icons.getOrNull(idx)
                        if (icon != null) {
                            Icon(icon, label, tint = tint, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(4.dp))
                        }
                        Text(
                            label, fontSize = fontSize, color = tint,
                            fontWeight = if (closeness > 0.5f) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
            // z2：Liquid Glass 藥丸，脹高溢出唔 clip，折射副本零偏離對位
            val press = pressProgress
            Box(
                Modifier
                    .offset { IntOffset(animatedOffset.roundToInt(), 0) }
                    .width(itemWidth).height(itemHeight)
                    .graphicsLayer {
                        scaleX = LiquidGlassMath.pillScaleX(press, squash.value)
                        scaleY = LiquidGlassMath.pillScaleY(press, squash.value)
                    }
                    .shadow(LiquidGlassMath.pillShadowDp(press).dp, capsule, clip = false)
            ) {
                Box(
                    Modifier.fillMaxSize()
                        .clip(capsule)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.96f), Color.White.copy(alpha = 0.88f))
                            )
                        )
                        .drawWithContent {
                            drawContent()
                            val strength = press.coerceIn(0f, 1.2f)
                            if (lensShader != null && strength > 0.01f) {
                                lensShader.setFloatUniform("size", itemWidthPx, itemHeightPx)
                                lensShader.setFloatUniform(
                                    "center",
                                    LiquidGlassMath.lensCenterX(animatedOffset, 0f, itemWidthPx),
                                    LiquidGlassMath.lensCenterY(0f, itemHeightPx)
                                )
                                lensShader.setFloatUniform("strength", strength)
                                lensShader.setFloatUniform("fingerX", fingerNormX)
                                lensLayer.renderEffect =
                                    android.graphics.RenderEffect.createRuntimeShaderEffect(
                                        lensShader, "content"
                                    ).asComposeRenderEffect()
                            } else {
                                lensLayer.renderEffect = null
                            }
                            withTransform({ translate(-animatedOffset, 0f) }) {
                                drawLayer(lensLayer)
                            }
                        }
                )
                // specular 高光跟手指
                Box(
                    Modifier.fillMaxSize().clip(capsule).background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = (0.10f + 0.32f * press).coerceIn(0f, 0.55f)),
                                Color.Transparent
                            ),
                            center = Offset((fingerNormX * 0.5f + 0.5f) * itemWidthPx, 0f),
                            radius = itemWidthPx * 0.75f
                        )
                    )
                )
                Box(
                    Modifier.fillMaxSize().clip(capsule)
                        .background(
                            Brush.verticalGradient(
                                0f to Color.White.copy(alpha = (0.18f - 0.06f * press).coerceIn(0.05f, 0.25f)),
                                0.45f to Color.Transparent,
                                1f to Color.White.copy(alpha = (0.04f + 0.14f * press).coerceIn(0f, 0.25f))
                            )
                        )
                        .border(
                            (1f + 0.5f * press.coerceIn(0f, 1f)).dp,
                            Color.White.copy(alpha = (0.85f + 0.15f * press).coerceIn(0f, 1f)),
                            capsule
                        )
                )
            }
            // z3：觸控層，㩒選、拖跟手、放手吸附；冇 ripple 變色
            Box(
                Modifier
                    .width(itemWidth * labels.size + itemGap * (labels.size - 1))
                    .height(itemHeight)
                    .pointerInput(pitchPx) {
                        awaitPointerEventScope {
                            while (true) {
                                val down = awaitFirstDown(requireUnconsumed = false)
                                val downX = down.position.x
                                val pid = down.id
                                isPressed = true
                                // 跟導航欄邏輯：一㩒落其他格，藥丸即刻跳過去並切換，唔等放手
                                val downIndex = (downX / pitchPx).toInt()
                                    .coerceIn(0, latestSize - 1)
                                bubbleOffset = downIndex * pitchPx
                                if (downIndex != latestSel) latestOnChange(downIndex)
                                fingerNormX = ((downX - (animatedOffset + itemWidthPx / 2f)) /
                                    (itemWidthPx / 2f)).coerceIn(-1f, 1f)
                                var dx = 0f; var dragged = false
                                while (true) {
                                    val e = awaitPointerEvent()
                                    val c = e.changes.firstOrNull { it.id == pid }
                                    if (c == null || !c.pressed) {
                                        if (!dragged) {
                                            // 㩒落嗰陣已經跳咗同切換咗，放手唔重複通知
                                            val i = (downX / pitchPx).toInt()
                                                .coerceIn(0, latestSize - 1)
                                            bubbleOffset = i * pitchPx
                                        } else {
                                            val i = (bubbleOffset / pitchPx).roundToInt()
                                                .coerceIn(0, latestSize - 1)
                                            bubbleOffset = i * pitchPx
                                            if (i != latestSel) latestOnChange(i)
                                        }
                                        isDragging = false
                                        isPressed = false
                                        break
                                    }
                                    fingerNormX = ((c.position.x - (animatedOffset + itemWidthPx / 2f)) /
                                        (itemWidthPx / 2f)).coerceIn(-1f, 1f)
                                    val d = c.positionChange().x; dx += d
                                    if (!dragged && abs(dx) > vc.touchSlop) {
                                        dragged = true; isDragging = true
                                    }
                                    if (dragged) {
                                        bubbleOffset = (bubbleOffset + d).coerceIn(0f, maxOffset)
                                        c.consume()
                                    }
                                }
                            }
                        }
                    }
            )
        }
    }
}

@Composable
fun SegmentedModeControl(
    displayMode: Int,
    onModeChange: (Int) -> Unit
) {
    LiquidGlassSegmentedControl(
        labels = SEGMENTED_MODES.map { it.first },
        icons = SEGMENTED_MODES.map { it.second },
        selectedIndex = displayMode,
        onIndexChange = onModeChange,
        itemWidth = 76.dp,
        itemHeight = 32.dp,
        containerPadding = 3.dp,
        fontSize = 12.sp
    )
}

@Composable
fun FadedText(
    text: String, color: Color, fontSize: TextUnit,
    fontWeight: FontWeight = FontWeight.Normal,
    modifier: Modifier = Modifier, fadeWidth: Dp = 6.dp
) {
    val density = LocalDensity.current
    val fadePx = remember(density, fadeWidth) { with(density) { fadeWidth.toPx() } }
    var textWidthPx by remember(text) { mutableFloatStateOf(0f) }

    val brush = remember(textWidthPx, fadePx, color) {
        if (textWidthPx > 1f) {
            val effectiveFade = fadePx.coerceAtMost(textWidthPx * 0.45f)
            val stop = ((textWidthPx - effectiveFade) / textWidthPx).coerceIn(0.5f, 1f)
            Brush.horizontalGradient(
                colorStops = arrayOf(0f to color, stop to color, 1f to color.copy(alpha = 0f)),
                startX = 0f, endX = textWidthPx
            )
        } else SolidColor(color)
    }

    Text(
        text = text, maxLines = 1, softWrap = false, overflow = TextOverflow.Clip,
        style = TextStyle(brush = brush, fontSize = fontSize,
            fontWeight = fontWeight, lineHeight = 11.sp),
        onTextLayout = { result ->
            if (result.lineCount > 0) {
                val w = result.getLineRight(0) - result.getLineLeft(0)
                if (abs(w - textWidthPx) > 1f) textWidthPx = w
            }
        },
        modifier = modifier
    )
}

/**
 * 篩選模式專用：只顯示棒形圖，唔要標題／金額。
 * 全部結果一頁顯示晒（唔橫向滑動），棒可以好密。
 */
// 篩選頁飲食類別：每個項目出現次數 pie 圖（次數多至順時針，頭 7 項 + 其他）
@Composable
fun FoodCountPieChart(
    records: List<Record>,
    modifier: Modifier = Modifier,
    onVerticalDrag: (Float) -> Unit = {},
    onVerticalFling: (Float) -> Unit = {}
) {
    val slices = remember(records) {
        val counts = records.groupingBy { it.note.ifBlank { "未命名" } }.eachCount()
        val sorted = counts.entries.sortedByDescending { it.value }
        val top = sorted.take(7).map { it.key to it.value }
        val rest = sorted.drop(7).sumOf { it.value }
        if (rest > 0) top + ("其他" to rest) else top
    }
    if (slices.isEmpty()) return
    val total = slices.sumOf { it.second }
    val palette = listOf(
        Color(0xFFF97316), Color(0xFF14B8A6), Color(0xFF6366F1), Color(0xFFEC4899),
        Color(0xFFF59E0B), Color(0xFF22C55E), Color(0xFF06B6D4), Color(0xFF94A3B8)
    )

    val latestOnVerticalDrag by rememberUpdatedState(onVerticalDrag)
    val latestOnVerticalFling by rememberUpdatedState(onVerticalFling)
    Row(
        modifier = modifier
            .padding(vertical = 4.dp)
            .pointerInput(Unit) {
                // 快速滑動要有慣性：記低速度，放手交畀列表 fling，唔好滑幾多滾幾多
                val velocityTracker = androidx.compose.ui.input.pointer.util.VelocityTracker()
                detectVerticalDragGestures(
                    onDragStart = { velocityTracker.resetTracking() },
                    onDragEnd = {
                        val velocityY = velocityTracker.calculateVelocity().y
                        if (kotlin.math.abs(velocityY) > 300f) latestOnVerticalFling(velocityY)
                    },
                    onDragCancel = { }
                ) { change, dragAmount ->
                    change.consume()
                    velocityTracker.addPosition(change.uptimeMillis, change.position)
                    latestOnVerticalDrag(dragAmount)
                }
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(150.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                var startAngle = -90f
                slices.forEachIndexed { i, (_, count) ->
                    val sweep = count.toFloat() / total * 360f
                    drawArc(
                        color = palette[i % palette.size],
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true
                    )
                    startAngle += sweep
                }
                // 中心挖空做 donut，留位顯示總次數
                drawCircle(color = SURFACE_CARD, radius = size.minDimension * 0.30f)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$total",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TEXT_PRIMARY
                )
                Text(text = "次", fontSize = 11.sp, color = TEXT_SECONDARY)
            }
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            slices.forEachIndexed { i, (name, count) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(9.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(palette[i % palette.size])
                    )
                    Spacer(Modifier.width(7.dp))
                    Text(
                        text = name,
                        fontSize = 13.sp,
                        color = TEXT_PRIMARY,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "${count}次 · ${String.format(Locale.US, "%.0f", count * 100.0 / total)}%",
                        fontSize = 12.sp,
                        color = TEXT_SECONDARY
                    )
                }
            }
        }
    }
}

@Composable
fun FilterResultsBarChart(
    records: List<Record>,
    modifier: Modifier = Modifier,
    onVerticalDrag: (Float) -> Unit = {},
    onVerticalFling: (Float) -> Unit = {}
) {
    if (records.isEmpty()) return

    // 最新日期在左，舊日期在右
    val ordered = remember(records) {
        records.sortedByDescending { it.timestamp }
    }
    val maxAmount = remember(ordered) {
        ordered.maxOf { it.amount }.coerceAtLeast(0.0001)
    }
    val count = ordered.size
    // 篩選頁棒形圖略矮
    val chartBarAreaHeight = 36.dp

    val latestOnVerticalDrag by rememberUpdatedState(onVerticalDrag)
    val latestOnVerticalFling by rememberUpdatedState(onVerticalFling)
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(chartBarAreaHeight)
            .pointerInput(Unit) {
                val velocityTracker = androidx.compose.ui.input.pointer.util.VelocityTracker()
                detectVerticalDragGestures(
                    onDragStart = { velocityTracker.resetTracking() },
                    onDragEnd = {
                        val velocityY = velocityTracker.calculateVelocity().y
                        if (kotlin.math.abs(velocityY) > 300f) latestOnVerticalFling(velocityY)
                    },
                    onDragCancel = { }
                ) { change, dragAmount ->
                    change.consume()
                    velocityTracker.addPosition(change.uptimeMillis, change.position)
                    latestOnVerticalDrag(dragAmount)
                }
            }
    ) {
        val availablePx = constraints.maxWidth.toFloat()
        // 棒之間留極少空隙；再密都要一頁顯示晒
        val gapPx = if (count <= 1) 0f else 1f
        val barPx = if (count <= 1) {
            availablePx
        } else {
            ((availablePx - gapPx * (count - 1)) / count).coerceAtLeast(1f)
        }

        Canvas(Modifier.fillMaxSize()) {
            ordered.forEachIndexed { i, r ->
                val ratio = (r.amount / maxAmount).toFloat().coerceIn(0.06f, 1f)
                val h = (ratio * size.height).coerceAtLeast(2f)
                val x = i * (barPx + gapPx)
                val y = size.height - h
                val isIncome = r.category == INCOME_CATEGORY
                val style = CATEGORY_STYLES[r.category]
                val fillColor = (style?.fgColor ?: if (isIncome) COLOR_INCOME else COLOR_EXPENSE)
                // 頂部輕微圓角（唔好太圓），底部直邊貼底
                val color = fillColor.copy(alpha = 0.9f)
                val r = minOf(barPx / 2f, h) * 0.45f // 圓角半徑收細，個頂平啲
                if (r <= 0.5f) {
                    // 太矮／太窄就畫直棒
                    drawRect(
                        color = color,
                        topLeft = Offset(x, y),
                        size = androidx.compose.ui.geometry.Size(barPx, h)
                    )
                } else {
                    val path = Path().apply {
                        // 左下 → 左上圓頂起點 → 半圓拱頂 → 右上 → 右下 → 封閉
                        moveTo(x, y + h)
                        lineTo(x, y + r)
                        // 半圓頂：由左到右，控制點向上拱
                        cubicTo(
                            x, y,                    // 左控制點（頂）
                            x + barPx, y,            // 右控制點（頂）
                            x + barPx, y + r         // 右端
                        )
                        lineTo(x + barPx, y + h)
                        close()
                    }
                    drawPath(path = path, color = color)
                }
            }
        }
    }
}

@Composable
fun MiniHistogram(
    values: List<Double>, color: Color, modifier: Modifier = Modifier,
) {
    if (values.isEmpty()) { Spacer(modifier); return }
    val maxValue = remember(values) { values.maxOrNull() ?: 0.0 }
    if (maxValue <= 0.0) { Spacer(modifier); return }
    Canvas(modifier) {
        val count = values.size
        val gapRatio = 0.35f
        val totalWidth = size.width
        val barWidth = if (count == 1) totalWidth
                       else totalWidth / (count + (count - 1) * gapRatio)
        val gap = if (count == 1) 0f else barWidth * gapRatio
        values.forEachIndexed { i, v ->
            val ratio = (v / maxValue).toFloat().coerceIn(0f, 1f)
            val h = (ratio * size.height).coerceAtLeast(1.5f)
            val x = i * (barWidth + gap)
            val y = size.height - h
            drawRect(color = color, topLeft = Offset(x, y),
                size = androidx.compose.ui.geometry.Size(barWidth, h))
        }
    }
}

@Composable
fun CompareValueCell(
    amount: Double,
    isIncome: Boolean,
    pct: Double?,
    animateValues: Boolean = false,
    modifier: Modifier = Modifier,
    fontSize: androidx.compose.ui.unit.TextUnit = 15.sp,
    pctFraction: Float = 1f
) {
    val amtDisplay = remember(amount, isIncome) {
        val formattedAmt = formatAmountNoDecimal(abs(amount))
        if (isIncome) formattedAmt else "($formattedAmt)"
    }
    val amtColor = if (isIncome) COLOR_INCOME else COLOR_EXPENSE

    val pctText: String? = remember(pct) {
        when {
            pct == null -> null
            pct > 999.0 -> ">1K%"
            else -> String.format(Locale.US, "%.0f%%", pct)
        }
    }

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
            RollingNumber(
                text = amtDisplay,
                color = amtColor,
                fontSize = fontSize,
                fontWeight = FontWeight.ExtraBold,
                animateChanges = animateValues
            )
        }
        // 百分比欄位固定佔位：隱藏百分比時金額唔好向右填入呢個空位，
        // 否則金額會同下面餘額行錯位。
        Spacer(Modifier.width(4.dp))
        Box(Modifier.width(38.dp), contentAlignment = Alignment.CenterEnd) {
            if (pctText != null && pctFraction > 0.01f) {
                Text(pctText, fontSize = 11.sp, color = TEXT_SECONDARY.copy(alpha = pctFraction),
                    fontWeight = FontWeight.Medium, textAlign = TextAlign.End, maxLines = 1)
            }
        }
    }
}

// 73.22 比較頁開關：開=收入+百分比+餘額；關=隱藏收入+百分比，底行改總支出
@Composable
fun PctBalanceToggle(selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) BRAND_PRIMARY else SURFACE_CARD,
        border = if (selected) null else BorderStroke(0.5.dp, DIVIDER_COLOR),
        modifier = modifier
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                if (selected) Icons.Default.Visibility else Icons.Default.VisibilityOff, // ★ 73.34 眼睛代表顯示／隱藏收入
                contentDescription = if (selected) "隱藏收入同百分比，底行顯示總支出" else "顯示收入、百分比同餘額",
                tint = if (selected) Color(0xFFFDFDFD) else TEXT_SECONDARY,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CompareContent(
    isActive: Boolean = true,
    compareUi: CompareUiState,
    selectedMonthA: String,
    onMonthAChange: (String) -> Unit,
    selectedMonthB: String,
    onMonthBChange: (String) -> Unit,
    viewYear: Int = 0,
    availableYears: List<Int> = emptyList(),
    onYearChange: (Int) -> Unit = {},
    onAddClick: () -> Unit,
) {
    // 首次進入唔播動畫
    var animateValues by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(800)
        animateValues = true
    }

    val categoryMonthSum = compareUi.categoryMonthSum
    fun sumLocal(cat: String, month: String): Double =
        categoryMonthSum[cat]?.get(month) ?: 0.0

    val displayCategories = compareUi.displayCategories
    val incomeA = compareUi.incomeA
    val incomeB = compareUi.incomeB
    val balanceA = compareUi.balanceA
    val balanceB = compareUi.balanceB
    // ★ 73.71 年份選擇器：月份選單、迷你柱圖、全年模式都跟所選年份；
    // 歷史年份回傳 1–12 月，當前年份只到現時月份
    val currentYearNow = getTimestampMeta(System.currentTimeMillis()).year
    val effectiveViewYear = if (viewYear > 0) viewYear else currentYearNow
    // ★ 73.81 年份下拉只列實際有記錄年份。若目前瀏覽年已唔喺可選列表
    // （例如今年尚無記錄，或 A/B 所屬年份冇記錄），將月份網格收斂到最近一個
    // 有記錄年份。只改瀏覽年，唔會改寫已選 A/B 月份；列表空白時 YearDropdown 會隱藏。
    LaunchedEffect(availableYears, effectiveViewYear) {
        if (availableYears.isNotEmpty() && effectiveViewYear !in availableYears) {
            onYearChange(availableYears.first())
        }
    }
    val monthlyKeysThisYear = remember(effectiveViewYear) { monthKeysForYear(effectiveViewYear) }
    val histogramData = remember(categoryMonthSum, monthlyKeysThisYear) {
        EXPENSE_CATEGORIES.associateWith { cat ->
            monthlyKeysThisYear.map { key -> sumLocal(cat, key) }
        }
    }
    // 所選月份唔屬於目前瀏覽年份時（例如 A=舊年、B=今年），標籤要強制顯示年份，避免淨係見到「1月」
    val forceYearA = remember(selectedMonthA, effectiveViewYear) {
        selectedMonthA.substringBefore("-").toIntOrNull()?.let { it != effectiveViewYear } ?: false
    }
    val forceYearB = remember(selectedMonthB, effectiveViewYear) {
        selectedMonthB.substringBefore("-").toIntOrNull()?.let { it != effectiveViewYear } ?: false
    }
    // ★ 73.40 全年模式：任何月份有類別支出就show（例如旅遊只喺某月有），
    // 唔沿用兩月 displayCategories 隱藏嗰行；兩月模式照舊
    val yearCategories = compareUi.sortedCategories.filter { cat ->
        monthlyKeysThisYear.any { mk -> sumLocal(cat, mk) != 0.0 }
    }
    // false = 兩個月對比；true = 一次顯示全年各月欄
    var showAllMonths by rememberSaveable { mutableStateOf(false) }
    // 73.22：收入＋百分比跟 fraction 收放；底行常駐，餘額/總支出交叉淡入切換
    var showPctBalance by rememberSaveable { mutableStateOf(true) }
    val pctFraction by animateFloatAsState(
        targetValue = if (showPctBalance) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.88f, stiffness = 280f),
        label = "pctFraction"
    )
    // ★ 全年模式橫向滾動狀態要喺頁面切換之間保留，唔好放喺 AnimatedContent 入面。
    val hScroll = rememberScrollState()
    val densityCmp = LocalDensity.current
    val monthColW = 84.dp
    val monthColWpx = with(densityCmp) { monthColW.roundToPx() }
    var compareViewportPx by remember { mutableIntStateOf(0) }
    // 全年月份欄同雙月模式一樣用表格數字，每個 digit 固定闊度，唔會左右錯位。
    val compareNumberTextStyle = TextStyle(
        fontFeatureSettings = "tnum",
        platformStyle = PlatformTextStyle(includeFontPadding = false)
    )

    // ★ 變動行高亮控制（唔再鎖住數字動畫，金額一改即時滾動 + 移位）
    var previousSums: Map<String, Pair<Double, Double>> by remember { mutableStateOf(emptyMap()) }
    var highlightedCategories: Set<String> by remember { mutableStateOf(emptySet()) }

    LaunchedEffect(displayCategories, selectedMonthA, selectedMonthB, categoryMonthSum) {
        val newSums = displayCategories.associateWith { cat ->
            sumLocal(cat, selectedMonthA) to sumLocal(cat, selectedMonthB)
        }

        // ① 第一次入比較頁：記錄 baseline，唔 highlight
        if (previousSums.isEmpty()) {
            previousSums = newSums
            highlightedCategories = emptySet()
            return@LaunchedEffect
        }

        val changed = newSums.filter { (cat, pair) ->
            previousSums[cat] != pair
        }.keys

        previousSums = newSums
        if (changed.isEmpty()) {
            highlightedCategories = emptySet()
            return@LaunchedEffect
        }

        // ② 即刻顯示藍色 highlight，同時數字滾動 + 行平滑移動
        highlightedCategories = changed

        // ③ 停留 1.5 秒後淡出
        delay(1500)
        highlightedCategories = emptySet()
    }

    val isLandscapeCompare = rememberIsLandscapeWide()

    // ★ 無論係首次進入、轉頁後返來，定方向改變，只要比較頁處於 active，
    // 都等最新排版完成後滾返當前月份欄；唔好只靠月份列表當初嘅 effect。
    LaunchedEffect(
        isActive,
        showAllMonths,
        monthlyKeysThisYear,
        hScroll.maxValue,
        compareViewportPx,
        isLandscapeCompare
    ) {
        if (!isActive || !showAllMonths) return@LaunchedEffect
        if (monthlyKeysThisYear.isEmpty()) return@LaunchedEffect

        val nowMeta = getTimestampMeta(System.currentTimeMillis())
        // 瀏覽歷史年份時唔好自動滾到「現時月份」，保留用家自己嘅滾動位置
        if (effectiveViewYear != nowMeta.year) return@LaunchedEffect
        val monthIdx = monthlyKeysThisYear.indexOfFirst {
            it.substringAfter("-").toIntOrNull() == nowMeta.month
        }
        if (monthIdx < 0) return@LaunchedEffect

        androidx.compose.runtime.withFrameNanos { }
        androidx.compose.runtime.withFrameNanos { }

        val contentPx = monthlyKeysThisYear.size * monthColWpx
        val viewportPx = compareViewportPx.coerceAtLeast(monthColWpx)
        val reservedRightPadPx = with(densityCmp) { 12.dp.toPx() }
        val maxScroll = (contentPx - viewportPx).coerceAtLeast(0)
        if (maxScroll <= 0) return@LaunchedEffect

        // 最後一個月份唔好滾到貼邊：預留右邊 padding，避免括號頂住表格邊框。
        val target = ((monthIdx + 1) * monthColWpx - viewportPx - reservedRightPadPx)
            .coerceIn(0f, (maxScroll - reservedRightPadPx).coerceAtLeast(0f))
        if (kotlin.math.abs(hScroll.value - target) <= 2) return@LaunchedEffect

        hScroll.animateScrollTo(
            value = target.toInt(),
            animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing)
        )
    }
    Box(Modifier.fillMaxSize().background(SURFACE_BG)) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                // ★ 73.13 橫屏比較頁：導航喺右欄，唔再預留底欄+FAB 高度，
                // 表格用盡橫屏高度；直屏原樣
                .padding(
                    top = 8.dp,
                    bottom = if (isLandscapeCompare) 12.dp
                    else NAV_HEIGHT + NAV_BOTTOM_PADDING + 80.dp
                )
        ) {
            // ★ 直屏頁頂置中 Toggle；橫屏搬去右邊直欄，唔嘥頂部高度
            if (!isLandscapeCompare) Box(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                // ★ 73.71 左上角年份選擇器（截圖紅圈位），可睇往年月份
                YearDropdown(
                    value = effectiveViewYear,
                    years = availableYears,
                    onChange = onYearChange,
                    modifier = Modifier.align(Alignment.CenterStart)
                )
                // Liquid Glass Toggle（同導航欄藥丸同一套）：折射、擠壓膨脹、
                // 高光跟手指、放手彈返，冇 ripple 水波變色
                CompareModeButton(showAllMonths, { showAllMonths = !showAllMonths }, Modifier.size(width = 64.dp, height = 44.dp))
                // 右上角空位：收入＋百分比＋餘額開關
                PctBalanceToggle(
                    selected = showPctBalance,
                    onClick = { showPctBalance = !showPctBalance },
                    modifier = Modifier.align(Alignment.CenterEnd).size(44.dp)
                )
            }

            Row(Modifier.fillMaxWidth().weight(1f)) {
            Surface(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(16.dp),
                color = SURFACE_CARD,
                border = BorderStroke(0.5.dp, DIVIDER_COLOR)
            ) {
                AnimatedContent(
                    targetState = showAllMonths,
                    modifier = Modifier.fillMaxSize(),
                    transitionSpec = {
                        // ★ 73.54 雙月／全年改用淡入淡出重疊過渡：唔再橫向擴縮成兩塊界面，
                        // 常見類別行喺 fade 期間保留原有位置，減少重新排版割裂感。
                        fadeIn(tween(260)) togetherWith fadeOut(tween(180))
                    },
                    label = "compareMode"
                ) { allMonthsMode ->
                    if (!allMonthsMode) {
                        // ===== 兩個月對比 =====
                        Column(Modifier.fillMaxSize()) {
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .background(SURFACE_CARD)
                                    .padding(horizontal = 10.dp, vertical = if (isLandscapeCompare) 4.dp else 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 橫屏沒有頂部 toggle 列，年份選擇器放月份表頭最前；直屏已在頂部列
                                if (isLandscapeCompare) {
                                    YearDropdown(
                                        value = effectiveViewYear,
                                        years = availableYears,
                                        onChange = onYearChange
                                    )
                                    Spacer(Modifier.width(8.dp))
                                }
                                Text(
                                    "類別",
                                    Modifier.weight(1.0f),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = TEXT_SECONDARY
                                )
                                Spacer(Modifier.weight(0.65f))
                                Row(
                                    Modifier.weight(1.55f),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    MonthDropdown(
                                        value = selectedMonthA,
                                        months = monthlyKeysThisYear,
                                        onChange = { onMonthAChange(it) },
                                        forceShowYear = forceYearA
                                    )
                                }
                                Spacer(Modifier.width(6.dp))
                                Row(
                                    Modifier.weight(1.55f),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    MonthDropdown(
                                        value = selectedMonthB,
                                        months = monthlyKeysThisYear,
                                        onChange = { onMonthBChange(it) },
                                        forceShowYear = forceYearB
                                    )
                                }
                            }
                            HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)
                            Box(Modifier.weight(1f).fillMaxWidth()) {
                                if (displayCategories.isEmpty()) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text("此兩月份皆無紀錄", color = TEXT_SECONDARY, fontSize = 15.sp)
                                    }
                                } else {
                                    BoxWithConstraints(Modifier.fillMaxSize()) {
                                        val rowCount = displayCategories.size
                                        val dividerThickness = 0.5.dp
                                        val totalDividerHeight =
                                            dividerThickness * (rowCount - 1).coerceAtLeast(0)
                                        // 73.19 收入行跟開關收放：有效行數隨 fraction 變，
                                        // 其他行高度順住流暢重分，唔跳
                                        val hasIncomeRow = INCOME_CATEGORY in displayCategories
                                        val effectiveRowCount =
                                            (rowCount - if (hasIncomeRow) (1f - pctFraction) else 0f).coerceAtLeast(1f)
                                        val rowHeight =
                                            ((maxHeight - totalDividerHeight) / effectiveRowCount).coerceAtLeast(if (isLandscapeCompare) 22.dp else 44.dp)
                                        LazyColumn(Modifier.fillMaxSize(), userScrollEnabled = false) {
                                            itemsIndexed(displayCategories, key = { _, c -> c }) { idx, cat ->
                                                val amtA = sumLocal(cat, selectedMonthA)
                                                val amtB = sumLocal(cat, selectedMonthB)
                                                val style = CATEGORY_STYLES[cat]
                                                val isIncome = cat == INCOME_CATEGORY
                                                val pctA = if (incomeA > 0.0 && !isIncome && amtA > 0.0) amtA / incomeA * 100.0 else null
                                                val pctB = if (incomeB > 0.0 && !isIncome && amtB > 0.0) amtB / incomeB * 100.0 else null
                                                val isHighlighted = cat in highlightedCategories
                                                val highlightBg by animateColorAsState(
                                                    if (isHighlighted) Color(0xFFDBEAFE) else SURFACE_CARD,
                                                    tween(600, easing = FastOutSlowInEasing),
                                                    label = "hl_$cat"
                                                )
                                                Column(
                                                    Modifier
                                                        .fillMaxWidth()
                                                        .then(
                                                            if (isIncome) Modifier
                                                                .height(rowHeight * pctFraction)
                                                                .clip(RoundedCornerShape(10.dp))
                                                                .alpha(pctFraction)
                                                            else Modifier
                                                        )
                                                        .animateItem(
                                                            fadeInSpec = tween(250),
                                                            fadeOutSpec = tween(200),
                                                            placementSpec = spring(
                                                                dampingRatio = 0.85f,
                                                                stiffness = 300f
                                                            )
                                                        )
                                                ) {
                                                    Row(
                                                        Modifier
                                                            .fillMaxWidth()
                                                            .height(rowHeight)
                                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                                            .clip(RoundedCornerShape(10.dp))
                                                            .background(highlightBg)
                                                            .padding(horizontal = 4.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                                                            if (style != null) {
                                                                Box(
                                                                    Modifier.size(if (rowHeight < 36.dp) 20.dp else 26.dp).clip(RoundedCornerShape(7.dp)).background(style.bgColor),
                                                                    contentAlignment = Alignment.Center
                                                                ) {
                                                                    Icon(style.icon, null, tint = style.fgColor, modifier = Modifier.size(if (rowHeight < 36.dp) 12.dp else 15.dp))
                                                                }
                                                                Spacer(Modifier.width(7.dp))
                                                            }
                                                            Text(cat, fontSize = if (rowHeight < 36.dp) 13.sp else 15.sp, color = TEXT_PRIMARY, fontWeight = if (isIncome) FontWeight.Bold else FontWeight.Medium)
                                                        }
                                                        Box(Modifier.weight(0.65f).fillMaxHeight().padding(start = 12.dp, end = 16.dp), contentAlignment = Alignment.Center) {
                                                            if (!isIncome) {
                                                                MiniHistogram(
                                                                    values = histogramData[cat].orEmpty(),
                                                                    color = style?.fgColor ?: TEXT_TERTIARY,
                                                                    modifier = Modifier.fillMaxWidth().height((rowHeight - 16.dp).coerceAtLeast(20.dp))
                                                                )
                                                            }
                                                        }
                                                        CompareValueCell(amtA, isIncome, pctA, animateValues, Modifier.weight(1.55f), if (rowHeight < 36.dp) 13.sp else 15.sp, pctFraction)
                                                        Spacer(Modifier.width(6.dp))
                                                        CompareValueCell(amtB, isIncome, pctB, animateValues, Modifier.weight(1.55f), if (rowHeight < 36.dp) 13.sp else 15.sp, pctFraction)
                                                    }
                                                    if (idx < displayCategories.lastIndex) {
                                                        HorizontalDivider(Modifier.padding(horizontal = 10.dp), color = DIVIDER_COLOR, thickness = dividerThickness)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // 73.22 底行常駐唔再成行隱藏：開關開=餘額，關=總支出
                            // （上便所有支出類別加埋）；標籤同數值交叉淡入，行高不變唔跳
                            Column {
                            HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)
                            Row(
                                Modifier.fillMaxWidth().background(SURFACE_CARD).padding(horizontal = 10.dp, vertical = if (isLandscapeCompare) 6.dp else 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // ★ 底行用同上面類別行同款 icon 空位；文字顏色跟一般類別文字
                                Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                                    val bottomIconTint = if (showPctBalance) {
                                        if (balanceA >= 0.0 && balanceB >= 0.0) COLOR_INCOME else COLOR_EXPENSE
                                    } else COLOR_EXPENSE
                                    Box(
                                        Modifier.size(26.dp)
                                            .clip(RoundedCornerShape(7.dp))
                                            .background(bottomIconTint.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Default.AccountBalanceWallet,
                                            null,
                                            tint = bottomIconTint,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                    Spacer(Modifier.width(7.dp))
                                    AnimatedContent(
                                        targetState = showPctBalance,
                                        transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                        label = "bottomLabel"
                                    ) { showBal ->
                                        Text(if (showBal) "餘額" else "總支出", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TEXT_PRIMARY, maxLines = 1)
                                    }
                                }
                                Spacer(Modifier.weight(0.65f))
                                val totalExpA = displayCategories.filter { it != INCOME_CATEGORY }.sumOf { sumLocal(it, selectedMonthA) }
                                val totalExpB = displayCategories.filter { it != INCOME_CATEGORY }.sumOf { sumLocal(it, selectedMonthB) }
                                AnimatedContent(
                                    targetState = showPctBalance,
                                    modifier = Modifier.weight(1.55f),
                                    transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                    label = "bottomValA"
                                ) { showBal ->
                                    if (showBal) CompareValueCell(balanceA, balanceA >= 0, null, animateValues)
                                    else CompareValueCell(totalExpA, false, null, animateValues)
                                }
                                Spacer(Modifier.width(6.dp))
                                AnimatedContent(
                                    targetState = showPctBalance,
                                    modifier = Modifier.weight(1.55f),
                                    transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                    label = "bottomValB"
                                ) { showBal ->
                                    if (showBal) CompareValueCell(balanceB, balanceB >= 0, null, animateValues)
                                    else CompareValueCell(totalExpB, false, null, animateValues)
                                }
                            }
                            }
                        }
                    } else {
                        // ===== 全年：一次顯示所有月份欄 =====
                        val catColW = 88.dp
                        Column(Modifier.fillMaxSize()) {
                            // Header
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .background(SURFACE_CARD)
                                    .padding(vertical = if (isLandscapeCompare) 4.dp else 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 橫屏全年模式：頂部無 toggle 列，年份選擇器放表頭；直屏已在頂部列
                                if (isLandscapeCompare) {
                                    YearDropdown(
                                        value = effectiveViewYear,
                                        years = availableYears,
                                        onChange = onYearChange
                                    )
                                    Spacer(Modifier.width(8.dp))
                                }
                                Text(
                                    "類別",
                                    Modifier.width(catColW).padding(start = 10.dp),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = TEXT_SECONDARY
                                )
                                Row(
                                    Modifier
                                        .weight(1f)
                                        .onGloballyPositioned { compareViewportPx = it.size.width }
                                        .horizontalScroll(hScroll)
                                        .padding(end = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    monthlyKeysThisYear.forEach { mk ->
                                        Text(
                                            text = mk.substringAfter("-").toIntOrNull()?.toString()?.plus("月") ?: mk,
                                            modifier = Modifier.width(monthColW),
                                            textAlign = TextAlign.End,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = BRAND_PRIMARY
                                        )
                                    }
                                }
                            }
                            HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)
                            Box(Modifier.weight(1f).fillMaxWidth()) {
                                if (yearCategories.isEmpty()) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text("今年暫無紀錄", color = TEXT_SECONDARY, fontSize = 15.sp)
                                    }
                                } else {
                                    BoxWithConstraints(Modifier.fillMaxSize()) {
                                        val rowCount = yearCategories.size
                                        val dividerThickness = 0.5.dp
                                        // 73.19 全年收入行一樣跟開關收放，行高流暢重分
                                        val hasIncomeRow = INCOME_CATEGORY in yearCategories
                                        val effectiveRowCount =
                                            (rowCount - if (hasIncomeRow) (1f - pctFraction) else 0f).coerceAtLeast(1f)
                                        val rowHeight =
                                            ((maxHeight - dividerThickness * (rowCount - 1).coerceAtLeast(0)) / effectiveRowCount)
                                                .coerceAtLeast(if (isLandscapeCompare) 22.dp else 40.dp)
                                        LazyColumn(Modifier.fillMaxSize(), userScrollEnabled = false) {
                                            itemsIndexed(yearCategories, key = { _, c -> "y_$c" }) { idx, cat ->
                                                val style = CATEGORY_STYLES[cat]
                                                val isIncome = cat == INCOME_CATEGORY
                                                Column(
                                                    Modifier
                                                        .fillMaxWidth()
                                                        .then(
                                                            if (isIncome) Modifier
                                                                .height(rowHeight * pctFraction)
                                                                .clip(RoundedCornerShape(10.dp))
                                                                .alpha(pctFraction)
                                                            else Modifier
                                                        )
                                                        .animateItem(
                                                            fadeInSpec = tween(250),
                                                            fadeOutSpec = tween(200),
                                                            placementSpec = spring(
                                                                dampingRatio = 0.85f,
                                                                stiffness = 300f
                                                            )
                                                        )
                                                ) {
                                                    Row(
                                                        Modifier
                                                            .fillMaxWidth()
                                                            .height(rowHeight)
                                                            .padding(vertical = 1.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Row(
                                                            Modifier.width(catColW).padding(start = 10.dp),
                                                            verticalAlignment = Alignment.CenterVertically
                                                        ) {
                                                            if (style != null) {
                                                                Box(
                                                                    Modifier.size(22.dp).clip(RoundedCornerShape(6.dp)).background(style.bgColor),
                                                                    contentAlignment = Alignment.Center
                                                                ) {
                                                                    Icon(style.icon, null, tint = style.fgColor, modifier = Modifier.size(13.dp))
                                                                }
                                                                Spacer(Modifier.width(5.dp))
                                                            }
                                                            Text(
                                                                cat,
                                                                fontSize = 12.sp,
                                                                color = TEXT_PRIMARY,
                                                                fontWeight = if (isIncome) FontWeight.Bold else FontWeight.Medium,
                                                                maxLines = 1,
                                                                overflow = TextOverflow.Ellipsis
                                                            )
                                                        }
                                                        Row(
                                                            Modifier
                                                                .weight(1f)
                                                                .onGloballyPositioned { compareViewportPx = it.size.width }
                                                                .horizontalScroll(hScroll)
                                                                .padding(end = 12.dp),
                                                            verticalAlignment = Alignment.CenterVertically
                                                        ) {
                                                            monthlyKeysThisYear.forEach { mk ->
                                                                val amt = sumLocal(cat, mk)
                                                                val amtText = when {
                                                                    amt == 0.0 -> "—"
                                                                    isIncome -> formatAmountNoDecimal(amt)
                                                                    else -> "(${formatAmountNoDecimal(amt)})"
                                                                }
                                                                Text(
                                                                    text = amtText,
                                                                    modifier = Modifier.width(monthColW),
                                                                    style = compareNumberTextStyle,
                                                                    textAlign = TextAlign.End,
                                                                    fontSize = 14.sp,
                                                                    fontWeight = FontWeight.Bold,
                                                                    color = when {
                                                                        amt == 0.0 -> TEXT_TERTIARY
                                                                        isIncome -> COLOR_INCOME
                                                                        else -> COLOR_EXPENSE
                                                                    },
                                                                    maxLines = 1
                                                                )
                                                            }
                                                        }
                                                    }
                                                    if (idx < yearCategories.lastIndex) {
                                                        HorizontalDivider(
                                                            Modifier.padding(start = 10.dp),
                                                            color = DIVIDER_COLOR,
                                                            thickness = dividerThickness
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // 73.22 全年底行常駐：開關開=餘額，關=總支出，交叉淡入唔跳
                            Column {
                            HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)
                            // 全年餘額/總支出列
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .background(SURFACE_CARD)
                                    .padding(vertical = if (isLandscapeCompare) 6.dp else 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // ★ 全年底行用同上面類別行同款 icon 空位；文字顏色跟一般類別文字
                                Row(
                                    Modifier.width(catColW).padding(start = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val yearBottomIconTint = if (showPctBalance) {
                                        if (balanceA >= 0.0 && balanceB >= 0.0) COLOR_INCOME else COLOR_EXPENSE
                                    } else COLOR_EXPENSE
                                    Box(
                                        Modifier.size(22.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(yearBottomIconTint.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Default.AccountBalanceWallet,
                                            null,
                                            tint = yearBottomIconTint,
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                    Spacer(Modifier.width(5.dp))
                                    AnimatedContent(
                                        targetState = showPctBalance,
                                        transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                        label = "yearBottomLabel"
                                    ) { showBal ->
                                        Text(
                                            if (showBal) "餘額" else "總支出",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = TEXT_PRIMARY,
                                            maxLines = 1
                                        )
                                    }
                                }
                                Row(
                                    Modifier
                                        .weight(1f)
                                        .onGloballyPositioned { compareViewportPx = it.size.width }
                                        .horizontalScroll(hScroll)
                                        .padding(end = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    monthlyKeysThisYear.forEach { mk ->
                                        val inc = sumLocal(INCOME_CATEGORY, mk)
                                        val exp = yearCategories
                                            .filter { it != INCOME_CATEGORY }
                                            .sumOf { sumLocal(it, mk) }
                                        val bal = inc - exp
                                        AnimatedContent(
                                            targetState = showPctBalance,
                                            modifier = Modifier.width(monthColW),
                                            transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                            label = "yearBottomVal_$mk"
                                        ) { showBal ->
                                            val (txt, col) = if (showBal) {
                                                (when {
                                                    bal == 0.0 && inc == 0.0 -> "—"
                                                    bal >= 0 -> formatAmountNoDecimal(bal)
                                                    else -> "(${formatAmountNoDecimal(abs(bal))})"
                                                }) to (when {
                                                    bal > 0 -> COLOR_INCOME
                                                    bal < 0 -> COLOR_EXPENSE
                                                    else -> TEXT_TERTIARY
                                                })
                                            } else {
                                                // 總支出 = 上便所有支出類別加埋
                                                (if (exp == 0.0) "—" else "(${formatAmountNoDecimal(exp)})") to
                                                    (if (exp == 0.0) TEXT_TERTIARY else COLOR_EXPENSE)
                                            }
                                            Text(
                                                text = txt,
                                                modifier = Modifier.fillMaxWidth(),
                                                style = compareNumberTextStyle,
                                                textAlign = TextAlign.End,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = col,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }
                            }
                        }
                    }
                }
            }
            if (isLandscapeCompare) {
                // 右邊一欄：直向 Toggle 在上，下便留位畀全局 FAB
                // （FAB 喺內容右下、導航欄左邊，啱啱落呢欄，唔疊表格）
                Column(
                    Modifier.width(72.dp).fillMaxHeight().padding(start = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CompareModeButton(showAllMonths, { showAllMonths = !showAllMonths },
                        Modifier.fillMaxWidth().height(44.dp))
                    Spacer(Modifier.height(8.dp))
                    // 橫屏右欄：收入＋百分比＋餘額開關，跟上面兩個掣同欄
                    PctBalanceToggle(
                        selected = showPctBalance,
                        onClick = { showPctBalance = !showPctBalance },
                        modifier = Modifier.fillMaxWidth().height(44.dp)
                    )
                    Spacer(Modifier.weight(1f))
                }
            }
            }
        }

        // ★ 73.17 頁內 FAB 完全拎走：只留全局一粒，唔再雙重假印
    }
}


// ★ 73.36 比較模式圖標（自畫，Material 線條風）：近兩月=兩長方形並排；全年=12正方形4x3
@Composable
private fun CompareModeIcon(allMonths: Boolean, color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier.size(28.dp)) {
        val stroke = 2.dp.toPx()
        val r = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx())
        if (!allMonths) {
            val w = 9.dp.toPx(); val h = 16.dp.toPx(); val gap = 3.dp.toPx()
            val x0 = (size.width - w * 2 - gap) / 2f; val y0 = (size.height - h) / 2f
            drawRoundRect(color, androidx.compose.ui.geometry.Offset(x0, y0),
                androidx.compose.ui.geometry.Size(w, h), r,
                style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            drawRoundRect(color, androidx.compose.ui.geometry.Offset(x0 + w + gap, y0),
                androidx.compose.ui.geometry.Size(w, h), r,
                style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
        } else {
            val cell = 5.dp.toPx(); val gap = 2.dp.toPx()
            val x0 = (size.width - cell * 4 - gap * 3) / 2f
            val y0 = (size.height - cell * 3 - gap * 2) / 2f
            for (row in 0 until 3) for (col in 0 until 4) {
                drawRoundRect(color,
                    androidx.compose.ui.geometry.Offset(x0 + col * (cell + gap), y0 + row * (cell + gap)),
                    androidx.compose.ui.geometry.Size(cell, cell), r,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            }
        }
    }
}
@Composable
private fun CompareModeButton(allMonths: Boolean, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    Surface(onClick = onToggle, shape = RoundedCornerShape(14.dp), color = SURFACE_CARD,
        border = BorderStroke(0.5.dp, DIVIDER_COLOR), modifier = modifier) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            CompareModeIcon(allMonths, BRAND_PRIMARY)
        }
    }
}

@Composable
fun MonthDropdown(value: String, months: List<String>, onChange: (String) -> Unit,
                  modifier: Modifier = Modifier, forceShowYear: Boolean = false) {
    var expanded by remember { mutableStateOf(false) }
    val labelText = remember(value, forceShowYear) { formatMonthLabel(value, alwaysShowYear = forceShowYear) }
    Box(modifier) {
        Surface(onClick = { expanded = true }, shape = RoundedCornerShape(10.dp),
            color = SURFACE_CARD) {
            Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(labelText, fontSize = 14.sp,
                    fontWeight = FontWeight.Bold, color = BRAND_PRIMARY)
                Spacer(Modifier.width(3.dp))
                Icon(Icons.Default.ArrowDropDown, "選擇月份",
                    tint = BRAND_PRIMARY, modifier = Modifier.size(18.dp))
            }
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            shape = RoundedCornerShape(14.dp),
            containerColor = SURFACE_CARD
        ) {
            months.forEach { m ->
                DropdownMenuItem(
                    text = { Text(formatMonthLabel(m), fontSize = 15.sp) },
                    onClick = { onChange(m); expanded = false }
                )
            }
        }
    }
}

// ★ 73.71 比較頁年份選擇器：風格同 MonthDropdown 一致，用嚟瀏覽非當前年份
@Composable
fun YearDropdown(value: Int, years: List<Int>, onChange: (Int) -> Unit,
                 modifier: Modifier = Modifier) {
    if (years.isEmpty()) return
    var expanded by remember { mutableStateOf(false) }
    Box(modifier) {
        Surface(onClick = { expanded = true }, shape = RoundedCornerShape(10.dp),
            color = SURFACE_CARD) {
            Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("${value}年", fontSize = 14.sp,
                    fontWeight = FontWeight.Bold, color = BRAND_PRIMARY)
                Spacer(Modifier.width(3.dp))
                Icon(Icons.Default.ArrowDropDown, "選擇年份",
                    tint = BRAND_PRIMARY, modifier = Modifier.size(18.dp))
            }
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            shape = RoundedCornerShape(14.dp),
            containerColor = SURFACE_CARD
        ) {
            years.forEach { y ->
                DropdownMenuItem(
                    text = { Text("${y}年", fontSize = 15.sp) },
                    onClick = { onChange(y); expanded = false }
                )
            }
        }
    }
}
// =========================================================
//  ★ PivotContent（資料透視表頁面）
// =========================================================
@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun PivotContent(
    isActive: Boolean = true,
    pivotUi: PivotUiState,
    onYearChange: (Int) -> Unit,
    onAddClick: () -> Unit,
) {
    val hState = rememberScrollState()
    val listState = rememberLazyListState()
    val pivotConfiguration = LocalConfiguration.current
    val pivotOrientation = pivotConfiguration.orientation
    val pivotScreenWidthDp = pivotConfiguration.screenWidthDp
    val isLandscapePivot = rememberIsLandscapeWide()
    var tableViewportPx by remember { mutableIntStateOf(0) }

    // 🟢 1. 加入 isAtTop 判斷
    val isAtTop by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset < 20
        }
    }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val leftWidth = 148.dp
    val colWidth = 72.dp
    val headerHeight = 42.dp
    val rowHeight = 38.dp
    val stickyHeight = 40.dp
    val colWidthPx = remember(density, colWidth) { with(density) { colWidth.roundToPx() } }
    val stickyHeightPx = remember(density, stickyHeight) { with(density) { stickyHeight.roundToPx() } }
    val rowHeightPx = remember(density, rowHeight) { with(density) { rowHeight.roundToPx() } }
    val grandTotalHeightPx = remember(density) { with(density) { 48.dp.roundToPx() } }
    // 右邊「總計」統計欄；預設隱藏
    var showTotalColumn by rememberSaveable { mutableStateOf(false) }
    var scrollJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    var scrollToken by remember { mutableIntStateOf(0) }
    val listAlpha = remember { androidx.compose.animation.core.Animatable(1f) }

    val categoryHeaderIndex = remember(pivotUi.rows) {
        val map = LinkedHashMap<String, Int>()
        var idx = 0
        for (row in pivotUi.rows) {
            if (row.isCategory) map[row.category] = idx
            idx++
        }
        map
    }

    // 預先計好每行精準像素位置
    val rowLayoutMetrics = remember(pivotUi.rows, stickyHeightPx, rowHeightPx, grandTotalHeightPx) {
        val offsets = IntArray(pivotUi.rows.size + 1)
        var y = 0
        for (i in pivotUi.rows.indices) {
            offsets[i] = y
            y += if (pivotUi.rows[i].isCategory) stickyHeightPx else rowHeightPx
        }
        offsets[pivotUi.rows.size] = y
        offsets to (y + grandTotalHeightPx)
    }
    val rowOffsetsPx = rowLayoutMetrics.first
    val totalContentHeightPx = rowLayoutMetrics.second

    fun scrollToCategory(cat: String) {
        val index = categoryHeaderIndex[cat] ?: return
        val months = pivotUi.months
        val year = pivotUi.selectedYear
        scrollJob?.cancel()
        val token = ++scrollToken
        scrollJob = scope.launch {
            try {
                val vertical = launch {
                    val curIdx = listState.firstVisibleItemIndex.coerceIn(0, rowOffsetsPx.lastIndex)
                    val curY = rowOffsetsPx[curIdx] + listState.firstVisibleItemScrollOffset
                    val viewportH = listState.layoutInfo.viewportSize.height
                    val maxScrollY = if (viewportH > 0) {
                        (totalContentHeightPx - viewportH).coerceAtLeast(0)
                    } else {
                        totalContentHeightPx
                    }
                    val targetY = rowOffsetsPx[index].coerceIn(0, maxScrollY)
                    val totalDelta = targetY - curY
                    if (kotlin.math.abs(totalDelta) <= 2) return@launch

                    // 假滾動：遠過約 7 行就直接跳去目標隔離 5 行，只真滾最後嗰幾行
                    val glidePx = rowHeightPx * 5
                    val needJump = kotlin.math.abs(totalDelta) > (glidePx * 1.4f).roundToInt()

                    if (needJump) {
                        val jumpY = if (totalDelta > 0) {
                            (targetY - glidePx).coerceAtLeast(curY)
                        } else {
                            (targetY + glidePx).coerceAtMost(maxScrollY)
                        }
                        var jumpIdx = 0
                        for (i in rowOffsetsPx.indices) {
                            if (rowOffsetsPx[i] <= jumpY) jumpIdx = i else break
                        }
                        val jumpOffset = (jumpY - rowOffsetsPx[jumpIdx]).coerceAtLeast(0)

                        listAlpha.snapTo(0.2f)
                        listState.scrollToItem(jumpIdx, jumpOffset)
                        // 等 1 幀等目標附近幾行排版好，先開始滑入煞車，避免起手掉幀
                        androidx.compose.runtime.withFrameNanos { }

                        val landedIdx = listState.firstVisibleItemIndex.coerceIn(0, rowOffsetsPx.lastIndex)
                        val landedY = rowOffsetsPx[landedIdx] + listState.firstVisibleItemScrollOffset
                        val landedViewportH = listState.layoutInfo.viewportSize.height
                        val landedMaxY = if (landedViewportH > 0) {
                            (totalContentHeightPx - landedViewportH).coerceAtLeast(0)
                        } else {
                            totalContentHeightPx
                        }
                        val finalTargetY = rowOffsetsPx[index].coerceIn(0, landedMaxY)
                        val glideDelta = (finalTargetY - landedY).toFloat()

                        val fadeJob = launch {
                            listAlpha.animateTo(
                                targetValue = 1f,
                                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing)
                            )
                        }
                        if (kotlin.math.abs(glideDelta) > 1f) {
                            var prev = 0f
                            listState.scroll {
                                androidx.compose.animation.core.animate(
                                    initialValue = 0f,
                                    targetValue = glideDelta,
                                    animationSpec = tween(
                                        durationMillis = 320,
                                        // 純減速煞車曲線：一出現就已經高速滑緊再順住停定
                                        easing = androidx.compose.animation.core.CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
                                    )
                                ) { value, _ ->
                                    val step = value - prev
                                    prev = value
                                    scrollBy(step)
                                }
                            }
                        }
                        fadeJob.join()
                    } else {
                        val distanceDp = kotlin.math.abs(totalDelta) / density.density
                        val durationMs = (200f + distanceDp * 0.45f).roundToInt().coerceIn(220, 340)
                        var prev = 0f
                        listState.scroll {
                            androidx.compose.animation.core.animate(
                                initialValue = 0f,
                                targetValue = totalDelta.toFloat(),
                                animationSpec = tween(
                                    durationMillis = durationMs,
                                    easing = androidx.compose.animation.core.CubicBezierEasing(0.2f, 0f, 0f, 1f)
                                )
                            ) { value, _ ->
                                val step = value - prev
                                prev = value
                                scrollBy(step)
                            }
                        }
                    }
                }
                val nowMeta = getTimestampMeta(System.currentTimeMillis())
                if (year == nowMeta.year && months.isNotEmpty()) {
                    val monthKey = "$year-${pad2(nowMeta.month)}"
                    val monthIdx = months.indexOf(monthKey)
                    if (monthIdx >= 0) {
                        val target = (monthIdx * colWidthPx).coerceIn(0, hState.maxValue)
                        if (kotlin.math.abs(hState.value - target) > 2) {
                            launch {
                                hState.animateScrollTo(
                                    value = target,
                                    animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                                )
                            }
                        }
                    }
                }
                vertical.join()
            } finally {
                // 就算中途俾手指掃斷或連撳另一粒 chip，都保證唔會卡喺半透明
                kotlinx.coroutines.withContext(kotlinx.coroutines.NonCancellable) {
                    if (scrollToken == token && listAlpha.value < 1f) {
                        listAlpha.snapTo(1f)
                    }
                }
            }
        }
    }

    // ★ 73.49 每次入透視頁、轉方向或視窗闊度改變，都要重新橫碌到今個月欄。
    // Activity 已用 configChanges 處理轉屏，composition 同 hState 會保留；
    // 淨靠年份/月份做key唔會重跑，所以必須加入方向、螢幕闊度同實際 viewport 闊度。
    // 用最新量度到嘅 viewport 闊度計 target，避免轉屏後讀到舊嘅 maxValue。
    LaunchedEffect(
        isActive,
        pivotUi.selectedYear,
        pivotUi.months,
        colWidthPx,
        showTotalColumn,
        pivotOrientation,
        pivotScreenWidthDp,
        tableViewportPx
    ) {
        if (!isActive) return@LaunchedEffect
        val nowMeta = getTimestampMeta(System.currentTimeMillis())
        if (pivotUi.selectedYear != nowMeta.year) return@LaunchedEffect
        val months = pivotUi.months
        if (months.isEmpty()) return@LaunchedEffect
        val monthKey = "${pivotUi.selectedYear}-${pad2(nowMeta.month)}"
        val monthIdx = months.indexOf(monthKey)
        if (monthIdx < 0) return@LaunchedEffect
        // 等新方向排版完成；viewport 未量度到就等下一輪 layout 觸發再計。
        androidx.compose.runtime.withFrameNanos { }
        androidx.compose.runtime.withFrameNanos { }
        if (tableViewportPx <= 0) return@LaunchedEffect
        val contentPx = (months.size + if (showTotalColumn) 1 else 0) * colWidthPx
        val viewportPx = tableViewportPx.coerceAtLeast(colWidthPx)
        val maxScroll = (contentPx - viewportPx).coerceAtLeast(0)
        if (maxScroll <= 0) return@LaunchedEffect
        // 今個月欄完整貼右邊顯示：viewport闊 = 內容闊 - maxScroll
        val target = ((monthIdx + 1) * colWidthPx - viewportPx).coerceIn(0, maxScroll)
        if (kotlin.math.abs(hState.value - target) <= 2) return@LaunchedEffect
        hState.animateScrollTo(
            value = target,
            animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing)
        )
    }
    Box(Modifier.fillMaxSize().background(SURFACE_BG)) {
        Column(
            Modifier
                .fillMaxSize()
                // ★ 73.20 橫屏透視最左最右 padding 減細：底邊距16→4，
                // 左欄收窄配合，表格左右貼邊啲用盡闊度；直屏16不變
                .padding(horizontal = if (isLandscapePivot) 4.dp else 16.dp)
                .then(
                    // ★ 73.13 橫屏透視左欄：年份/總計/類別搬左欄，
                    // 表格用盡高度，右留 FAB 位；直屏原樣
                    if (isLandscapePivot) Modifier.padding(start = 92.dp, end = 12.dp) // ★ 73.37 左欄微收窄（左留鏡頭位唔改太多），右間距加闊平衡
                    else Modifier
                )
                .padding(
                    top = 8.dp,
                    bottom = if (isLandscapePivot) 12.dp
                    else NAV_HEIGHT + NAV_BOTTOM_PADDING + 80.dp
                )
        ) {

            // 🟢 2. 用 AnimatedVisibility 淨係包住「年份選擇 + 總計欄開關」
            androidx.compose.animation.AnimatedVisibility(
                visible = isAtTop && !isLandscapePivot,
                enter = androidx.compose.animation.expandVertically(
                    animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing)
                ) + androidx.compose.animation.fadeIn(tween(160)),
                exit = androidx.compose.animation.shrinkVertically(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                ) + androidx.compose.animation.fadeOut(tween(140))
            ) {
                // ===== 年份 + 總計欄開關（唔顯示大標題）=====
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (pivotUi.availableYears.isNotEmpty()) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            pivotUi.availableYears.forEach { y ->
                                val selected = y == pivotUi.selectedYear
                                Surface(
                                    onClick = { onYearChange(y) },
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (selected) BRAND_PRIMARY else SURFACE_ELEVATED,
                                    border = if (selected) null else BorderStroke(0.5.dp, DIVIDER_COLOR)
                                ) {
                                    Text(
                                        "$y",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) Color(0xFFFDFDFD) else TEXT_PRIMARY,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                    // 顯示／隱藏右邊總計欄
                    Surface(
                        onClick = { showTotalColumn = !showTotalColumn },
                        shape = RoundedCornerShape(10.dp),
                        color = if (showTotalColumn) BRAND_PRIMARY else SURFACE_ELEVATED,
                        border = if (showTotalColumn) null else BorderStroke(0.5.dp, DIVIDER_COLOR)
                    ) {
                        Row(
                            Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                if (showTotalColumn) Icons.Default.ViewColumn else Icons.Default.ViewAgenda,
                                contentDescription = "總計欄",
                                tint = if (showTotalColumn) Color(0xFFFDFDFD) else TEXT_SECONDARY,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                "總計",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (showTotalColumn) Color(0xFFFDFDFD) else TEXT_SECONDARY
                            )
                        }
                    }
                }
            } // 🟢 AnimatedVisibility 結束

            // 🟢 3. 類別 chips 移到外面，永遠保持顯示
            // ===== 類別 chips：每行最少 5 個、等寬、左右對齊、少空隙 =====
            if (pivotUi.categories.isNotEmpty() && !isLandscapePivot) {
                PivotCategoryChipGrid(
                    categories = pivotUi.categories,
                    onClick = { scrollToCategory(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(16.dp),
                color = SURFACE_CARD,
                border = BorderStroke(0.5.dp, DIVIDER_COLOR)
            ) {
                if (pivotUi.rows.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            if (pivotUi.availableYears.isEmpty()) "暫時未有記錄"
                            else "${pivotUi.selectedYear} 年暫時未有記錄",
                            color = TEXT_SECONDARY,
                            fontSize = 15.sp
                        )
                    }
                } else {
                    Column(Modifier.fillMaxSize()) {
                        // ===== 固定表頭（只顯示到本月）=====
                        Row(
                            Modifier.fillMaxWidth().height(headerHeight).background(SURFACE_ELEVATED),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.width(leftWidth).fillMaxHeight().padding(start = 12.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(
                                    "類別 / 項目",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TEXT_SECONDARY
                                )
                            }
                            Box(
                                Modifier
                                    .weight(1f)
                                    .clipToBounds()
                                    .onGloballyPositioned { tableViewportPx = it.size.width }
                            ) {
                                Row(
                                    Modifier.horizontalScroll(hState).height(headerHeight),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    pivotUi.months.forEach { mk ->
                                        Box(
                                            Modifier.width(colWidth).fillMaxHeight(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                formatMonthLabel(mk),
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = BRAND_PRIMARY_DARK
                                            )
                                        }
                                    }
                                    if (showTotalColumn) {
                                        Box(
                                            Modifier.width(colWidth).fillMaxHeight()
                                                .background(BRAND_PRIMARY_LIGHT.copy(alpha = 0.5f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                "總計",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = BRAND_PRIMARY_DARK,
                                                maxLines = 1, softWrap = false, textAlign = TextAlign.Center,
                                                modifier = Modifier.padding(horizontal = 2.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        HorizontalDivider(color = DIVIDER_COLOR, thickness = 0.5.dp)

                        LazyColumn(
                            state = listState,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { alpha = listAlpha.value }
                        ) {
                            pivotUi.rows.forEach { row ->
                                if (row.isCategory) {
                                    stickyHeader(key = "cat_${row.category}", contentType = "cat") {
                                        PivotCategoryStickyRow(
                                            row = row,
                                            months = pivotUi.months,
                                            hState = hState,
                                            leftWidth = leftWidth,
                                            colWidth = colWidth,
                                            height = stickyHeight,
                                            showTotalColumn = showTotalColumn,
                                        )
                                    }
                                } else {
                                    item(key = "note_${row.category}_${row.note}", contentType = "note") {
                                        PivotNoteRow(
                                            row = row,
                                            months = pivotUi.months,
                                            hState = hState,
                                            leftWidth = leftWidth,
                                            colWidth = colWidth,
                                            height = rowHeight,
                                            iconUrl = pivotUi.noteIconMap[row.note] ?: "",
                                            showTotalColumn = showTotalColumn,
                                        )
                                    }
                                }
                            }

                            item(key = "grand_total", contentType = "total") {
                                Row(
                                    Modifier.fillMaxWidth().height(48.dp)
                                        .background(BRAND_PRIMARY_LIGHT.copy(alpha = 0.5f)),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        Modifier.width(leftWidth).fillMaxHeight().padding(start = 12.dp),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        Text(
                                            "總計",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = BRAND_PRIMARY_DARK
                                        )
                                    }
                                    Box(Modifier.weight(1f).clipToBounds()) {
                                        Row(
                                            Modifier.horizontalScroll(hState).height(48.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            pivotUi.months.forEach { mk ->
                                                Box(
                                                    Modifier.width(colWidth).fillMaxHeight(),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    val total = pivotUi.monthTotals[mk] ?: 0.0
                                                    if (total != 0.0) {
                                                        Text(
                                                            formatAmountNoDecimal(total),
                                                            fontSize = 12.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = BRAND_PRIMARY_DARK,
                                                            maxLines = 1
                                                        )
                                                    } else {
                                                        Text("–", fontSize = 12.sp, color = TEXT_TERTIARY)
                                                    }
                                                }
                                            }
                                            if (showTotalColumn) {
                                                Box(
                                                    Modifier.width(colWidth).fillMaxHeight(),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        formatAmountNoDecimal(pivotUi.grandTotal),
                                                        fontSize = 13.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = COLOR_EXPENSE,
                                                        maxLines = 1, softWrap = false, textAlign = TextAlign.Center,
                                                        modifier = Modifier.padding(horizontal = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (isLandscapePivot) {
            Column(
                Modifier.align(Alignment.TopStart).width(92.dp)
                    .fillMaxHeight().padding(start = 4.dp, end = 4.dp, top = 8.dp, bottom = 12.dp)
            ) {
                // ★ 73.30 年份收起淨留已選一張，右邊箭嘴，唔再堆疊露邊
                var yearDeckExpanded by remember { mutableStateOf(false) }
                Box(Modifier.fillMaxWidth().height(40.dp)) {
                    Surface(
                        onClick = { yearDeckExpanded = !yearDeckExpanded },
                        shape = RoundedCornerShape(12.dp),
                        color = BRAND_PRIMARY,
                        modifier = Modifier.fillMaxWidth().height(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            // ★ 73.38 文字中心=(總闊-箭嘴佔位)/2
                            Text(
                                "${pivotUi.selectedYear}", fontSize = 14.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFFFDFDFD),
                                modifier = Modifier.padding(end = 21.dp)
                            )
                            val yearArrowRotation by animateFloatAsState(
                                targetValue = if (yearDeckExpanded) 180f else 0f,
                                animationSpec = tween(220, easing = FastOutSlowInEasing),
                                label = "yearDeckArrow"
                            )
                            Icon(Icons.Default.KeyboardArrowDown, "展開",
                                tint = Color(0xFFFDFDFD),
                                modifier = Modifier.align(Alignment.CenterEnd)
                                    .padding(end = 3.dp).size(18.dp)
                                    .graphicsLayer { rotationZ = yearArrowRotation })
                        }
                    }
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = yearDeckExpanded,
                    enter = androidx.compose.animation.expandVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 320f),
                        expandFrom = Alignment.Top) + fadeIn(tween(220)),
                    exit = androidx.compose.animation.shrinkVertically(
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 380f),
                        shrinkTowards = Alignment.Top) + fadeOut(tween(160))
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        Spacer(Modifier.height(6.dp))
                        pivotUi.availableYears.forEach { y ->
                            val selected = y == pivotUi.selectedYear
                            Surface(
                                onClick = { onYearChange(y); yearDeckExpanded = false },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) BRAND_PRIMARY else SURFACE_ELEVATED,
                                border = if (selected) null
                                else BorderStroke(0.5.dp, DIVIDER_COLOR),
                                modifier = Modifier.fillMaxWidth().height(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        "$y", fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                        color = if (selected) Color(0xFFFDFDFD) else TEXT_PRIMARY
                                    )
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Surface(
                    onClick = { showTotalColumn = !showTotalColumn },
                    shape = RoundedCornerShape(12.dp),
                    color = if (showTotalColumn) BRAND_PRIMARY else SURFACE_ELEVATED,
                    border = if (showTotalColumn) null
                    else BorderStroke(0.5.dp, DIVIDER_COLOR),
                    modifier = Modifier.fillMaxWidth().height(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "總計欄", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                            color = if (showTotalColumn) Color(0xFFFDFDFD)
                            else TEXT_SECONDARY
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState())
                ) {
                    pivotUi.categories.forEach { cat ->
                        val style = CATEGORY_STYLES[cat]
                        Surface(
                            onClick = { scrollToCategory(cat) },
                            shape = RoundedCornerShape(12.dp),
                            color = style?.bgColor ?: SURFACE_ELEVATED,
                            modifier = Modifier.fillMaxWidth().height(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    cat, fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = style?.fgColor ?: TEXT_PRIMARY
                                )
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                    }
                }
            }
        }

        // ★ 73.17 頁內 FAB 完全拎走：只留全局一粒，唔再雙重假印
    }
}

/**
- 類別 chips 網格
- - 優先完整顯示文字（唔截斷）
- - 在「字完整」前提下盡量多欄（目標 ≥5，夠位先加）
- - 等寬 + 末行佔位，避免大空隙
 */
@Composable
private fun PivotCategoryChipGrid(
    categories: List<String>,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val gap = 6.dp
    val preferredMinCols = 5
    val density = LocalDensity.current
    val textMeasurer = androidx.compose.ui.text.rememberTextMeasurer()

    BoxWithConstraints(modifier) {
        val count = categories.size
        if (count == 0) return@BoxWithConstraints

        val maxWidthPx = constraints.maxWidth.toFloat()
        val gapPx = with(density) { gap.toPx() }

        data class ChipMetrics(val fontSize: TextUnit, val iconSize: Dp, val hPad: Dp, val cols: Int)

        fun neededWidthPx(cat: String, fontSize: TextUnit, iconSize: Dp, hPad: Dp): Float {
            val style = TextStyle(fontSize = fontSize, fontWeight = FontWeight.SemiBold)
            val textW = textMeasurer.measure(text = cat, style = style).size.width.toFloat()
            val hasIcon = CATEGORY_STYLES.containsKey(cat)
            val iconPx = if (hasIcon) with(density) { (iconSize + 4.dp).toPx() } else 0f
            val padPx = with(density) { (hPad * 2).toPx() }
            return textW + iconPx + padPx
        }

        // 候選：大字 → 細字。完整顯示文字優先，再盡量多欄（夠位先爭 ≥5）
        val candidates = listOf(
            Triple(13.sp, 14.dp, 8.dp),
            Triple(12.sp, 13.dp, 7.dp),
            Triple(11.sp, 12.dp, 6.dp),
        )

        var bestFullText: ChipMetrics? = null          // 最大字 + 完整顯示
        var bestWithMinCols: ChipMetrics? = null       // 完整顯示且 ≥ preferredMinCols

        for ((fs, isz, hp) in candidates) {
            val maxNeed = categories.maxOf { neededWidthPx(it, fs, isz, hp) }
            val fitCols = ((maxWidthPx + gapPx) / (maxNeed + gapPx)).toInt().coerceAtLeast(1)
            val cols = minOf(count, fitCols)
            val metrics = ChipMetrics(fs, isz, hp, cols)
            if (bestFullText == null) bestFullText = metrics
            if (fitCols >= preferredMinCols && bestWithMinCols == null) {
                bestWithMinCols = metrics
                // 已係由大字掃落嚟，第一個達標即可
                break
            }
        }

        // 若細字先做到 ≥5 欄，用佢；否則用最大字完整顯示（欄位可能少過 5）
        val chosen = bestWithMinCols ?: bestFullText ?: ChipMetrics(13.sp, 14.dp, 8.dp, 1)
        val fontSize = chosen.fontSize
        val iconSize = chosen.iconSize
        val hPad = chosen.hPad
        val cols = chosen.cols

        Column(verticalArrangement = Arrangement.spacedBy(gap)) {
            categories.chunked(cols).forEach { rowCats ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(gap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    rowCats.forEach { cat ->
                        val style = CATEGORY_STYLES[cat]
                        Surface(
                            onClick = { onClick(cat) },
                            modifier = Modifier
                                .weight(1f)
                                .height(32.dp),
                            shape = RoundedCornerShape(16.dp),
                            color = style?.bgColor ?: SURFACE_ELEVATED,
                            border = BorderStroke(
                                0.5.dp,
                                (style?.fgColor ?: TEXT_SECONDARY).copy(alpha = 0.25f)
                            )
                        ) {
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = hPad),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (style != null) {
                                    Icon(
                                        style.icon, null,
                                        tint = style.fgColor,
                                        modifier = Modifier.size(iconSize)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                }
                                Text(
                                    cat,
                                    fontSize = fontSize,
                                    fontWeight = FontWeight.SemiBold,
                                    color = style?.fgColor ?: TEXT_PRIMARY,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Visible
                                )
                            }
                        }
                    }
                    repeat(cols - rowCats.size) {
                        Spacer(Modifier.weight(1f).height(32.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun PivotCategoryStickyRow(
    row: PivotRow,
    months: List<String>,
    hState: androidx.compose.foundation.ScrollState,
    leftWidth: Dp,
    colWidth: Dp,
    height: Dp,
    showTotalColumn: Boolean = false,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(height)
            .background(SURFACE_ELEVATED)
            .drawBehind {
                val strokePx = 0.5.dp.toPx()
                drawLine(
                    color = DIVIDER_COLOR,
                    start = Offset(0f, size.height - strokePx / 2f),
                    end = Offset(size.width, size.height - strokePx / 2f),
                    strokeWidth = strokePx
                )
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .width(leftWidth)
                .fillMaxHeight()
                .padding(start = 12.dp, end = 8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            val style = CATEGORY_STYLES[row.category]
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (style != null) {
                    Icon(
                        style.icon, null,
                        tint = style.fgColor,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                }
                Text(
                    row.category,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TEXT_PRIMARY,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Box(Modifier.weight(1f).clipToBounds()) {
            Row(
                Modifier.horizontalScroll(hState).height(height),
                verticalAlignment = Alignment.CenterVertically
            ) {
                months.forEach { mk ->
                    val cell = row.cells[mk]
                    Box(
                        Modifier.width(colWidth).fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (cell != null && cell.total != 0.0) {
                            Text(
                                formatAmountNoDecimal(cell.total),
                                fontSize = 12.sp,
                                color = TEXT_PRIMARY,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        } else {
                            Text("–", fontSize = 12.sp, color = TEXT_TERTIARY)
                        }
                    }
                }
                if (showTotalColumn) {
                    Box(
                        Modifier.width(colWidth).fillMaxHeight()
                            .background(BRAND_PRIMARY_LIGHT.copy(alpha = 0.35f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            formatAmountNoDecimal(row.rowTotal),
                            fontSize = 12.sp,
                            color = BRAND_PRIMARY_DARK,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1, softWrap = false, textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PivotNoteRow(
    row: PivotRow,
    months: List<String>,
    hState: androidx.compose.foundation.ScrollState,
    leftWidth: Dp,
    colWidth: Dp,
    height: Dp,
    iconUrl: String,
    showTotalColumn: Boolean = false,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(height)
            .background(SURFACE_CARD)
            .drawBehind {
                val strokePx = 0.5.dp.toPx()
                drawLine(
                    color = DIVIDER_COLOR.copy(alpha = 0.5f),
                    start = Offset(0f, size.height - strokePx / 2f),
                    end = Offset(size.width, size.height - strokePx / 2f),
                    strokeWidth = strokePx
                )
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            Modifier
                .width(leftWidth)
                .fillMaxHeight()
                .padding(start = 20.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconView(iconUrl = iconUrl, name = row.note, size = 20.dp)
            Spacer(Modifier.width(6.dp))
            Text(
                row.note,
                fontSize = 12.sp,
                color = TEXT_PRIMARY,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
        Box(Modifier.weight(1f).clipToBounds()) {
            Row(
                Modifier.horizontalScroll(hState).height(height),
                verticalAlignment = Alignment.CenterVertically
            ) {
                months.forEach { mk ->
                    val cell = row.cells[mk]
                    Box(
                        Modifier.width(colWidth).fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (cell != null && cell.total != 0.0) {
                            Text(
                                formatAmountNoDecimal(cell.total),
                                fontSize = 12.sp,
                                color = TEXT_PRIMARY,
                                fontWeight = FontWeight.Normal,
                                maxLines = 1
                            )
                        } else {
                            Text("–", fontSize = 12.sp, color = TEXT_TERTIARY)
                        }
                    }
                }
                if (showTotalColumn) {
                    Box(
                        Modifier.width(colWidth).fillMaxHeight()
                            .background(BRAND_PRIMARY_LIGHT.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            formatAmountNoDecimal(row.rowTotal),
                            fontSize = 12.sp,
                            color = BRAND_PRIMARY_DARK,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1, softWrap = false, textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

// =========================================================
//  圖片處理函數
// =========================================================
fun createTempImageUri(context: Context): Uri? {
    return try {
        val dir = File(context.cacheDir, "camera").apply { if (!exists()) mkdirs() }
        val file = File(dir, "camera_${System.currentTimeMillis()}.jpg")
        if (!file.exists()) file.createNewFile()
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    } catch (e: Exception) { null }
}

fun scaleCropCenter(src: Bitmap, size: Int): Bitmap {
    val w = src.width; val h = src.height; val md = minOf(w, h)
    val x = (w - md) / 2; val y = (h - md) / 2
    val cropped = if (x == 0 && y == 0 && w == md && h == md) src
                  else Bitmap.createBitmap(src, x, y, md, md)
    val scaled = if (cropped.width == size && cropped.height == size) cropped
                 else Bitmap.createScaledBitmap(cropped, size, size, true)
    if (cropped !== src && cropped !== scaled) cropped.recycle()
    return scaled
}

fun scaleKeepAspectWidth(src: Bitmap, maxWidth: Int): Bitmap {
    if (src.width <= maxWidth) return src
    val ratio = maxWidth.toFloat() / src.width
    val newH = (src.height * ratio).roundToInt().coerceAtLeast(1)
    return Bitmap.createScaledBitmap(src, maxWidth, newH, true)
}

private val segmenterOptions = com.google.mlkit.vision.segmentation.subject.SubjectSegmenterOptions.Builder()
    .enableForegroundBitmap()
    .build()
private val subjectSegmenter = com.google.mlkit.vision.segmentation.subject.SubjectSegmentation.getClient(segmenterOptions)

suspend fun removeBackground(src: Bitmap): Bitmap = withContext(Dispatchers.Default) {
    val w = src.width
    val h = src.height
    if (w <= 2 || h <= 2) return@withContext src

    val pixels = IntArray(w * h)
    src.getPixels(pixels, 0, w, 0, 0, w, h)

    // 1. 掃描四邊像素：檢查係咪已經透明，或者係咪純色底
    val borderPixels = ArrayList<Int>((w + h) * 2)
    var transparentBorder = 0
    for (x in 0 until w) {
        val pTop = pixels[x]
        val pBot = pixels[(h - 1) * w + x]
        if ((pTop ushr 24) < 200) transparentBorder++ else borderPixels.add(pTop)
        if ((pBot ushr 24) < 200) transparentBorder++ else borderPixels.add(pBot)
    }
    for (y in 1 until h - 1) {
        val pLeft = pixels[y * w]
        val pRight = pixels[y * w + (w - 1)]
        if ((pLeft ushr 24) < 200) transparentBorder++ else borderPixels.add(pLeft)
        if ((pRight ushr 24) < 200) transparentBorder++ else borderPixels.add(pRight)
    }

    val totalBorder = (w + h) * 2 - 4
    // 如果本身已經係透明底 PNG，直接返回，唔好俾 AI 破壞
    if (transparentBorder > totalBorder * 0.35f) {
        return@withContext src.copy(Bitmap.Config.ARGB_8888, true)
    }

    // 搵出四邊最主要嘅底色（量化成 16 級容差）
    val colorBuckets = HashMap<Int, Int>(64)
    var dominantKey = 0
    var dominantCount = 0
    for (p in borderPixels) {
        val r = ((p shr 16) and 0xFF) / 16
        val g = ((p shr 8) and 0xFF) / 16
        val b = (p and 0xFF) / 16
        val key = (r shl 8) or (g shl 4) or b
        val cnt = (colorBuckets[key] ?: 0) + 1
        colorBuckets[key] = cnt
        if (cnt > dominantCount) {
            dominantCount = cnt
            dominantKey = key
        }
    }

    // 計算最主要底色嘅精確平均 RGB
    var sumR = 0L; var sumG = 0L; var sumB = 0L; var bgSamples = 0
    val targetR = ((dominantKey shr 8) and 0xF) * 16 + 8
    val targetG = ((dominantKey shr 4) and 0xF) * 16 + 8
    val targetB = (dominantKey and 0xF) * 16 + 8
    for (p in borderPixels) {
        val r = (p shr 16) and 0xFF
        val g = (p shr 8) and 0xFF
        val b = p and 0xFF
        if (abs(r - targetR) + abs(g - targetG) + abs(b - targetB) <= 60) {
            sumR += r; sumG += g; sumB += b; bgSamples++
        }
    }

    val uniformRatio = if (borderPixels.isEmpty()) 0f else bgSamples.toFloat() / borderPixels.size

    // 2. 純色底 Logo／網圖模式（四邊超過 62% 係同一底色）
    if (uniformRatio >= 0.62f && bgSamples > 0) {
        val bgR = (sumR / bgSamples).toInt()
        val bgG = (sumG / bgSamples).toInt()
        val bgB = (sumB / bgSamples).toInt()
        return@withContext removeSolidBackgroundSmart(pixels, w, h, bgR, bgG, bgB)
    }

    // 3. 複雜背景（實物／食物相）-> 交畀 ML Kit 去背
    try {
        val options = SubjectSegmenterOptions.Builder()
            .enableForegroundConfidenceMask()
            .build()
        val segmenter = SubjectSegmentation.getClient(options)
        val inputImage = InputImage.fromBitmap(src, 0)
        val result = segmenter.process(inputImage).await()
        val mask = result.foregroundConfidenceMask
        segmenter.close()

        if (mask != null) {
            val outPixels = IntArray(w * h)
            mask.rewind()
            for (i in 0 until w * h) {
                val conf = mask.get()
                val p = pixels[i]
                val newAlpha = when {
                    conf <= 0.35f -> 0
                    conf >= 0.78f -> (p ushr 24)
                    else -> {
                        val t = (conf - 0.35f) / (0.78f - 0.35f)
                        (((p ushr 24) * t).toInt()).coerceIn(0, 255)
                    }
                }
                outPixels[i] = (newAlpha shl 24) or (p and 0x00FFFFFF)
            }
            return@withContext Bitmap.createBitmap(outPixels, w, h, Bitmap.Config.ARGB_8888)
        }
    } catch (_: Exception) {
        // ML Kit 失敗時退回原圖
    }

    src.copy(Bitmap.Config.ARGB_8888, true)
}

/**
 * 專為純色底 Logo 設計：
 * - 外圍 Flood-Fill（唔會誤傷主體）
 * - 內部封閉窿自動清理（解決「剩一忽白色喺入面」）
 * - 邊緣柔化 + 去底色殘留（Defringe）
 */
private fun removeSolidBackgroundSmart(
    srcPixels: IntArray,
    w: Int,
    h: Int,
    bgR: Int,
    bgG: Int,
    bgB: Int
): Bitmap {
    val size = w * h
    val out = srcPixels.copyOf()
    val visited = BooleanArray(size)
    val isBg = BooleanArray(size)
    val queue = IntArray(size)
    var head = 0
    var tail = 0

    fun colorDist(p: Int): Int {
        val r = (p shr 16) and 0xFF
        val g = (p shr 8) and 0xFF
        val b = p and 0xFF
        return abs(r - bgR) + abs(g - bgG) + abs(b - bgB)
    }

    val outerTol = 65 // 外圍容差（處理 JPEG 壓縮雜訊）

    fun tryEnqueue(idx: Int) {
        if (!visited[idx] && colorDist(out[idx]) <= outerTol) {
            visited[idx] = true
            isBg[idx] = true
            queue[tail++] = idx
        }
    }

    // 由四條邊作為起點做 Flood-Fill
    for (x in 0 until w) {
        tryEnqueue(x)
        tryEnqueue((h - 1) * w + x)
    }
    for (y in 1 until h - 1) {
        tryEnqueue(y * w)
        tryEnqueue(y * w + (w - 1))
    }

    while (head < tail) {
        val idx = queue[head++]
        val x = idx % w
        val y = idx / w
        if (x > 0) tryEnqueue(idx - 1)
        if (x < w - 1) tryEnqueue(idx + 1)
        if (y > 0) tryEnqueue(idx - w)
        if (y < h - 1) tryEnqueue(idx + w)
    }

    // 清除內部封閉底色窿（用較嚴格容差，避免誤刪淺色主體）
    val innerTol = 28
    for (i in 0 until size) {
        if (!isBg[i] && colorDist(out[i]) <= innerTol) {
            isBg[i] = true
        }
    }

    // 套用透明
    for (i in 0 until size) {
        if (isBg[i]) {
            out[i] = 0
        }
    }

    // 邊緣去白邊／去毛刺（對貼住透明區域嘅 1px 邊界做平滑過渡）
    val featherTol = 110
    for (y in 1 until h - 1) {
        val row = y * w
        for (x in 1 until w - 1) {
            val idx = row + x
            if (isBg[idx]) continue
            if (isBg[idx - 1] || isBg[idx + 1] || isBg[idx - w] || isBg[idx + w]) {
                val dist = colorDist(out[idx])
                if (dist < featherTol) {
                    val alpha = ((dist.toFloat() / featherTol) * 255f).toInt().coerceIn(0, 255)
                    out[idx] = (alpha shl 24) or (out[idx] and 0x00FFFFFF)
                }
            }
        }
    }

    return Bitmap.createBitmap(out, w, h, Bitmap.Config.ARGB_8888)
}
    
suspend fun applyUrlToSameName(context: Context, db: FirebaseFirestore, name: String, url: String) {
    try {
        if (name.isBlank()) return
        val snap = db.collection("records").whereEqualTo("note", name).get().await()
        val batch = db.batch()
        snap.documents.forEach { doc -> batch.update(doc.reference, "iconUrl", url) }
        batch.commit().await()
        Toast.makeText(context,
            if (snap.size() > 1) "圖標已套用到 ${snap.size()} 條同名記錄" else "圖標已更新",
            Toast.LENGTH_SHORT).show()
    } catch (e: Exception) { Toast.makeText(context, "失敗:${e.message}", Toast.LENGTH_LONG).show() }
}

suspend fun removeIconFromSameName(context: Context, db: FirebaseFirestore, name: String) {
    try {
        if (name.isBlank()) { Toast.makeText(context, "冇名稱", Toast.LENGTH_SHORT).show(); return }
        val snap = db.collection("records").whereEqualTo("note", name).get().await()
        val batch = db.batch()
        snap.documents.forEach { doc -> batch.update(doc.reference, "iconUrl", "") }
        batch.commit().await()
        Toast.makeText(context,
            if (snap.size() > 1) "已刪除 ${snap.size()} 條同名記錄嘅圖標" else "圖標已刪除",
            Toast.LENGTH_SHORT).show()
    } catch (e: Exception) { Toast.makeText(context, "失敗:${e.message}", Toast.LENGTH_LONG).show() }
}

suspend fun uploadBytesToCloudinary(bytes: ByteArray): String? = withContext(Dispatchers.IO) {
    try {
        val endpoint = "https://api.cloudinary.com/v1_1/$CLOUDINARY_CLOUD_NAME/image/upload"
        val boundary = "----LedgerBoundary${System.currentTimeMillis()}"
        val lineEnd = "\r\n"
        val conn = URL(endpoint).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"; conn.doOutput = true
        conn.connectTimeout = 30_000; conn.readTimeout = 60_000
        conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=$boundary")
        conn.outputStream.use { o ->
            o.write("--$boundary$lineEnd".toByteArray())
            o.write(("Content-Disposition: form-data; name=\"upload_preset\"$lineEnd$lineEnd").toByteArray())
            o.write("$CLOUDINARY_UPLOAD_PRESET$lineEnd".toByteArray())
            o.write("--$boundary$lineEnd".toByteArray())
            o.write(("Content-Disposition: form-data; name=\"file\"; filename=\"icon.png\"$lineEnd").toByteArray())
            o.write("Content-Type: image/png$lineEnd$lineEnd".toByteArray())
            o.write(bytes); o.write("$lineEnd".toByteArray())
            o.write("--$boundary--$lineEnd".toByteArray()); o.flush()
        }
        val code = conn.responseCode
        val text = if (code in 200..299) conn.inputStream.bufferedReader().use { it.readText() }
                   else conn.errorStream?.bufferedReader()?.use { it.readText() } ?: ""
        if (code in 200..299) {
            val url = org.json.JSONObject(text).optString("secure_url")
            if (url.isNotBlank()) url.replace(".jpg", ".png").replace(".jpeg", ".png") else null
        } else null
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

// =========================================================
//  IconView + IconViewAdaptive
// =========================================================
private val AVATAR_TEXT_STYLE_BASE = TextStyle(
    platformStyle = PlatformTextStyle(includeFontPadding = false),
    lineHeightStyle = LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = LineHeightStyle.Trim.Both
    )
)

@Composable
fun IconView(iconUrl: String, name: String, size: Dp = 40.dp) {
    val shape = RoundedCornerShape(percent = 28)

    if (iconUrl.isBlank()) {
        val ch = remember(name) { name.trim().take(1).ifBlank { "?" } }
        val bgColor = remember(name) { avatarColor(name) }
        Box(Modifier.size(size).clip(shape).background(bgColor),
            contentAlignment = Alignment.Center) {
            Text(
                text = ch, color = Color(0xFFFDFDFD),
                fontSize = (size.value * 0.42f).sp, fontWeight = FontWeight.Bold,
                style = AVATAR_TEXT_STYLE_BASE
            )
        }
    } else {
        val ctx = LocalContext.current
        val density = LocalDensity.current
        val sizePx = remember(density, size) { with(density) { size.roundToPx() } }

        val req = remember(iconUrl, ctx, sizePx) {
            ImageRequest.Builder(ctx)
                .data(iconUrl)
                .memoryCacheKey("$iconUrl@$sizePx")
                .diskCacheKey(iconUrl)
                .size(sizePx, sizePx)
                .crossfade(false)
                .build()
        }
        AsyncImage(model = req, contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(size).clip(shape))
    }
}

@Composable
fun IconViewAdaptive(
    iconUrl: String, name: String, modifier: Modifier = Modifier,
) {
    Box(modifier.clip(RoundedCornerShape(percent = 28)), contentAlignment = Alignment.Center) {
        if (iconUrl.isBlank()) {
            val ch = remember(name) { name.trim().take(1).ifBlank { "?" } }
            val bgColor = remember(name) { avatarColor(name) }
            Box(Modifier.fillMaxSize().background(bgColor),
                contentAlignment = Alignment.Center) {
                Text(
                    text = ch, color = Color(0xFFFDFDFD),
                    fontSize = 9.sp, fontWeight = FontWeight.Bold,
                    style = AVATAR_TEXT_STYLE_BASE
                )
            }
        } else {
            val ctx = LocalContext.current
            val req = remember(iconUrl, ctx) {
                ImageRequest.Builder(ctx)
                    .data(iconUrl)
                    .memoryCacheKey("$iconUrl@48")
                    .diskCacheKey(iconUrl)
                    .size(48, 48)
                    .crossfade(false)
                    .build()
            }
            AsyncImage(model = req, contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize())
        }
    }
}

// =========================================================
//  ★ 圖片效果選擇面板 + 相關數據類和處理函數
// =========================================================
data class PendingImageUpload(
    val record: Record,
    val originalBitmap: Bitmap,
    val processedBitmap: Bitmap
)

/** 讀取用戶選的圖片（相冊/相機），自動去背，返回 (原圖, 去背圖) */
suspend fun loadAndProcessBitmaps(context: Context, uri: Uri): Pair<Bitmap, Bitmap>? = withContext(Dispatchers.IO) {
    try {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
        val w = bounds.outWidth; val h = bounds.outHeight
        if (w <= 0 || h <= 0) return@withContext null

        var s = 1; val md = maxOf(w, h)
        while (md / (s * 2) >= 800) s *= 2

        val opts = BitmapFactory.Options().apply {
            inSampleSize = s
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        val src = context.contentResolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, opts)
        } ?: return@withContext null

        val original = if (src.width > 800 || src.height > 800) {
            val scaled = scaleKeepAspectWidth(src, 800)
            if (scaled !== src) src.recycle()
            scaled
        } else src

        val processed = removeBackground(original)
        Pair(original, processed)
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

/** 強化去背 / 提亮主體：用 ColorMatrix 提高飽和與對比 */
suspend fun applyEnhancedFilter(src: Bitmap): Bitmap = withContext(Dispatchers.Default) {
    val bmp = Bitmap.createBitmap(src.width, src.height, src.config ?: Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(bmp)
    val paint = android.graphics.Paint()
    val cm = android.graphics.ColorMatrix().apply {
        set(floatArrayOf(
            1.15f, 0f, 0f, 0f, -5f,
            0f, 1.15f, 0f, 0f, -5f,
            0f, 0f, 1.15f, 0f, -5f,
            0f, 0f, 0f, 1f, 0f
        ))
    }
    paint.colorFilter = android.graphics.ColorMatrixColorFilter(cm)
    canvas.drawBitmap(src, 0f, 0f, paint)
    bmp
}

/** 把最終選定的 bitmap 壓成 PNG bytes 上傳 */
suspend fun compressBitmapToPngForUpload(bitmap: Bitmap, forceCrop: Boolean, targetSize: Int = ICON_SIZE): ByteArray = withContext(Dispatchers.Default) {
    val finalBitmap = if (forceCrop) {
        scaleCropCenter(bitmap, targetSize)
    } else {
        if (bitmap.width > bitmap.height) scaleKeepAspectWidth(bitmap, targetSize)
        else scaleCropCenter(bitmap, targetSize)
    }
    val baos = ByteArrayOutputStream()
    finalBitmap.compress(Bitmap.CompressFormat.PNG, 100, baos)
    if (finalBitmap !== bitmap) finalBitmap.recycle()
    baos.toByteArray()
}

@Composable
fun ImageEffectSelectionPanel(
    state: PendingImageUpload,
    onSelect: (Bitmap, Boolean, Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    var showCropDialog by remember { mutableStateOf(false) }
    var dismissed by remember { mutableStateOf(false) }

    val whiteRemovedBitmap by produceState<Bitmap?>(initialValue = null, key1 = state.originalBitmap) {
        value = withContext(Dispatchers.Default) {
            removeWhiteBackgroundSimple(state.originalBitmap)
        }
    }

    // ★ 改用第 1 種嘅去白底結果（whiteRemovedBitmap）再做強化 + 貼邊緊裁
    val tightCroppedEnhancedBitmap by produceState<Bitmap?>(
        initialValue = null,
        key1 = whiteRemovedBitmap
    ) {
        val base = whiteRemovedBitmap ?: return@produceState
        value = withContext(Dispatchers.Default) {
            try {
                val enhanced = applyEnhancedFilter(base)
                val cropped = tightCropAroundSubject(enhanced)
                if (cropped !== enhanced) enhanced.recycle()
                cropped
            } catch (e: Exception) {
                base
            }
        }
    }

    fun safeSelect(bitmap: Bitmap, forceCrop: Boolean, isEnhanced: Boolean) {
        if (dismissed) return
        dismissed = true
        onSelect(bitmap, forceCrop, isEnhanced)
    }

    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { isVisible = true }

    AnimatedVisibility(
        visible = isVisible,
        enter = slideInVertically(spring(dampingRatio = 0.8f, stiffness = 300f)) { it } + fadeIn(),
        exit = slideOutVertically { it } + fadeOut()
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(SURFACE_CARD)
                .padding(bottom = 32.dp, top = 20.dp)
        ) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("選擇圖片效果", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TEXT_PRIMARY)
                Spacer(Modifier.weight(1f))
                Text("點選使用 / 手動裁剪", fontSize = 12.sp, color = TEXT_SECONDARY)
            }
            Spacer(Modifier.height(16.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 20.dp)
            ) {
                // 第 1 位：簡單去白底
                item {
                    val preview = whiteRemovedBitmap ?: state.originalBitmap
                    EffectOptionCard(
                        title = if (whiteRemovedBitmap == null) "去白底（計算中）" else "簡單去白底",
                        bitmap = preview,
                        buttonText = "使用去白底",
                        isPrimary = true,
                        onClick = {
                            scope.launch {
                                val target = whiteRemovedBitmap ?: withContext(Dispatchers.Default) {
                                    removeWhiteBackgroundSimple(state.originalBitmap)
                                }
                                safeSelect(target, false, false)
                            }
                        }
                    )
                }
                // 第 2 位：自動去背圖
                item {
                    EffectOptionCard(
                        title = "自動去背圖", bitmap = state.processedBitmap,
                        buttonText = "使用去背圖", isPrimary = false,
                        onClick = { safeSelect(state.processedBitmap, false, false) }
                    )
                }
                // ★ 第 3 位：緊裁 + 強化（基於簡單去白底）
                item {
                    val preview = tightCroppedEnhancedBitmap ?: whiteRemovedBitmap ?: state.originalBitmap
                    EffectOptionCard(
                        title = if (tightCroppedEnhancedBitmap == null)
                            "裁剪強化（計算中）"
                        else
                            "緊裁 + 強化",
                        bitmap = preview,
                        buttonText = "使用緊裁版",
                        isPrimary = false,
                        onClick = {
                            scope.launch {
                                val target = tightCroppedEnhancedBitmap ?: withContext(Dispatchers.Default) {
                                    try {
                                        val base = whiteRemovedBitmap ?: removeWhiteBackgroundSimple(state.originalBitmap)
                                        val enhanced = applyEnhancedFilter(base)
                                        val cropped = tightCropAroundSubject(enhanced)
                                        if (cropped !== enhanced) enhanced.recycle()
                                        cropped
                                    } catch (e: Exception) {
                                        whiteRemovedBitmap ?: state.originalBitmap
                                    }
                                }
                                safeSelect(target, false, false)
                            }
                        }
                    )
                }
                // ★ 第 4 位：手動裁剪
                item {
                    EffectOptionCard(
                        title = "手動裁剪", bitmap = state.originalBitmap,
                        buttonText = "手動裁剪", isPrimary = false, showCropGrid = true,
                        onClick = { showCropDialog = true }
                    )
                }
            }
        }
    }

    if (showCropDialog) {
        CropDialog(
            sourceBitmap = state.originalBitmap,
            onDismiss = { showCropDialog = false },
            onCropped = { cropped ->
                showCropDialog = false
                safeSelect(cropped, false, false)
            }
        )
    }
}

@Composable
fun EffectOptionCard(
    title: String, bitmap: Bitmap, buttonText: String, isPrimary: Boolean,
    timeHint: String = "", showCropGrid: Boolean = false, isEnhanced: Boolean = false,
    onClick: () -> Unit
) {
    Column(modifier = Modifier.width(140.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(16.dp))
                .background(SURFACE_ELEVATED)
                .border(2.dp, if (isPrimary) BRAND_PRIMARY else Color.Transparent, RoundedCornerShape(16.dp))
                .clickable { onClick() }
        ) {
            val imageBitmap = remember(bitmap) { bitmap.asImageBitmap() }
            val colorFilter = remember(isEnhanced) {
                if (isEnhanced) {
                    ColorFilter.colorMatrix(
                        ColorMatrix().apply { setToScale(1.15f, 1.15f, 1.15f, 1f) }
                    )
                } else null
            }

            Image(
                bitmap = imageBitmap, contentDescription = null,
                contentScale = ContentScale.Fit, colorFilter = colorFilter,
                modifier = Modifier.fillMaxSize().drawWithContent {
                    drawContent()
                    if (showCropGrid) {
                        val strokeW = 1.dp.toPx()
                        val w = size.width; val h = size.height
                        drawLine(Color(0xFFFDFDFD).copy(alpha = 0.6f), Offset(w / 3, 0f), Offset(w / 3, h), strokeWidth = strokeW)
                        drawLine(Color(0xFFFDFDFD).copy(alpha = 0.6f), Offset(w * 2 / 3, 0f), Offset(w * 2 / 3, h), strokeWidth = strokeW)
                        drawLine(Color(0xFFFDFDFD).copy(alpha = 0.6f), Offset(0f, h / 3), Offset(w, h / 3), strokeWidth = strokeW)
                        drawLine(Color(0xFFFDFDFD).copy(alpha = 0.6f), Offset(0f, h * 2 / 3), Offset(w, h * 2 / 3), strokeWidth = strokeW)

                        drawRect(Color.Black.copy(alpha = 0.35f), size = size)

                        val md = minOf(w, h) * 0.8f
                        val cx = w / 2; val cy = h / 2; val half = md / 2
                        drawRect(
                            Color(0xFFFDFDFD),
                            topLeft = Offset(cx - half, cy - half),
                            size = androidx.compose.ui.geometry.Size(md, md),
                            style = Stroke(2.dp.toPx())
                        )
                    }
                }
            )

            if (isPrimary && timeHint.isNotEmpty()) {
                Box(
                    Modifier.align(Alignment.TopEnd).padding(8.dp)
                        .clip(RoundedCornerShape(8.dp)).background(BRAND_PRIMARY)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("推薦", color = Color(0xFFFDFDFD), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(title, fontSize = 12.sp, color = TEXT_SECONDARY, fontWeight = FontWeight.Medium, maxLines = 1)
        Spacer(Modifier.height(6.dp))

        Button(
            onClick = onClick, shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().height(36.dp),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isPrimary) BRAND_PRIMARY else SURFACE_ELEVATED,
                contentColor = if (isPrimary) Color(0xFFFDFDFD) else TEXT_PRIMARY
            )
        ) {
            Text(
                if (isPrimary && timeHint.isNotEmpty()) "$buttonText $timeHint" else buttonText,
                fontSize = 13.sp, fontWeight = FontWeight.Bold
            )
        }
    }
}

suspend fun removeWhiteBackgroundSimple(
    src: Bitmap,
    tolerance: Int = 30
): Bitmap = withContext(Dispatchers.Default) {
    val w = src.width
    val h = src.height
    if (w <= 0 || h <= 0) return@withContext src

    val result = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val pixels = IntArray(w * h)
    src.getPixels(pixels, 0, w, 0, 0, w, h)
    val out = IntArray(w * h)
    val threshold = 255 - tolerance

    for (i in pixels.indices) {
        val p = pixels[i]
        val r = (p shr 16) and 0xFF
        val g = (p shr 8) and 0xFF
        val b = p and 0xFF
        out[i] = if (r >= threshold && g >= threshold && b >= threshold) {
            0x00000000
        } else {
            p
        }
    }
    result.setPixels(out, 0, w, 0, 0, w, h)
    result
}

@Composable
fun CropDialog(
    sourceBitmap: Bitmap,
    onDismiss: () -> Unit,
    onCropped: (Bitmap) -> Unit
) {
    val density = LocalDensity.current
    var userScale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    val imageBitmap = remember(sourceBitmap) { sourceBitmap.asImageBitmap() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BoxWithConstraints(Modifier.fillMaxSize().background(Color.Black)) {
            val screenW = with(density) { maxWidth.toPx() }
            val screenH = with(density) { maxHeight.toPx() }
            val boxSize = minOf(screenW, screenH) * 0.85f
            val boxLeft = (screenW - boxSize) / 2f
            val boxTop = (screenH - boxSize) / 2f

            val bitmapW = sourceBitmap.width.toFloat()
            val bitmapH = sourceBitmap.height.toFloat()
            val baseScale = boxSize / minOf(bitmapW, bitmapH)
            val finalScale = baseScale * userScale
            val displayW = bitmapW * finalScale
            val displayH = bitmapH * finalScale

            Box(
                Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            val newUserScale = (userScale * zoom).coerceIn(1f, 5f)
                            val newFinalScale = baseScale * newUserScale
                            val newW = bitmapW * newFinalScale
                            val newH = bitmapH * newFinalScale
                            val newMaxOffX = maxOf(0f, (newW - boxSize) / 2f)
                            val newMaxOffY = maxOf(0f, (newH - boxSize) / 2f)
                            userScale = newUserScale
                            offsetX = (offsetX + pan.x).coerceIn(-newMaxOffX, newMaxOffX)
                            offsetY = (offsetY + pan.y).coerceIn(-newMaxOffY, newMaxOffY)
                        }
                    }
            ) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .requiredSize(
                            with(density) { displayW.toDp() },
                            with(density) { displayH.toDp() }
                        )
                        .align(Alignment.Center)
                        .graphicsLayer {
                            translationX = offsetX
                            translationY = offsetY
                        }
                )
            }

            Canvas(Modifier.fillMaxSize()) {
                val maskColor = Color.Black.copy(alpha = 0.6f)
                drawRect(maskColor, topLeft = Offset(0f, 0f), size = Size(size.width, boxTop))
                drawRect(maskColor, topLeft = Offset(0f, boxTop + boxSize),
                    size = Size(size.width, size.height - boxTop - boxSize))
                drawRect(maskColor, topLeft = Offset(0f, boxTop), size = Size(boxLeft, boxSize))
                drawRect(maskColor, topLeft = Offset(boxLeft + boxSize, boxTop),
                    size = Size(size.width - boxLeft - boxSize, boxSize))

                drawRect(
                    Color(0xFFFDFDFD),
                    topLeft = Offset(boxLeft, boxTop),
                    size = Size(boxSize, boxSize),
                    style = Stroke(2.dp.toPx())
                )

                val gridColor = Color(0xFFFDFDFD).copy(alpha = 0.45f)
                val gridW = 1.dp.toPx()
                drawLine(gridColor, Offset(boxLeft + boxSize / 3f, boxTop),
                    Offset(boxLeft + boxSize / 3f, boxTop + boxSize), gridW)
                drawLine(gridColor, Offset(boxLeft + boxSize * 2f / 3f, boxTop),
                    Offset(boxLeft + boxSize * 2f / 3f, boxTop + boxSize), gridW)
                drawLine(gridColor, Offset(boxLeft, boxTop + boxSize / 3f),
                    Offset(boxLeft + boxSize, boxTop + boxSize / 3f), gridW)
                drawLine(gridColor, Offset(boxLeft, boxTop + boxSize * 2f / 3f),
                    Offset(boxLeft + boxSize, boxTop + boxSize * 2f / 3f), gridW)
            }

            Row(
                Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(top = 24.dp, start = 12.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, "取消", tint = Color(0xFFFDFDFD))
                }
                Text("裁剪圖片", color = Color(0xFFFDFDFD), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text("拖動 / 雙指縮放", color = Color(0xFFFDFDFD).copy(alpha = 0.7f),
                    fontSize = 12.sp)
            }

            Row(
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 32.dp, start = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SURFACE_ELEVATED,
                        contentColor = TEXT_PRIMARY
                    )
                ) { Text("取消", fontSize = 15.sp, fontWeight = FontWeight.Medium) }

                Button(
                    onClick = {
                        val cropSizePx = (boxSize / finalScale).roundToInt().coerceAtLeast(1)
                        val actualSize = minOf(
                            cropSizePx,
                            sourceBitmap.width,
                            sourceBitmap.height
                        ).coerceAtLeast(1)
                        val leftF = ((displayW - boxSize) / 2f - offsetX) / finalScale
                        val topF = ((displayH - boxSize) / 2f - offsetY) / finalScale
                        val left = leftF.roundToInt().coerceIn(0, sourceBitmap.width - actualSize)
                        val top = topF.roundToInt().coerceIn(0, sourceBitmap.height - actualSize)
                        val cropped = Bitmap.createBitmap(sourceBitmap, left, top, actualSize, actualSize)
                        onCropped(cropped)
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BRAND_PRIMARY,
                        contentColor = Color(0xFFFDFDFD)
                    )
                ) { Text("裁剪", fontSize = 15.sp, fontWeight = FontWeight.Bold) }
            }
        }
    }
}

fun tightCropAroundSubject(src: Bitmap): Bitmap {
    val w = src.width
    val h = src.height
    if (w <= 2 || h <= 2) return src

    val pixels = IntArray(w * h)
    src.getPixels(pixels, 0, w, 0, 0, w, h)

    // 判斷四邊係咪有透明背景
    var transparentEdgeCount = 0
    val edgeSamples = listOf(
        pixels[0], pixels[w - 1], pixels[(h - 1) * w], pixels[h * w - 1],
        pixels[w / 2], pixels[(h - 1) * w + w / 2],
        pixels[(h / 2) * w], pixels[(h / 2) * w + w - 1]
    )
    for (p in edgeSamples) {
        if ((p ushr 24) < 200) transparentEdgeCount++
    }
    val hasTransparentBg = transparentEdgeCount >= 2

    // 若無透明背景，取左上角作參考底色
    val bgPixel = pixels[0]
    val bgR = (bgPixel shr 16) and 0xFF
    val bgG = (bgPixel shr 8) and 0xFF
    val bgB = bgPixel and 0xFF

    fun isSubjectPixel(p: Int): Boolean {
        val a = p ushr 24
        if (hasTransparentBg) {
            // 濾走 ML Kit 去背殘留嘅半透明光暈
            return a >= 96
        } else {
            if (a < 96) return false
            val r = (p shr 16) and 0xFF
            val g = (p shr 8) and 0xFF
            val b = p and 0xFF
            val diff = kotlin.math.abs(r - bgR) + kotlin.math.abs(g - bgG) + kotlin.math.abs(b - bgB)
            return diff > 45
        }
    }

    // 計算每行／每列嘅主體像素數量，無視 1–2px 孤立雜點
    val rowCounts = IntArray(h)
    val colCounts = IntArray(w)
    for (y in 0 until h) {
        val rowOffset = y * w
        var rCnt = 0
        for (x in 0 until w) {
            if (isSubjectPixel(pixels[rowOffset + x])) {
                rCnt++
                colCounts[x]++
            }
        }
        rowCounts[y] = rCnt
    }

    val minRowPixels = maxOf(2, (w * 0.01f).toInt())
    val minColPixels = maxOf(2, (h * 0.01f).toInt())

    var top = 0
    while (top < h && rowCounts[top] < minRowPixels) top++
    var bottom = h - 1
    while (bottom > top && rowCounts[bottom] < minRowPixels) bottom--

    var left = 0
    while (left < w && colCounts[left] < minColPixels) left++
    var right = w - 1
    while (right > left && colCounts[right] < minColPixels) right--

    // 保護：如果整張圖被判空，退回原圖
    val cropW = right - left + 1
    val cropH = bottom - top + 1
    if (cropW <= 4 || cropH <= 4) return src

    // 零留白貼實四邊，並放落正方形透明畫布（長邊 100% 貼邊）
    val side = maxOf(cropW, cropH)
    val out = Bitmap.createBitmap(side, side, Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(out)
    val srcRect = android.graphics.Rect(left, top, right + 1, bottom + 1)
    val dstLeft = (side - cropW) / 2
    val dstTop = (side - cropH) / 2
    val dstRect = android.graphics.Rect(dstLeft, dstTop, dstLeft + cropW, dstTop + cropH)
    canvas.drawBitmap(src, srcRect, dstRect, android.graphics.Paint(android.graphics.Paint.FILTER_BITMAP_FLAG))
    return out
}

@Composable
private fun WeeklyExpenseBarBody(
    day: WeeklyExpenseDay,
    maxAmount: Double,
    introProgress: Float,
    isSelected: Boolean = false,
    isAnySelected: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val targetRatio = (day.amount / maxAmount).toFloat().coerceIn(0f, 1f)
    val animatedRatio by animateFloatAsState(
        targetValue = targetRatio,
        animationSpec = spring(dampingRatio = 0.75f, stiffness = 260f),
        label = "weeklyBarRatio_${day.dayOfMonth}"
    )
    val displayRatio = (animatedRatio * introProgress).coerceIn(0f, 1f)
    val hasAmount = day.amount > 0.0

    val dimAlpha by animateFloatAsState(
        targetValue = if (!isAnySelected || isSelected) 1f else 0.45f,
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "barDim_${day.dayOfMonth}"
    )

    val barShape = RoundedCornerShape(
        topStart = 6.dp, topEnd = 6.dp,
        bottomStart = 2.dp, bottomEnd = 2.dp
    )

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.BottomCenter
    ) {
        val maxBarHeight = maxHeight
        val minBarHeight = 3.dp
        val barHeight = if (hasAmount) {
            (maxBarHeight * displayRatio).coerceAtLeast(minBarHeight)
        } else 0.dp

        Box(
            modifier = Modifier
                .width(22.dp)
                .fillMaxHeight()
                .graphicsLayer { alpha = dimAlpha }
                .clip(barShape)
                .background(BRAND_PRIMARY_LIGHT.copy(alpha = 0.3f))
        )

        if (barHeight > 0.dp) {
            Box(
                modifier = Modifier
                    .width(22.dp)
                    .height(barHeight)
                    .graphicsLayer { alpha = dimAlpha }
                    .clip(barShape)
                    .background(
                        if (day.isToday) {
                            Brush.verticalGradient(
                                listOf(BRAND_PRIMARY_DARK, BRAND_PRIMARY.copy(alpha = 0.85f))
                            )
                        } else {
                            Brush.verticalGradient(
                                listOf(
                                    BRAND_PRIMARY.copy(alpha = 0.85f),
                                    BRAND_PRIMARY.copy(alpha = 0.55f)
                                )
                            )
                        }
                    )
            )
        }
    }
}

@Composable
fun RollingNumber(
    text: String,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight = FontWeight.Bold,
    animateChanges: Boolean = true,
    modifier: Modifier = Modifier
) {
    val style = TextStyle(
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        fontFeatureSettings = "tnum",
        platformStyle = PlatformTextStyle(includeFontPadding = false)
    )

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val len = text.length
        for (i in 0 until len) {
            val ch = text[i]
            // ★ 由右至左計位（個位 = 0、十位 = 1...），位數增減時唔會重建舊槽位
            val rightIndex = len - 1 - i
            if (ch in '0'..'9') {
                key("digit_$rightIndex") {
                    ContinuousRollingDigit(
                        digit = ch - '0',
                        style = style,
                        animate = animateChanges
                    )
                }
            } else {
                key("sym_${rightIndex}_$ch") {
                    Text(
                        text = ch.toString(),
                        style = style,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
private fun ContinuousRollingDigit(
    digit: Int,
    style: TextStyle,
    animate: Boolean
) {
    val anim = remember { Animatable(digit.toFloat()) }

    LaunchedEffect(digit, animate) {
        val target = digit.toFloat()
        if (!animate) {
            anim.snapTo(target)
        } else {
            // 永遠由當前滾動位置平滑滾去新目標，唔做 snapTo，連撳幾快都唔會閃
            anim.animateTo(
                targetValue = target,
                animationSpec = spring(
                    dampingRatio = 0.85f,
                    stiffness = 380f
                )
            )
        }
    }

    Box(
        modifier = Modifier.clipToBounds(),
        contentAlignment = Alignment.Center
    ) {
        // 隱形 "8" 撐起穩定寬高，避免滾動時左右抖動
        Text(
            text = "8",
            style = style,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.alpha(0f)
        )

        val currentVal = anim.value
        val floorIdx = floor(currentVal).toInt()
        val frac = currentVal - floorIdx
        val currDigit = ((floorIdx % 10) + 10) % 10
        val nextDigit = (currDigit + 1) % 10

        Text(
            text = currDigit.toString(),
            style = style,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.graphicsLayer {
                translationY = -frac * size.height
            }
        )
        if (frac > 0.001f) {
            Text(
                text = nextDigit.toString(),
                style = style,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.graphicsLayer {
                    translationY = (1f - frac) * size.height
                }
            )
        }
    }
}

@Composable
private fun RollingChar(
    targetChar: Char,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    animateChanges: Boolean
) {
    val targetDigit = targetChar.digitToIntOrNull()

    if (targetDigit == null) {
        // 標點符號或貨幣單位（如 $ , .），只做淡入淡出保持穩定
        AnimatedContent(
            targetState = targetChar,
            transitionSpec = { fadeIn(tween(400)) togetherWith fadeOut(tween(400)) },
            label = "Symbol_$targetChar"
        ) { c ->
            Text(
                text = c.toString(),
                color = color,
                fontSize = fontSize,
                fontWeight = fontWeight,
                softWrap = false
            )
        }
    } else {
        // 數字位：使用 Float 動畫，例如 5 -> 8 會經過 5.x, 6.x, 7.x
        val animatedValue = remember { Animatable(targetDigit.toFloat()) }

        // ★ 開啟 tnum（等寬數字），0-9 寬度一致且字形自然置中
        val digitStyle = remember(fontSize, fontWeight) {
            TextStyle(
                fontSize = fontSize,
                fontWeight = fontWeight,
                fontFeatureSettings = "tnum"
            )
        }

        LaunchedEffect(targetDigit, animateChanges) {
            if (animatedValue.targetValue != targetDigit.toFloat()) {
                if (animateChanges) {
                    animatedValue.animateTo(
                        targetValue = targetDigit.toFloat(),
                        animationSpec = tween(durationMillis = 500, easing = EaseOut)
                    )
                } else {
                    animatedValue.snapTo(targetDigit.toFloat())
                }
            }
        }

        // ★ 加上 Alignment.Center，避免窄數字（例如 1）靠左留空
        Box(
            modifier = Modifier.clipToBounds(),
            contentAlignment = Alignment.Center
        ) {
            // 隱藏嘅底層，用嚟撐起 Box 嘅高度同闊度
            Text(
                text = "8",
                style = digitStyle,
                color = Color.Transparent,
                modifier = Modifier.alpha(0f),
                softWrap = false
            )

            val value = animatedValue.value
            val lower = floor(value).toInt()
            val upper = lower + 1

            // 畫出較細嘅數字 (Lower Digit)
            Text(
                text = (abs(lower) % 10).toString(),
                color = color,
                style = digitStyle,
                softWrap = false,
                modifier = Modifier.graphicsLayer {
                    // 利用小數差值控制上下位移
                    translationY = (lower - value) * size.height
                }
            )

            // 如果帶有小數部分（動畫未停定），畫出較大嘅數字 (Upper Digit)
            if (value % 1f != 0f) {
                Text(
                    text = (abs(upper) % 10).toString(),
                    color = color,
                    style = digitStyle,
                    softWrap = false,
                    modifier = Modifier.graphicsLayer {
                        translationY = (upper - value) * size.height
                    }
                )
            }
        }
    }
}

@Composable
fun AnimatedAmount(
    text: String, color: Color, fontSize: TextUnit,
    fontWeight: FontWeight = FontWeight.Bold,
    animateChanges: Boolean = true,
    modifier: Modifier = Modifier,
    tightLineHeight: Boolean = false,
) {
    // 唔要動畫就直接畫純文字，連尺寸過渡都唔好有，唔會有重畫感覺
    if (!animateChanges) {
        Text(
            text = text, color = color, fontSize = fontSize, fontWeight = fontWeight,
            maxLines = 1, softWrap = false, modifier = modifier,
            style = if (tightLineHeight) TextStyle(
                lineHeight = fontSize * 1.05f,
                platformStyle = PlatformTextStyle(includeFontPadding = false)
            ) else TextStyle.Default
        )
        return
    }
    // ★ 預先保留足夠 slot，確保新數字永遠走 null→char 過渡（有入場動畫）
    val maxSlots = remember { mutableIntStateOf(maxOf(text.length + 4, 12)) }
    LaunchedEffect(text.length) {
        if (text.length + 2 > maxSlots.value) maxSlots.value = text.length + 4
    }

    val currentAnimate by rememberUpdatedState(animateChanges)

    var displayedText by remember { mutableStateOf(text) }

    LaunchedEffect(text, animateChanges) {
        if (!animateChanges) {
            displayedText = text
            return@LaunchedEffect
        }
        val target = text
        val current = displayedText
        if (target == current) return@LaunchedEffect

        // 刪字、改中間、非前綴：即刻對齊，由每位 AnimatedContent 負責出入場
        if (target.length <= current.length || !target.startsWith(current)) {
            displayedText = target
            return@LaunchedEffect
        }

        // 一次補多個字（例如外部一次 set 成完整金額）：逐字補，間隔短啲保持跟手
        var shown = current
        while (shown.length < target.length && isActive) {
            if (!target.startsWith(shown)) {
                displayedText = target
                return@LaunchedEffect
            }
            shown = target.substring(0, shown.length + 1)
            displayedText = shown
            if (shown.length < target.length) {
                delay(40)
            }
        }
        if (isActive && displayedText != target) {
            displayedText = target
        }
    }

    val style = remember(fontSize, fontWeight) {
        TextStyle(
            fontSize = fontSize,
            fontWeight = fontWeight,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            lineHeightStyle = LineHeightStyle(
                alignment = LineHeightStyle.Alignment.Center,
                trim = LineHeightStyle.Trim.Both
            )
        )
    }

    Row(
        modifier = modifier.wrapContentWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        for (i in 0 until maxSlots.value) {
            val char = displayedText.getOrNull(i)
            key(i) {
                AnimatedContent(
                    targetState = char,
                    transitionSpec = {
                        if (!currentAnimate) {
                            fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                        } else {
                            val initialDigit = initialState?.digitToIntOrNull() ?: -1
                            val targetDigit = targetState?.digitToIntOrNull() ?: -1
                            val goingUp = when {
                                initialDigit >= 0 && targetDigit >= 0 -> targetDigit >= initialDigit
                                else -> true
                            }
                            when {
                                targetState != null && initialState == null -> {
                                    (slideInVertically(DIGIT_SLIDE_ENTER) { it / 2 } +
                                     fadeIn(tween(200)) +
                                     scaleIn(initialScale = 0.4f, animationSpec = DIGIT_FLOAT_ENTER)) togetherWith fadeOut(tween(0))
                                }
                                targetState == null && initialState != null -> {
                                    fadeIn(tween(0)) togetherWith
                                    (slideOutVertically(DIGIT_SLIDE_EXIT) { it / 2 } +
                                     fadeOut(tween(180)) +
                                     scaleOut(targetScale = 0.4f, animationSpec = DIGIT_FLOAT_EXIT))
                                }
                                goingUp -> {
                                    (slideInVertically(DIGIT_SLIDE_ENTER) { it } + fadeIn(tween(220))) togetherWith
                                    (slideOutVertically(DIGIT_SLIDE_EXIT) { -it } + fadeOut(tween(220)))
                                }
                                else -> {
                                    (slideInVertically(DIGIT_SLIDE_ENTER) { -it } + fadeIn(tween(220))) togetherWith
                                    (slideOutVertically(DIGIT_SLIDE_EXIT) { it } + fadeOut(tween(220)))
                                }
                            }.using(SizeTransform(clip = false, sizeAnimationSpec = { _, _ -> DIGIT_SIZE_SPRING }))
                        }
                    },
                    label = "digit_$i"
                ) { c ->
                    if (c != null) {
                        Text(
                            text = c.toString(), color = color, style = style,
                            maxLines = 1, softWrap = false,
                            modifier = Modifier.wrapContentWidth()
                        )
                    } else {
                        Spacer(Modifier.width(0.dp))
                    }
                }
            }
        }
    }
}


// =========================================================
//  ★ 全螢幕懸浮讀屏：系統級 FAB + Accessibility（唔截圖、唔寫相簿）
// =========================================================

/** OCR 候選結果（支援多金額供用戶選擇） */
@Immutable
data class OcrCandidate(
    val note: String,
    val amount: Double,
    val score: Int,
    val sourceLine: String = ""
)

/**
 * 從畫面文字中抽出多個「金額 + 可選項目名」候選。
 * ★ 只認有貨幣標記嘅金額：HK$ / HKD / $ / 港幣 / 港元 / ￥
 * 唔再抽無標記嘅純數字，避免 Alipay 等頁面誤認雜訊。
 * 回傳最多 4 個不重複金額，由上至下。
 */
fun parseScreenTextForLedger(texts: List<String>): List<OcrCandidate> {
    if (texts.isEmpty()) return emptyList()

    fun normalizeMoneyText(s: String): String {
        return s
            .replace('\u2212', '-')
            .replace('\u2013', '-')
            .replace('\u2014', '-')
            .replace('\uFF0D', '-')
            .replace('\uFF04', '$')
            .replace('\uFE69', '$')
            .replace('\u00A0', ' ')
            .replace('\u3000', ' ')
            .trim()
    }

    // 只保留「帶貨幣標記」嘅 pattern（必須 match 到標記本身）
    val amountPatterns = listOf(
        Regex("""(?i)-?\s*HK\s*\$\s*(\d+(?:\.\d{1,2})?)""") to 120,
        Regex("""(?i)-?\s*HKD\s*\$?\s*[\:：]?\s*(\d+(?:\.\d{1,2})?)""") to 115,
        Regex("""(?i)-?\s*(?:港幣|港元)\s*[\$]?\s*[\:：]?\s*(\d+(?:\.\d{1,2})?)""") to 110,
        Regex("""(?i)(?:HKD|HK\$|港幣|港元)\s*[\:：]?\s*(\d+(?:\.\d{1,2})?)""") to 100,
        Regex("""(\d+(?:\.\d{1,2})?)\s*(?:HKD|HK\$|港幣|港元)""", RegexOption.IGNORE_CASE) to 90,
        Regex("""-?\s*\$\s*(\d+(?:\.\d{1,2})?)""") to 80,
        Regex("""-?\s*[￥¥]\s*(\d+(?:\.\d{1,2})?)""") to 75,
        Regex("""(\d+(?:\.\d{1,2})?)\s*[\$￥¥]""") to 70,
    )

    fun hasCurrencyMarker(s: String): Boolean {
        if (s.contains('$') || s.contains('￥') || s.contains('¥')) return true
        if (s.contains("港幣") || s.contains("港元")) return true
        if (Regex("""(?i)HK\s*\$""").containsMatchIn(s)) return true
        if (Regex("""(?i)\bHKD\b""").containsMatchIn(s)) return true
        return false
    }

    fun cleanNote(s: String): String {
        var t = normalizeMoneyText(s)
        t = t.replace(Regex("""(?i)-?\s*HK\s*\$\s*\d+(?:\.\d{1,2})?"""), "")
        t = t.replace(Regex("""(?i)-?\s*HKD\s*\$?\s*[\:：]?\s*\d+(?:\.\d{1,2})?"""), "")
        t = t.replace(Regex("""(?i)-?\s*(?:港幣|港元)\s*[\$]?\s*[\:：]?\s*\d+(?:\.\d{1,2})?"""), "")
        t = t.replace(Regex("""(?i)(?:HKD|HK\$|港幣|港元)\s*[\:：]?\s*\d+(?:\.\d{1,2})?"""), "")
        t = t.replace(Regex("""(\d+(?:\.\d{1,2})?)\s*(?:HKD|HK\$|港幣|港元)""", RegexOption.IGNORE_CASE), "")
        t = t.replace(Regex("""-?\s*[\$￥¥]\s*\d+(?:\.\d{1,2})?"""), "")
        t = t.replace(Regex("""\d+(?:\.\d{1,2})?\s*[\$￥¥]"""), "")
        t = t.replace(Regex("""\d+\.\d{1,2}"""), "")
        t = t.replace(Regex("""\d{2,}"""), "")
        return t.replace(Regex("""[\s|·•\-_/\\]+"""), " ").trim()
    }

    /** 過濾無障礙雜訊當 note（ba / adb / abb / tram 等） */
    fun isValidNote(note: String): Boolean {
        if (note.length !in 1..28) return false
        if (note.matches(Regex("""^\d+(\.\d+)?$"""))) return false
        // 全係好短嘅拉丁碎片（常見無障礙垃圾）
        val parts = note.split(Regex("""\s+""")).filter { it.isNotBlank() }
        if (parts.isEmpty()) return false
        if (parts.all { it.matches(Regex("""^[A-Za-z]{1,4}$""")) && it.length <= 3 }) return false
        // 單一 1–3 個字母
        if (note.matches(Regex("""^[A-Za-z]{1,3}$"""))) return false
        return true
    }

    fun isNoiseLine(line: String): Boolean {
        if (line.isBlank() || line.length > 120) return true
        if (line.contains("KB/s", true) || line.contains("MB/s", true)) return true
        if (line.contains("kb/s", true) || line.contains("mb/s", true)) return true
        if (line.matches(Regex("""^\d{1,2}:\d{2}(:\d{2})?$"""))) return true
        if (line.matches(Regex("""^\d{1,3}%$"""))) return true
        return false
    }

    data class RawHit(val amount: Double, val idx: Int, val score: Int, val line: String)

    val normalized = texts.map { normalizeMoneyText(it) }

    // 只掃單行 + 相鄰拼接；唔再成屏 blob，減少誤拼雜訊
    val scanLines = ArrayList<Pair<Int, String>>(normalized.size * 3)
    for (i in normalized.indices) {
        val line = normalized[i]
        if (line.isNotBlank()) scanLines.add(i to line)
        if (i + 1 < normalized.size) {
            val a = normalized[i + 1]
            // 只拼接「其中一邊有貨幣標記」嘅相鄰行，避免亂拼
            if (hasCurrencyMarker(line) || hasCurrencyMarker(a)) {
                val j1 = (line + a).trim()
                val j2 = (line + " " + a).trim()
                if (j1.length in 2..64) scanLines.add(i to j1)
                if (j2.length in 2..64 && j2 != j1) scanLines.add(i to j2)
            }
        }
    }

    val hits = ArrayList<RawHit>()
    val seenKey = HashSet<String>()

    for ((idx, line) in scanLines) {
        if (isNoiseLine(line)) continue
        // ★ 硬性：該行必須有貨幣標記，先進入匹配
        if (!hasCurrencyMarker(line)) continue

        for ((pat, baseScore) in amountPatterns) {
            for (m in pat.findAll(line)) {
                val amtStr = m.groupValues.drop(1).lastOrNull { it.isNotBlank() && it.any { c -> c.isDigit() } }
                    ?: m.groupValues.getOrNull(1)
                    ?: continue
                val amtRaw = amtStr.toDoubleOrNull() ?: continue
                val amt = kotlin.math.abs(amtRaw)
                if (amt <= 0.0 || amt > 1_000_000.0) continue

                var score = baseScore
                if (Regex("""(?i)HK\s*\$|\bHKD\b|港""").containsMatchIn(line)) score += 20
                score += (normalized.size - idx).coerceIn(0, 12)

                val key = "${(amt * 100).toInt()}"
                if (!seenKey.add(key)) continue
                hits.add(RawHit(amt, idx, score, line))
            }
        }
    }

    if (hits.isEmpty()) return emptyList()

    // 由上至下，同位置高分優先
    val sorted = hits.sortedWith(compareBy<RawHit> { it.idx }.thenByDescending { it.score })

    val result = ArrayList<OcrCandidate>(4)
    val seenAmounts = HashSet<Double>()
    for (hit in sorted) {
        val rounded = (hit.amount * 100).roundToInt() / 100.0
        if (rounded in seenAmounts) continue
        seenAmounts.add(rounded)

        var note = ""
        val same = cleanNote(hit.line)
        if (isValidNote(same)) note = same
        if (note.isBlank() && hit.idx > 0 && hit.idx < texts.size) {
            val prev = cleanNote(normalized.getOrElse(hit.idx - 1) { "" })
            if (isValidNote(prev)) note = prev
        }
        if (note.isBlank() && hit.idx + 1 < normalized.size) {
            val next = cleanNote(normalized[hit.idx + 1])
            if (isValidNote(next)) note = next
        }
        note = capitalizeNoteFirstLetter(note).trim()

        result.add(OcrCandidate(note = note, amount = hit.amount, score = hit.score, sourceLine = hit.line))
        if (result.size >= 4) break
    }
    return result
}


object ScreenReadBridge {
    @Volatile var service: LedgerAccessibilityService? = null

    fun isAccessibilityEnabled(context: Context): Boolean {
        return try {
            val expected = "${context.packageName}/${LedgerAccessibilityService::class.java.canonicalName}"
            val enabled = Settings.Secure.getString(
                context.contentResolver,
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            ) ?: return false
            enabled.split(':').any { it.equals(expected, ignoreCase = true) }
        } catch (_: Exception) {
            false
        }
    }

    fun openAccessibilitySettings(context: Context) {
        try {
            context.startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        } catch (_: Exception) {}
    }

    /** 由懸浮掣觸發：背後讀屏 → 解析 → 顯示確認浮窗（唔截圖） */
    fun requestReadAndFill(context: Context) {
        val svc = service
        if (svc == null) {
            Toast.makeText(context, "請先開啟「Ledger 讀屏」無障礙服務", Toast.LENGTH_LONG).show()
            openAccessibilitySettings(context)
            return
        }
        svc.performScreenTextHarvest { texts ->
            val candidates = parseScreenTextForLedger(texts)
            val ctx = context.applicationContext
            android.os.Handler(android.os.Looper.getMainLooper()).post {
                if (candidates.isEmpty()) {
                    Toast.makeText(ctx, "未識別到金額（需要 HKD / HK$ / $ 等字樣）", Toast.LENGTH_SHORT).show()
                    return@post
                }
                try {
                    CaptureOverlayController.showOcrChoices(ctx, candidates)
                } catch (_: Exception) {
                    val best = candidates.first()
                    try {
                        val intent = buildLaunchIntentForMain(
                            ctx, resolveNoteAlias(ctx, best.note).ifBlank { null }, best.amount, null, null
                        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        ctx.startActivity(intent)
                    } catch (_: Exception) {}
                }
            }
        }
    }
}

/**
 * AccessibilityService：只喺用戶撳懸浮掣時遍歷視窗文字節點，
 * 唔截圖、唔寫入媒體庫、唔持續監聽內容。
 */
class LedgerAccessibilityService : android.accessibilityservice.AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        ScreenReadBridge.service = this
        // 只聽視窗變化：用嚟偵測輸入法（鍵盤）出現／消失，令 OCR 懸浮掣避讓
        serviceInfo = serviceInfo?.apply {
            eventTypes = android.view.accessibility.AccessibilityEvent.TYPE_WINDOWS_CHANGED or
                android.view.accessibility.AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED
            feedbackType = android.accessibilityservice.AccessibilityServiceInfo.FEEDBACK_GENERIC
            flags = android.accessibilityservice.AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS or
                android.accessibilityservice.AccessibilityServiceInfo.FLAG_INCLUDE_NOT_IMPORTANT_VIEWS
            notificationTimeout = 100
        }
    }

    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {
        if (event == null) return
        // 輕量：只更新 OCR 懸浮掣避鍵盤，唔做其他事
        if (!ScreenReadFabController.isShowing()) return
        try {
            updateFabKeyboardLift()
        } catch (_: Exception) {}
    }

    private fun updateFabKeyboardLift() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            ScreenReadFabController.setKeyboardLift(0)
            return
        }
        var imeTop = Int.MAX_VALUE
        var screenH = resources.displayMetrics.heightPixels
        try {
            windows?.forEach { w ->
                try {
                    if (w.type == android.view.accessibility.AccessibilityWindowInfo.TYPE_INPUT_METHOD) {
                        val r = android.graphics.Rect()
                        w.getBoundsInScreen(r)
                        if (r.height() > 80) {
                            imeTop = minOf(imeTop, r.top)
                            screenH = maxOf(screenH, r.bottom)
                        }
                    }
                } catch (_: Exception) {}
            }
        } catch (_: Exception) {}
        val lift = if (imeTop < Int.MAX_VALUE && imeTop < screenH) {
            (screenH - imeTop).coerceAtLeast(0).coerceAtMost(screenH / 2)
        } else 0
        // 同時俾埋鍵盤頂邊 y：懸浮掣淨係喺鍵盤區域內先至抬升
        ScreenReadFabController.setKeyboardLift(lift, if (lift > 0) imeTop else Int.MAX_VALUE)
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        if (ScreenReadBridge.service === this) ScreenReadBridge.service = null
        try { ScreenReadFabController.setKeyboardLift(0) } catch (_: Exception) {}
        super.onDestroy()
    }

    fun performScreenTextHarvest(onResult: (List<String>) -> Unit) {
        Thread {
            val out = ArrayList<String>(128)
            try {
                val statusBarHeight = try {
                    val resId = resources.getIdentifier("status_bar_height", "dimen", "android")
                    if (resId > 0) resources.getDimensionPixelSize(resId)
                    else (24 * resources.displayMetrics.density).toInt()
                } catch (_: Exception) {
                    (24 * resources.displayMetrics.density).toInt()
                }
                val topSkipPx = statusBarHeight + (12 * resources.displayMetrics.density).toInt()

                val roots = mutableListOf<android.view.accessibility.AccessibilityNodeInfo>()
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    windows?.forEach { w ->
                        try {
                            // 跳過狀態列 / 導航列 / 輸入法視窗
                            val wType = w.type
                            if (wType == android.view.accessibility.AccessibilityWindowInfo.TYPE_SYSTEM ||
                                wType == android.view.accessibility.AccessibilityWindowInfo.TYPE_INPUT_METHOD
                            ) {
                                return@forEach
                            }
                            w.root?.let { roots.add(it) }
                        } catch (_: Exception) {}
                    }
                }
                rootInActiveWindow?.let { roots.add(it) }

                val seen = HashSet<String>()
                for (root in roots) {
                    try {
                        collectTexts(root, out, seen, 0, topSkipPx)
                    } catch (_: Exception) {
                    } finally {
                        try { root.recycle() } catch (_: Exception) {}
                    }
                }
            } catch (_: Exception) {}
            onResult(out)
        }.start()
    }

    private fun collectTexts(
        node: android.view.accessibility.AccessibilityNodeInfo?,
        out: ArrayList<String>,
        seen: HashSet<String>,
        depth: Int,
        topSkipPx: Int
    ) {
        if (node == null || depth > 40) return
        try {
            val rect = android.graphics.Rect()
            node.getBoundsInScreen(rect)
            val inStatusBar = (rect.bottom > 0 && rect.bottom <= topSkipPx) ||
                (rect.top < topSkipPx && rect.height() > 0 && rect.height() < topSkipPx * 1.8)

            if (!inStatusBar) {
                val t = node.text?.toString()?.trim()
                if (!t.isNullOrBlank() && t.length <= 80 && seen.add(t)) {
                    out.add(t)
                }
                val d = node.contentDescription?.toString()?.trim()
                if (!d.isNullOrBlank() && d.length <= 80 && seen.add("d:$d")) {
                    if (d.contains("HKD", true) || d.contains(Regex("""\d+\.\d+"""))) {
                        out.add(d)
                    }
                }
            }
            for (i in 0 until node.childCount) {
                val child = try { node.getChild(i) } catch (_: Exception) { null }
                if (child != null) {
                    try {
                        collectTexts(child, out, seen, depth + 1, topSkipPx)
                    } finally {
                        try { child.recycle() } catch (_: Exception) {}
                    }
                }
            }
        } catch (_: Exception) {}
    }
}

/** 系統級可拖動懸浮掣（顯示在其他 App 之上）
 * - 5 秒無操作自動貼邊：邊近貼邊（左／右都得），蝕一半入邊框 + 半透明
 * - 鍵盤彈出時：只有本身喺鍵盤區域內先至抬升避讓（剛剛好離開鍵盤頂邊）
 * - 鍵盤開住時拖入鍵盤區：有阻尼並喺放手時自動彈返上鍵盤頂，永唔飛出畫面
 */
object ScreenReadFabController {
    private var appContext: Context? = null
    private var overlayView: android.view.View? = null
    private var layoutParams: android.view.WindowManager.LayoutParams? = null
    private val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private var dockRunnable: Runnable? = null
    private var yAnimator: android.animation.ValueAnimator? = null
    private var isDocked = false
    private var dockedOnLeft = false
    private var baseY = 0
    private var currentKeyboardHeightPx = 0
    private var currentImeTopPx = Int.MAX_VALUE
    private var buttonSizePx = 0
    private var btnView: android.widget.TextView? = null

    private const val DOCK_IDLE_MS = 5_000L
    private const val DOCKED_ALPHA = 0.45f
    private const val NORMAL_ALPHA = 1.0f

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun isShowing(): Boolean = overlayView != null

    fun dismiss() {
        cancelDockTimer()
        yAnimator?.cancel()
        yAnimator = null
        val ctx = appContext ?: return
        val view = overlayView ?: return
        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
        try { wm?.removeView(view) } catch (_: Exception) {}
        overlayView = null
        layoutParams = null
        btnView = null
        isDocked = false
        dockedOnLeft = false
        currentKeyboardHeightPx = 0
        currentImeTopPx = Int.MAX_VALUE
    }

    /** 螢幕寬度（px）：用嚟判斷懸浮掣貼邊應該貼左定貼右 */
    private fun screenWidthPx(): Int {
        val ctx = appContext ?: return android.content.res.Resources.getSystem().displayMetrics.widthPixels
        return try {
            val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && wm != null) {
                wm.currentWindowMetrics.bounds.width()
            } else {
                @Suppress("DEPRECATION")
                val p = android.graphics.Point()
                @Suppress("DEPRECATION")
                wm?.defaultDisplay?.getRealSize(p)
                if (p.x > 0) p.x else ctx.resources.displayMetrics.widthPixels
            }
        } catch (_: Exception) {
            ctx.resources.displayMetrics.widthPixels
        }
    }

    /** 螢幕高度（px）：用嚟由 IME 高度換算鍵盤頂邊 y */
    private fun screenHeightPx(): Int {
        val ctx = appContext ?: return android.content.res.Resources.getSystem().displayMetrics.heightPixels
        return try {
            val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && wm != null) {
                wm.currentWindowMetrics.bounds.height()
            } else {
                @Suppress("DEPRECATION")
                val p = android.graphics.Point()
                @Suppress("DEPRECATION")
                wm?.defaultDisplay?.getRealSize(p)
                if (p.y > 0) p.y else ctx.resources.displayMetrics.heightPixels
            }
        } catch (_: Exception) {
            ctx.resources.displayMetrics.heightPixels
        }
    }

    private fun effectiveButtonSizePx(ctx: Context): Int =
        if (buttonSizePx > 0) buttonSizePx else (52 * ctx.resources.displayMetrics.density + 0.5f).toInt()

    /** 冇鍵盤時螢幕內最大合法 Y */
    private fun maxScreenY(ctx: Context): Int {
        val size = effectiveButtonSizePx(ctx)
        val bottomInset = (12 * ctx.resources.displayMetrics.density + 0.5f).toInt()
        return (screenHeightPx() - size - bottomInset).coerceAtLeast(0)
    }

    /** 考慮鍵盤狀態後嘅最大合法 Y（鍵盤開住時鎖喺鍵盤頂上方） */
    private fun maxAllowedY(ctx: Context): Int {
        val normalMax = maxScreenY(ctx)
        if (currentKeyboardHeightPx <= 0 || currentImeTopPx == Int.MAX_VALUE) return normalMax
        val size = effectiveButtonSizePx(ctx)
        val gap = (10 * ctx.resources.displayMetrics.density + 0.5f).toInt()
        val imeMax = (currentImeTopPx - size - gap).coerceAtLeast(0)
        return minOf(normalMax, imeMax).coerceAtLeast(0)
    }

    private fun animateYTo(targetY: Int, durationMs: Long = 170L) {
        val lp = layoutParams ?: return
        val view = overlayView ?: return
        val ctx = appContext ?: return
        yAnimator?.cancel()
        if (lp.y == targetY) return
        val startY = lp.y
        try {
            yAnimator = android.animation.ValueAnimator.ofInt(startY, targetY).apply {
                duration = durationMs
                interpolator = android.view.animation.DecelerateInterpolator()
                addUpdateListener { va ->
                    lp.y = va.animatedValue as Int
                    try {
                        (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                            ?.updateViewLayout(view, lp)
                    } catch (_: Exception) {}
                }
                start()
            }
        } catch (_: Exception) {
            lp.y = targetY
            try {
                (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                    ?.updateViewLayout(view, lp)
            } catch (_: Exception) {}
        }
    }

    fun refresh(context: Context) {
        val ctx = context.applicationContext
        appContext = ctx
        if (!isScreenReadFabPrefEnabled(ctx) || !canDrawCaptureOverlay(ctx)) {
            dismiss()
            return
        }
        show(ctx)
    }

    /** 由 App 端呼叫：輸入法底部高度（px）→ 自己換算鍵盤頂邊 y。 */
    fun setKeyboardLiftFromImeBottom(imeBottomPx: Int) {
        val kbH = imeBottomPx.coerceAtLeast(0)
        val top = if (kbH <= 0) Int.MAX_VALUE else (screenHeightPx() - kbH)
        setKeyboardLift(kbH, top)
    }

    /**
     * 鍵盤避讓：永遠由安全基準 baseY 計算目標位置，唔再做相對加減。
     */
    fun setKeyboardLift(keyboardHeightPx: Int, imeTopPx: Int = Int.MAX_VALUE) {
        val lp = layoutParams ?: return
        val ctx = appContext ?: return
        val kbH = keyboardHeightPx.coerceAtLeast(0)
        val effectiveImeTop = if (kbH > 0) imeTopPx else Int.MAX_VALUE

        if (kbH == currentKeyboardHeightPx && effectiveImeTop == currentImeTopPx) return
        currentKeyboardHeightPx = kbH
        currentImeTopPx = effectiveImeTop

        baseY = baseY.coerceIn(0, maxScreenY(ctx))
        val targetY = baseY.coerceIn(0, maxAllowedY(ctx))
        if (lp.y != targetY) {
            animateYTo(targetY, 170L)
        }
    }

    private fun cancelDockTimer() {
        dockRunnable?.let { mainHandler.removeCallbacks(it) }
        dockRunnable = null
    }

    private fun scheduleDock() {
        cancelDockTimer()
        if (isDocked) return
        val r = Runnable {
            dockRunnable = null
            performDock()
        }
        dockRunnable = r
        mainHandler.postDelayed(r, DOCK_IDLE_MS)
    }

    private fun applyAlpha(alpha: Float) {
        btnView?.alpha = alpha
    }

    /** 貼近邊（左／右邊近就貼邊），蝕一半入邊框 + 半透明 */
    private fun performDock() {
        val lp = layoutParams ?: return
        val view = overlayView ?: return
        val ctx = appContext ?: return
        if (buttonSizePx <= 0) return
        val half = buttonSizePx / 2
        val screenW = screenWidthPx().coerceAtLeast(buttonSizePx * 2)
        val centerX = screenW - lp.x - half
        val nearLeft = centerX < screenW / 2f
        val targetX = if (nearLeft) screenW - buttonSizePx + half else -half
        dockedOnLeft = nearLeft
        if (kotlin.math.abs(lp.x - targetX) <= 2) {
            isDocked = true
            lp.x = targetX
            applyAlpha(DOCKED_ALPHA)
            try {
                (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                    ?.updateViewLayout(view, lp)
            } catch (_: Exception) {}
            return
        }
        isDocked = true
        val startX = lp.x
        val anim = android.animation.ValueAnimator.ofInt(startX, targetX).apply {
            duration = 280
            interpolator = android.view.animation.DecelerateInterpolator()
            addUpdateListener { va ->
                lp.x = va.animatedValue as Int
                try {
                    (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                        ?.updateViewLayout(view, lp)
                } catch (_: Exception) {}
            }
        }
        anim.start()
        btnView?.animate()?.alpha(DOCKED_ALPHA)?.setDuration(280)?.start()
    }

    private fun undockIfNeeded() {
        if (!isDocked) {
            applyAlpha(NORMAL_ALPHA)
            return
        }
        isDocked = false
        applyAlpha(NORMAL_ALPHA)
        val lp = layoutParams ?: return
        val view = overlayView ?: return
        val ctx = appContext ?: return
        if (buttonSizePx <= 0) return
        val density = ctx.resources.displayMetrics.density
        val inset = (12 * density + 0.5f).toInt()
        val screenW = screenWidthPx().coerceAtLeast(buttonSizePx * 2)
        val centerX = screenW - lp.x - buttonSizePx / 2
        val nearLeft = dockedOnLeft || centerX < screenW / 2f
        val targetX = if (nearLeft) (screenW - buttonSizePx - inset).coerceAtLeast(0) else inset
        if (lp.x != targetX) {
            lp.x = targetX
            try {
                (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                    ?.updateViewLayout(view, lp)
            } catch (_: Exception) {}
        }
    }

    fun show(context: Context) {
        val ctx = context.applicationContext
        appContext = ctx
        if (!canDrawCaptureOverlay(ctx)) return
        if (overlayView != null) return

        val density = ctx.resources.displayMetrics.density
        fun dp(v: Int) = (v * density + 0.5f).toInt()

        val size = dp(52)
        buttonSizePx = size
        val btn = android.widget.TextView(ctx).apply {
            text = "OCR"
            gravity = android.view.Gravity.CENTER
            setTextColor(0xFFFDFDFD.toInt())
            textSize = 12f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.OVAL
                setColor(0xFFB68D40.toInt())
            }
            elevation = dp(6).toFloat()
            isClickable = true
            isFocusable = true
            alpha = NORMAL_ALPHA
        }
        btnView = btn

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            android.view.WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION")
            android.view.WindowManager.LayoutParams.TYPE_PHONE

        val params = android.view.WindowManager.LayoutParams(
            size, size, type,
            android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                android.view.WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                android.view.WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            android.graphics.PixelFormat.TRANSLUCENT
        ).apply {
            gravity = android.view.Gravity.TOP or android.view.Gravity.END
            x = dp(12)
            y = dp(160)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                layoutInDisplayCutoutMode =
                    android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }
        layoutParams = params
        baseY = params.y
        isDocked = false
        dockedOnLeft = false
        currentKeyboardHeightPx = 0
        currentImeTopPx = Int.MAX_VALUE

        var downX = 0f
        var downY = 0f
        var startX = 0
        var startY = 0
        var dragged = false
        var longPressFired = false
        // ★ 縮短長撳時間至 280ms（原本 ~500ms 太長）
        val longPressTimeout = 280L
        var longPressRunnable: Runnable? = null

        btn.setOnTouchListener { v, ev ->
            when (ev.actionMasked) {
                android.view.MotionEvent.ACTION_DOWN -> {
                    cancelDockTimer()
                    yAnimator?.cancel()
                    undockIfNeeded()
                    downX = ev.rawX
                    downY = ev.rawY
                    startX = params.x
                    startY = params.y
                    dragged = false
                    longPressFired = false
                    longPressRunnable?.let { mainHandler.removeCallbacks(it) }
                    val runnable = Runnable {
                        if (!dragged) {
                            longPressFired = true
                            // ★ 記錄觸發時間 + 主動拉起 MainActivity 並帶 EXTRA_VOICE_INPUT，確保喺任何 App 長撳都即刻彈語音
                            voiceLaunchRequestTimeMs.value = System.currentTimeMillis()
                            try {
                                val intent = android.content.Intent(ctx, MainActivity::class.java).apply {
                                    addFlags(
                                        android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
                                        android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP or
                                        android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                        android.content.Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                                    )
                                    putExtra(MainActivity.EXTRA_VOICE_INPUT, true)
                                }
                                ctx.startActivity(intent)
                            } catch (_: Exception) {
                                // 後備方案：如果已經喺前景就直接推 token
                                voiceLaunchToken.value += 1
                            }

                            try {
                                val vib = ctx.getSystemService(Context.VIBRATOR_SERVICE) as? android.os.Vibrator
                                if (vib != null && vib.hasVibrator()) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                        vib.vibrate(android.os.VibrationEffect.createOneShot(40, android.os.VibrationEffect.DEFAULT_AMPLITUDE))
                                    } else {
                                        @Suppress("DEPRECATION")
                                        vib.vibrate(40)
                                    }
                                }
                            } catch (_: Exception) {}
                            btn.animate()?.scaleX(0.82f)?.scaleY(0.82f)?.setDuration(80)?.withEndAction {
                                btn.animate()?.scaleX(1f)?.scaleY(1f)?.setDuration(120)?.start()
                            }?.start()
                        }
                    }
                    longPressRunnable = runnable
                    mainHandler.postDelayed(runnable, longPressTimeout)
                    true
                }
                android.view.MotionEvent.ACTION_MOVE -> {
                    val dx = (ev.rawX - downX).toInt()
                    val dy = (ev.rawY - downY).toInt()
                    if (kotlin.math.abs(dx) > dp(4) || kotlin.math.abs(dy) > dp(4)) {
                        dragged = true
                        longPressRunnable?.let { mainHandler.removeCallbacks(it) }
                        longPressRunnable = null
                    }
                    val maxX = (screenWidthPx() - size).coerceAtLeast(0)
                    params.x = (startX - dx).coerceIn(0, maxX)

                    val limitY = maxAllowedY(ctx)
                    val screenMaxY = maxScreenY(ctx)
                    val rawY = (startY + dy).coerceAtLeast(0)
                    // 鍵盤開住時如果拖入鍵盤區：加 0.22x 阻尼，放手即彈返上鍵盤頂
                    params.y = if (rawY > limitY) {
                        (limitY + ((rawY - limitY) * 0.22f).toInt()).coerceAtMost(screenMaxY)
                    } else {
                        rawY.coerceAtMost(screenMaxY)
                    }
                    try {
                        (ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                            ?.updateViewLayout(v, params)
                    } catch (_: Exception) {}
                    true
                }
                android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL -> {
                    longPressRunnable?.let { mainHandler.removeCallbacks(it) }
                    longPressRunnable = null
                    if (dragged) {
                        val limitY = maxAllowedY(ctx)
                        val safeY = params.y.coerceIn(0, limitY)
                        baseY = safeY.coerceIn(0, maxScreenY(ctx))
                        if (params.y != safeY) {
                            animateYTo(safeY, 200L)
                        }
                    } else if (!longPressFired) {
                        v.performClick()
                    }
                    scheduleDock()
                    true
                }
                else -> false
            }
        }
        btn.setOnClickListener {
            try {
                @Suppress("DEPRECATION")
                btn.announceForAccessibility("讀取畫面金額")
            } catch (_: Exception) {}
            cancelDockTimer()
            undockIfNeeded()
            ScreenReadBridge.requestReadAndFill(ctx)
            scheduleDock()
        }
        val wm = ctx.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager ?: return
        try {
            wm.addView(btn, params)
            overlayView = btn
            scheduleDock()
        } catch (_: Exception) {
            overlayView = null
            layoutParams = null
            btnView = null
        }
    }
}