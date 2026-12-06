package com.example.hello

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AppBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == Intent.ACTION_MY_PACKAGE_REPLACED ||
            action == "android.intent.action.QUICKBOOT_POWERON"
        ) {
            val appCtx = context.applicationContext
            VoiceEdgeGestureController.init(appCtx)
            ScreenReadFabController.init(appCtx)
            try { VoiceEdgeGestureController.refresh(appCtx) } catch (_: Exception) {}
            try { ScreenReadFabController.refresh(appCtx) } catch (_: Exception) {}
        }
    }
}
