package com.app.dieselheaterplus.features.dieselheater.ui.mapper

import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiDieselHeaterInfoType

fun DieselHeaterInfoType.asUiModel() = when(this) {
    DieselHeaterInfoType.TIMER -> null
    DieselHeaterInfoType.STARTED -> UiDieselHeaterInfoType.STARTED
    DieselHeaterInfoType.START_REQUEST -> UiDieselHeaterInfoType.START_REQUEST
}