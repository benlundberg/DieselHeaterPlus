package com.app.dieselheaterplus.features.dieselheater.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.TimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.ui.component.button.CustomButton
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerContent(
    onSetTimer: (Int, Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = AppTheme.spacings.m)
    ) {
        val currentTime = remember { LocalTime.now() }
        val currentHour = currentTime.hour
        val currentMinute = currentTime.minute

        // Initialize TimePickerState with current time
        val timePickerState = remember {
            TimePickerState(
                initialHour = currentHour,
                initialMinute = currentMinute,
                is24Hour = true
            )
        }
        TimePicker(
            state = timePickerState,
            colors = TimePickerDefaults.colors(
                timeSelectorSelectedContainerColor = AppTheme.color.primary
            ),
            modifier = Modifier.fillMaxWidth()
        )

        CustomButton(
            label = stringResource(R.string.set_timer),
            onClick = {
                onSetTimer(timePickerState.hour, timePickerState.minute)
            }
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        TimerContent { _, _ ->

        }
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            TimerContent { _, _ ->

            }
        }
    }
}