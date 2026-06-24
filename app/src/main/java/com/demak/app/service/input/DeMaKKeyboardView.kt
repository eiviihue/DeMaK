package com.demak.app.service.input

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout

/**
 * Programmatic QWERTY keyboard with a suggestion bar and a mic key. Keys are
 * tappable (works with the gesture-driven tap) and also support gaze dwell
 * selection via [onGaze].
 */
@SuppressLint("ViewConstructor")
class DeMaKKeyboardView(
    context: Context,
    private val listener: Listener,
) : LinearLayout(context) {

    interface Listener {
        fun onChar(c: Char)
        fun onDelete()
        fun onSpace()
        fun onEnter()
        fun onMic()
        fun onSuggestion(word: String)
    }

    private val density = context.resources.displayMetrics.density
    private fun dp(v: Int) = (v * density).toInt()

    private val keys = mutableListOf<Pair<Button, () -> Unit>>()
    private val suggestionButtons = mutableListOf<Button>()

    private var dwellMs = 1000L
    private var hoveredKey: Button? = null
    private var hoverSince = 0L
    private var firedThisHover = false

    init {
        orientation = VERTICAL
        setBackgroundColor(Color.parseColor("#BAE6FD"))
        setPadding(dp(4), dp(8), dp(4), dp(8))

        addView(buildSuggestionBar())
        addView(buildRow("qwertyuiop"))
        addView(buildRow("asdfghjkl"))
        addView(buildRow("zxcvbnm"))
        addView(buildBottomRow())
    }

    fun setDwellMs(ms: Long) { dwellMs = ms }

    fun setSuggestions(words: List<String>) {
        suggestionButtons.forEachIndexed { i, btn ->
            val w = words.getOrNull(i)
            if (w == null) {
                btn.text = ""
                btn.visibility = View.INVISIBLE
            } else {
                btn.text = w
                btn.visibility = View.VISIBLE
            }
        }
    }

    /** Feed a screen-space gaze point; dwelling on a key triggers it once. */
    fun onGaze(xPx: Float, yPx: Float) {
        val key = keyAt(xPx, yPx)
        val now = System.currentTimeMillis()
        if (key !== hoveredKey) {
            hoveredKey?.let { it.background = keyBackground(false) }
            hoveredKey = key
            hoverSince = now
            firedThisHover = false
            key?.background = keyBackground(true)
            return
        }
        if (key != null && !firedThisHover && now - hoverSince >= dwellMs) {
            firedThisHover = true
            keys.firstOrNull { it.first === key }?.second?.invoke()
        }
    }

    private fun keyAt(xPx: Float, yPx: Float): Button? {
        val loc = IntArray(2)
        for ((btn, _) in keys) {
            btn.getLocationOnScreen(loc)
            val x0 = loc[0]; val y0 = loc[1]
            if (xPx >= x0 && xPx <= x0 + btn.width && yPx >= y0 && yPx <= y0 + btn.height) {
                return btn
            }
        }
        return null
    }

    private fun buildSuggestionBar(): View = LinearLayout(context).apply {
        orientation = HORIZONTAL
        layoutParams = LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44))
        repeat(3) {
            val b = Button(context).apply {
                isAllCaps = false
                text = ""
                visibility = View.INVISIBLE
                setBackgroundColor(Color.WHITE)
                setTextColor(Color.parseColor("#1C1C1C"))
                layoutParams = LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f)
                    .apply { setMargins(dp(2), 0, dp(2), 0) }
                setOnClickListener { if (text.isNotBlank()) listener.onSuggestion(text.toString()) }
            }
            suggestionButtons.add(b)
            addView(b)
        }
    }

    private fun buildRow(letters: String): View = LinearLayout(context).apply {
        orientation = HORIZONTAL
        layoutParams = LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52))
        for (c in letters) {
            addView(keyButton(c.toString()) { listener.onChar(c) })
        }
    }

    private fun buildBottomRow(): View = LinearLayout(context).apply {
        orientation = HORIZONTAL
        layoutParams = LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52))
        addView(keyButton("⌫", 1.5f) { listener.onDelete() })
        addView(keyButton("🎤", 1.5f) { listener.onMic() })
        addView(keyButton("space", 3f) { listener.onSpace() })
        addView(keyButton("⏎", 1.5f) { listener.onEnter() })
    }

    private fun keyButton(label: String, weight: Float = 1f, action: () -> Unit): Button {
        val btn = Button(context).apply {
            text = label
            isAllCaps = false
            textSize = 16f
            setTextColor(Color.parseColor("#1C1C1C"))
            background = keyBackground(false)
            layoutParams = LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, weight)
                .apply { setMargins(dp(2), dp(2), dp(2), dp(2)) }
            setOnClickListener { action() }
        }
        keys.add(btn to action)
        return btn
    }

    private fun keyBackground(highlighted: Boolean) = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = dp(8).toFloat()
        setColor(if (highlighted) Color.parseColor("#FFC107") else Color.WHITE)
    }
}
