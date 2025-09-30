package com.app.dieselheaterplus.features.settings.ui

import android.Manifest
import android.os.Build
import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.features.settings.domain.model.AppSettingsItem
import com.app.dieselheaterplus.features.settings.ui.model.SettingsUiState
import com.app.dieselheaterplus.features.theme.domain.ThemeRepository
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val themeRepository: ThemeRepository,
    private val settingsRepository: SettingsRepository
) : BaseViewModel<SettingsUiState>(SettingsUiState(isLoading = true)) {

    init {
        loadData()
        observeDataFlows()
    }

    private fun observeDataFlows() {
        themeRepository.getThemePreference()
            .onEach { theme ->
                val isDarkTheme = theme?.isDarkTheme ?: false
                setState { currentState ->
                    currentState.copy(isDarkTheme = isDarkTheme)
                }
            }.launchIn(viewModelScope)

        dieselHeaterRepository.getDieselHeaterFlow()
            .onEach { heater ->
                setState { currentState ->
                    currentState.copy(
                        name = heater?.name ?: "",
                        phoneNumber = heater?.fullPhoneNumber ?: ""
                    )
                }
            }.launchIn(viewModelScope)
    }

    private fun loadData() {
        viewModelScope.launch {
            val settings = settingsRepository.getSettings()
            val appVersion = settingsRepository.getAppVersionInfo()

            setState { currentState ->
                currentState.copy(
                    isLoading = false,
                    isNotificationEnabled = settings?.isNotificationEnabled == true,
                    isSmsEnabled = settings?.isSmsEnabled == true,
                    appVersion = appVersion?.formattedVersion ?: ""
                )
            }
        }
    }

    fun onDeleteCache() {

    }

    fun onSmsDisabledChanged(isEnabled: Boolean) {
        viewModelScope.launch {
            val settings = settingsRepository.getSettings()
            if (isEnabled && settings?.isSmsEnabled != true) {
                // If SMS was disabled and now enabled, request permission
                requestPermission(
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_SMS
                )
            } else {
                // We can not change system service settings if SMS is disabled
                settingsRepository.setSettings(
                    settings?.copy(isSmsEnabled = isEnabled)
                        ?: AppSettingsItem(isSmsEnabled = isEnabled, isNotificationEnabled = false)
                )
                setState { currentState ->
                    currentState.copy(isSmsEnabled = isEnabled)
                }
            }
        }
    }

    fun onIsNotificationChanged(isEnabled: Boolean) {
        viewModelScope.launch {
            val settings = settingsRepository.getSettings()
            if (isEnabled && settings?.isNotificationEnabled != true) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    requestPermission(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    settingsRepository.setSettings(
                        settings?.copy(isNotificationEnabled = true)
                            ?: AppSettingsItem(isNotificationEnabled = true, isSmsEnabled = false)
                    )
                }
            } else {
                // We can not change system service settings
                settingsRepository.setSettings(
                    settings?.copy(isNotificationEnabled = isEnabled)
                        ?: AppSettingsItem(isNotificationEnabled = isEnabled, isSmsEnabled = false)
                )
                setState { currentState ->
                    currentState.copy(isNotificationEnabled = isEnabled)
                }
            }
        }
    }

    fun onIsDarkThemeChanged(isDarkTheme: Boolean) {
        viewModelScope.launch {
            themeRepository.setThemePreference(isDarkTheme)
        }
    }

    override fun onPermissionResult(result: Map<String, Boolean>) {
        super.onPermissionResult(result)
        viewModelScope.launch {
            if (result.keys.containsAll(
                    listOf(
                        Manifest.permission.SEND_SMS,
                        Manifest.permission.RECEIVE_SMS,
                        Manifest.permission.READ_SMS
                    )
                )
            ) {
                val isGranted = result.values.all { true }
                val settings = settingsRepository.getSettings()
                settingsRepository.setSettings(
                    settings?.copy(isSmsEnabled = isGranted)
                        ?: AppSettingsItem(isSmsEnabled = isGranted, isNotificationEnabled = false)
                )

                setState { currentState ->
                    currentState.copy(isSmsEnabled = isGranted)
                }
            } else if (result.keys.contains(Manifest.permission.POST_NOTIFICATIONS)) {
                val isGranted = result.values.all { true }
                val settings = settingsRepository.getSettings()
                settingsRepository.setSettings(
                    settings?.copy(isNotificationEnabled = isGranted)
                        ?: AppSettingsItem(isNotificationEnabled = isGranted, isSmsEnabled = false)
                )

                setState { currentState ->
                    currentState.copy(isNotificationEnabled = isGranted)
                }
            }
        }
    }
}