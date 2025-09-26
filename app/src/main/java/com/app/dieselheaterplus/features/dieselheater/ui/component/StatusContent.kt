package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.status.ui.component.LatestStatusView
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.component.button.CustomButton
import com.app.dieselheaterplus.shared.ui.preview.statusModelMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme

@Composable
fun StatusContent(
    status: UiStatusModel?,
    onReadHeaterStatus: () -> Unit,
    onMoreStatus: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = AppTheme.spacings.s),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        status?.let {
            LatestStatusView(model = status, onMore = onMoreStatus)
        }

        CustomButton(
            label = stringResource(R.string.btn_read_status),
            onClick = onReadHeaterStatus
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        StatusContent(
            status = statusModelMock,
            onReadHeaterStatus = {},
            onMoreStatus = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            StatusContent(
                status = statusModelMock,
                onReadHeaterStatus = {},
                onMoreStatus = {}
            )
        }
    }
}