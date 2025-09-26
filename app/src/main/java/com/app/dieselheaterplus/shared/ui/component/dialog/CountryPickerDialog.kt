package com.app.dieselheaterplus.shared.ui.component.dialog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.ui.component.input.CustomTextField
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.shared.ui.ktx.asFlagEmoji

@Composable
fun CountryPickerDialog(
    onDismiss: () -> Unit,
    countries: List<UiCountryModel>,
    onPrefixSelected: (UiCountryModel) -> Unit
) {
    var query by remember { mutableStateOf("") }

    val filteredCountries = remember(query, countries) {
        if (query.isBlank()) {
            countries.sortedBy { it.countryName }
        } else {
            countries.filter { country ->
                country.countryName.startsWith(
                    query,
                    ignoreCase = true
                ) || country.countryCode.startsWith(query, ignoreCase = true)
            }.sortedBy { it.countryName }
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.gen_select_country)) },
        text = {
            LazyColumn {
                item {
                    CustomTextField(
                        model = UiTextFieldModel(
                            text = query
                        ),
                        onValueChange = {
                            query = it
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = null)
                        }
                    )
                }
                items(filteredCountries.sortedBy { it.countryName }) { value ->
                    Text(
                        text = value.countryCode.asFlagEmoji() + " " + value.countryName,
                        modifier = Modifier
                            .clickable {
                                onPrefixSelected(value)
                                onDismiss()
                            }
                            .fillMaxWidth()
                            .padding(vertical = AppTheme.spacings.m),
                        style = AppTheme.typography.default
                    )
                    HorizontalDivider()
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.gen_cancel))
            }
        }
    )
}