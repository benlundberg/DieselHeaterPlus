package com.app.dieselheaterplus.shared.domain

import com.app.dieselheaterplus.shared.domain.model.CountryItem

interface CountryRepository {
    fun getCountries(): List<CountryItem>
    fun getCountryPrefix(countryCode: String): String
}