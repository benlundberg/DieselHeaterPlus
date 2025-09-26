package com.app.dieselheaterplus.shared.ui.model

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Immutable

@Immutable
data class UiTextFieldModel(
    val text: String = "",
    val label: String? = null,
    val placeholder: String? = null,
    val maxLength: Int? = null,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    val isMandatory: Boolean = false,
    val errorText: String? = null,
    val hasError: Boolean = false
)