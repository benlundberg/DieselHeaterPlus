package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.RemoveCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiBannerModel
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun BannersView(
    list: List<UiBannerModel>,
    onRemoveTimer: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        list.forEach { item ->
            BannerView(model = item, onRemoveTimer = onRemoveTimer)
            HorizontalDivider()
        }
    }
}

@Composable
private fun BannerView(model: UiBannerModel, onRemoveTimer: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        Icon(
            Icons.Outlined.Info,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs),
            modifier = Modifier.weight(1f).align(Alignment.CenterVertically)
        ) {
            Text(
                model.title ?: "",
                style = AppTheme.typography.default.semiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = model.subtitle ?: "",
                style = AppTheme.typography.default,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        if (model.type == UiBannerModel.TIMER) {
            IconButton(onRemoveTimer) {
                Icon(Icons.Outlined.RemoveCircle, contentDescription = null)
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        BannersView(
            list = listOf(
                UiBannerModel(
                    "Heater is currently running",
                    "Started at 08:15",
                    UiBannerModel.TIMER
                ),
                UiBannerModel(
                    "Heater is currently running",
                    "Started at 08:15",
                    UiBannerModel.STARTED
                )
            ),
            onRemoveTimer = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        BannersView(
            list = listOf(
                UiBannerModel(
                    "Heater is currently running",
                    "Started at 08:15",
                    UiBannerModel.TIMER
                ),
                UiBannerModel(
                    "Heater is currently running",
                    "Started at 08:15",
                    UiBannerModel.STARTED
                )
            ),
            onRemoveTimer = {}
        )
    }
}