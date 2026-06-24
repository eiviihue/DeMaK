package com.demak.app.detection.eye

import com.demak.app.data.model.EyeState
import com.demak.app.data.model.GestureType
import com.demak.app.detection.gesture.GestureConfig

/**
 * Detects one-eye hold (continuous scroll) and triple full-blink (click).
 *
 * Eye openness is judged **relative to each eye's own running open baseline**,
 * not a fixed EAR threshold — so it adapts to narrow eyes / users who cannot
 * open their eyes wide. An eye is "closed" when its current openness drops
 * below [GestureConfig.closeFraction] of its baseline, and "open" above
 * [GestureConfig.openFraction].
 */
class BlinkDetector(private var config: GestureConfig) {

    fun updateConfig(config: GestureConfig) { this.config = config }

    // Adaptive open baselines (track the recent peak EAR per eye).
    private var baseR = 0.25f
    private var baseL = 0.25f
    private var lastOpenR = 1f
    private var lastOpenL = 1f

    // Both-eye hold tracking (click).
    private var bothClosed = false
    private var bothClosedSince = 0L
    private var bothFired = false
    private var lastClickTime = 0L

    // Per-eye hold tracking (scroll) + quick-wink (single step).
    private var rightClosedSince = 0L
    private var leftClosedSince = 0L
    private var rightScrolling = false
    private var leftScrolling = false
    private var lastScrollEmit = 0L

    fun isEyeEngaged(): Boolean = rightClosedSince != 0L || leftClosedSince != 0L

    /** True if either eye is currently closed (gaze is unreliable -> freeze cursor). */
    fun anyEyeClosed(): Boolean =
        lastOpenR < config.closeFraction || lastOpenL < config.closeFraction

    /** Openness as a fraction of each eye's baseline (for the debug HUD). */
    fun opennessDebug(): String =
        String.format("buka R=%d%% L=%d%%", (lastOpenR * 100).toInt(), (lastOpenL * 100).toInt())

    fun update(state: EyeState): GestureType? {
        val now = state.timestamp
        val r = state.rightEyeOpenRatio
        val l = state.leftEyeOpenRatio

        // Track each eye's open baseline (recent peak with slow decay + floor).
        baseR = maxOf(r, baseR * config.baselineDecay).coerceAtLeast(0.06f)
        baseL = maxOf(l, baseL * config.baselineDecay).coerceAtLeast(0.06f)
        val openR = (r / baseR).coerceIn(0f, 1.5f)
        val openL = (l / baseL).coerceIn(0f, 1.5f)
        lastOpenR = openR
        lastOpenL = openL

        val rightClosed = openR < config.closeFraction
        val leftClosed = openL < config.closeFraction
        val rightOpen = openR > config.openFraction
        val leftOpen = openL > config.openFraction

        // --- Both eyes held closed -> confirm click ---
        val bothNowClosed = rightClosed && leftClosed
        if (bothNowClosed) {
            if (!bothClosed) {
                bothClosed = true
                bothClosedSince = now
                bothFired = false
            } else if (!bothFired && now - bothClosedSince >= config.clickHoldMs &&
                now - lastClickTime > config.clickCooldownMs
            ) {
                bothFired = true
                lastClickTime = now
                resetScroll()
                return GestureType.CONFIRM_CLICK
            }
            resetScroll()
            return null // don't scroll while both eyes are closed
        } else {
            bothClosed = false
        }

        // --- One-eye: hold = continuous scroll, quick wink = single step (opposite) ---
        // Right eye: hold -> scroll up (repeat); quick wink -> one scroll down.
        // Left eye:  hold -> scroll down (repeat); quick wink -> one scroll up.
        val rightWink = rightClosed && leftOpen
        val leftWink = leftClosed && rightOpen

        if (rightWink) {
            if (rightClosedSince == 0L) rightClosedSince = now
            if (now - rightClosedSince >= config.singleEyeHoldMs && now - lastScrollEmit >= config.scrollRepeatMs) {
                lastScrollEmit = now
                rightScrolling = true
                return GestureType.SCROLL_UP
            }
        } else {
            // Release: a quick wink (closed briefly, never reached hold) = one step.
            if (rightClosedSince != 0L && !rightScrolling) {
                val dur = now - rightClosedSince
                rightClosedSince = 0L
                if (dur > config.naturalBlinkMaxMs && dur < config.singleEyeHoldMs) {
                    return GestureType.SWIPE_DOWN
                }
            }
            rightClosedSince = 0L
            rightScrolling = false
        }

        if (leftWink) {
            if (leftClosedSince == 0L) leftClosedSince = now
            if (now - leftClosedSince >= config.singleEyeHoldMs && now - lastScrollEmit >= config.scrollRepeatMs) {
                lastScrollEmit = now
                leftScrolling = true
                return GestureType.SCROLL_DOWN
            }
        } else {
            if (leftClosedSince != 0L && !leftScrolling) {
                val dur = now - leftClosedSince
                leftClosedSince = 0L
                if (dur > config.naturalBlinkMaxMs && dur < config.singleEyeHoldMs) {
                    return GestureType.SWIPE_UP
                }
            }
            leftClosedSince = 0L
            leftScrolling = false
        }

        return null
    }

    private fun resetScroll() {
        rightClosedSince = 0L
        leftClosedSince = 0L
        rightScrolling = false
        leftScrolling = false
    }
}
