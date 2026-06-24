package com.demak.app.service.overlay

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

/** Full-screen transparent overlay that draws the eye-tracking cursor. */
class CursorView(context: Context) : View(context) {

    private var cursorX = -1f
    private var cursorY = -1f
    private var radiusPx = 22f
    private var active = true
    private var debugLines: List<String> = emptyList()

    private val debugPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 28f
        setShadowLayer(4f, 0f, 0f, Color.BLACK)
    }

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.argb(180, 79, 195, 247) // DeMaK blue, semi-transparent
        style = Paint.Style.FILL
    }
    private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 4f
    }

    fun setCursor(x: Float, y: Float) {
        cursorX = x
        cursorY = y
        invalidate()
    }

    fun setRadius(px: Float) {
        radiusPx = px
        invalidate()
    }

    fun setActive(value: Boolean) {
        active = value
        invalidate()
    }

    fun setDebug(text: String) {
        debugLines = text.split("\n")
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Until the first tracking sample arrives, park the cursor at center so
        // it is visible immediately (confirms the overlay is running).
        val x = if (cursorX < 0) width / 2f else cursorX
        val y = if (cursorY < 0) height / 2f else cursorY
        fill.alpha = if (active) 180 else 60
        canvas.drawCircle(x, y, radiusPx, fill)
        canvas.drawCircle(x, y, radiusPx, ring)

        // Debug HUD (top-left) so detection state is visible on-device.
        var ty = 90f
        for (line in debugLines) {
            canvas.drawText(line, 24f, ty, debugPaint)
            ty += 36f
        }
    }
}
