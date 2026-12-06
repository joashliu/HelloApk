package com.example.hello

import android.app.Application
import android.os.Handler
import android.os.Looper

class LedgerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationCaptureBridge.init(this)
        CaptureOverlayController.init(this)
        ScreenReadFabController.init(this)
        VoiceEdgeGestureController.init(this)

        // 延遲少少等系統 WindowManager 就緒，自動恢復懸浮手勢同 OCR 懸浮掣
        Handler(Looper.getMainLooper()).postDelayed({
            try { VoiceEdgeGestureController.refresh(this) } catch (_: Exception) {}
            try { ScreenReadFabController.refresh(this) } catch (_: Exception) {}
        }, 600L)
    }
}
