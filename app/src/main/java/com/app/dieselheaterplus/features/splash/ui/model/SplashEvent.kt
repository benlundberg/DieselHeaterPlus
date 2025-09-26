package com.app.dieselheaterplus.features.splash.ui.model

import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent

sealed class SplashEvent : OneTimeEvent {
    data class LoadingFinished(val heaterExists: Boolean) : SplashEvent()
}