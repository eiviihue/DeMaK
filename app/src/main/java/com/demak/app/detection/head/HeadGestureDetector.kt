package com.demak.app.detection.head

import com.demak.app.data.model.GestureType
import com.demak.app.data.model.HeadPose
import com.demak.app.detection.gesture.GestureConfig
import kotlin.math.abs

/**
 * Classifies head turns (yaw) into swipe and head tilts (roll) into zoom, with
 * a neutral dead zone, a hold timer, and a cooldown to prevent repeats.
 */
class HeadGestureDetector(private var config: GestureConfig) {

    fun updateConfig(config: GestureConfig) { this.config = config }

    private var candidate: GestureType = GestureType.NONE
    private var candidateSince = 0L
    private var lastFireTime = 0L

    fun update(pose: HeadPose): GestureType? {
        val now = pose.timestamp
        if (now - lastFireTime < config.headCooldownMs) return null

        val detected = when {
            pose.yaw > config.yawThresholdDeg -> GestureType.SWIPE_NEXT
            pose.yaw < -config.yawThresholdDeg -> GestureType.SWIPE_PREVIOUS
            pose.roll > config.rollThresholdDeg -> GestureType.ZOOM_IN
            pose.roll < -config.rollThresholdDeg -> GestureType.ZOOM_OUT
            abs(pose.yaw) < config.headDeadzoneDeg && abs(pose.roll) < config.headDeadzoneDeg -> GestureType.NONE
            else -> candidate // in-between: keep current candidate without resetting
        }

        if (detected == GestureType.NONE) {
            candidate = GestureType.NONE
            return null
        }

        if (detected != candidate) {
            candidate = detected
            candidateSince = now
            return null
        }

        // Same candidate held long enough -> fire.
        if (now - candidateSince >= config.headHoldMs) {
            lastFireTime = now
            candidate = GestureType.NONE
            return detected
        }
        return null
    }
}
