package com.demak.app.service.floating

import android.accessibilityservice.AccessibilityService
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.media.AudioManager
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import com.demak.app.R
import com.demak.app.domain.contract.EmergencyCallManager
import com.demak.app.domain.contract.FloatingMenuRepository
import com.demak.app.domain.contract.GestureRecognitionEngine
import com.demak.app.service.accessibility.DeMaKAccessibilityService
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Action a floating-menu button emits. */
data class FloatingAction(
    val label: String,
    val kind: Kind,
    val packageName: String? = null,
    val emoji: String? = null,
) {
    enum class Kind { VOLUME_UP, VOLUME_DOWN, NOTIFICATIONS, SOS, TOGGLE_PAUSE, LOCK_SCREEN, LAUNCH_APP }
}

/**
 * Edge bubble overlay that expands into a quick-action menu (volume,
 * notifications, SOS, pause, lock, and user app shortcuts).
 */
@AndroidEntryPoint
class FloatingMenuService : Service() {

    @Inject lateinit var engine: GestureRecognitionEngine
    @Inject lateinit var emergencyCallManager: EmergencyCallManager
    @Inject lateinit var floatingMenuRepository: FloatingMenuRepository

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private lateinit var windowManager: WindowManager
    private var view: FloatingMenuView? = null
    private var paused = false

    private val params = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        // TYPE_APPLICATION_OVERLAY (overlay permission) — a plain service cannot
        // add a TYPE_ACCESSIBILITY_OVERLAY window.
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
        PixelFormat.TRANSLUCENT,
    ).apply {
        gravity = Gravity.TOP or Gravity.END
        x = 0
        y = 200
    }

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        addOverlay()
        floatingMenuRepository.getCustomApps()
            .onEach { rebuildActions(it.map { app -> app.packageName to app.appName }) }
            .launchIn(scope)
    }

    private fun addOverlay() {
        val v = FloatingMenuView(this, ::onAction)
        // Grow the window when expanded so the panel isn't clipped (the cause of
        // "nothing happens" when tapping the bubble), shrink back when collapsed.
        v.onExpandChanged = { expanded ->
            if (expanded) {
                // Full-screen so the bubble can sit top-right and the card grid
                // anchors to the bottom, matching the design.
                params.width = WindowManager.LayoutParams.MATCH_PARENT
                params.height = WindowManager.LayoutParams.MATCH_PARENT
            } else {
                params.width = WindowManager.LayoutParams.WRAP_CONTENT
                params.height = WindowManager.LayoutParams.WRAP_CONTENT
            }
            runCatching { windowManager.updateViewLayout(v, params) }
            // Keep the cursor above the (re-laid-out) menu window.
            com.demak.app.service.overlay.CursorOverlayService.instance?.bringCursorToFront()
        }
        view = v
        runCatching { windowManager.addView(v, params) }
        rebuildActions(emptyList())
    }

    private fun rebuildActions(apps: List<Pair<String, String>>) {
        val actions = buildList {
            add(FloatingAction(getString(R.string.volume_up), FloatingAction.Kind.VOLUME_UP, emoji = "🔊"))
            add(FloatingAction(getString(R.string.volume_down), FloatingAction.Kind.VOLUME_DOWN, emoji = "🔉"))
            add(FloatingAction(getString(R.string.notification), FloatingAction.Kind.NOTIFICATIONS, emoji = "🔔"))
            add(FloatingAction(getString(R.string.sos), FloatingAction.Kind.SOS, emoji = "🆘"))
            add(FloatingAction(getString(R.string.pause), FloatingAction.Kind.TOGGLE_PAUSE, emoji = "⏯"))
            add(FloatingAction(getString(R.string.lock_screen), FloatingAction.Kind.LOCK_SCREEN, emoji = "🔒"))
            apps.forEach { (pkg, name) ->
                add(FloatingAction(name, FloatingAction.Kind.LAUNCH_APP, pkg))
            }
        }
        view?.setActions(actions)
    }

    private fun onAction(action: FloatingAction) {
        android.util.Log.d(
            "DeMaKGesture",
            "menu ${action.kind} accessibilityConnected=${DeMaKAccessibilityService.instance != null}",
        )
        val audio = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        when (action.kind) {
            FloatingAction.Kind.VOLUME_UP ->
                audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI)
            FloatingAction.Kind.VOLUME_DOWN ->
                audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI)
            FloatingAction.Kind.NOTIFICATIONS -> expandNotifications()
            FloatingAction.Kind.SOS ->
                scope.launch { emergencyCallManager.callEmergencyContact() }
            FloatingAction.Kind.TOGGLE_PAUSE -> {
                paused = !paused
                if (paused) engine.pause() else engine.resume()
            }
            FloatingAction.Kind.LOCK_SCREEN -> lockScreen()
            FloatingAction.Kind.LAUNCH_APP -> action.packageName?.let { launchApp(it) }
        }
    }

    /**
     * Opens the notification shade without needing the accessibility service.
     * Uses StatusBarManager.expandNotificationsPanel (EXPAND_STATUS_BAR perm),
     * falling back to the accessibility global action if reflection fails.
     */
    private fun expandNotifications() {
        val ok = runCatching {
            val sb = getSystemService("statusbar")
            val method = Class.forName("android.app.StatusBarManager")
                .getMethod("expandNotificationsPanel")
            method.invoke(sb)
        }.isSuccess
        if (!ok) {
            DeMaKAccessibilityService.instance?.globalAction(AccessibilityService.GLOBAL_ACTION_NOTIFICATIONS)
        }
    }

    private fun launchApp(pkg: String) {
        val intent = packageManager.getLaunchIntentForPackage(pkg)?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (intent != null) startActivity(intent)
    }

    /**
     * Locks the screen. Prefers DevicePolicyManager.lockNow() (works without the
     * accessibility service). If device admin isn't active yet, prompts the user
     * to enable it; also tries the accessibility global action as a fallback.
     */
    private fun lockScreen() {
        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as android.app.admin.DevicePolicyManager
        val admin = android.content.ComponentName(this, com.demak.app.service.admin.DeMaKDeviceAdminReceiver::class.java)
        if (dpm.isAdminActive(admin)) {
            runCatching { dpm.lockNow() }
            return
        }
        // Not yet an admin: try accessibility, then prompt to enable device admin.
        val viaA11y = DeMaKAccessibilityService.instance?.globalAction(
            AccessibilityService.GLOBAL_ACTION_LOCK_SCREEN,
        ) ?: false
        if (!viaA11y) {
            val intent = Intent(android.app.admin.DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN)
                .putExtra(android.app.admin.DevicePolicyManager.EXTRA_DEVICE_ADMIN, admin)
                .putExtra(
                    android.app.admin.DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                    getString(R.string.lock_admin_explanation),
                )
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            runCatching { startActivity(intent) }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int = START_STICKY

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        view?.let { runCatching { windowManager.removeView(it) } }
        view = null
        scope.cancel()
        super.onDestroy()
    }
}
