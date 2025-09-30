package com.app.dieselheaterplus.features.dieselheater.edit.ui

import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem
import com.app.dieselheaterplus.features.dieselheater.edit.ui.error.EditHeaterUiExceptionHandler
import com.app.dieselheaterplus.features.dieselheater.edit.ui.model.EditHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.edit.ui.model.EditHeaterUiState
import com.app.dieselheaterplus.shared.domain.CountryRepository
import com.app.dieselheaterplus.shared.domain.usecase.ValidatePhoneNumberUseCase
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import com.app.dieselheaterplus.shared.ui.mapper.asUiModel
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditHeaterViewModel @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,
    private val editHeaterUiExceptionHandler: EditHeaterUiExceptionHandler,
    private val countryRepository: CountryRepository
) : BaseViewModel<EditHeaterUiState>(EditHeaterUiState(isLoading = true)) {

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            val dieselHeater = dieselHeaterRepository.getDieselHeater()
            val countries = countryRepository.getCountries()

            setState { currentState ->
                currentState.copy(
                    isLoading = false,
                    countries = countries.map { it.asUiModel() },
                    phoneNumber = currentState.phoneNumber.copy(
                        prefix = dieselHeater?.prefix ?: "",
                        phoneNumber = dieselHeater?.phoneNumber,
                        countryCode = countries.firstOrNull { it.prefix == dieselHeater?.prefix }?.countryCode ?: ""
                    ),
                    name = currentState.name.copy(text = dieselHeater?.name ?: "")
                )
            }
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

    private fun validatePhoneNumber(phoneNumber: UiPhoneNumberModel): Boolean {
        // Validate phone number with use case
        return validatePhoneNumberUseCase(
            phoneNumber = "${phoneNumber.prefix}${phoneNumber.phoneNumber}",
            countryCode = phoneNumber.countryCode
        ) {
            // Error occurred, send to analytics
        }
    }

    fun onSave() {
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
                    sendEvent(event = EditHeaterEvent.HeaterUpdated)
                } catch (e: Exception) {
                    sendEvent(editHeaterUiExceptionHandler.handleException(e))
                } finally {
                    setState { currentState ->
                        currentState.copy(isLoading = false)
                    }
                }
            }
        }
    }
}