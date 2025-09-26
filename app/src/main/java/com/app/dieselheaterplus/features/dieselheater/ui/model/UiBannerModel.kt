package com.app.dieselheaterplus.features.dieselheater.ui.model

data class UiBannerModel(
    val title: String?,
    val subtitle: String?,
    val type: Int
) {
    companion object BannerType {
        const val TIMER = 1
        const val STARTED = 2
    }
}