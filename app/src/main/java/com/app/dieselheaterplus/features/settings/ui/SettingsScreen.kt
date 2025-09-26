package com.app.dieselheaterplus.features.settings.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DriveEta
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.settings.ui.component.ListItemBoolean
import com.app.dieselheaterplus.features.settings.ui.component.ListItemNavigation
import com.app.dieselheaterplus.features.settings.ui.model.SettingsUiState
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold
import com.app.dieselheaterplus.shared.ui.component.button.ButtonStyle
import com.app.dieselheaterplus.shared.ui.component.button.CustomButton
import com.app.dieselheaterplus.shared.ui.component.loading.CustomLoading
import com.app.dieselheaterplus.shared.ui.component.page.CustomScaffold

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDeleteCache: () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState(initial = SettingsUiState(isLoading = true))

    CustomScaffold(
        title = stringResource(R.string.gen_settings),
        snackbarEventFlow = viewModel.eventsFlow,
        onBack = onBack
    ) {
        if (state.isLoading) {
            CustomLoading()
        } else {
            SettingsContent(
                name = state.name,
                phoneNumber = state.phoneNumber,
                isNotificationEnabled = state.isNotificationEnabled,
                isDarkTheme = state.isDarkTheme,
                appVersion = state.appVersion,
                isSmsEnabled = state.isSmsEnabled,
                onEdit = onEdit,
                onDeleteCache = viewModel::onDeleteCache,
                onSmsEnabledChanged = viewModel::onSmsDisabledChanged,
                onIsDarkThemeChanged = viewModel::onIsDarkThemeChanged,
                onIsNotificationEnabledChanged = viewModel::onIsNotificationChanged
            )
        }
    }
}

@Composable
private fun SettingsContent(
    name: String,
    phoneNumber: String,
    isNotificationEnabled: Boolean,
    isDarkTheme: Boolean,
    isSmsEnabled: Boolean,
    appVersion: String,
    onIsNotificationEnabledChanged: (Boolean) -> Unit,
    onIsDarkThemeChanged: (Boolean) -> Unit,
    onSmsEnabledChanged: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDeleteCache: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.m)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        ListItemNavigation(name, phoneNumber, Icons.Default.DriveEta, onEdit)

        Text(stringResource(R.string.gen_other_options), style = AppTheme.typography.medium.semiBold)

        ListItemBoolean(
            title = stringResource(R.string.gen_notifications),
            subtitle = stringResource(R.string.gen_notifications_desc),
            icon = Icons.Default.Notifications,
            isChecked = isNotificationEnabled,
            onChange = onIsNotificationEnabledChanged
        )

        ListItemBoolean(
            title = stringResource(R.string.gen_theme),
            subtitle = stringResource(R.string.gen_dark_theme),
            icon = Icons.Default.PhoneAndroid,
            isChecked = isDarkTheme,
            onChange = onIsDarkThemeChanged
        )

        ListItemBoolean(
            title = stringResource(R.string.enable_sms),
            subtitle = stringResource(R.string.enable_sms_desc),
            icon = Icons.Default.Sms,
            isChecked = isSmsEnabled,
            onChange = onSmsEnabledChanged
        )

        CustomButton(
            label = stringResource(R.string.btn_delete_cache),
            onClick = onDeleteCache,
            buttonStyle = ButtonStyle.DELETE
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
        ) {
            Text(text = stringResource(R.string.gen_about), style = AppTheme.typography.medium.semiBold)
            Text(appVersion, style = AppTheme.typography.default)
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        PreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            PreviewContent()
        }
    }
}

@Composable
private fun PreviewContent() {
    SettingsContent(
        name = "Subaru Outback",
        phoneNumber = "+467312345678",
        isNotificationEnabled = false,
        isDarkTheme = false,
        appVersion = "Version 1 (1.0)",
        onEdit = {},
        onDeleteCache = {},
        onIsDarkThemeChanged = {},
        onIsNotificationEnabledChanged = {},
        onSmsEnabledChanged = {},
        isSmsEnabled = false
    )
}