package com.demak.app.detection

import com.demak.app.data.model.CalibrationData
import com.demak.app.detection.eye.EyeTrackingEngine
import com.demak.app.detection.gesture.GestureConfig
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class EyeTrackingEngineTest {

    private val calibration = CalibrationData(
        centerPupilX = 0.5f, centerPupilY = 0.5f,
        maxPupilOffsetX = 0.1f, maxPupilOffsetY = 0.1f,
        isCalibrated = true,
    )
    // alpha = 1f => no smoothing lag, deterministic mapping.
    private val config = GestureConfig(cursorSensitivity = 1f, smoothingAlpha = 1f)

    @Test
    fun `centered gaze and head maps to screen center`() {
        val engine = EyeTrackingEngine(config, calibration)
        val (x, y) = engine.update(0.5f, 0.5f, yaw = 0f, pitch = 0f)
        assertThat(x).isWithin(0.001f).of(0.5f)
        assertThat(y).isWithin(0.001f).of(0.5f)
    }

    @Test
    fun `gaze mapping is inverted`() {
        val engine = EyeTrackingEngine(config, calibration)
        val (x, _) = engine.update(0.6f, 0.5f, yaw = 0f, pitch = 0f)
        assertThat(x).isWithin(0.001f).of(0.0f) // inverted: positive gaze -> left edge
    }

    @Test
    fun `head turn moves the cursor horizontally (inverted)`() {
        val engine = EyeTrackingEngine(config, calibration)
        val (x, _) = engine.update(0.5f, 0.5f, yaw = 16f, pitch = 0f)
        assertThat(x).isLessThan(0.1f)
    }

    @Test
    fun `output is clamped to unit range`() {
        val engine = EyeTrackingEngine(config, calibration)
        val (x, y) = engine.update(0.9f, 0.1f, yaw = 0f, pitch = 0f)
        assertThat(x).isAtMost(1.0f)
        assertThat(y).isAtLeast(0.0f)
    }
}
