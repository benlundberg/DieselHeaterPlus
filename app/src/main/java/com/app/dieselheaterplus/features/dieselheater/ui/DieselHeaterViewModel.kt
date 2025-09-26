package com.app.dieselheaterplus.features.dieselheater.ui

import android.Manifest
import android.os.Build
import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.ReadHeaterStatusUseCase
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.RemoveTimerUseCase
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.SaveStartIndexUseCase
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.SetTimerUseCase
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.StartHeaterUseCase
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.StopHeaterUseCase
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.ui.mapper.asUiModel
import com.app.dieselheaterplus.features.dieselheater.ui.error.DieselHeaterUiExceptionHandler
import com.app.dieselheaterplus.features.dieselheater.ui.mapper.asUiModel
import com.app.dieselheaterplus.features.dieselheater.ui.model.DieselHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.ui.model.DieselHeaterUiState
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiPageInfo
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.features.settings.domain.model.AppSettingsItem
import com.app.dieselheaterplus.shared.domain.manager.ScheduleManager
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import com.app.dieselheaterplus.shared.ui.model.BaseEvent
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DieselHeaterViewModel @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val saveStartIndexUseCase: SaveStartIndexUseCase,
    private val statusRepository: StatusRepository,
    private val dieselHeaterUiExceptionHandler: DieselHeaterUiExceptionHandler,
    private val startHeaterUseCase: StartHeaterUseCase,
    private val stopHeaterUseCase: StopHeaterUseCase,
    private val setTimerUseCase: SetTimerUseCase,
    private val removeTimerUseCase: RemoveTimerUseCase,
    private val readHeaterStatusUseCase: ReadHeaterStatusUseCase,
    private val settingsRepository: SettingsRepository,
    private val scheduleManager: ScheduleManager
) : BaseViewModel<DieselHeaterUiState>(DieselHeaterUiState(isLoading = true)) {

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            val heater = dieselHeaterRepository.getDieselHeater()
            val currentInformation = dieselHeaterInfoRepository.getDieselHeaterInfo()

            setState { currentState ->
                currentState.copy(
                    isLoading = false,
                    name = heater?.name ?: "",
                    isHeaterOn = currentInformation.any { it.type == DieselHeaterInfoType.STARTED },
                    banners = currentInformation.map { it.asUiModel() },
                    startIndex = heater?.startIndex ?: 0
                )
            }

            statusRepository.getStatusFlow().collect {
                setState { currentState ->
                    currentState.copy(
                        latestStatus = it.firstOrNull()?.asUiModel()
                    )
                }
            }
        }
    }

    private suspend fun syncCurrentInformation() {
        val currentInformation = dieselHeaterInfoRepository.getDieselHeaterInfo()
        setState { currentState ->
            currentState.copy(
                isHeaterOn = currentInformation.any { it.type == DieselHeaterInfoType.STARTED },
                banners = currentInformation.map { it.asUiModel() }
            )
        }
    }

    fun openScheduleExactAlarmSettings() {
        scheduleManager.openScheduleExactAlarmSettings()
    }

    fun onSetTimer(hour: Int, minute: Int) {
        if (!scheduleManager.canScheduleExactAlarms()) {
            sendEvent(DieselHeaterEvent.ShowScheduleDialogRequest)
            return
        }

        viewModelScope.launch {
            try {
                val permissions = mutableSetOf<String>()

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    permissions.add(Manifest.permission.POST_NOTIFICATIONS)
                }

                permissions.addAll(
                    listOf(
                        Manifest.permission.SEND_SMS,
                        Manifest.permission.RECEIVE_SMS,
                        Manifest.permission.READ_SMS
                    )
                )

                requestPermission(*permissions.toTypedArray())

                // Save page index to show timer page next start
                savePageIndex(index = uiState.pages.indexOf(UiPageInfo(UiPageInfo.TIMER)))

                // Start the timer
                setTimerUseCase(hour, minute)

                // Sync information
                syncCurrentInformation()
            } catch (e: Exception) {
                sendEvent(dieselHeaterUiExceptionHandler.handleException(e))
            }
        }
    }

    fun onRemoveTimer() {
        viewModelScope.launch {
            try {
                removeTimerUseCase()
                syncCurrentInformation()
            } catch (e: Exception) {
                sendEvent(dieselHeaterUiExceptionHandler.handleException(e))
            }
        }
    }

    fun onStartHeaterNow() {
        viewModelScope.launch {
            try {
                requestPermission(
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_SMS
                )

                // Save page index to show now page next start
                savePageIndex(index = uiState.pages.indexOf(UiPageInfo(UiPageInfo.NOW)))

                // Start the heater
                startHeaterUseCase()

                // Sync information
                syncCurrentInformation()
            } catch (e: Exception) {
                sendEvent(dieselHeaterUiExceptionHandler.handleException(e))
            }
        }
    }

    fun onStopHeater() {
        viewModelScope.launch {
            try {
                requestPermission(
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_SMS
                )

                stopHeaterUseCase()
                syncCurrentInformation()
            } catch (e: Exception) {
                sendEvent(dieselHeaterUiExceptionHandler.handleException(e))
            }
        }
    }

    fun onReadHeaterStatus() {
        viewModelScope.launch {
            try {
                requestPermission(
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_SMS
                )

                readHeaterStatusUseCase()
                sendEvent(BaseEvent.ShowSuccess(R.string.status_request_sent.localized()))
            } catch (e: Exception) {
                sendEvent(dieselHeaterUiExceptionHandler.handleException(e))
            }
        }
    }

    private fun savePageIndex(index: Int) {
        viewModelScope.launch {
            try {
                saveStartIndexUseCase(index)
            } catch (e: Exception) {
                dieselHeaterUiExceptionHandler.handleException(e)
            }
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
            }

            if (result.keys.contains(Manifest.permission.POST_NOTIFICATIONS)) {
                val isGranted = result.values.all { true }
                val settings = settingsRepository.getSettings()
                settingsRepository.setSettings(
                    settings?.copy(isNotificationEnabled = isGranted)
                        ?: AppSettingsItem(isNotificationEnabled = isGranted, isSmsEnabled = false)
                )
            }
        }
    }
}