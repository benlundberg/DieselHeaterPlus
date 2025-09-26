package com.app.dieselheaterplus.features.settings.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DriveEta
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun ListItemBoolean(
    title: String,
    subtitle: String,
    icon: ImageVector,
    isChecked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(AppTheme.spacings.m)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
        ) {
            Text(
                text = title,
                style = AppTheme.typography.medium.semiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                modifier = Modifier.fillMaxWidth(),
                style = AppTheme.typography.default,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = isChecked,
            onCheckedChange = onChange,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        ListItemBoolean(
            title = "Notifications",
            subtitle = "Send notification when heater starts and stops",
            icon = Icons.Default.Notifications,
            isChecked = true,
            onChange = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        ListItemBoolean(
            title = "Notifications",
            subtitle = "Send notification when heater starts and stops",
            icon = Icons.Default.Notifications,
            isChecked = false,
            onChange = {}
        )
    }
}