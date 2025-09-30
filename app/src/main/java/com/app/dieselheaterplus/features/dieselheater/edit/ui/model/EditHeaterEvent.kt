package com.app.dieselheaterplus.features.dieselheater.edit.ui.model

import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent

sealed class EditHeaterEvent : OneTimeEvent {
    object HeaterUpdated : EditHeaterEvent()
}