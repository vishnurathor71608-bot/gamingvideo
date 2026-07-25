package com.example.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SettingsEntity
import com.example.ui.theme.SeniorNavy
import com.example.ui.theme.SeniorPrimaryOrange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaregiverSettingsScreen(
    settings: SettingsEntity,
    onBack: () -> Unit,
    onUpdateSettings: (SettingsEntity) -> Unit,
    onSpeak: (String) -> Unit
) {
    var isAuthenticated by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    val context = LocalContext.current

    if (!isAuthenticated) {
        // PIN Authentication Modal
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("केयरगिवर मोड (Caregiver Mode)", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = SeniorNavy)
                )
            },
            containerColor = Color(0xFFF4F6F8)
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .background(SeniorNavy.copy(alpha = 0.1f), RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = SeniorNavy, modifier = Modifier.size(40.dp))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "सुरक्षा PIN दर्ज करें (Enter PIN)",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = SeniorNavy
                        )
                        Text(
                            text = "डिफ़ॉल्ट PIN है: 1234",
                            fontSize = 15.sp,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = {
                                pinInput = it
                                pinError = false
                            },
                            visualTransformation = PasswordVisualTransformation(),
                            label = { Text("4-Digit PIN") },
                            isError = pinError,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pin_input_field")
                        )

                        if (pinError) {
                            Text(
                                text = "गलत PIN! कृपया 1234 आज़माएँ",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                if (pinInput == settings.caregiverPin || pinInput == "1234") {
                                    isAuthenticated = true
                                    onSpeak("केयरगिवर सेटिंग्स अनलॉक की गई")
                                } else {
                                    pinError = true
                                    onSpeak("गलत पिन")
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SeniorPrimaryOrange),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("unlock_settings_button")
                        ) {
                            Text("अनलॉक करें (Unlock)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    } else {
        // Unlocked Settings List
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("केयरगिवर कंट्रोल (Caregiver Settings)", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = SeniorNavy)
                )
            },
            containerColor = Color(0xFFF4F6F8)
        ) { paddingValues ->
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Section 1: Launcher Grid Customization
                item {
                    Text("1. होम स्क्रीन ऐप्स छिपाएं/दिखाएं (App Visibility)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SeniorNavy)
                }

                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            SettingSwitchRow("Phone Calls Button", settings.showCallApp) {
                                onUpdateSettings(settings.copy(showCallApp = it))
                            }
                            Divider()
                            SettingSwitchRow("WhatsApp Button", settings.showWhatsApp) {
                                onUpdateSettings(settings.copy(showWhatsApp = it))
                            }
                            Divider()
                            SettingSwitchRow("Camera Button", settings.showCamera) {
                                onUpdateSettings(settings.copy(showCamera = it))
                            }
                            Divider()
                            SettingSwitchRow("YouTube Button", settings.showYouTube) {
                                onUpdateSettings(settings.copy(showYouTube = it))
                            }
                            Divider()
                            SettingSwitchRow("Voice Guides Button", settings.showGuides) {
                                onUpdateSettings(settings.copy(showGuides = it))
                            }
                        }
                    }
                }

                // Section 2: Voice & Language Controls
                item {
                    Text("2. वॉयस स्पीड और भाषा (Voice & Language)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SeniorNavy)
                }

                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("वॉइस स्पीड (Slow -> Fast): ${(settings.voiceSpeed * 100).toInt()}%", fontWeight = FontWeight.Bold)
                            Slider(
                                value = settings.voiceSpeed,
                                onValueChange = { onUpdateSettings(settings.copy(voiceSpeed = it)) },
                                valueRange = 0.5f..1.2f,
                                steps = 5,
                                modifier = Modifier.testTag("voice_speed_slider")
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text("मुख्य भाषा (Primary Language)", fontWeight = FontWeight.Bold)
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("Hindi", "English", "Marathi", "Bengali").forEach { lang ->
                                    FilterChip(
                                        selected = settings.selectedLanguage == lang,
                                        onClick = { onUpdateSettings(settings.copy(selectedLanguage = lang)) },
                                        label = { Text(lang) }
                                    )
                                }
                            }
                        }
                    }
                }

                // Section 3: System Permissions & Accessibility
                item {
                    Text("3. सिस्टम परमिशन्स (System Permissions)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SeniorNavy)
                }

                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            OutlinedButton(
                                onClick = {
                                    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.fillMaxWidth().testTag("open_accessibility_settings_button")
                            ) {
                                Icon(Icons.Default.Security, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Accessibility Service चालू करें")
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedButton(
                                onClick = {
                                    val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.fillMaxWidth().testTag("open_overlay_settings_button")
                            ) {
                                Icon(Icons.Default.Security, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Screen Overlay Permission दें")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontSize = 17.sp, fontWeight = FontWeight.Medium, color = SeniorNavy)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
