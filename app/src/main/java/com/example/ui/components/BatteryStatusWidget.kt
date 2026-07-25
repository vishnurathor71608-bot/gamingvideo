package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.SeniorBatteryBlue
import com.example.ui.theme.SeniorNavy

@Composable
fun BatteryStatusWidget(
    batteryLevel: Int = 85,
    isWifiConnected: Boolean = true,
    volumePercent: Int = 100,
    onSpeak: (String) -> Unit
) {
    val statusSpeech = "फोन स्थिति: बैटरी $batteryLevel प्रतिशत, वाईफाई जुड़ा है, आवाज $volumePercent प्रतिशत है"

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = SeniorNavy,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSpeak(statusSpeech) }
            .testTag("battery_status_widget"),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 18.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Battery Status
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(SeniorBatteryBlue.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.BatteryChargingFull,
                        contentDescription = "Battery Status",
                        tint = Color(0xFF64B5F6),
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "बैटरी (Battery)",
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )
                    Text(
                        text = "$batteryLevel%",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Wi-Fi Status
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Wifi,
                    contentDescription = "Wi-Fi Status",
                    tint = if (isWifiConnected) Color(0xFF81C784) else Color.Gray,
                    modifier = Modifier.size(28.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Volume Status",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
