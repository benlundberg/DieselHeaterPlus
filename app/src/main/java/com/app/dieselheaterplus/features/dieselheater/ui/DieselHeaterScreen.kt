package com.app.dieselheaterplus.features.dieselheater.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.features.dieselheater.ui.component.BannersView
import com.app.dieselheaterplus.features.dieselheater.ui.component.DieselHeaterHeader
import com.app.dieselheaterplus.features.dieselheater.ui.component.NowContent
import com.app.dieselheaterplus.features.dieselheater.ui.component.StatusContent
import com.app.dieselheaterplus.features.dieselheater.ui.component.TimerContent
import com.app.dieselheaterplus.features.dieselheater.ui.model.DieselHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.ui.model.DieselHeaterUiState
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiBannerModel
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiDieselHeaterInfoType
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiPageInfo
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.shared.ui.component.dialog.SimpleDialog
import com.app.dieselheaterplus.shared.ui.component.loading.CustomLoading
import com.app.dieselheaterplus.shared.ui.component.page.CustomScaffold
import com.app.dieselheaterplus.shared.ui.preview.statusModelMock
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DieselHeaterScreen(
    viewModel: DieselHeaterViewModel = hiltViewModel(),
    onStatus: () -> Unit,
    onSettings: () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState(initial = DieselHeaterUiState(isLoading = true))

    var showDialog by remember { mutableStateOf(false) }
    if (showDialog) {
        SimpleDialog(
            onDismiss = { showDialog = false },
            onConfirm = { viewModel.openScheduleExactAlarmSettings() },
            title = stringResource(R.string.dialog_title_schedule),
            message = stringResource(R.string.dialog_message_schedule),
            confirmText = stringResource(R.string.dialog_confirm_btn_schedule)
        )
    }

    CustomScaffold(
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = { event ->
            when (event) {
                DieselHeaterEvent.ShowScheduleDialogRequest -> {
                    showDialog = true
                }
            }
        }
    ) {
        if (state.isLoading) {
            CustomLoading()
        } else {
            DieselHeaterContent(
                dieselHeaterName = state.name,
                heaterInfoType = state.heaterInfo,
                banners = state.banners,
                startIndex = state.startIndex,
                onSettings = onSettings,
                onSetTimer = viewModel::onSetTimer,
                onStartHeaterNow = viewModel::onStartHeaterNow,
                onStopHeaterNow = viewModel::onStopHeater,
                status = state.latestStatus,
                onReadHeaterStatus = viewModel::onReadHeaterStatus,
                onRemoveTimer = viewModel::onRemoveTimer,
                onMoreStatus = onStatus,
                pages = state.pages
            )
        }
    }
}

@Composable
private fun DieselHeaterContent(
    dieselHeaterName: String,
    heaterInfoType: UiDieselHeaterInfoType? = null,
    status: UiStatusModel? = null,
    startIndex: Int = 0,
    banners: List<UiBannerModel>? = null,
    pages: List<UiPageInfo>,
    onReadHeaterStatus: () -> Unit,
    onMoreStatus: () -> Unit,
    onSettings: () -> Unit,
    onSetTimer: (Int, Int) -> Unit,
    onStartHeaterNow: () -> Unit,
    onStopHeaterNow: () -> Unit,
    onRemoveTimer: () -> Unit
) {
    val pagerState = rememberPagerState(initialPage = startIndex, pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = AppTheme.spacings.m)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
        ) {
            DieselHeaterHeader(
                name = dieselHeaterName,
                onSettings = onSettings
            )

            TabRow(selectedTabIndex = pagerState.currentPage) {
                pages.forEachIndexed { index, info ->
                    Tab(
                        text = { Text(info.title) },
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        selectedContentColor = AppTheme.color.primary,
                        unselectedContentColor = AppTheme.color.gray400
                    )
                }
            }

            HorizontalPager(pagerState) { index ->
                when (index) {
                    0 -> TimerContent(onSetTimer)

                    1 -> NowContent(
                        heaterInfoType = heaterInfoType ?: UiDieselHeaterInfoType.STOPPED,
                        onStartHeaterNow = onStartHeaterNow,
                        onStopHeaterNow = onStopHeaterNow
                    )

                    2 -> StatusContent(
                        status = status,
                        onReadHeaterStatus = onReadHeaterStatus,
                        onMoreStatus = onMoreStatus
                    )
                }
            }
        }

        banners?.let {
            BannersView(it, onRemoveTimer)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun DieselHeaterScreenPreview() {
    AppTheme {
        DieselHeaterContent(
            dieselHeaterName = "Subaru Outback",
            status = statusModelMock,
            banners = listOf(
                UiBannerModel(
                    "Heater is currently running",
                    "Started at 08:15",
                    UiBannerModel.TIMER
                )
            ),
            onReadHeaterStatus = {},
            onMoreStatus = {},
            onSettings = {},
            onSetTimer = { _, _ -> },
            onStartHeaterNow = {},
            onStopHeaterNow = {},
            pages = listOf(
                UiPageInfo(UiPageInfo.TIMER),
                UiPageInfo(UiPageInfo.NOW),
                UiPageInfo(UiPageInfo.STATUS)
            )
        ) {}
    }
}

@Composable
@Preview(showBackground = true)
fun DieselHeaterDarkScreenPreview() {
    AppTheme(
        darkTheme = true
    ) {
        Surface {
            DieselHeaterContent(
                dieselHeaterName = "Subaru Outback",
                heaterInfoType = UiDieselHeaterInfoType.STARTED,
                status = statusModelMock,
                banners = listOf(
                    UiBannerModel(
                        "Heater is currently running",
                        "Started at 08:15",
                        UiBannerModel.TIMER
                    )
                ),
                onReadHeaterStatus = {},
                onMoreStatus = {},
                onSettings = {},
                onSetTimer = { _, _ -> },
                onStartHeaterNow = {},
                onStopHeaterNow = {},
                pages = listOf(
                    UiPageInfo(UiPageInfo.TIMER),
                    UiPageInfo(UiPageInfo.NOW),
                    UiPageInfo(UiPageInfo.STATUS)
                )
            ) {}
        }
    }
}