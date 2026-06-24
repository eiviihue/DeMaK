package com.demak.app.detection.eye

import com.demak.app.data.model.CalibrationData
import com.demak.app.detection.gesture.GestureConfig

/**
 * Maps a normalized iris position to a normalized cursor position (0..1) using
 * the calibration baseline/range, sensitivity, and exponential smoothing.
 */
class EyeTrackingEngine(
    private var config: GestureConfig,
    private var calibration: CalibrationData,
) {
    private var smoothedX = 0.5f
    private var smoothedY = 0.5f
    private var initialized = false

    fun updateConfig(config: GestureConfig) { this.config = config }
    fun updateCalibration(calibration: CalibrationData) { this.calibration = calibration }

    /**
     * Returns smoothed cursor position (0..1) from a blend of gaze (pupil) and
     * head pose. Pupil gaze from a front camera is weak/noisy, so head yaw/pitch
     * is the primary, reliable driver and gaze fine-tunes it.
     */
    fun update(pupilX: Float, pupilY: Float, yaw: Float, pitch: Float): Pair<Float, Float> {
        val offsetX = (pupilX - calibration.centerPupilX)
        val offsetY = (pupilY - calibration.centerPupilY)

        val rangeX = calibration.maxPupilOffsetX.takeIf { it > 1e-4f } ?: 0.15f
        val rangeY = calibration.maxPupilOffsetY.takeIf { it > 1e-4f } ?: 0.12f

        // Gaze contribution (normalized, dead-zoned, amplified).
        val gazeX = deadzone(offsetX / rangeX) * config.cursorSensitivity * config.gazeGain
        val gazeY = deadzone(offsetY / rangeY) * config.cursorSensitivity * config.gazeGain

        // Head contribution: ±headCursorRangeDeg spans the screen. (Negate pitch
        // so looking down moves the cursor down.)
        val r = config.headCursorRangeDeg.coerceAtLeast(1f)
        val headX = (yaw / r) * config.headCursorWeight
        val headY = (-pitch / r) * config.headCursorWeight

        val normX = gazeX * config.gazeWeight + headX
        val normY = gazeY * config.gazeWeight + headY
        // Inverted mapping: looking toward a screen edge moves the cursor to that
        // edge (turning head/eyes left moves the cursor left, etc.).
        val targetX = (0.5f - normX * 0.5f).coerceIn(0f, 1f)
        val targetY = (0.5f - normY * 0.5f).coerceIn(0f, 1f)

        val alpha = config.smoothingAlpha.coerceIn(0.05f, 1f)
        if (!initialized) {
            smoothedX = targetX
            smoothedY = targetY
            initialized = true
        } else {
            smoothedX += alpha * (targetX - smoothedX)
            smoothedY += alpha * (targetY - smoothedY)
        }
        return smoothedX to smoothedY
    }

    fun reset() { initialized = false }

    /** Below the dead zone returns 0; beyond it, ramps from 0 so motion is smooth. */
    private fun deadzone(v: Float): Float {
        val dz = config.gazeDeadzone
        val a = kotlin.math.abs(v)
        if (a <= dz) return 0f
        return kotlin.math.sign(v) * (a - dz)
    }
}

