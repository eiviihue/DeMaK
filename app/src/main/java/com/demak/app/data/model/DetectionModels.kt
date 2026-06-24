package com.demak.app.data.model

/** Gestures recognized by the detection pipeline. */
enum class GestureType {
    SCROLL_UP,        // Hold right eye closed (continuous, gentle)
    SCROLL_DOWN,      // Hold left eye closed (continuous, gentle)
    SWIPE_UP,         // Quick left-eye wink (single fast fling up)
    SWIPE_DOWN,       // Quick right-eye wink (single fast fling down)
    SWIPE_NEXT,       // Turn head right (yaw > +threshold)
    SWIPE_PREVIOUS,   // Turn head left (yaw < -threshold)
    CONFIRM_CLICK,    // Triple blink both eyes
    ZOOM_IN,          // Tilt head right (roll > +threshold)
    ZOOM_OUT,         // Tilt head left (roll < -threshold)
    CURSOR_MOVE,      // Continuous pupil tracking
    NONE,
}

/** A recognized gesture, emitted by the recognition engine. */
data class GestureEvent(
    val type: GestureType,
    val confidence: Float,
    val timestamp: Long,
    val cursorX: Float = 0f,
    val cursorY: Float = 0f,
)

/** Per-frame eye state derived from face landmarks. */
data class EyeState(
    val pupilX: Float,            // 0.0–1.0 normalized horizontal position
    val pupilY: Float,            // 0.0–1.0 normalized vertical position
    val leftEyeOpenRatio: Float,  // Eye Aspect Ratio (0 = closed)
    val rightEyeOpenRatio: Float,
    val isLeftEyeClosed: Boolean,
    val isRightEyeClosed: Boolean,
    val timestamp: Long,
)

/** Head orientation in degrees. */
data class HeadPose(
    val yaw: Float,    // + right, - left
    val pitch: Float,  // + up, - down
    val roll: Float,   // + tilt right, - tilt left
    val timestamp: Long,
)

/** Persisted calibration baseline + range for iris→cursor mapping. */
data class CalibrationData(
    val centerPupilX: Float = 0.5f,
    val centerPupilY: Float = 0.5f,
    val maxPupilOffsetX: Float = 0.15f,
    val maxPupilOffsetY: Float = 0.12f,
    val isCalibrated: Boolean = false,
    val calibratedAt: Long = 0L,
)
