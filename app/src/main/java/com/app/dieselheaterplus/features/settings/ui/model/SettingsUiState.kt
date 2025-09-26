package com.app.dieselheaterplus.features.settings.ui.model

import com.app.dieselheaterplus.shared.ui.model.ViewState

data class SettingsUiState(
    val isLoading: Boolean = false,
    val name: String = "",
    val phoneNumber: String = "",
    val isNotificationEnabled: Boolean = false,
    val isDarkTheme: Boolean = false,
    val appVersion: String = "",
    val isSmsEnabled: Boolean = false
) : ViewState