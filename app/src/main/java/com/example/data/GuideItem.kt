package com.example.data

data class GuideStep(
    val stepNumber: Int,
    val titleHindi: String,
    val titleEnglish: String,
    val descriptionHindi: String,
    val descriptionEnglish: String,
    val targetAction: String
)

data class GuideItem(
    val id: String,
    val titleHindi: String,
    val titleEnglish: String,
    val category: String, // "Calls", "WhatsApp", "YouTube", "Emergency"
    val iconName: String,
    val overviewHindi: String,
    val overviewEnglish: String,
    val audioScriptHindi: String,
    val steps: List<GuideStep>
)
