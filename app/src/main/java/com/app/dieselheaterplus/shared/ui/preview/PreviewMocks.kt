package com.app.dieselheaterplus.shared.ui.preview

import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.model.UiPhoneNumberModel
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel

val phoneNumberMock = UiPhoneNumberModel(
    prefix = "+46",
    countryCode = "SE",
    label = "Phone number to heater"
)

val nameFieldMock = UiTextFieldModel(
    label = "Name",
    placeholder = "E.g. Subaru Outback"
)

val statusModelMock = UiStatusModel(
    time = "15:30",
    date = "2025-09-18",
    message = "Heater: Stopped\u2028Aux output: OFF\n" +
            "Temperature: 15.0C\n" +
            "Battery voltage: 12.57V"
)