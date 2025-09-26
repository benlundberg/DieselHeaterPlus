package com.app.dieselheaterplus.features.theme.ui.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

private val darkColorPalette = darkColorScheme(
    primary = primary,
    secondary = secondary,
    background = darkBackground,
    error = brickRed,
    surface = darkBackground,
    onSurface = white,
    onBackground = white,
    surfaceContainer = gray600
)

private val lightColorPalette = lightColorScheme(
    primary = primary,
    secondary = secondary,
    background = lightBackground,
    error = brickRed,
    surface = lightBackground,
    onSurface = black,
    onBackground = black,
    surfaceContainer = gray100
)

object AppTheme {
    val spacings: Spacing
        @Composable
        @ReadOnlyComposable
        get() = LocalSpacing.current

    val color: Color
        @Composable
        @ReadOnlyComposable
        get() = LocalColor.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val textFieldColors: TextFieldColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTextFieldColors.current
}

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        darkColorPalette
    } else {
        lightColorPalette
    }

    val textFieldColors = if (darkTheme) {
        defaultDarkTextFieldColors()
    } else {
        defaultLightTextFieldColors()
    }

    CompositionLocalProvider(LocalAppTextFieldColors provides textFieldColors) {
        MaterialTheme(
            colorScheme = colors,
            content = content
        )
    }
}