package com.example.hello

import android.app.Application

class LedgerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationCaptureBridge.init(this)
        CaptureOverlayController.init(this)
        ScreenReadFabController.init(this)
        VoiceEdgeGestureController.init(this)

        // ★ 效能：懸浮手勢/懸浮掣 refresh 改由 MainActivity 喺 IO 線程做（同 onResume），
        // 唔再喺啟動後 600ms 喺主線程做 WindowManager 操作撞首幾幀動畫
    }
}
