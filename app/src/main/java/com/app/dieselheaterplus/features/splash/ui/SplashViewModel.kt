package com.app.dieselheaterplus.features.splash.ui

import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.features.splash.domain.usecase.DieselHeaterExistsUseCase
import com.app.dieselheaterplus.features.splash.ui.error.SplashUiExceptionHandler
import com.app.dieselheaterplus.features.splash.ui.model.SplashEvent
import com.app.dieselheaterplus.features.splash.ui.model.SplashUiState
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    dieselHeaterExistsUseCase: DieselHeaterExistsUseCase,
    splashUiExceptionHandler: SplashUiExceptionHandler
) : BaseViewModel<SplashUiState>(SplashUiState(isLoading = true)) {

    init {
        viewModelScope.launch {
            try {
                // Check if heater exists in database
                val heaterExists = dieselHeaterExistsUseCase()

                // Send event to UI
                sendEvent(SplashEvent.LoadingFinished(heaterExists))

            } catch (e: Exception) {
                // Handle exception
                sendEvent(splashUiExceptionHandler.handleException(e))
            }
        }
    }
}