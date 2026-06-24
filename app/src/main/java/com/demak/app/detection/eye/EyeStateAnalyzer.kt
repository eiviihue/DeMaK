package com.demak.app.detection.eye

import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import kotlin.math.hypot

/**
 * Computes Eye Aspect Ratio (EAR) and *gaze* from MediaPipe FaceLandmarker
 * landmarks (478-point model with refined iris points).
 *
 * Gaze is the iris position **relative to the eye corners/lids**, not the
 * absolute image position — otherwise the cursor tracks head movement instead
 * of the pupil.
 */
object EyeStateAnalyzer {

    // Right eye (subject's right).
    private const val R_CORNER_OUTER = 33
    private const val R_CORNER_INNER = 133
    private const val R_TOP_1 = 159
    private const val R_TOP_2 = 158
    private const val R_BOTTOM_1 = 145
    private const val R_BOTTOM_2 = 153

    // Left eye.
    private const val L_CORNER_OUTER = 263
    private const val L_CORNER_INNER = 362
    private const val L_TOP_1 = 386
    private const val L_TOP_2 = 385
    private const val L_BOTTOM_1 = 374
    private const val L_BOTTOM_2 = 380

    // Iris centers (refined-landmark indices).
    private const val R_IRIS_CENTER = 468
    private const val L_IRIS_CENTER = 473

    const val DEFAULT_EAR_THRESHOLD = 0.20f

    fun eyeAspectRatio(landmarks: List<NormalizedLandmark>, left: Boolean): Float {
        val (cOuter, cInner, t1, t2, b1, b2) = if (left) {
            intArrayOf(L_CORNER_OUTER, L_CORNER_INNER, L_TOP_1, L_TOP_2, L_BOTTOM_1, L_BOTTOM_2).toList()
        } else {
            intArrayOf(R_CORNER_OUTER, R_CORNER_INNER, R_TOP_1, R_TOP_2, R_BOTTOM_1, R_BOTTOM_2).toList()
        }
        val horizontal = dist(landmarks, cOuter, cInner)
        if (horizontal <= 1e-6f) return 0f
        val v1 = dist(landmarks, t1, b1)
        val v2 = dist(landmarks, t2, b2)
        return (v1 + v2) / (2f * horizontal)
    }

    /**
     * Gaze position in 0..1, where ~0.5 is looking straight ahead. Averages both
     * eyes; computed relative to each eye's own corners so it is (mostly)
     * invariant to head translation.
     */
    fun gazePoint(landmarks: List<NormalizedLandmark>): Pair<Float, Float> {
        val r = eyeGaze(landmarks, R_IRIS_CENTER, R_CORNER_OUTER, R_CORNER_INNER, R_TOP_1, R_BOTTOM_1)
        val l = eyeGaze(landmarks, L_IRIS_CENTER, L_CORNER_OUTER, L_CORNER_INNER, L_TOP_1, L_BOTTOM_1)
        return ((r.first + l.first) / 2f) to ((r.second + l.second) / 2f)
    }

    private fun eyeGaze(
        lm: List<NormalizedLandmark>,
        iris: Int, outer: Int, inner: Int, top: Int, bottom: Int,
    ): Pair<Float, Float> {
        val pIris = lm.getOrNull(iris) ?: return 0.5f to 0.5f
        val pOuter = lm.getOrNull(outer) ?: return 0.5f to 0.5f
        val pInner = lm.getOrNull(inner) ?: return 0.5f to 0.5f
        val pTop = lm.getOrNull(top) ?: return 0.5f to 0.5f
        val pBottom = lm.getOrNull(bottom) ?: return 0.5f to 0.5f
        val gx = ratio(pIris.x(), pOuter.x(), pInner.x())
        val gy = ratio(pIris.y(), pTop.y(), pBottom.y())
        return gx to gy
    }

    private fun ratio(v: Float, a: Float, b: Float): Float {
        val d = b - a
        if (kotlin.math.abs(d) < 1e-6f) return 0.5f
        return ((v - a) / d).coerceIn(0f, 1f)
    }

    private fun dist(landmarks: List<NormalizedLandmark>, a: Int, b: Int): Float {
        val pa = landmarks.getOrNull(a) ?: return 0f
        val pb = landmarks.getOrNull(b) ?: return 0f
        return hypot((pa.x() - pb.x()).toDouble(), (pa.y() - pb.y()).toDouble()).toFloat()
    }

    private operator fun List<Int>.component6(): Int = this[5]
}
