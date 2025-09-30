package com.app.dieselheaterplus.features.dieselheater.edit.ui.error

import com.app.dieselheaterplus.shared.ui.error.BaseUiExceptionHandler
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import javax.inject.Inject

class EditHeaterUiExceptionHandler @Inject constructor() : BaseUiExceptionHandler() {
    override fun evaluateException(e: Exception): OneTimeEvent? {
        return null
    }
}