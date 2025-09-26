package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun DieselHeaterHeader(
    name: String,
    onSettings: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        Row {
            Text(
                text = name,
                style = AppTheme.typography.header.semiBold,
                modifier = Modifier
                    .weight(1f)
                    .align(Alignment.CenterVertically)
            )

            IconButton(
                onClick = onSettings,
                colors = IconButtonColors(
                    containerColor = AppTheme.color.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = AppTheme.color.primary.copy(alpha = 0.12f),
                    disabledContentColor = AppTheme.color.primary.copy(alpha = 0.38f)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null
                )
            }
        }

        HorizontalDivider()
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        DieselHeaterHeader(
            name = "Subaru Outback",
            onSettings = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            DieselHeaterHeader(
                name = "Subaru Outback",
                onSettings = {}
            )
        }
    }
}