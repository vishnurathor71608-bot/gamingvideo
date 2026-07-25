package com.example.service

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class SeniorAccessibilityService : AccessibilityService() {

    private lateinit var ttsEngine: TTSEngine
    private val serviceScope = CoroutineScope(Dispatchers.Main + Job())
    private val struggleDetector = StruggleDetector()

    override fun onCreate() {
        super.onCreate()
        ttsEngine = TTSEngine(this)
        Log.d("SeniorAccessibility", "SeniorAccessibilityService started")

        serviceScope.launch {
            struggleDetector.events.collect { event ->
                when (event) {
                    is StruggleEvent.RapidTapsDetected -> {
                        ttsEngine.speak("क्या आपको मदद चाहिए? गाइड बटन दबाएं", true)
                    }
                    is StruggleEvent.LongInactivityOnTask -> {
                        ttsEngine.speak("अगर आप आगे की गाइड देखना चाहते हैं तो बटन दबाएं", true)
                    }
                    else -> {}
                }
            }
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        when (event.eventType) {
            AccessibilityEvent.TYPE_VIEW_CLICKED,
            AccessibilityEvent.TYPE_VIEW_FOCUSED -> {
                val contentDescStr = event.contentDescription?.toString().orEmpty()
                val textListStr = event.text?.filterNotNull()?.joinToString(" ").orEmpty()

                val speakText = if (contentDescStr.isNotBlank()) contentDescStr else textListStr

                if (speakText.isNotBlank()) {
                    serviceScope.launch {
                        struggleDetector.registerTap(speakText)
                    }
                    ttsEngine.speak(speakText, true)
                }
            }
        }
    }

    override fun onInterrupt() {
        ttsEngine.stop()
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsEngine.shutdown()
    }
}
