package com.app.dieselheaterplus.shared.ui.mapper

import com.app.dieselheaterplus.shared.domain.model.CountryItem
import com.app.dieselheaterplus.shared.ui.model.UiCountryModel

fun CountryItem.asUiModel() = UiCountryModel(
    prefix = prefix,
    countryCode = countryCode,
    countryName = countryName
)