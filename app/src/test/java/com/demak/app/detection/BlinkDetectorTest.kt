package com.demak.app.detection

import com.demak.app.data.model.EyeState
import com.demak.app.data.model.GestureType
import com.demak.app.detection.eye.BlinkDetector
import com.demak.app.detection.gesture.GestureConfig
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class BlinkDetectorTest {

    private val config = GestureConfig() // defaults: hold 1500ms, click count 2

    /** openRatio: closed ~0.10, open ~0.30. */
    private fun state(leftClosed: Boolean, rightClosed: Boolean, t: Long) = EyeState(
        pupilX = 0.5f, pupilY = 0.5f,
        leftEyeOpenRatio = if (leftClosed) 0.10f else 0.30f,
        rightEyeOpenRatio = if (rightClosed) 0.10f else 0.30f,
        isLeftEyeClosed = leftClosed, isRightEyeClosed = rightClosed,
        timestamp = t,
    )

    @Test
    fun `holding right eye starts scroll up after hold time`() {
        val d = BlinkDetector(config)
        val base = 100_000L
        assertThat(d.update(state(leftClosed = false, rightClosed = true, t = base))).isNull()
        val fired = d.update(state(leftClosed = false, rightClosed = true, t = base + 1500))
        assertThat(fired).isEqualTo(GestureType.SCROLL_UP)
    }

    @Test
    fun `holding left eye starts scroll down after hold time`() {
        val d = BlinkDetector(config)
        val base = 100_000L
        d.update(state(leftClosed = true, rightClosed = false, t = base))
        val fired = d.update(state(leftClosed = true, rightClosed = false, t = base + 1500))
        assertThat(fired).isEqualTo(GestureType.SCROLL_DOWN)
    }

    @Test
    fun `scroll keeps repeating while eye stays closed`() {
        val d = BlinkDetector(config)
        val base = 100_000L
        d.update(state(leftClosed = false, rightClosed = true, t = base))
        val first = d.update(state(leftClosed = false, rightClosed = true, t = base + 1500))
        // Next emit only after scrollRepeatMs (default 900ms).
        val again = d.update(state(leftClosed = false, rightClosed = true, t = base + 1500 + 1000))
        assertThat(first).isEqualTo(GestureType.SCROLL_UP)
        assertThat(again).isEqualTo(GestureType.SCROLL_UP)
    }

    @Test
    fun `opening eye stops scrolling`() {
        val d = BlinkDetector(config)
        val base = 100_000L
        d.update(state(leftClosed = false, rightClosed = true, t = base))
        d.update(state(leftClosed = false, rightClosed = true, t = base + 1500))
        // Eye reopens -> no scroll, and the hold timer resets.
        assertThat(d.update(state(leftClosed = false, rightClosed = false, t = base + 1700))).isNull()
        assertThat(d.isEyeEngaged()).isFalse()
    }

    @Test
    fun `both eyes open produces no gesture`() {
        val d = BlinkDetector(config)
        assertThat(d.update(state(leftClosed = false, rightClosed = false, t = 100_000L))).isNull()
    }

    @Test
    fun `holding both eyes closed fires confirm click`() {
        val d = BlinkDetector(config) // clickHoldMs default 2000
        val base = 100_000L
        assertThat(d.update(state(leftClosed = true, rightClosed = true, t = base))).isNull()
        val fired = d.update(state(leftClosed = true, rightClosed = true, t = base + 2000))
        assertThat(fired).isEqualTo(GestureType.CONFIRM_CLICK)
    }
}
