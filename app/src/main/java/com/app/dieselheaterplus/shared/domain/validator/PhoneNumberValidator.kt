package com.app.dieselheaterplus.shared.domain.validator

interface PhoneNumberValidator {
    fun isValidPhoneNumber(phoneNumber: String, countryCode: String): Boolean
}