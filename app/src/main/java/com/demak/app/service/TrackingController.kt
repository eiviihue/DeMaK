package com.demak.app.service

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.demak.app.service.overlay.CursorOverlayService

/**
 * Starts/stops the camera + cursor foreground service. Must be started while an
 * Activity is in the foreground (Android 12+ forbids starting a foreground
 * service from the background), which is why this is driven from MainActivity.
 */
object TrackingController {

    fun canStart(context: Context): Boolean {
        val overlay = Settings.canDrawOverlays(context)
        val camera = ContextCompat.checkSelfPermission(
            context, Manifest.permission.CAMERA,
        ) == PackageManager.PERMISSION_GRANTED
        return overlay && camera
    }

    /** Starts tracking if permissions allow. Safe to call repeatedly. */
    fun start(context: Context) {
        if (!canStart(context)) return
        val intent = Intent(context, CursorOverlayService::class.java)
        runCatching { ContextCompat.startForegroundService(context, intent) }
    }

    fun stop(context: Context) {
        runCatching { context.stopService(Intent(context, CursorOverlayService::class.java)) }
    }
}
