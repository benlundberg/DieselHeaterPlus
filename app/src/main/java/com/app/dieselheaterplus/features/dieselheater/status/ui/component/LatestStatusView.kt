package com.app.dieselheaterplus.features.dieselheater.status.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.status.ui.model.UiStatusModel
import com.app.dieselheaterplus.shared.ui.preview.statusModelMock
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.primaryColor
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun LatestStatusView(
    model: UiStatusModel,
    onMore: (() -> Unit)? = null
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.header_latest_status),
                style = AppTheme.typography.medium.semiBold,
                modifier = Modifier.weight(1f)
            )
            onMore?.let {
                Text(
                    text = stringResource(R.string.gen_more),
                    style = AppTheme.typography.default.semiBold.primaryColor,
                    modifier = Modifier.clickable { onMore.invoke() }
                )
            }
        }

        StatusItemView(model = model)
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        LatestStatusView(
            model = statusModelMock,
            onMore = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            LatestStatusView(
                model = statusModelMock,
                onMore = {}
            )
        }
    }
}