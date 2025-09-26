package com.app.dieselheaterplus.features.dieselheater.ui.error

import com.app.dieselheaterplus.shared.ui.error.BaseUiExceptionHandler
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import javax.inject.Inject

class DieselHeaterUiExceptionHandler @Inject constructor() : BaseUiExceptionHandler() {
    override fun evaluateException(e: Exception): OneTimeEvent? {
        return null
    }
}