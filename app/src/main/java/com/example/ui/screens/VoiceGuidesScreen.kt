package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GuideItem
import com.example.ui.components.VoiceGuideCard
import com.example.ui.theme.SeniorNavy
import com.example.ui.theme.SeniorPrimaryOrange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoiceGuidesScreen(
    guides: List<GuideItem>,
    playingAudioId: String?,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onPlayAudio: (String, String) -> Unit,
    onStopAudio: () -> Unit,
    onStartOverlay: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Calls", "WhatsApp", "YouTube", "Emergency")

    val filteredGuides = if (selectedCategory == "All") {
        guides
    } else {
        guides.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "आवाज गाइड (Voice Assistant Guides)",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onSpeak("पीछे जाएं")
                            onBack()
                        },
                        modifier = Modifier.testTag("guides_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SeniorNavy)
            )
        },
        containerColor = Color(0xFFF4F6F8)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Category Filter Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            onSpeak("कैटेगरी $category")
                            selectedCategory = category
                        },
                        label = {
                            Text(
                                text = when(category) {
                                    "All" -> "सभी (All)"
                                    "Calls" -> "फोन कॉल"
                                    "WhatsApp" -> "व्हाट्सएप"
                                    "YouTube" -> "यूट्यूब"
                                    "Emergency" -> "इमरजेंसी"
                                    else -> category
                                },
                                fontSize = 16.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.White else SeniorNavy
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SeniorPrimaryOrange,
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("filter_chip_$category")
                    )
                }
            }

            // Guides List
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredGuides) { guide ->
                    VoiceGuideCard(
                        guide = guide,
                        isPlaying = playingAudioId == guide.id,
                        onPlayAudio = { script -> onPlayAudio(guide.id, script) },
                        onStopAudio = onStopAudio,
                        onStartOverlay = onStartOverlay
                    )
                }
            }
        }
    }
}
