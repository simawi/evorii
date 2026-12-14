package com.moaz.evorii.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF0B1026)
val NavyCard = Color(0xFF161D3D)
val Champagne = Color(0xFFE8C87E)
val ChampagneLight = Color(0xFFF5E3B3)
val Violet = Color(0xFF8B6FD8)
val Cream = Color(0xFFFAF6EC)

private val DarkColors = darkColorScheme(
    primary = Champagne, onPrimary = Navy,
    secondary = Violet, onSecondary = Color.White,
    background = Navy, onBackground = Cream,
    surface = NavyCard, onSurface = Cream,
    surfaceVariant = Color(0xFF1E2749), onSurfaceVariant = Color(0xFFC9CFE8)
)
private val LightColors = lightColorScheme(
    primary = Color(0xFF9A7422), onPrimary = Color.White,
    secondary = Violet, onSecondary = Color.White,
    background = Cream, onBackground = Navy,
    surface = Color.White, onSurface = Navy,
    surfaceVariant = Color(0xFFF0E7D3), onSurfaceVariant = Color(0xFF4A4A5E)
)

@Composable
fun EvoriiTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) DarkColors else LightColors, content = content)
}
