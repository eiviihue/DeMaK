package com.demak.app.domain.contract

import androidx.camera.view.PreviewView
import androidx.compose.ui.geometry.Offset
import androidx.lifecycle.LifecycleOwner
import com.demak.app.data.model.GestureEvent
import kotlinx.coroutines.flow.StateFlow

/** CameraX front-camera lifecycle + frame source. */
interface CameraManager {
    val isCameraActive: StateFlow<Boolean>
    fun startCamera(lifecycleOwner: LifecycleOwner, previewView: PreviewView? = null)
    fun stopCamera()
}

/** Unified eye + head gesture pipeline consumed by the accessibility service. */
interface GestureRecognitionEngine {
    val gestureFlow: StateFlow<GestureEvent?>
    val isTrackingActive: StateFlow<Boolean>
    val cursorPosition: StateFlow<Offset>
    /** Live diagnostic text (face/gaze/head values) for the on-screen HUD. */
    val debugInfo: StateFlow<String>
    fun start()
    fun stop()
    fun pause()
    fun resume()
}

/** Calibration progress states. */
enum class CalibrationState { IDLE, STEP_CENTER, STEP_VERTICAL, STEP_HORIZONTAL, COMPLETED, ERROR }

/** Drives the 3-step eye calibration flow. */
interface CalibrationManager {
    val calibrationState: StateFlow<CalibrationState>
    val isCalibrated: StateFlow<Boolean>
    suspend fun startCalibration()
    /** Captures the current step; returns false if no face/gaze was sampled. */
    suspend fun captureCalibrationPoint(step: Int): Boolean
    suspend fun resetCalibration()
}

/** Call-only SOS to the configured emergency contact. */
interface EmergencyCallManager {
    suspend fun callEmergencyContact(): Result<Unit>
    fun hasEmergencyContact(): kotlinx.coroutines.flow.Flow<Boolean>
}
