package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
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
import com.example.ui.theme.SeniorNavy
import com.example.ui.theme.SeniorPrimaryOrange

@Composable
fun VoiceGuideCard(
    guide: GuideItem,
    isPlaying: Boolean,
    onPlayAudio: (String) -> Unit,
    onStopAudio: () -> Unit,
    onStartOverlay: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("voice_guide_card_${guide.id}")
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = guide.titleHindi,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = SeniorNavy
                    )
                    Text(
                        text = guide.titleEnglish,
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                }

                // Audio Play/Stop Button
                IconButton(
                    onClick = {
                        if (isPlaying) onStopAudio() else onPlayAudio(guide.audioScriptHindi)
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            if (isPlaying) Color(0xFFC62828) else SeniorPrimaryOrange,
                            RoundedCornerShape(16.dp)
                        )
                        .testTag("audio_toggle_${guide.id}")
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                        contentDescription = "Play voice explanation",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = guide.overviewHindi,
                fontSize = 17.sp,
                color = Color(0xFF333333),
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = { isExpanded = !isExpanded },
                    modifier = Modifier.testTag("expand_guide_${guide.id}")
                ) {
                    Text(
                        text = if (isExpanded) "कदम छिपाएं (Hide Steps)" else "कदम देखें (View ${guide.steps.size} Steps)",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = SeniorPrimaryOrange
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandMore else Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = SeniorPrimaryOrange
                    )
                }

                // Overlay Assistant trigger
                OutlinedButton(
                    onClick = { onStartOverlay(guide.titleHindi) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("overlay_trigger_${guide.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Layers,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "स्क्रीन गाइड bar", fontSize = 14.sp)
                }
            }

            // Accordion Steps List
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .fillMaxWidth()
                ) {
                    Divider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(12.dp))

                    guide.steps.forEach { step ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(SeniorNavy, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${step.stepNumber}",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = step.titleHindi,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SeniorNavy
                                )
                                Text(
                                    text = step.descriptionHindi,
                                    fontSize = 15.sp,
                                    color = Color.DarkGray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
