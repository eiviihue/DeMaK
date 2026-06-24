package com.demak.app.detection.gesture

/** Tunable thresholds for gesture recognition. Updated at runtime from settings. */
data class GestureConfig(
    // Eye openness (vertical lid gap / eye width). Hysteresis: below close => closed,
    // above open => open. 0 ~ fully closed.
    val eyeCloseThreshold: Float = 0.16f,
    val eyeOpenThreshold: Float = 0.22f,

    // Adaptive eye openness: each eye is normalized by its own running "open"
    // baseline, so detection works for narrow eyes / people who can't open wide.
    // "closed" = openness below closeFraction of baseline; "open" = above openFraction.
    val closeFraction: Float = 0.50f,
    val openFraction: Float = 0.70f,
    val baselineDecay: Float = 0.997f,    // how fast the open baseline adapts (per frame)

    // One-eye hold-to-scroll.
    val singleEyeHoldMs: Long = 1500L,    // hold one eye closed this long to start scrolling
    val scrollRepeatMs: Long = 900L,      // emit a gentle scroll step this often while held
    val winkMargin: Float = 0.05f,        // (legacy) absolute wink margin, unused with adaptive

    // Confirm click: hold BOTH eyes closed for clickHoldMs.
    val clickHoldMs: Long = 2000L,
    val naturalBlinkMaxMs: Long = 70L,    // shorter one-eye closes ignored (quick-wink min)
    val clickCooldownMs: Long = 900L,

    // Head gestures.
    val yawThresholdDeg: Float = 20f,
    val rollThresholdDeg: Float = 20f,
    val headDeadzoneDeg: Float = 8f,
    val headHoldMs: Long = 600L,
    val headCooldownMs: Long = 1000L,

    // Cursor (gaze) mapping.
    val cursorSensitivity: Float = 1.0f,
    val cursorSpeed: Float = 1.0f,
    val gazeGain: Float = 5.0f,           // amplifies the small iris-within-eye range
    val gazeDeadzone: Float = 0.04f,      // ignore tiny gaze noise near center
    val gazeWeight: Float = 0.6f,         // how much pupil gaze contributes vs head
    val smoothingAlpha: Float = 0.5f,     // lower = smoother/calmer

    // Head-pose cursor control (primary, reliable signal). Turning/tilting the
    // head by headCursorRangeDeg moves the cursor across the full screen.
    val headCursorRangeDeg: Float = 16f,
    val headCursorWeight: Float = 1.0f,
)
