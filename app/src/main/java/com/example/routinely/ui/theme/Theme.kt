package com.example.routinely.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

/**
 * Application theme for Routinely. The interface is English, so it is always laid out left to right.
 *
 * @author Heba Hijazi
 */
private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = TealLight,
    onPrimaryContainer = TealDark,
    secondaryContainer = AmberLight,
    onSecondaryContainer = AmberDark,
    tertiary = Flame,
    background = AppBackground,
    surface = Color.White,
    surfaceVariant = SurfaceGray,
    onSurfaceVariant = TextGray,
    outline = OutlineGray,
    error = ErrorRed,
    errorContainer = ErrorLight,
    onErrorContainer = ErrorDark
)

@Composable
fun RoutinelyTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        MaterialTheme(
            colorScheme = LightColors,
            typography = Typography,
            content = content
        )
    }
}