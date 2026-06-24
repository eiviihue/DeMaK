package com.demak.app.service.overlay

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import com.demak.app.R
import com.demak.app.domain.contract.CameraManager
import com.demak.app.domain.contract.GestureRecognitionEngine
import com.demak.app.domain.contract.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Foreground (camera) service that runs the camera + detection engine, draws the
 * cursor overlay, and hosts the floating menu. The cursor lives here (not in the
 * accessibility service) so it shows whenever tracking runs — independent of
 * whether the accessibility service happens to be enabled.
 */
@AndroidEntryPoint
class CursorOverlayService : Service(), LifecycleOwner {

    @Inject lateinit var cameraManager: CameraManager
    @Inject lateinit var engine: GestureRecognitionEngine
    @Inject lateinit var settingsRepository: SettingsRepository

    private val lifecycleRegistry = LifecycleRegistry(this)
    override val lifecycle: Lifecycle get() = lifecycleRegistry

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private lateinit var windowManager: WindowManager
    private var cursorView: CursorView? = null
    private val cursorParams = WindowManager.LayoutParams(
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
        PixelFormat.TRANSLUCENT,
    ).apply { gravity = Gravity.TOP or Gravity.START }

    override fun onCreate() {
        super.onCreate()
        instance = this
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        startInForeground()
        addCursorOverlay()

        lifecycleRegistry.currentState = Lifecycle.State.RESUMED
        cameraManager.startCamera(this, null)
        engine.start()
        runCatching { startService(Intent(this, com.demak.app.service.floating.FloatingMenuService::class.java)) }

        engine.cursorPosition.onEach { pos ->
            val v = cursorView ?: return@onEach
            v.setCursor(pos.x * v.width, pos.y * v.height)
        }.launchIn(scope)
        engine.isTrackingActive.onEach { cursorView?.setActive(it) }.launchIn(scope)
        settingsRepository.settings.onEach { cursorView?.setRadius(22f * it.cursorSize) }.launchIn(scope)
        engine.debugInfo.onEach {
            val a11y = if (com.demak.app.service.accessibility.DeMaKAccessibilityService.instance != null) {
                "AKSESIBILITAS: ON"
            } else {
                "AKSESIBILITAS: OFF - aktifkan agar gestur bekerja"
            }
            cursorView?.setDebug("$a11y\n$it")
        }.launchIn(scope)
    }

    private fun addCursorOverlay() {
        val v = CursorView(this)
        cursorView = v
        runCatching { windowManager.addView(v, cursorParams) }
            .onFailure { android.util.Log.e("DeMaKGesture", "cursor addView failed", it) }
        android.util.Log.d("DeMaKGesture", "cursor overlay added")
    }

    /** Re-adds the cursor window so it stays above the floating menu when it expands. */
    fun bringCursorToFront() {
        val v = cursorView ?: return
        runCatching {
            windowManager.removeViewImmediate(v)
            windowManager.addView(v, cursorParams)
        }
    }

    private fun startInForeground() {
        val channelId = "demak_cursor"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId, getString(R.string.cursor_overlay_channel), NotificationManager.IMPORTANCE_LOW,
            )
            (getSystemService(NotificationManager::class.java)).createNotificationChannel(channel)
        }
        val notification: Notification = Notification.Builder(this, channelId)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(getString(R.string.cursor_overlay_running))
            .setSmallIcon(R.drawable.ic_launcher)
            .build()
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                startForeground(NOTIF_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_CAMERA)
            } else {
                startForeground(NOTIF_ID, notification)
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int = START_STICKY
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        instance = null
        engine.stop()
        cameraManager.stopCamera()
        runCatching { stopService(Intent(this, com.demak.app.service.floating.FloatingMenuService::class.java)) }
        cursorView?.let { v -> runCatching { windowManager.removeView(v) } }
        cursorView = null
        lifecycleRegistry.currentState = Lifecycle.State.DESTROYED
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val NOTIF_ID = 1001

        @Volatile
        var instance: CursorOverlayService? = null
            private set
    }
}
