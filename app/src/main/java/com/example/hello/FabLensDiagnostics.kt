package com.example.hello

import android.os.Build
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * FAB 透鏡實際命中嘅渲染路徑診斷（73.88）。
 *
 * 唔靠 logcat：FAB 層會把 API、密度、AGSL 建立結果、Haze 註冊區域數寫入呢度，
 * 設定彈窗內嘅「FAB 透鏡診斷」列可直接截圖／點擊複製。
 *
 * 背景知識（Haze 0.6.2 原始碼）：
 * - API <= 31 走 `ScrimImpl`，只畫 tint 路徑，**唔會擷取背景畫面**；
 *   配合透明 tint + blurRadius=0 時等於沒有背景輸入，因此不可能有真像素折射。
 * - API 32+ 先有 `RenderNodeImpl` 取樣；API 33+ 先有 RuntimeShader/AGSL。
 */
object FabLensDiagnostics {

    enum class Mode {
        /** API33+、AGSL 建立成功、Haze 有註冊區域。 */
        AGSL_HAZE,

        /** API33+、AGSL 成功，但 Haze 區域為 0（背景輸入可能空白）。 */
        AGSL_NO_HAZE_AREA,

        /** API33+，但 AGSL shader 編譯/建立失敗，已安全降級。 */
        AGSL_ERROR,

        /** API<33 或 AGSL 不可用：只有光學漸層降級，非真折射。 */
        OPTICAL_FALLBACK,

        /** 尚未完成首次建立/讀取。 */
        PENDING,
    }

    data class Snapshot(
        val api: Int = Build.VERSION.SDK_INT,
        val density: Float = 0f,
        val agslSupported: Boolean = Build.VERSION.SDK_INT >= 33,
        val effectCreated: Boolean = false,
        val errorClass: String? = null,
        val errorMessage: String? = null,
        /** Haze 註冊區域數；-1 表示尚未讀取。 */
        val hazeAreas: Int = -1,
        val hazeAttached: Boolean = false,
    ) {
        val mode: Mode get() = resolveFabLensMode(this)

        val modeLabel: String
            get() = when (mode) {
                Mode.AGSL_HAZE -> "真折射已啟用（AGSL＋Haze 取樣）"
                Mode.AGSL_NO_HAZE_AREA -> "AGSL 已建立，但 Haze 沒有註冊背景區域"
                Mode.AGSL_ERROR -> "AGSL 建立失敗，已降級為光學玻璃"
                Mode.OPTICAL_FALLBACK -> "光學降級（非真像素折射）"
                Mode.PENDING -> "診斷初始化中"
            }

        /** 單行詳情，適合設定頁顯示同複製。 */
        val detail: String
            get() = buildString {
                append("FAB 透鏡：").append(modeLabel)
                append('\n')
                append("API ").append(api)
                append(" · density ").append(if (density > 0f) "%.2f".format(density) else "?")
                append(" · AGSL ").append(
                    when {
                        !agslSupported -> "不支援"
                        effectCreated -> "成功"
                        errorClass != null -> "失敗"
                        else -> "等待"
                    }
                )
                append(" · Haze 區域 ").append(
                    when {
                        hazeAreas < 0 -> "未知"
                        else -> hazeAreas.toString()
                    }
                )
                if (!errorClass.isNullOrBlank()) {
                    append('\n').append("錯誤：").append(errorClass)
                    if (!errorMessage.isNullOrBlank()) append("：").append(errorMessage)
                }
                if (mode == Mode.OPTICAL_FALLBACK && api < 33) {
                    append('\n').append("此機型 Android 版本低於 13，Haze 只提供半透明 scrim，")
                    append("透明 tint 下沒有背景取樣；要真折射需另做背景擷取。")
                }
            }
    }

    var snapshot by mutableStateOf(Snapshot())
        private set

    fun markEffect(density: Float, created: Boolean, error: Throwable?) {
        val current = snapshot
        snapshot = current.copy(
            density = density,
            effectCreated = created,
            errorClass = error?.javaClass?.simpleName,
            errorMessage = error?.message,
        )
    }

    fun markHaze(areas: Int, attached: Boolean) {
        val current = snapshot
        snapshot = current.copy(hazeAreas = areas, hazeAttached = attached)
    }
}

/** 純邏輯：由各種觀測值決定實際模式，方便單測。 */
fun resolveFabLensMode(s: FabLensDiagnostics.Snapshot): FabLensDiagnostics.Mode = when {
    s.api < 33 || !s.agslSupported -> FabLensDiagnostics.Mode.OPTICAL_FALLBACK
    !s.errorClass.isNullOrBlank() -> FabLensDiagnostics.Mode.AGSL_ERROR
    s.effectCreated && s.hazeAreas > 0 -> FabLensDiagnostics.Mode.AGSL_HAZE
    s.effectCreated && s.hazeAreas == 0 -> FabLensDiagnostics.Mode.AGSL_NO_HAZE_AREA
    s.effectCreated -> FabLensDiagnostics.Mode.PENDING
    else -> FabLensDiagnostics.Mode.OPTICAL_FALLBACK
}
