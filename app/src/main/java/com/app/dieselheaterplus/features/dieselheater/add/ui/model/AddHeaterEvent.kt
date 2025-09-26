package com.app.dieselheaterplus.features.dieselheater.add.ui.model

import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent

sealed class AddHeaterEvent : OneTimeEvent {
    object Success : AddHeaterEvent()
}