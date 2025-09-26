package com.app.dieselheaterplus.features.splash.ui.error

import com.app.dieselheaterplus.shared.ui.error.BaseUiExceptionHandler
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import javax.inject.Inject

class SplashUiExceptionHandler @Inject constructor() : BaseUiExceptionHandler() {
    override fun evaluateException(e: Exception): OneTimeEvent? {
        // TODO: Handle specific splash exception
        return null
    }
}