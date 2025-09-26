package com.app.dieselheaterplus.shared.ui.component.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold
import com.app.dieselheaterplus.features.theme.ui.component.whiteColor

private const val BUTTON_CORNER_RADIUS = 8
private const val BUTTON_HEIGHT = 56

object ButtonStyle {
    const val PRIMARY = "primary"
    const val SECONDARY = "secondary"
    const val DELETE = "delete"
}

@Composable
fun CustomButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    buttonStyle: String = ButtonStyle.PRIMARY
) {
    val colors = when (buttonStyle) {
        ButtonStyle.DELETE -> {
            ButtonDefaults.buttonColors(
                containerColor = AppTheme.color.brickRed,
                contentColor = MaterialTheme.colorScheme.onError
            )
        }
        else -> {
            ButtonDefaults.buttonColors(
                containerColor = AppTheme.color.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(BUTTON_HEIGHT.dp),
        enabled = enabled,
        shape = RoundedCornerShape(size = BUTTON_CORNER_RADIUS.dp),
        colors = colors
    ) {
        Text(text = label, style = AppTheme.typography.medium.semiBold.whiteColor)
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        PreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            PreviewContent()
        }
    }
}

@Composable
private fun PreviewContent() {
    Column(
        modifier = Modifier.padding(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        CustomButton(label = "Label", onClick = {})
        CustomButton(label = "Label", onClick = {}, buttonStyle = ButtonStyle.DELETE)
    }
}