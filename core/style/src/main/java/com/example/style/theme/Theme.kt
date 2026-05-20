package com.example.style.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary = blue3,
    onPrimary = Color.Black,

    secondary = grey3,
    onSecondary = Color.White,

    tertiary = blue2,
    onTertiary = grey2,

    surface = blue1,
    onSurface = Color.Black,
    surfaceVariant = Color.White,
    onSurfaceVariant = Color.Black,

    surfaceContainerLow = Color.White,
    surfaceContainer = blue1,
    surfaceContainerHigh = blue2,

    outline = grey1,

    error = red4,
    onError = Color.White,
    errorContainer = red2,
    onErrorContainer = red4,
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}