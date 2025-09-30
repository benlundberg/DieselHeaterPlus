package com.app.dieselheaterplus.features.dieselheater.ui.model

import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.model.ViewState

data class DieselHeaterUiState(
    val isLoading: Boolean = false,
    val name: String = "",
    val heaterInfo: UiDieselHeaterInfoType = UiDieselHeaterInfoType.STOPPED,
    val banners: List<UiBannerModel>? = null,
    val latestStatus: UiStatusModel? = null,
    val startIndex: Int = 0,
    val pages: List<UiPageInfo> = listOf(
        UiPageInfo(UiPageInfo.TIMER),
        UiPageInfo(UiPageInfo.NOW),
        UiPageInfo(UiPageInfo.STATUS)
    )
) : ViewState