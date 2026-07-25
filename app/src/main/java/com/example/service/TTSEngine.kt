package com.example.service

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale

class TTSEngine(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isInitialized = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking

    private val _currentLanguage = MutableStateFlow("Hindi")
    val currentLanguage: StateFlow<String> = _currentLanguage

    private var currentSpeed = 0.85f
    private var currentPitch = 1.0f

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val hindiLocale = Locale("hi", "IN")
            val result = tts?.setLanguage(hindiLocale)
            
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.w("TTSEngine", "Hindi TTS language missing, defaulting to English/Indian English")
                tts?.setLanguage(Locale("en", "IN"))
                _currentLanguage.value = "English"
            } else {
                _currentLanguage.value = "Hindi"
            }

            tts?.setSpeechRate(currentSpeed)
            tts?.setPitch(currentPitch)

            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                }
            })

            isInitialized = true
            Log.d("TTSEngine", "TTS Engine successfully initialized")
        } else {
            Log.e("TTSEngine", "TTS Engine initialization failed")
        }
    }

    fun configureSettings(speed: Float, pitch: Float, language: String) {
        currentSpeed = speed
        currentPitch = pitch
        _currentLanguage.value = language

        tts?.setSpeechRate(speed)
        tts?.setPitch(pitch)

        when (language.lowercase()) {
            "hindi" -> tts?.setLanguage(Locale("hi", "IN"))
            "marathi" -> tts?.setLanguage(Locale("mr", "IN"))
            "bengali" -> tts?.setLanguage(Locale("bn", "IN"))
            else -> tts?.setLanguage(Locale("en", "IN"))
        }
    }

    fun speak(text: String, isEnabled: Boolean = true) {
        if (!isEnabled || text.isBlank()) return
        if (!isInitialized) {
            Log.w("TTSEngine", "TTS requested before initialization complete")
            return
        }

        tts?.stop()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "Utterance_${System.currentTimeMillis()}")
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }
}
