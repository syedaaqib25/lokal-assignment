package com.example.otpapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4F7DF3),          // calm blue (modern)
    onPrimary = Color.White,

    background = Color(0xFFF5F7FB),       // soft grey background
    surface = Color(0xFFFFFFFF),          // clean white cards

    onSurface = Color(0xFF1F2937),         // dark neutral text
    onSurfaceVariant = Color(0xFF6B7280),  // muted text

    outline = Color(0xFFD1D5DB),            // subtle borders
    error = Color(0xFFDC2626)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7DA2FF),
    onPrimary = Color.Black,

    // ⬇️ LIGHTER, MODERN DARK BACKGROUND
    background = Color(0xFF161A23),   // dark slate blue
    surface = Color(0xFF1F2430),      // card surface (clearly lighter)

    onSurface = Color(0xFFE5E7EB),
    onSurfaceVariant = Color(0xFF9CA3AF),

    outline = Color(0xFF31384A),
    error = Color(0xFFF87171)
)


@Composable
fun OtpappTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
