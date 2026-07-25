package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.SeniorSOSRed
import kotlinx.coroutines.delay

@Composable
fun SOSDialog(
    onDismiss: () -> Unit,
    onTriggerSOS: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var countdown by remember { mutableStateOf(3) }
    var isTriggered by remember { mutableStateOf(false) }

    LaunchedEffect(countdown) {
        if (countdown > 0 && !isTriggered) {
            onSpeak("$countdown... आपातकालीन संदेश भेजा जा रहा है")
            delay(1000)
            countdown--
        } else if (countdown == 0 && !isTriggered) {
            isTriggered = true
            onSpeak("आपातकालीन अलर्ट परिजनों को भेजा गया। लोकेशन लाइव है।")
            onTriggerSOS()
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("sos_alert_dialog")
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(SeniorSOSRed.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "SOS Warning",
                        tint = SeniorSOSRed,
                        modifier = Modifier.size(54.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "आपातकालीन SOS (Emergency)",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = SeniorSOSRed,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (!isTriggered) {
                    Text(
                        text = "3 सेकंड में आपके परिजनों को GPS लोकेशन के साथ SMS भेजा जा रहा है।",
                        fontSize = 18.sp,
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "$countdown",
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Bold,
                        color = SeniorSOSRed
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .testTag("cancel_sos_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "रद्द करें (Cancel)",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                } else {
                    Text(
                        text = "✅ लोकेशन के साथ मैसेज परिजनों को भेज दिया गया है!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = SeniorSOSRed),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .testTag("close_sos_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "ठीक है (OK)",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
