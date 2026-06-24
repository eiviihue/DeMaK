package com.demak.app.service.input

import android.content.Intent
import android.inputmethodservice.InputMethodService
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.View
import android.view.inputmethod.EditorInfo
import com.demak.app.domain.contract.GestureRecognitionEngine
import com.demak.app.domain.contract.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Custom IME: a QWERTY keyboard supporting tap and gaze-dwell selection,
 * prefix predictive text, and voice-to-text.
 */
@AndroidEntryPoint
class DeMaKInputMethodService : InputMethodService(), DeMaKKeyboardView.Listener {

    @Inject lateinit var engine: GestureRecognitionEngine
    @Inject lateinit var settingsRepository: SettingsRepository

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val predictor = PredictiveTextEngine()
    private val currentWord = StringBuilder()

    private var keyboardView: DeMaKKeyboardView? = null
    private var speechRecognizer: SpeechRecognizer? = null

    override fun onCreateInputView(): View {
        val view = DeMaKKeyboardView(this, this)
        keyboardView = view

        val dm = resources.displayMetrics
        engine.cursorPosition.onEach { pos ->
            view.onGaze(pos.x * dm.widthPixels, pos.y * dm.heightPixels)
        }.launchIn(scope)

        settingsRepository.settings.onEach { view.setDwellMs(it.blinkDurationMs) }.launchIn(scope)
        return view
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        currentWord.clear()
        keyboardView?.setSuggestions(emptyList())
    }

    override fun onChar(c: Char) {
        currentWord.append(c)
        currentInputConnection?.setComposingText(currentWord, 1)
        updateSuggestions()
    }

    override fun onDelete() {
        val ic = currentInputConnection ?: return
        if (currentWord.isNotEmpty()) {
            currentWord.deleteCharAt(currentWord.length - 1)
            ic.setComposingText(currentWord, 1)
            updateSuggestions()
        } else {
            ic.deleteSurroundingText(1, 0)
        }
    }

    override fun onSpace() {
        commitCurrentWord()
        currentInputConnection?.commitText(" ", 1)
    }

    override fun onEnter() {
        commitCurrentWord()
        currentInputConnection?.commitText("\n", 1)
    }

    override fun onSuggestion(word: String) {
        currentInputConnection?.commitText("$word ", 1)
        currentWord.clear()
        keyboardView?.setSuggestions(emptyList())
    }

    override fun onMic() {
        startVoiceInput()
    }

    private fun commitCurrentWord() {
        if (currentWord.isNotEmpty()) {
            currentInputConnection?.commitText(currentWord.toString(), 1)
            currentWord.clear()
        } else {
            currentInputConnection?.finishComposingText()
        }
        keyboardView?.setSuggestions(emptyList())
    }

    private fun updateSuggestions() {
        keyboardView?.setSuggestions(predictor.suggest(currentWord.toString()))
    }

    private fun startVoiceInput() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) return
        speechRecognizer?.destroy()
        val recognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer = recognizer
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onResults(results: Bundle?) {
                val text = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                if (!text.isNullOrBlank()) currentInputConnection?.commitText("$text ", 1)
            }
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
        }
        recognizer.startListening(intent)
    }

    override fun onDestroy() {
        speechRecognizer?.destroy()
        speechRecognizer = null
        scope.cancel()
        super.onDestroy()
    }
}
