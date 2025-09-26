package com.app.dieselheaterplus.features.dieselheater.status.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.status.ui.component.LatestStatusView
import com.app.dieselheaterplus.features.dieselheater.status.ui.component.StatusItemView
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.HeaterStatusUiState
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.component.loading.CustomLoading
import com.app.dieselheaterplus.shared.ui.component.page.CustomScaffold
import com.app.dieselheaterplus.shared.ui.preview.statusModelMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.primaryColor
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun HeaterStatusScreen(
    viewModel: HeaterStatusViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.uiStateFlow.collectAsState(initial = HeaterStatusUiState(isLoading = true))

    CustomScaffold(
        title = state.heaterName,
        snackbarEventFlow = viewModel.eventsFlow,
        onBack = onBack
    ) {
        if (state.isLoading) {
            CustomLoading()
        } else {
            HeaterStatusContent(
                statusMessages = state.statusMessages,
                latestMessage = state.latestMessage,
                onClear = viewModel::onClear
            )
        }
    }
}

@Composable
private fun HeaterStatusContent(
    statusMessages: List<UiStatusModel>?,
    latestMessage: UiStatusModel?,
    onClear: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        latestMessage?.let {
            LatestStatusView(it)
        }
        if (statusMessages?.isNotEmpty() == true) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.gen_status_log),
                            style = AppTheme.typography.medium.semiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = stringResource(R.string.gen_clear),
                            style = AppTheme.typography.default.semiBold.primaryColor,
                            modifier = Modifier.clickable { onClear.invoke() }
                        )
                    }
                }
                items(statusMessages) { item ->
                    StatusItemView(item)
                }
            }
        } else {
            EmptyView()
        }
    }
}

@Composable
private fun EmptyView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.empty_status_messages),
            style = AppTheme.typography.large
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        HeaterStatusContent(
            statusMessages = listOf(statusModelMock, statusModelMock),
            latestMessage = statusModelMock,
            onClear = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            HeaterStatusContent(
                statusMessages = emptyList(),
                latestMessage = null,
                onClear = {}
            )
        }
    }
}