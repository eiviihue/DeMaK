package com.demak.app.service.floating

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/**
 * Overlay view: a collapsed eye bubble that expands into a 2-column card grid
 * (matching the Figma floating-menu design).
 */
@SuppressLint("ViewConstructor")
class FloatingMenuView(
    context: Context,
    private val onAction: (FloatingAction) -> Unit,
) : FrameLayout(context) {

    /** Notifies the host service so it can resize the overlay window. */
    var onExpandChanged: ((Boolean) -> Unit)? = null

    private val density = context.resources.displayMetrics.density
    private fun dp(v: Int) = (v * density).toInt()

    private val bubble: ImageView
    private val panel: LinearLayout
    private val grid: LinearLayout
    private var expanded = false

    private val ink = Color.parseColor("#1C1C1C")
    private val blueDark = Color.parseColor("#039BE5")

    init {
        bubble = ImageView(context).apply {
            // Use the app's launcher icon as the floating button.
            setImageDrawable(
                runCatching { context.packageManager.getApplicationIcon(context.packageName) }.getOrNull(),
            )
            val pad = dp(8)
            setPadding(pad, pad, pad, pad)
            background = circle(Color.WHITE)
            elevation = dp(8).toFloat()
            layoutParams = LayoutParams(dp(60), dp(60)).apply {
                gravity = Gravity.TOP or Gravity.END
                marginEnd = dp(12)
                topMargin = dp(12)
            }
            setOnClickListener { toggle() }
        }

        grid = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }

        panel = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
            background = rounded(Color.parseColor("#E6FFFFFF"), dp(28)) // translucent white
            elevation = dp(10).toFloat()
            setPadding(dp(16), dp(16), dp(16), dp(20))
            layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT).apply {
                gravity = Gravity.BOTTOM
                marginStart = dp(12); marginEnd = dp(12); bottomMargin = dp(24)
            }
            addView(ScrollView(context).apply {
                layoutParams = LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
                addView(grid)
            })
        }

        addView(panel)
        addView(bubble)
    }

    private fun toggle() {
        expanded = !expanded
        panel.visibility = if (expanded) View.VISIBLE else View.GONE
        bubble.alpha = if (expanded) 0.6f else 1f
        onExpandChanged?.invoke(expanded)
    }

    fun collapse() {
        if (!expanded) return
        expanded = false
        panel.visibility = View.GONE
        bubble.alpha = 1f
        onExpandChanged?.invoke(false)
    }

    fun setActions(actions: List<FloatingAction>) {
        grid.removeAllViews()
        // Two cards per row.
        var i = 0
        while (i < actions.size) {
            val row = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
            }
            row.addView(card(actions[i]))
            if (i + 1 < actions.size) row.addView(card(actions[i + 1])) else row.addView(spacer())
            grid.addView(row)
            i += 2
        }
    }

    private fun spacer(): View = View(context).apply {
        layoutParams = LinearLayout.LayoutParams(0, dp(1), 1f)
    }

    private fun card(action: FloatingAction): View {
        val cell = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = rounded(Color.WHITE, dp(18))
            elevation = dp(2).toFloat()
            setPadding(dp(8), dp(16), dp(8), dp(16))
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                setMargins(dp(6), dp(6), dp(6), dp(6))
            }
            isClickable = true
            setOnClickListener { onAction(action); collapse() }
        }
        cell.addView(iconView(action))
        cell.addView(TextView(context).apply {
            text = action.label
            textSize = 13f
            setTextColor(ink)
            gravity = Gravity.CENTER
            maxLines = 2
            setPadding(0, dp(8), 0, 0)
        })
        return cell
    }

    private fun iconView(action: FloatingAction): View {
        if (action.kind == FloatingAction.Kind.LAUNCH_APP && action.packageName != null) {
            val drawable = runCatching { context.packageManager.getApplicationIcon(action.packageName) }.getOrNull()
            if (drawable != null) {
                return ImageView(context).apply {
                    setImageDrawable(drawable)
                    layoutParams = LinearLayout.LayoutParams(dp(34), dp(34))
                }
            }
        }
        return TextView(context).apply {
            text = action.emoji ?: "•"
            textSize = 26f
            setTextColor(ink)
            gravity = Gravity.CENTER
        }
    }

    private fun circle(color: Int) = GradientDrawable().apply {
        shape = GradientDrawable.OVAL
        setColor(color)
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        setColor(color)
        cornerRadius = radius.toFloat()
    }
}
