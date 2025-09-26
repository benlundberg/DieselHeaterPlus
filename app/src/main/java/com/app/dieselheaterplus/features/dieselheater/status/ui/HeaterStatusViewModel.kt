package com.app.dieselheaterplus.features.dieselheater.status.ui

import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.usecase.GetLatestStatusInfoUseCase
import com.app.dieselheaterplus.features.dieselheater.status.ui.error.HeaterStatusUiExceptionHandler
import com.app.dieselheaterplus.features.dieselheater.status.ui.mapper.asUiModel
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.HeaterStatusUiState
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HeaterStatusViewModel @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val statusRepository: StatusRepository,
    private val getLatestStatusInfoUseCase: GetLatestStatusInfoUseCase,
    private val statusHeaterUiExceptionHandler: HeaterStatusUiExceptionHandler
) : BaseViewModel<HeaterStatusUiState>(HeaterStatusUiState(isLoading = true)) {

    init {
        loadStatusMessages()
    }

    private fun loadStatusMessages() {
        viewModelScope.launch {
            try {
                val latestStatus = getLatestStatusInfoUseCase()
                val statusMessages = statusRepository.getStatus()
                val heater = dieselHeaterRepository.getDieselHeater()

                setState { currentState ->
                    currentState.copy(
                        statusMessages = statusMessages.filter { it.id != latestStatus?.id }.map { it.asUiModel() },
                        latestMessage = latestStatus?.asUiModel(),
                        heaterName = heater?.fullName ?: ""
                    )
                }
            } catch (e: Exception) {
                sendEvent(statusHeaterUiExceptionHandler.handleException(e))
            } finally {
                setState { currentState ->
                    currentState.copy(
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onClear() {

    }
}