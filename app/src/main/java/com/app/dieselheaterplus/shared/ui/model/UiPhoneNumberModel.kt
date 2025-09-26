package com.app.dieselheaterplus.shared.ui.model

import androidx.compose.runtime.Immutable

@Immutable
data class UiPhoneNumberModel(
    val prefix: String = "",
    val countryCode: String = "",
    val phoneNumber: String? = null,
    val hasError: Boolean = false,
    val errorText: String? = null,
    val label: String? = null
)