package com.app.dieselheaterplus.shared.ui.component.topbar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(
    title: String? = null,
    onBack: (() -> Unit)? = null
) {
    TopAppBar(
        title = {
            title?.let {
                Text(text = title, style = AppTheme.typography.large)
            }
        },
        navigationIcon = {
            onBack?.let {
                IconButton(onClick = it) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun CustomTopBarLightPreview() {
    AppTheme {
        CustomTopBar(
            title = "Title",
            onBack = {

            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CustomTopBarDarkPreview() {
    AppTheme(
        darkTheme = true
    ) {
        CustomTopBar(
            title = "Title",
            onBack = {

            }
        )
    }
}