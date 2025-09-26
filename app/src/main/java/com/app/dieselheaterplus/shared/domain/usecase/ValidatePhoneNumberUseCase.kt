package com.app.dieselheaterplus.shared.domain.usecase

import com.app.dieselheaterplus.shared.domain.validator.PhoneNumberValidator
import javax.inject.Inject

class ValidatePhoneNumberUseCase @Inject constructor(
    private val phoneNumberValidator: PhoneNumberValidator
) {
    operator fun invoke(phoneNumber: String, countryCode: String, onError: (Exception) -> Unit): Boolean {
        return try {
            return phoneNumberValidator.isValidPhoneNumber(phoneNumber, countryCode)
        } catch (e: Exception) {
            onError(e)
            false
        }
    }
}