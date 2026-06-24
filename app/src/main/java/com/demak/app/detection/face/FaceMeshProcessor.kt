package com.demak.app.detection.face

import android.content.Context
import android.graphics.Bitmap
import com.demak.app.data.model.EyeState
import com.demak.app.data.model.HeadPose
import com.demak.app.detection.eye.EyeStateAnalyzer
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.facelandmarker.FaceLandmarker
import com.google.mediapipe.tasks.vision.facelandmarker.FaceLandmarkerResult
import kotlin.math.atan2
import kotlin.math.sqrt

/**
 * Wraps MediaPipe FaceLandmarker (LIVE_STREAM). Converts each result into an
 * [EyeState] + [HeadPose] and forwards them to [onResult].
 */
class FaceMeshProcessor(
    context: Context,
    private val earThreshold: Float = EyeStateAnalyzer.DEFAULT_EAR_THRESHOLD,
) {
    var onResult: ((EyeState, HeadPose) -> Unit)? = null
    var onNoFace: (() -> Unit)? = null

    private val landmarker: FaceLandmarker = run {
        val base = BaseOptions.builder().setModelAssetPath(MODEL_PATH).build()
        val options = FaceLandmarker.FaceLandmarkerOptions.builder()
            .setBaseOptions(base)
            .setRunningMode(RunningMode.LIVE_STREAM)
            .setNumFaces(1)
            .setMinFaceDetectionConfidence(0.5f)
            .setMinFacePresenceConfidence(0.5f)
            .setMinTrackingConfidence(0.5f)
            .setOutputFacialTransformationMatrixes(true)
            .setResultListener { result, _ -> handleResult(result) }
            .build()
        FaceLandmarker.createFromOptions(context, options)
    }

    /** Submit a frame for asynchronous detection. */
    fun process(bitmap: Bitmap, timestampMs: Long) {
        val mpImage = BitmapImageBuilder(bitmap).build()
        landmarker.detectAsync(mpImage, timestampMs)
    }

    fun close() = landmarker.close()

    private var frameLog = 0

    private fun handleResult(result: FaceLandmarkerResult) {
        val faces = result.faceLandmarks()
        if (++frameLog % 30 == 0) {
            android.util.Log.d("DeMaKGesture", "frame: faces=${faces.size}")
        }
        if (faces.isEmpty()) {
            onNoFace?.invoke()
            return
        }
        val landmarks = faces[0]
        val now = System.currentTimeMillis()

        val rightEar = EyeStateAnalyzer.eyeAspectRatio(landmarks, left = false)
        val leftEar = EyeStateAnalyzer.eyeAspectRatio(landmarks, left = true)
        // Gaze = iris position relative to the eye corners (head-invariant).
        val (gazeX, gazeY) = EyeStateAnalyzer.gazePoint(landmarks)

        val eyeState = EyeState(
            pupilX = gazeX,
            pupilY = gazeY,
            leftEyeOpenRatio = leftEar,
            rightEyeOpenRatio = rightEar,
            isLeftEyeClosed = leftEar < earThreshold,
            isRightEyeClosed = rightEar < earThreshold,
            timestamp = now,
        )

        val headPose = result.facialTransformationMatrixes()
            .takeIf { it.isPresent && it.get().isNotEmpty() }
            ?.let { eulerFromMatrix(it.get()[0], now) }
            ?: HeadPose(0f, 0f, 0f, now)

        onResult?.invoke(eyeState, headPose)
    }

    /** Extracts yaw/pitch/roll (degrees) from a column-major 4x4 transform matrix. */
    private fun eulerFromMatrix(m: FloatArray, timestamp: Long): HeadPose {
        fun at(row: Int, col: Int) = m[col * 4 + row]
        val r00 = at(0, 0); val r10 = at(1, 0); val r20 = at(2, 0)
        val r21 = at(2, 1); val r22 = at(2, 2)
        val sy = sqrt((r00 * r00 + r10 * r10).toDouble()).toFloat()
        val pitch = Math.toDegrees(atan2(r21.toDouble(), r22.toDouble())).toFloat()
        val yaw = Math.toDegrees(atan2(-r20.toDouble(), sy.toDouble())).toFloat()
        val roll = Math.toDegrees(atan2(r10.toDouble(), r00.toDouble())).toFloat()
        return HeadPose(yaw = yaw, pitch = pitch, roll = roll, timestamp = timestamp)
    }

    private companion object {
        const val MODEL_PATH = "face_landmarker.task"
    }
}
