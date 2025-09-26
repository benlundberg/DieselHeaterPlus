package com.app.dieselheaterplus.features.dieselheater.add.ui.error

import com.app.dieselheaterplus.shared.ui.error.BaseUiExceptionHandler
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import javax.inject.Inject

class AddHeaterUiExceptionHandler @Inject constructor() : BaseUiExceptionHandler() {
    override fun evaluateException(e: Exception): OneTimeEvent? {
        // TODO: Handle add heater exception
        return null
    }
}