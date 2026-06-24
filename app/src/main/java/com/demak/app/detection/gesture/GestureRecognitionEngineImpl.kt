package com.demak.app.detection.gesture

import androidx.compose.ui.geometry.Offset
import com.demak.app.data.model.GestureEvent
import com.demak.app.data.model.GestureType
import com.demak.app.detection.eye.BlinkDetector
import com.demak.app.detection.eye.EyeTrackingEngine
import com.demak.app.detection.face.FaceMeshProcessor
import com.demak.app.detection.head.HeadGestureDetector
import com.demak.app.domain.contract.GestureRecognitionEngine
import com.demak.app.domain.contract.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Unified eye + head gesture pipeline. Consumes FaceLandmarker results, runs the
 * blink/head detectors and the cursor mapper, and emits prioritized gestures.
 */
@Singleton
class GestureRecognitionEngineImpl @Inject constructor(
    private val faceMeshProcessor: FaceMeshProcessor,
    private val settingsRepository: SettingsRepository,
) : GestureRecognitionEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Volatile private var config = GestureConfig()
    private val blinkDetector = BlinkDetector(config)
    private val headDetector = HeadGestureDetector(config)
    private val eyeTracker = EyeTrackingEngine(config, com.demak.app.data.model.CalibrationData())

    private val _gestureFlow = MutableStateFlow<GestureEvent?>(null)
    override val gestureFlow: StateFlow<GestureEvent?> = _gestureFlow.asStateFlow()

    private val _isTrackingActive = MutableStateFlow(false)
    override val isTrackingActive: StateFlow<Boolean> = _isTrackingActive.asStateFlow()

    private val _cursorPosition = MutableStateFlow(Offset(0.5f, 0.5f))
    override val cursorPosition: StateFlow<Offset> = _cursorPosition.asStateFlow()

    private val _debugInfo = MutableStateFlow("starting…")
    override val debugInfo: StateFlow<String> = _debugInfo.asStateFlow()

    @Volatile private var paused = false
    private var logFrame = 0

    init {
        scope.launch {
            settingsRepository.settings.collect { s ->
                config = config.copy(
                    cursorSensitivity = s.cursorSensitivity,
                    cursorSpeed = s.cursorSpeed,
                    singleEyeHoldMs = s.blinkDurationMs,
                )
                blinkDetector.updateConfig(config)
                headDetector.updateConfig(config)
                eyeTracker.updateConfig(config)
            }
        }
        scope.launch {
            settingsRepository.calibration.collect { eyeTracker.updateCalibration(it) }
        }
    }

    override fun start() {
        faceMeshProcessor.onNoFace = {
            if (!paused) _debugInfo.value = "WAJAH TIDAK TERDETEKSI"
        }
        faceMeshProcessor.onResult = { eyeState, headPose ->
            if (!paused) {
                // Run detection first so openness is current.
                val blink = blinkDetector.update(eyeState)

                // Freeze the cursor while an eye is closed: closing the eyes makes
                // the iris landmarks jump, which otherwise flicks the cursor right
                // as you try to click. Hold the last good position instead.
                if (!blinkDetector.anyEyeClosed()) {
                    val (cx, cy) = eyeTracker.update(
                        eyeState.pupilX, eyeState.pupilY, headPose.yaw, headPose.pitch,
                    )
                    _cursorPosition.value = Offset(cx, cy)
                }
                val cur = _cursorPosition.value

                _debugInfo.value = String.format(
                    "wajah OK | %s | kursor=(%.2f,%.2f)\ngaze=(%.2f,%.2f) yaw=%.0f pitch=%.0f roll=%.0f",
                    blinkDetector.opennessDebug(), cur.x, cur.y,
                    eyeState.pupilX, eyeState.pupilY,
                    headPose.yaw, headPose.pitch, headPose.roll,
                )

                // Detailed periodic log (~1/sec) for the txt log.
                if (++logFrame % 6 == 0) {
                    android.util.Log.d(
                        "DeMaKGesture",
                        String.format(
                            "state | %s | gaze=(%.2f,%.2f) cur=(%.2f,%.2f) yaw=%.0f pitch=%.0f roll=%.0f",
                            blinkDetector.opennessDebug(),
                            eyeState.pupilX, eyeState.pupilY, cur.x, cur.y,
                            headPose.yaw, headPose.pitch, headPose.roll,
                        ),
                    )
                }
                val head = if (!blinkDetector.isEyeEngaged()) headDetector.update(headPose) else null
                val type = blink ?: head
                if (type != null) {
                    android.util.Log.d("DeMaKGesture", "emit $type cursor=(${cur.x},${cur.y})")
                    _gestureFlow.value = GestureEvent(
                        type = type,
                        confidence = 1f,
                        timestamp = eyeState.timestamp,
                        cursorX = cur.x,
                        cursorY = cur.y,
                    )
                }
            }
        }
        _isTrackingActive.value = true
        paused = false
    }

    override fun stop() {
        faceMeshProcessor.onResult = null
        faceMeshProcessor.onNoFace = null
        _isTrackingActive.value = false
    }

    override fun pause() {
        paused = true
        _isTrackingActive.value = false
    }

    override fun resume() {
        paused = false
        _isTrackingActive.value = true
    }
}
