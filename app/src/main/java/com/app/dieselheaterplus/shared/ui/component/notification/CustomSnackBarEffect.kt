package com.app.dieselheaterplus.shared.ui.component.notification

import androidx.compose.material3.SnackbarDuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.app.dieselheaterplus.shared.ui.model.BaseEvent
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import kotlinx.coroutines.flow.Flow

@Composable
fun CustomSnackBarEffect(
    snackbarEventFlow: Flow<OneTimeEvent>?,
    snackBarHostState: CustomSnackBarHostState,
    onEvent: ((OneTimeEvent) -> Unit)? = null
) {
    if (snackbarEventFlow != null) {
        LaunchedEffect(Unit) {
            snackbarEventFlow.collect { event ->
                onEvent?.invoke(event)
                when (event) {
                    is BaseEvent.ShowMessage -> {
                        snackBarHostState.showSnackbar(message = event.message, type = event.type)
                    }

                    is BaseEvent.ShowError -> {
                        snackBarHostState.showSnackbar(
                            message = event.message,
                            type = SnackBarType.ERROR
                        )
                    }

                    is BaseEvent.ShowSuccess -> {
                        snackBarHostState.showSnackbar(
                            message = event.message,
                            type = SnackBarType.SUCCESS,
                            duration = SnackbarDuration.Short
                        )
                    }
                }
            }
        }
    }
}