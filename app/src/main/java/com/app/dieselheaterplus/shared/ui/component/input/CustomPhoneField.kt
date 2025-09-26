package com.app.dieselheaterplus.shared.ui.component.input

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.shared.ui.component.dialog.CountryPickerDialog
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.ui.preview.phoneNumberMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.shared.ui.ktx.asFlagEmoji

@Composable
fun CustomPhoneField(
    model: UiPhoneNumberModel,
    countryPrefixes: List<UiCountryModel>,
    onPrefixChange: (UiCountryModel) -> Unit,
    onPhoneNumberChange: (String) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }

    if (showPicker) {
        CountryPickerDialog(
            onDismiss = { showPicker = false },
            countries = countryPrefixes,
            onPrefixSelected = {
                onPrefixChange(it)
            }
        )
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
    ) {
        model.label?.let {
            Text(
                text = it,
                style = AppTheme.typography.small
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
        ) {
            Box(
                modifier = Modifier
                    .weight(.3f)
                    .clickable {
                        showPicker = true
                    }
            ) {
                OutlinedTextField(
                    value = model.countryCode.asFlagEmoji() + " " + model.prefix,
                    onValueChange = { },
                    readOnly = true,
                    enabled = false,
                    isError = model.hasError,
                    textStyle = AppTheme.typography.default,
                    colors = AppTheme.textFieldColors.copy(
                        disabledTextColor = AppTheme.textFieldColors.focusedTextColor,
                        disabledContainerColor = AppTheme.textFieldColors.focusedContainerColor,
                    )
                )
            }

            OutlinedTextField(
                value = model.phoneNumber ?: "",
                onValueChange = {
                    onPhoneNumberChange(it)
                },
                isError = model.hasError,
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone),
                textStyle = AppTheme.typography.default,
                colors = AppTheme.textFieldColors,
                modifier = Modifier.weight(1f)
            )
        }

        AnimatedVisibility(visible = model.hasError) {
            Text(
                text = model.errorText ?: "",
                color = AppTheme.color.brickRed,
                style = AppTheme.typography.small,
                modifier = Modifier.padding(top = AppTheme.spacings.xxs)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        Surface {
            Column(
                modifier = Modifier.padding(AppTheme.spacings.m),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                CustomPhoneField(
                    model = phoneNumberMock,
                    countryPrefixes = emptyList(),
                    onPrefixChange = {},
                    onPhoneNumberChange = {}
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            Column(
                modifier = Modifier.padding(AppTheme.spacings.m),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                CustomPhoneField(
                    model = phoneNumberMock,
                    countryPrefixes = emptyList(),
                    onPrefixChange = {},
                    onPhoneNumberChange = {}
                )
            }
        }
    }
}