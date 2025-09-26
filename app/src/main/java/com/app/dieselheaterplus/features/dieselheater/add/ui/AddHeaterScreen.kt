package com.app.dieselheaterplus.features.dieselheater.add.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.DriveEta
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.add.ui.model.AddHeaterEvent
import com.app.dieselheaterplus.shared.ui.component.button.CustomButton
import com.app.dieselheaterplus.shared.ui.component.input.CustomPhoneField
import com.app.dieselheaterplus.shared.ui.component.input.CustomTextField
import com.app.dieselheaterplus.shared.ui.component.page.CustomScaffold
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel
import com.app.dieselheaterplus.shared.ui.preview.nameFieldMock
import com.app.dieselheaterplus.shared.ui.preview.phoneNumberMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun AddHeaterScreen(
    viewModel: AddHeaterViewModel = hiltViewModel(),
    onHeaterAdded: () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState()

    CustomScaffold(
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = {
            when (it) {
                is AddHeaterEvent.Success -> onHeaterAdded()
            }
        }
    ) {
        if (state.isLoading) CircularProgressIndicator()
        else {
            AddHeaterContent(
                phoneNumber = state.phoneNumber,
                name = state.name,
                countries = state.countries,
                onPrefixChange = viewModel::onPrefixChanged,
                onPhoneNumberChange = viewModel::onPhoneNumberChanged,
                onNameChange = viewModel::onNameChanged,
                onAddHeater = viewModel::onPhoneNumberSubmit
            )
        }
    }
}

@Composable
fun AddHeaterContent(
    phoneNumber: UiPhoneNumberModel,
    name: UiTextFieldModel,
    countries: List<UiCountryModel>,
    onPrefixChange: (UiCountryModel) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onAddHeater: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = AppTheme.spacings.xxl, horizontal = AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
    ) {
        Image(
            imageVector = Icons.Sharp.DriveEta,
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.CenterHorizontally),
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
        )

        Column {
            Text(
                text = stringResource(R.string.gen_add_heater_title),
                style = AppTheme.typography.header.semiBold,
            )
            Text(
                text = stringResource(R.string.gen_add_heater_sub_title),
                style = AppTheme.typography.medium
            )
        }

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
            onClick = onAddHeater,
            label = stringResource(R.string.gen_continue),
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        AddHeaterContent(
            phoneNumber = phoneNumberMock,
            name = nameFieldMock,
            countries = emptyList(),
            onPrefixChange = {},
            onPhoneNumberChange = {},
            onNameChange = {},
            onAddHeater = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            AddHeaterContent(
                phoneNumber = phoneNumberMock,
                name = nameFieldMock,
                countries = emptyList(),
                onPrefixChange = {},
                onPhoneNumberChange = {},
                onNameChange = {},
                onAddHeater = {}
            )
        }
    }
}