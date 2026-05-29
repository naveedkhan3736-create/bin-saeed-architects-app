package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ArchitecturalColorScheme = lightColorScheme(
    primary = ArchCharcoal,
    onPrimary = ArchWhite,
    secondary = ArchGold,
    onSecondary = ArchCharcoal,
    tertiary = ArchGoldDark,
    onTertiary = ArchWhite,
    background = ArchCream,
    onBackground = ArchCharcoal,
    surface = ArchWhite,
    onSurface = ArchCharcoal,
    surfaceVariant = ArchWarmGray,
    onSurfaceVariant = ArchSlate,
    outline = ArchDivider,
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Light mode only as requested
    dynamicColor: Boolean = false, // Keep branding colors consistent
    content: @Composable () -> Unit
) {
    // We enforce the beautiful ArchitecturalColorScheme as per the light-only design guidelines
    MaterialTheme(
        colorScheme = ArchitecturalColorScheme,
        typography = Typography,
        content = content
    )
}
