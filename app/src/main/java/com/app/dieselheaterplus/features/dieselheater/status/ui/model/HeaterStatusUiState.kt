package com.app.dieselheaterplus.features.dieselheater.status.ui.model

data class HeaterStatusUiState(
    val isLoading: Boolean = false,
    val heaterName: String = "",
    val statusMessages: List<UiStatusModel>? = null,
    val latestMessage: UiStatusModel? = null
)