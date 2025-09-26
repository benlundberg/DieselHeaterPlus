package com.app.dieselheaterplus.features.dieselheater.ui.model

import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized

data class UiPageInfo(
    val id: String,
) {
    companion object PageInfoId {
        const val TIMER = "timer"
        const val NOW = "now"
        const val STATUS = "status"
    }

    val title: String = when (id) {
        TIMER -> R.string.title_timer.localized()
        NOW -> R.string.title_now.localized()
        STATUS -> R.string.gen_status.localized()
        else -> ""
    }
}