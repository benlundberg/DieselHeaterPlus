package com.app.dieselheaterplus.features.dieselheater.edit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.edit.ui.model.EditHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.edit.ui.model.EditHeaterUiState
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.shared.ui.component.button.CustomButton
import com.app.dieselheaterplus.shared.ui.component.input.CustomPhoneField
import com.app.dieselheaterplus.shared.ui.component.input.CustomTextField
import com.app.dieselheaterplus.shared.ui.component.page.CustomScaffold
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel

@Composable
fun EditHeaterScreen(
    viewModel: EditHeaterViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState(initial = EditHeaterUiState(isLoading = true))

    CustomScaffold(
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = {
            when (it) {
                is EditHeaterEvent.HeaterUpdated -> onBack()
            }
        },
        title = stringResource(R.string.gen_edit),
        onBack = onBack
    ) {
        if (state.isLoading) CircularProgressIndicator()
        else {
            EditHeaterContent(
                phoneNumber = state.phoneNumber,
                name = state.name,
                countries = state.countries,
                onPrefixChange = viewModel::onPrefixChanged,
                onPhoneNumberChange = viewModel::onPhoneNumberChanged,
                onNameChange = viewModel::onNameChanged,
                onSave = viewModel::onSave
            )
        }
    }
}

@Composable
private fun EditHeaterContent(
    phoneNumber: UiPhoneNumberModel,
    name: UiTextFieldModel,
    countries: List<UiCountryModel>,
    onPrefixChange: (UiCountryModel) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = AppTheme.spacings.xxl, horizontal = AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
    ) {
        CustomTextField(
            model = name,
            onValueChange = onNameChange,
            modifier = Modifier.fillMaxWidth()
        )

        CustomPhoneField(
            model = phoneNumber,
            countryPrefixes = countries,
            onPrefixChange = onPrefixChange,
            onPhoneNumberChange = onPhoneNumberChange
        )

        CustomButton(
            label = stringResource(R.string.gen_save),
            onClick = onSave
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        EditHeaterPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            EditHeaterPreviewContent()
        }
    }
}

@Composable
private fun EditHeaterPreviewContent() {
    EditHeaterContent(
        phoneNumber = UiPhoneNumberModel(
            prefix = "+46",
            phoneNumber = "12345678",
            label = "Phone number"
        ),
        name = UiTextFieldModel(
            text = "Name",
            label = "Name"
        ),
        countries = emptyList(),
        onPrefixChange = {},
        onPhoneNumberChange = {},
        onNameChange = {},
        onSave = {}
    )
}
