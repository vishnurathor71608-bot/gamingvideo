package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.SettingsEntity
import com.example.ui.components.BatteryStatusWidget
import com.example.ui.components.SOSDialog
import com.example.ui.components.SeniorButton
import com.example.ui.theme.*

@Composable
fun MainLauncherScreen(
    settings: SettingsEntity,
    onNavigateToDialer: () -> Unit,
    onNavigateToGuides: () -> Unit,
    onNavigateToContacts: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onSpeak: (String) -> Unit,
    onTriggerSOS: () -> Unit,
    onLaunchApp: (String, String) -> Unit
) {
    var showSOSDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    if (showSOSDialog) {
        SOSDialog(
            onDismiss = { showSOSDialog = false },
            onTriggerSOS = {
                onTriggerSOS()
            },
            onSpeak = onSpeak
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "सहायक (Sahayak)",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = SeniorNavy
                    )
                    Text(
                        text = "Senior Phone Assistant",
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                }

                // Voice Toggle & Caregiver Settings Button
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            val newSpeech = if (settings.voiceGuidanceEnabled) "आवाज बंद की गई" else "आवाज चालू की गई"
                            onSpeak(newSpeech)
                        },
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                if (settings.voiceGuidanceEnabled) SeniorPrimaryOrangeLight else Color.LightGray.copy(alpha = 0.4f),
                                CircleShape
                            )
                            .testTag("voice_guidance_toggle")
                    ) {
                        Icon(
                            imageVector = if (settings.voiceGuidanceEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                            contentDescription = "Toggle Voice Assistant",
                            tint = if (settings.voiceGuidanceEnabled) SeniorPrimaryOrange else Color.DarkGray,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = {
                            onSpeak("केयरगिवर सेटिंग्स (Caregiver Settings)")
                            onNavigateToSettings()
                        },
                        modifier = Modifier
                            .size(52.dp)
                            .background(SeniorNavy, CircleShape)
                            .testTag("caregiver_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AdminPanelSettings,
                            contentDescription = "Caregiver Settings",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }

        // Hero Banner Art
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth().height(140.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_senior_1784985968421),
                        contentDescription = "Senior smartphone help banner",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.35f))
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "आपकी सहायता के लिए तैयार",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "बटन पर दबाएं और आवाज से समझें",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        // ULTRA-LARGE SOS EMERGENCY BUTTON
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable {
                        onSpeak("आपातकालीन SOS अलार्म चालू किया गया")
                        showSOSDialog = true
                    }
                    .testTag("hero_sos_button"),
                color = SeniorSOSRed,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "SOS Emergency",
                            tint = Color.White,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "आपातकालीन (SOS)",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "1-Tap Location & SMS Alert",
                                fontSize = 15.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }

                    Surface(
                        color = Color.White,
                        shape = CircleShape,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = SeniorSOSRed,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }
        }

        // Battery & System Status Widget
        if (settings.showBattery) {
            item {
                BatteryStatusWidget(onSpeak = onSpeak)
            }
        }

        // Section Title: Core Features
        item {
            Text(
                text = "मुख्य फीचर्स (Main Apps)",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = SeniorNavy,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Phone Calls Button
        if (settings.showCallApp) {
            item {
                SeniorButton(
                    titleHindi = "फोन कॉल (Phone Calls)",
                    titleEnglish = "Direct Dial & Speed Dial",
                    icon = Icons.Default.Call,
                    containerColor = SeniorCallGreen,
                    spokenText = "फोन कॉल खोलें. डायल करें या कॉल लगाएं.",
                    testTag = "btn_phone_calls",
                    onSpeak = onSpeak,
                    onClick = onNavigateToDialer
                )
            }
        }

        // WhatsApp Button
        if (settings.showWhatsApp) {
            item {
                SeniorButton(
                    titleHindi = "व्हाट्सएप (WhatsApp)",
                    titleEnglish = "Voice & Video Messages",
                    icon = Icons.Default.QuestionAnswer,
                    containerColor = SeniorWhatsAppGreen,
                    spokenText = "व्हाट्सएप खोलें.",
                    testTag = "btn_whatsapp",
                    onSpeak = onSpeak,
                    onClick = {
                        onLaunchApp("com.whatsapp", "https://play.google.com/store/apps/details?id=com.whatsapp")
                    }
                )
            }
        }

        // Camera Button
        if (settings.showCamera) {
            item {
                SeniorButton(
                    titleHindi = "कैमरा (Camera)",
                    titleEnglish = "Take Photos & View Gallery",
                    icon = Icons.Default.CameraAlt,
                    containerColor = SeniorCameraTeal,
                    spokenText = "कैमरा खोलें. फोटो खींचे.",
                    testTag = "btn_camera",
                    onSpeak = onSpeak,
                    onClick = {
                        val cameraIntent = Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        try {
                            context.startActivity(cameraIntent)
                        } catch (e: Exception) {
                            onSpeak("कैमरा चालू किया जा रहा है")
                        }
                    }
                )
            }
        }

        // YouTube Button
        if (settings.showYouTube) {
            item {
                SeniorButton(
                    titleHindi = "यूट्यूब (YouTube)",
                    titleEnglish = "Bhajans, News & Music",
                    icon = Icons.Default.PlayCircleFilled,
                    containerColor = SeniorYouTubeRed,
                    spokenText = "यूट्यूब खोलें. भजन और समाचार देखें.",
                    testTag = "btn_youtube",
                    onSpeak = onSpeak,
                    onClick = {
                        onLaunchApp("com.google.android.youtube", "https://www.youtube.com")
                    }
                )
            }
        }

        // Voice Guides & Tutorials Button
        if (settings.showGuides) {
            item {
                SeniorButton(
                    titleHindi = "आवाज गाइड और सीखें (Voice Guides)",
                    titleEnglish = "Audio explanations & overlays",
                    icon = Icons.Default.RecordVoiceOver,
                    containerColor = SeniorPrimaryOrange,
                    spokenText = "आवाज गाइड खोलें. स्मार्टफोन चलाना सीखें.",
                    testTag = "btn_voice_guides",
                    onSpeak = onSpeak,
                    onClick = onNavigateToGuides
                )
            }
        }

        // Emergency Contacts Speed Dial List Button
        item {
            SeniorButton(
                titleHindi = "इमरजेंसी संपर्क (Emergency Contacts)",
                titleEnglish = "Speed dial family & doctors",
                icon = Icons.Default.ContactPhone,
                containerColor = SeniorNavy,
                spokenText = "इमरजेंसी संपर्क लिस्ट खोलें.",
                testTag = "btn_emergency_contacts",
                onSpeak = onSpeak,
                onClick = onNavigateToContacts
            )
        }
    }
}
