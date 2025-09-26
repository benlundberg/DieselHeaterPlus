package com.app.dieselheaterplus.shared.ui.error

import android.util.Log
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.ui.model.BaseEvent
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized

abstract class BaseUiExceptionHandler {
    fun handleException(e: Exception) : OneTimeEvent {
        trackException(e)
        return evaluateException(e) ?: BaseEvent.ShowError(R.string.gen_error_message.localized())
    }

    protected abstract fun evaluateException(e: Exception) : OneTimeEvent?

    protected open fun trackException(e: Exception) {
        // TODO: Log exception to analytics

        Log.d(e.cause.toString(), e.message.toString())
    }
}