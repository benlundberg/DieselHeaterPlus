package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.app.dieselheaterplus.features.dieselheater.ui.model.UiDieselHeaterInfoType
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import com.app.dieselheaterplus.features.theme.ui.component.blackColor
import com.app.dieselheaterplus.features.theme.ui.component.primaryColor
import com.app.dieselheaterplus.features.theme.ui.component.semiBold

@Composable
fun NowContent(
    heaterInfoType: UiDieselHeaterInfoType,
    onStartHeaterNow: () -> Unit,
    onStopHeaterNow: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Crossfade(heaterInfoType) {
            when (it) {
                UiDieselHeaterInfoType.STARTED -> {
                    Button(
                        onClick = onStopHeaterNow,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .size(200.dp)
                            .shadow(
                                elevation = 16.dp,
                                shape = RoundedCornerShape(50),
                                ambientColor = AppTheme.color.white,
                                spotColor = AppTheme.color.white
                            ),
                        colors = ButtonDefaults.buttonColors().copy(
                            containerColor = AppTheme.color.brickRed
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.btn_turn_off_heater),
                            style = AppTheme.typography.large.semiBold.blackColor,
                            modifier = Modifier.shadow(
                                elevation = 16.dp,
                                ambientColor = AppTheme.color.black,
                                spotColor = AppTheme.color.black
                            )
                        )
                    }
                }

                UiDieselHeaterInfoType.START_REQUEST -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
                    ) {
                        Text(
                            text = stringResource(R.string.requesting_start),
                            style = AppTheme.typography.large.semiBold.primaryColor,
                        )
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }

                UiDieselHeaterInfoType.STOPPED -> {
                    Button(
                        onClick = onStartHeaterNow,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .size(200.dp)
                            .shadow(
                                elevation = 16.dp,
                                shape = RoundedCornerShape(50),
                                ambientColor = AppTheme.color.black,
                                spotColor = AppTheme.color.black
                            ),
                        colors = ButtonDefaults.buttonColors().copy(
                            containerColor = AppTheme.color.grassGreen
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.btn_turn_on_heater),
                            style = AppTheme.typography.large.semiBold,
                            modifier = Modifier.shadow(
                                elevation = 16.dp,
                                ambientColor = AppTheme.color.black,
                                spotColor = AppTheme.color.black
                            )
                        )
                    }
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
            heaterInfoType = UiDieselHeaterInfoType.START_REQUEST,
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
                heaterInfoType = UiDieselHeaterInfoType.STOPPED,
                onStartHeaterNow = {},
                onStopHeaterNow = {}
            )
        }
    }
}
