package com.demak.app.ui.screens.calibration

import android.content.Context
import androidx.camera.view.PreviewView
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.domain.contract.CalibrationManager
import com.demak.app.domain.contract.CalibrationState
import com.demak.app.domain.contract.CameraManager
import com.demak.app.service.TrackingController
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Feedback state for the current calibration step. */
enum class CaptureState { IDLE, CAPTURING, SUCCESS, ERROR }

@HiltViewModel
class CalibrationViewModel @Inject constructor(
    @ApplicationContext private val appContext: Context,
    private val calibrationManager: CalibrationManager,
    private val cameraManager: CameraManager,
) : ViewModel() {

    val state: StateFlow<CalibrationState> = calibrationManager.calibrationState

    private val _capture = MutableStateFlow(CaptureState.IDLE)
    val capture: StateFlow<CaptureState> = _capture.asStateFlow()

    /**
     * Enter calibration: stop the cursor foreground service first and WAIT for it
     * to fully tear down (its onDestroy nulls the face-mesh listener + releases
     * the camera asynchronously), then bind our own camera + start sampling.
     * Without the wait, the late onDestroy removed our listener and detection saw
     * no frames ("face not detected").
     */
    fun onEnter(owner: LifecycleOwner, previewView: PreviewView) {
        viewModelScope.launch {
            TrackingController.stop(appContext)
            delay(700) // let CursorOverlayService.onDestroy finish releasing camera/listener
            cameraManager.startCamera(owner, previewView)
            calibrationManager.startCalibration()
        }
    }

    fun onExit() {
        viewModelScope.launch {
            cameraManager.stopCamera()
            calibrationManager.resetCalibration()
            TrackingController.start(appContext)
        }
    }

    /** Shows a spinner while sampling, then confirms success or reports an error. */
    fun captureStep(step: Int) {
        if (_capture.value == CaptureState.CAPTURING) return
        viewModelScope.launch {
            _capture.value = CaptureState.CAPTURING
            delay(SAMPLE_MS)
            val ok = calibrationManager.captureCalibrationPoint(step)
            _capture.value = if (ok) CaptureState.SUCCESS else CaptureState.ERROR
            if (ok) {
                delay(CONFIRM_MS)
                _capture.value = CaptureState.IDLE
            }
        }
    }

    fun dismissError() { _capture.value = CaptureState.IDLE }

    private companion object {
        const val SAMPLE_MS = 1800L
        const val CONFIRM_MS = 900L
    }
}
