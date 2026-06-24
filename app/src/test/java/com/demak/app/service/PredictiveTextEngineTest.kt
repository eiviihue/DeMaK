package com.demak.app.service

import com.demak.app.service.input.PredictiveTextEngine
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PredictiveTextEngineTest {

    private val engine = PredictiveTextEngine()

    @Test
    fun `suggests indonesian word by prefix`() {
        assertThat(engine.suggest("sa")).contains("saya")
    }

    @Test
    fun `suggests english word by prefix`() {
        assertThat(engine.suggest("hel")).contains("hello")
    }

    @Test
    fun `blank prefix yields nothing`() {
        assertThat(engine.suggest("")).isEmpty()
    }

    @Test
    fun `respects suggestion limit`() {
        assertThat(engine.suggest("a", limit = 2).size).isAtMost(2)
    }

    @Test
    fun `exact word is not suggested back`() {
        assertThat(engine.suggest("saya")).doesNotContain("saya")
    }
}
