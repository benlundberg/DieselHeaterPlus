package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun NowContent(
    isHeaterOn: Boolean = false,
    onStartHeaterNow: () -> Unit,
    onStopHeaterNow: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Crossfade(isHeaterOn) {
            if (it) {
                Button(
                    onClick = onStopHeaterNow,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.size(200.dp),
                    colors = ButtonDefaults.buttonColors().copy(
                        containerColor = AppTheme.color.brickRed
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                    )
                ) {
                    Text(
                        text = stringResource(R.string.btn_turn_off_heater),
                        style = AppTheme.typography.large.semiBold,
                        modifier = Modifier.shadow(elevation = 6.dp)
                    )
                }
            } else {
                Button(
                    onClick = onStartHeaterNow,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.size(200.dp),
                    colors = ButtonDefaults.buttonColors().copy(
                        containerColor = AppTheme.color.grassGreen
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                    )
                ) {
                    Text(
                        text = stringResource(R.string.btn_turn_on_heater),
                        style = AppTheme.typography.large.semiBold,
                        modifier = Modifier.shadow(elevation = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        NowContent(
            isHeaterOn = false,
            onStartHeaterNow = {},
            onStopHeaterNow = {}
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            NowContent(
                isHeaterOn = true,
                onStartHeaterNow = {},
                onStopHeaterNow = {}
            )
        }
    }
}
