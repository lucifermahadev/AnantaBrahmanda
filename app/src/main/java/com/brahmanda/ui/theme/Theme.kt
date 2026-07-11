package com.brahmanda.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// 1. Define your exact custom color palette expected by the UI
data class AppThemeColors(
    val primarySaffron: Color,
    val vedicBlue: Color,
    val background: Color,
    val surface: Color,
    val border: Color,
    val textBody: Color,
    val textLight: Color,
    val modernAccent: Color,
    val vedicAccent: Color,
    val clockFace: Color,
    val clockTick: Color,
    val startButton: Color,
    val stopButton: Color
)

// 2. Define the Light Mode Colors (Bright, clean, warm)
val LightColors = AppThemeColors(
    primarySaffron = Color(0xFFFF9933), // Deep Indian Saffron
    vedicBlue = Color(0xFF004B87),      // Classic Indigo/Vedic Blue
    background = Color(0xFFFDFBF7),     // Warm off-white (Papyrus-like)
    surface = Color(0xFFFFFFFF),        // Pure white cards
    border = Color(0xFFE0E0E0),         // Soft gray for borders
    textBody = Color(0xFF1D1B20),       // Near black for readable text
    textLight = Color(0xFF79747E),      // Muted gray for secondary text
    modernAccent = Color(0xFF3B82F6),   // Bright tech blue
    vedicAccent = Color(0xFFD97706),    // Earthy orange/gold
    clockFace = Color(0xFFFFFFFF),      // White clock background
    clockTick = Color(0xFF4A4A4A),      // Dark gray clock ticks
    startButton = Color(0xFF10B981),    // Emerald Green
    stopButton = Color(0xFFEF4444)      // Vibrant Red
)

// 3. Define the Dark Mode Colors (Deep, AMOLED-friendly, high contrast)
val DarkColors = AppThemeColors(
    primarySaffron = Color(0xFFFFB366), // Slightly lighter saffron to pop on dark
    vedicBlue = Color(0xFF60A5FA),      // Brightened blue for dark mode contrast
    background = Color(0xFF121212),     // Standard deep dark background
    surface = Color(0xFF1E1E1E),        // Elevated dark surface for cards
    border = Color(0xFF333333),         // Subtle dark border
    textBody = Color(0xFFE6E1E5),       // Off-white text (reduces eye strain)
    textLight = Color(0xFF938F99),      // Dimmed text
    modernAccent = Color(0xFF60A5FA),   // Bright tech blue
    vedicAccent = Color(0xFFF59E0B),    // Bright amber
    clockFace = Color(0xFF1E1E1E),      // Matches surface
    clockTick = Color(0xFFA3A3A3),      // Light gray clock ticks
    startButton = Color(0xFF059669),    // Darker, richer green
    stopButton = Color(0xFFDC2626)      // Darker red
)

// 4. Create the Local Provider
val LocalAppColors = staticCompositionLocalOf { LightColors }

// 5. Create the wrapper object so `BrahmandaTheme.colors` works exactly like your code expects
object BrahmandaTheme {
    val colors: AppThemeColors
        @Composable
        get() = LocalAppColors.current

    val lightColors: AppThemeColors = LightColors
    val darkColors: AppThemeColors = DarkColors
}

// 6. The actual Theme Composable you wrap your App in
@Composable
fun BrahmandaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    CompositionLocalProvider(
        LocalAppColors provides colors,
        content = content
    )
}