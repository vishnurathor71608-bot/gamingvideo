package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_settings")
data class SettingsEntity(
    @PrimaryKey val id: Int = 1,
    val voiceGuidanceEnabled: Boolean = true,
    val selectedLanguage: String = "Hindi", // "Hindi", "English", "Marathi", "Bengali"
    val voiceSpeed: Float = 0.85f,
    val voicePitch: Float = 1.0f,
    val textSize: String = "Ultra Large",
    val showCallApp: Boolean = true,
    val showWhatsApp: Boolean = true,
    val showCamera: Boolean = true,
    val showYouTube: Boolean = true,
    val showBattery: Boolean = true,
    val showGuides: Boolean = true,
    val enableOverlayGuide: Boolean = true,
    val struggleDetectionSensitivity: String = "Medium",
    val caregiverPin: String = "1234"
)
