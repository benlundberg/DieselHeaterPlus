package com.app.dieselheaterplus.features.dieselheater.edit.ui.model

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel
import com.app.dieselheaterplus.shared.ui.model.ViewState
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized

data class EditHeaterUiState(
    val isLoading: Boolean = false,
    val name: UiTextFieldModel = UiTextFieldModel(
        label = R.string.gen_name.localized(),
        placeholder = R.string.gen_name_placeholder.localized(),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text, capitalization = KeyboardCapitalization.Words)
    ),
    val phoneNumber: UiPhoneNumberModel = UiPhoneNumberModel(
        label = R.string.phone_number_to_heater.localized()
    ),
    val countries: List<UiCountryModel> = emptyList()
) : ViewState