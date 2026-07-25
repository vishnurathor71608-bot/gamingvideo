package com.example.service

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

sealed class StruggleEvent {
    data class RapidTapsDetected(val count: Int, val elementText: String) : StruggleEvent()
    data class LongInactivityOnTask(val elementText: String) : StruggleEvent()
    data class UnhandledIncomingCallAlert(val number: String) : StruggleEvent()
}

class StruggleDetector {

    private val _events = MutableSharedFlow<StruggleEvent>()
    val events: SharedFlow<StruggleEvent> = _events.asSharedFlow()

    private var lastTapTime: Long = 0
    private var tapCount: Int = 0
    private var lastTappedElement: String = ""

    suspend fun registerTap(elementText: String) {
        val currentTime = System.currentTimeMillis()
        if (elementText == lastTappedElement && (currentTime - lastTapTime) < 600) {
            tapCount++
            if (tapCount >= 3) {
                _events.emit(StruggleEvent.RapidTapsDetected(tapCount, elementText))
                tapCount = 0
            }
        } else {
            tapCount = 1
            lastTappedElement = elementText
        }
        lastTapTime = currentTime
    }

    suspend fun registerInactivity(elementText: String) {
        _events.emit(StruggleEvent.LongInactivityOnTask(elementText))
    }
}
