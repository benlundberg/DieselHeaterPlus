package com.app.dieselheaterplus.features.dieselheater.status.ui.mapper

import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel

fun StatusItem.asUiModel() = UiStatusModel(time = time, date = date, message = message)