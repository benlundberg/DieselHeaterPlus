package com.app.dieselheaterplus.features.dieselheater.add.ui

import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem
import com.app.dieselheaterplus.features.dieselheater.add.ui.error.AddHeaterUiExceptionHandler
import com.app.dieselheaterplus.features.dieselheater.add.ui.model.AddHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.add.ui.model.AddHeaterUiState
import com.app.dieselheaterplus.shared.domain.CountryRepository
import com.app.dieselheaterplus.shared.domain.usecase.ValidatePhoneNumberUseCase
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import com.app.dieselheaterplus.shared.ui.mapper.asUiModel
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class AddHeaterViewModel @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,
    private val addHeaterUiExceptionHandler: AddHeaterUiExceptionHandler,
    private val countryRepository: CountryRepository
) : BaseViewModel<AddHeaterUiState>(AddHeaterUiState()) {

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        // Get default prefix from country code
        val countryCode = Locale.getDefault().country
        val defaultPrefix = countryRepository.getCountryPrefix(countryCode)

        // Set prefix in state
        setState { state ->
            state.copy(
                phoneNumber = state.phoneNumber.copy(
                    prefix = defaultPrefix,
                    countryCode = countryCode
                ),
                countries = countryRepository.getCountries().map { it.asUiModel() }
            )
        }
    }

    fun onPrefixChanged(country: UiCountryModel) {
        // Change prefix in state
        setState { currentState ->
            currentState.copy(
                phoneNumber = currentState.phoneNumber.copy(prefix = country.prefix, countryCode = country.countryCode)
            )
        }
    }

    private fun validatePhoneNumber(phoneNumber: UiPhoneNumberModel): Boolean {
        // Validate phone number with use case
        return validatePhoneNumberUseCase(
            phoneNumber = "${phoneNumber.prefix}${phoneNumber.phoneNumber}",
            countryCode = phoneNumber.countryCode
        ) {
            // Error occurred, send to analytics
        }
    }

    fun onNameChanged(newName: String) {
        // Update name in state
        setState { currentState ->
            currentState.copy(name = currentState.name.copy(text = newName))
        }
    }

    fun onPhoneNumberChanged(newNumber: String) {
        // Update phone number in state
        setState { currentState ->
            currentState.copy(
                phoneNumber = currentState.phoneNumber.copy(
                    phoneNumber = newNumber,
                    hasError = false,
                    errorText = null
                )
            )
        }
    }

    fun onPhoneNumberSubmit() {
        // First validate phone number
        if (!validatePhoneNumber(uiState.phoneNumber)) {
            setState { currentState ->
                currentState.copy(
                    phoneNumber = currentState.phoneNumber.copy(
                        hasError = true,
                        errorText = R.string.error_phone_number.localized()
                    )
                )
            }
            return
        }

        setState { currentState ->
            currentState.copy(isLoading = true)
        }

        viewModelScope.launch {
            uiState.phoneNumber.phoneNumber?.let { phoneNumber ->
                try {
                    // Save diesel heater
                    dieselHeaterRepository.saveDieselHeater(
                        DieselHeaterItem(
                            prefix = uiState.phoneNumber.prefix,
                            phoneNumber = phoneNumber,
                            name = uiState.name.text
                        )
                    )
                    // Send success event
                    sendEvent(event = AddHeaterEvent.Success)
                } catch (e: Exception) {
                    sendEvent(addHeaterUiExceptionHandler.handleException(e))
                } finally {
                    setState { currentState ->
                        currentState.copy(isLoading = false)
                    }
                }
            }
        }
    }
}