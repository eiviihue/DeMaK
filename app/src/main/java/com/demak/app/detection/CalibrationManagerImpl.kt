package com.demak.app.detection

import com.demak.app.data.model.CalibrationData
import com.demak.app.detection.face.FaceMeshProcessor
import com.demak.app.domain.contract.CalibrationManager
import com.demak.app.domain.contract.CalibrationState
import com.demak.app.domain.contract.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.max

/**
 * Drives the 3-step calibration. While active it samples iris positions directly
 * from [FaceMeshProcessor], tracking the centre and the observed motion range.
 */
@Singleton
class CalibrationManagerImpl @Inject constructor(
    private val faceMeshProcessor: FaceMeshProcessor,
    private val settingsRepository: SettingsRepository,
) : CalibrationManager {

    private val _calibrationState = MutableStateFlow(CalibrationState.IDLE)
    override val calibrationState: StateFlow<CalibrationState> = _calibrationState.asStateFlow()

    private val _isCalibrated = MutableStateFlow(false)
    override val isCalibrated: StateFlow<Boolean> = _isCalibrated.asStateFlow()

    @Volatile private var lastX = 0.5f
    @Volatile private var lastY = 0.5f
    @Volatile private var sampleCount = 0
    private var minX = 1f
    private var maxX = 0f
    private var minY = 1f
    private var maxY = 0f

    private var centerX = 0.5f
    private var centerY = 0.5f

    override suspend fun startCalibration() {
        resetRanges()
        faceMeshProcessor.onResult = { eyeState, _ ->
            lastX = eyeState.pupilX
            lastY = eyeState.pupilY
            sampleCount++
            minX = minOf(minX, eyeState.pupilX); maxX = maxOf(maxX, eyeState.pupilX)
            minY = minOf(minY, eyeState.pupilY); maxY = maxOf(maxY, eyeState.pupilY)
        }
        _calibrationState.value = CalibrationState.STEP_CENTER
    }

    override suspend fun captureCalibrationPoint(step: Int): Boolean {
        // Require that a face was actually sampled during this step.
        if (sampleCount < MIN_SAMPLES) return false
        when (step) {
            1 -> {
                centerX = lastX
                centerY = lastY
                resetRanges()
                _calibrationState.value = CalibrationState.STEP_VERTICAL
            }
            2 -> {
                val offsetY = max(abs(maxY - centerY), abs(centerY - minY)).coerceAtLeast(0.05f)
                pendingOffsetY = offsetY
                resetRanges()
                _calibrationState.value = CalibrationState.STEP_HORIZONTAL
            }
            3 -> {
                val offsetX = max(abs(maxX - centerX), abs(centerX - minX)).coerceAtLeast(0.05f)
                val data = CalibrationData(
                    centerPupilX = centerX,
                    centerPupilY = centerY,
                    maxPupilOffsetX = offsetX,
                    maxPupilOffsetY = pendingOffsetY,
                    isCalibrated = true,
                    calibratedAt = System.currentTimeMillis(),
                )
                settingsRepository.saveCalibration(data)
                _isCalibrated.value = true
                _calibrationState.value = CalibrationState.COMPLETED
                faceMeshProcessor.onResult = null
            }
        }
        return true
    }

    override suspend fun resetCalibration() {
        resetRanges()
        pendingOffsetY = 0.12f
        _calibrationState.value = CalibrationState.IDLE
        faceMeshProcessor.onResult = null
    }

    private var pendingOffsetY = 0.12f

    private fun resetRanges() {
        minX = 1f; maxX = 0f; minY = 1f; maxY = 0f
        sampleCount = 0
    }

    private companion object {
        const val MIN_SAMPLES = 3
    }
}
