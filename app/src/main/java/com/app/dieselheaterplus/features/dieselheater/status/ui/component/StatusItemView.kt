package com.app.dieselheaterplus.features.dieselheater.status.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.preview.statusModelMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme

@Composable
fun StatusItemView(
    model: UiStatusModel
) {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(AppTheme.spacings.m)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
    ) {
        Text(
            text = model.message,
            style = AppTheme.typography.medium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = model.time,
            style = AppTheme.typography.small,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = model.date,
            style = AppTheme.typography.small,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        StatusItemView(
            model = statusModelMock
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        StatusItemView(
            model = statusModelMock
        )
    }
}