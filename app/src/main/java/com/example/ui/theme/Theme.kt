package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = SeniorPrimaryOrange,
    onPrimary = Color.White,
    secondary = HighContrastYellow,
    onSecondary = Color.Black,
    surface = SeniorSurfaceDark,
    onSurface = Color.White,
    background = SeniorSurfaceDark,
    onBackground = Color.White,
    error = SeniorSOSRed,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = SeniorPrimaryOrange,
    onPrimary = Color.White,
    secondary = SeniorNavy,
    onSecondary = Color.White,
    surface = SeniorSurface,
    onSurface = SeniorTextPrimary,
    background = Color(0xFFF4F6F8),
    onBackground = SeniorTextPrimary,
    error = SeniorSOSRed,
    onError = Color.White
)

@Composable
fun SeniorAssistantTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Force consistent high-contrast colors for senior clarity
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
