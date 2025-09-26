package com.app.dieselheaterplus.features.theme.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme

@Composable
fun AppThemeWrapper(
    viewModel: ThemeViewModel = hiltViewModel(),
    content: @Composable () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState()

    val useDarkTheme = state.isDarkTheme ?: isSystemInDarkTheme()

    AppTheme(darkTheme = useDarkTheme) {
        content()
    }
}