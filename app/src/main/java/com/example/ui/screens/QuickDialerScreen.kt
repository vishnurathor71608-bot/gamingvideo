package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.SeniorCallGreen
import com.example.ui.theme.SeniorNavy
import com.example.ui.theme.SeniorSOSRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickDialerScreen(
    onBack: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var phoneNumber by remember { mutableStateOf("") }
    val context = LocalContext.current

    val digits = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#")

    val digitSpeechMap = mapOf(
        "1" to "एक", "2" to "दो", "3" to "तीन",
        "4" to "चार", "5" to "पांच", "6" to "छह",
        "7" to "सात", "8" to "आठ", "9" to "नौ",
        "0" to "शून्य", "*" to "स्टार", "#" to "हैश"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "फोन डायल (Phone Dialer)",
                        fontSize = 22.sp,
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
                        modifier = Modifier.testTag("dialer_back_button")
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
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Number Display Surface
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (phoneNumber.isEmpty()) "नंबर टाइप करें..." else phoneNumber,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (phoneNumber.isEmpty()) Color.Gray else SeniorNavy,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("dialer_number_display")
                    )

                    if (phoneNumber.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                onSpeak("मिटाया गया")
                                phoneNumber = phoneNumber.dropLast(1)
                            },
                            modifier = Modifier.testTag("dialer_backspace_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Backspace,
                                contentDescription = "Clear character",
                                tint = SeniorSOSRed,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Large Keypad Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(digits) { key ->
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .clickable {
                                val speech = digitSpeechMap[key] ?: key
                                onSpeak(speech)
                                phoneNumber += key
                            }
                            .testTag("keypad_digit_$key")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = key,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold,
                                color = SeniorNavy,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Call Button
            Button(
                onClick = {
                    if (phoneNumber.isNotBlank()) {
                        onSpeak("कॉल लगाई जा रही है")
                        val callIntent = Intent(Intent.ACTION_CALL, Uri.parse("tel:$phoneNumber")).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        try {
                            context.startActivity(callIntent)
                        } catch (e: Exception) {
                            // Fallback to dialer intent if runtime permission is pending
                            val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber")).apply {
                                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                            context.startActivity(dialIntent)
                        }
                    } else {
                        onSpeak("कृपया पहले नंबर डायल करें")
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = SeniorCallGreen),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .testTag("dialer_call_action_button"),
                shape = RoundedCornerShape(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Call",
                    tint = Color.White,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "कॉल करें (Call)",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
