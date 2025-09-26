package com.app.dieselheaterplus.features.dieselheater.ui.model

import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent

sealed class DieselHeaterEvent : OneTimeEvent {
    object ShowScheduleDialogRequest : DieselHeaterEvent()
}