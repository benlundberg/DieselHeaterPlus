package com.app.dieselheaterplus.shared.data.source

import com.app.dieselheaterplus.shared.domain.CountryRepository
import com.app.dieselheaterplus.shared.domain.model.CountryItem
import com.google.i18n.phonenumbers.PhoneNumberUtil
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountryRepositoryImpl @Inject constructor() : CountryRepository {
    override fun getCountries(): List<CountryItem> {
        val phoneNumberUtil = PhoneNumberUtil.getInstance()
        val allRegions = phoneNumberUtil.supportedRegions

        return allRegions.map { regionCode ->
            val countryPrefix = phoneNumberUtil.getCountryCodeForRegion(regionCode)
            CountryItem(
                countryCode = regionCode,
                prefix = "+$countryPrefix",
                countryName = getCountryName(regionCode)
            )
        }
    }

    override fun getCountryPrefix(countryCode: String): String {
        val phoneNumberUtil = PhoneNumberUtil.getInstance()
        val prefix = phoneNumberUtil.getCountryCodeForRegion(countryCode)
        return "+$prefix"
    }

    private fun getCountryName(countryCode: String): String {
        val locale = Locale.Builder().setRegion(countryCode).build()
        return locale.displayCountry
    }

}