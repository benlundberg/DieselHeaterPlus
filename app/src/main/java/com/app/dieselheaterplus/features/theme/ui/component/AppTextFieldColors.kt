package com.app.dieselheaterplus.features.theme.ui.component

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf

@Composable
fun defaultLightTextFieldColors(): TextFieldColors =
    OutlinedTextFieldDefaults.colors(
        // Colors for Light Theme
        focusedBorderColor = white,
        unfocusedBorderColor = white,
        focusedLabelColor = black,
        unfocusedLabelColor = black,
        focusedContainerColor = white,
        unfocusedContainerColor = white,
        cursorColor = primary,
        focusedPlaceholderColor = gray300,
        unfocusedPlaceholderColor = gray300,
        errorBorderColor = brickRed,
        errorCursorColor = brickRed,
        errorLabelColor = brickRed,
        errorContainerColor = white,
        errorTextColor = black,
        errorPlaceholderColor = gray300,
        unfocusedTextColor = black,
        focusedTextColor = black,
        disabledBorderColor = white
    )

@Composable
fun defaultDarkTextFieldColors(): TextFieldColors =
    OutlinedTextFieldDefaults.colors(
        // Colors for Dark Theme
        focusedBorderColor = gray600,
        unfocusedBorderColor = gray600,
        focusedLabelColor = white,
        unfocusedLabelColor = white,
        focusedContainerColor = gray600,
        unfocusedContainerColor = gray600,
        cursorColor = primary,
        focusedPlaceholderColor = gray400,
        unfocusedPlaceholderColor = gray400,
        errorBorderColor = brickRed,
        errorCursorColor = brickRed,
        errorLabelColor = brickRed,
        errorContainerColor = gray600,
        errorTextColor = white,
        errorPlaceholderColor = gray400,
        unfocusedTextColor = white,
        focusedTextColor = white,
        disabledBorderColor = gray600,
    )

// CompositionLocal to provide these TextFieldColors through your AppTheme
val LocalAppTextFieldColors = staticCompositionLocalOf<TextFieldColors> {
    error("No AppTextFieldColors provided")
}
