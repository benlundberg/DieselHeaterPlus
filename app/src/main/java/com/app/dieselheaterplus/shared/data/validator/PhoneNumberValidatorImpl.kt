package com.app.dieselheaterplus.shared.data.validator

import com.app.dieselheaterplus.shared.domain.validator.PhoneNumberValidator
import com.google.i18n.phonenumbers.PhoneNumberUtil
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PhoneNumberValidatorImpl @Inject constructor() : PhoneNumberValidator {
    override fun isValidPhoneNumber(
        phoneNumber: String,
        countryCode: String
    ): Boolean {
        val phoneUtil = PhoneNumberUtil.getInstance()
        val parsedNumber = phoneUtil.parse(phoneNumber, countryCode)
        return phoneUtil.isValidNumber(parsedNumber)
    }
}