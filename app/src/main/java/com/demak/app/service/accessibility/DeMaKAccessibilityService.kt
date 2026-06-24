package com.demak.app.service.accessibility

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.util.DisplayMetrics
import android.view.accessibility.AccessibilityEvent
import com.demak.app.data.model.GestureEvent
import com.demak.app.data.model.GestureType
import com.demak.app.domain.contract.GestureRecognitionEngine
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Dispatches all gesture-driven input (tap/scroll/swipe/pinch) and exposes
 * global actions (notifications/lock) for the floating menu. The camera, cursor,
 * and floating menu live in CursorOverlayService.
 */
@AndroidEntryPoint
class DeMaKAccessibilityService : AccessibilityService() {

    @Inject lateinit var engine: GestureRecognitionEngine

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var screenW = 1080
    private var screenH = 1920

    @Volatile private var dispatching = false

    override fun onServiceConnected() {
        super.onServiceConnected()
        // Wrap everything: an uncaught exception here makes Android permanently
        // disable the service (it would show as OFF until manually re-enabled).
        runCatching {
            val dm: DisplayMetrics = resources.displayMetrics
            screenW = dm.widthPixels
            screenH = dm.heightPixels
            instance = this
            android.util.Log.d("DeMaKGesture", "accessibility connected")
            engine.gestureFlow.filterNotNull().onEach { dispatch(it) }.launchIn(scope)
        }.onFailure { android.util.Log.e("DeMaKGesture", "onServiceConnected failed", it) }
    }

    /** Allows the floating menu to invoke global actions. */
    fun globalAction(action: Int): Boolean = performGlobalAction(action)

    private fun dispatch(event: GestureEvent) {
        android.util.Log.d("DeMaKGesture", "dispatch ${event.type}")
        when (event.type) {
            GestureType.CONFIRM_CLICK -> tap(event.cursorX * screenW, event.cursorY * screenH)
            GestureType.SCROLL_UP -> scroll(up = true)
            GestureType.SCROLL_DOWN -> scroll(up = false)
            GestureType.SWIPE_UP -> fling(up = true)
            GestureType.SWIPE_DOWN -> fling(up = false)
            // Swap per request: head-right (SWIPE_NEXT) -> drag left-to-right;
            // head-left (SWIPE_PREVIOUS) -> drag right-to-left.
            GestureType.SWIPE_NEXT -> swipe(screenW * 0.2f, screenH / 2f, screenW * 0.8f, screenH / 2f)
            GestureType.SWIPE_PREVIOUS -> swipe(screenW * 0.8f, screenH / 2f, screenW * 0.2f, screenH / 2f)
            GestureType.ZOOM_IN -> pinch(zoomIn = true)
            GestureType.ZOOM_OUT -> pinch(zoomIn = false)
            GestureType.CURSOR_MOVE, GestureType.NONE -> Unit
        }
    }

    /** Fast, large single fling (for quick-wink swipe up/down). */
    private fun fling(up: Boolean) {
        val cx = screenW / 2f
        val from = if (up) screenH * 0.75f else screenH * 0.25f
        val to = if (up) screenH * 0.25f else screenH * 0.75f
        val path = Path().apply { moveTo(cx, from); lineTo(cx, to) }
        dispatchStrokes(GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, 150)))
    }

    private fun dispatchStrokes(builder: GestureDescription.Builder) {
        if (dispatching) return
        dispatching = true
        runCatching {
            dispatchGesture(
                builder.build(),
                object : GestureResultCallback() {
                    override fun onCompleted(g: GestureDescription?) { dispatching = false }
                    override fun onCancelled(g: GestureDescription?) { dispatching = false }
                },
                null,
            )
        }.onFailure { dispatching = false }
    }

    private fun tap(x: Float, y: Float) {
        val cx = x.coerceIn(0f, screenW.toFloat())
        val cy = y.coerceIn(0f, screenH.toFloat())
        val path = Path().apply { moveTo(cx, cy) }
        dispatchStrokes(GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, 60)))
    }

    private fun swipe(x1: Float, y1: Float, x2: Float, y2: Float) {
        val path = Path().apply { moveTo(x1, y1); lineTo(x2, y2) }
        dispatchStrokes(GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, 300)))
    }

    private fun scroll(up: Boolean) {
        val cx = screenW / 2f
        // Small, slow stroke so each step nudges content gently.
        val from = if (up) screenH * 0.46f else screenH * 0.54f
        val to = if (up) screenH * 0.54f else screenH * 0.46f
        val path = Path().apply { moveTo(cx, from); lineTo(cx, to) }
        dispatchStrokes(GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, 600)))
    }

    private fun pinch(zoomIn: Boolean) {
        val cx = screenW / 2f
        val cy = screenH / 2f
        val (s, e) = if (zoomIn) 150f to 450f else 450f to 150f
        val pathA = Path().apply { moveTo(cx, cy - s); lineTo(cx, cy - e) }
        val pathB = Path().apply { moveTo(cx, cy + s); lineTo(cx, cy + e) }
        dispatchStrokes(
            GestureDescription.Builder()
                .addStroke(GestureDescription.StrokeDescription(pathA, 0, 300))
                .addStroke(GestureDescription.StrokeDescription(pathB, 0, 300)),
        )
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) { /* not used */ }
    override fun onInterrupt() { /* no-op */ }

    override fun onDestroy() {
        super.onDestroy()
        instance = null
        scope.cancel()
    }

    companion object {
        @Volatile
        var instance: DeMaKAccessibilityService? = null
            private set
    }
}
