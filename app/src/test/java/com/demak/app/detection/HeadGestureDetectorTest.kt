package com.demak.app.detection

import com.demak.app.data.model.GestureType
import com.demak.app.data.model.HeadPose
import com.demak.app.detection.gesture.GestureConfig
import com.demak.app.detection.head.HeadGestureDetector
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class HeadGestureDetectorTest {

    private val config = GestureConfig(
        yawThresholdDeg = 25f,
        rollThresholdDeg = 25f,
        headDeadzoneDeg = 10f,
        headHoldMs = 800L,
        headCooldownMs = 1200L,
    )

    private fun pose(yaw: Float = 0f, roll: Float = 0f, t: Long) =
        HeadPose(yaw = yaw, pitch = 0f, roll = roll, timestamp = t)

    @Test
    fun `held right turn fires swipe next`() {
        val d = HeadGestureDetector(config)
        val base = 100_000L
        assertThat(d.update(pose(yaw = 30f, t = base))).isNull()
        assertThat(d.update(pose(yaw = 30f, t = base + 800))).isEqualTo(GestureType.SWIPE_NEXT)
    }

    @Test
    fun `held left turn fires swipe previous`() {
        val d = HeadGestureDetector(config)
        val base = 100_000L
        d.update(pose(yaw = -30f, t = base))
        assertThat(d.update(pose(yaw = -30f, t = base + 900))).isEqualTo(GestureType.SWIPE_PREVIOUS)
    }

    @Test
    fun `right tilt fires zoom in`() {
        val d = HeadGestureDetector(config)
        val base = 100_000L
        d.update(pose(roll = 30f, t = base))
        assertThat(d.update(pose(roll = 30f, t = base + 800))).isEqualTo(GestureType.ZOOM_IN)
    }

    @Test
    fun `within deadzone produces nothing`() {
        val d = HeadGestureDetector(config)
        assertThat(d.update(pose(yaw = 5f, roll = 5f, t = 100_000L))).isNull()
    }

    @Test
    fun `brief turn that does not meet hold does not fire`() {
        val d = HeadGestureDetector(config)
        val base = 100_000L
        assertThat(d.update(pose(yaw = 30f, t = base))).isNull()
        assertThat(d.update(pose(yaw = 30f, t = base + 200))).isNull()
    }
}
