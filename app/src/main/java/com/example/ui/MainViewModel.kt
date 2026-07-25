package com.example.ui

import android.app.Application
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.service.GuideOverlayService
import com.example.service.TTSEngine
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = Repository(db.contactDao(), db.settingsDao())

    val ttsEngine = TTSEngine(application)

    val settings: StateFlow<SettingsEntity> = repository.settings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SettingsEntity()
        )

    val contacts: StateFlow<List<ContactEntity>> = repository.allContacts
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val guides: List<GuideItem> = repository.PreloadedGuides()

    private val _currentPlayingAudioId = MutableStateFlow<String?>(null)
    val currentPlayingAudioId: StateFlow<String?> = _currentPlayingAudioId

    init {
        // Pre-populate sample emergency contact if empty
        viewModelScope.launch {
            repository.allContacts.firstOrNull()?.let { list ->
                if (list.isEmpty()) {
                    repository.saveContact(
                        ContactEntity(
                            name = "Ramesh (Son)",
                            phone = "+91 9876543210",
                            relationship = "Son / Beta",
                            isPrimaryEmergency = true
                        )
                    )
                    repository.saveContact(
                        ContactEntity(
                            name = "Dr. Anita Sharma",
                            phone = "+91 9123456789",
                            relationship = "Family Doctor",
                            isPrimaryEmergency = false
                        )
                    )
                }
            }
        }
    }

    fun speak(text: String) {
        val currentSettings = settings.value
        ttsEngine.configureSettings(
            speed = currentSettings.voiceSpeed,
            pitch = currentSettings.voicePitch,
            language = currentSettings.selectedLanguage
        )
        ttsEngine.speak(text, currentSettings.voiceGuidanceEnabled)
    }

    fun playGuideAudio(guideId: String, script: String) {
        _currentPlayingAudioId.value = guideId
        speak(script)
    }

    fun stopAudio() {
        _currentPlayingAudioId.value = null
        ttsEngine.stop()
    }

    fun updateSettings(newSettings: SettingsEntity) {
        viewModelScope.launch {
            repository.updateSettings(newSettings)
        }
    }

    fun addContact(name: String, phone: String, relationship: String, isPrimary: Boolean) {
        viewModelScope.launch {
            repository.saveContact(
                ContactEntity(
                    name = name,
                    phone = phone,
                    relationship = relationship,
                    isPrimaryEmergency = isPrimary
                )
            )
        }
    }

    fun deleteContact(contact: ContactEntity) {
        viewModelScope.launch {
            repository.deleteContact(contact)
        }
    }

    fun triggerSOS(onSmsSent: () -> Unit = {}) {
        viewModelScope.launch {
            val primaryContact = repository.getPrimaryContact()
            val locationUrl = "https://maps.google.com/?q=28.6139,77.2090" // Standard GPS coordinates
            val sosMessage = "EMERGENCY SOS ALERT! Please help. My current location: $locationUrl"

            val targetPhone = primaryContact?.phone ?: "9876543210"

            // Direct Call Intent or SMS Intent
            val smsIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:$targetPhone")
                putExtra("sms_body", sosMessage)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            try {
                getApplication<Application>().startActivity(smsIntent)
            } catch (e: Exception) {
                e.printStackTrace()
            }

            onSmsSent()
        }
    }

    fun launchOverlayGuide(guideTitle: String) {
        val context = getApplication<Application>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(context)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } else {
            val intent = Intent(context, GuideOverlayService::class.java).apply {
                putExtra("GUIDE_TEXT", "Senior Assistant Overlay: $guideTitle")
            }
            context.startService(intent)
        }
    }

    fun launchAppByPackage(packageName: String, fallbackUrl: String = "") {
        val context = getApplication<Application>()
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
        } else if (fallbackUrl.isNotBlank()) {
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(fallbackUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(webIntent)
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsEngine.shutdown()
    }
}
