package com.app.dieselheaterplus.features.dieselheater.ui.mapper

import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiBannerModel

fun DieselHeaterInfoItem.asUiModel() =
    when (this.type) {
        DieselHeaterInfoType.TIMER -> UiBannerModel("Heater has timer", "Will start at ${this.time}", UiBannerModel.TIMER)
        DieselHeaterInfoType.STARTED -> UiBannerModel("Heater is currently running", "Started at ${this.time}", UiBannerModel.STARTED)
        DieselHeaterInfoType.START_REQUEST -> null
    }