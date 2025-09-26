package com.app.dieselheaterplus.shared.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.shared.ui.model.OneTimeEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<VS>(initialState: VS) : ViewModel() {

    private val _uiState: MutableStateFlow<VS> =
        MutableStateFlow(initialState)

    val uiStateFlow: StateFlow<VS> = _uiState.asStateFlow()

    val uiState: VS get() = _uiState.value

    protected fun setState(update: (VS) -> VS) {
        viewModelScope.launch {
            _uiState.emit(update(_uiState.value))
        }
    }

    private val _requestPermission = MutableSharedFlow<Array<String>>()
    val requestPermission: SharedFlow<Array<String>> = _requestPermission

    protected fun requestPermission(vararg permissions: String) {
        viewModelScope.launch {
            _requestPermission.emit(arrayOf(*permissions))
        }
    }

    // A generic function to receive the permission result
    open fun onPermissionResult(result: Map<String, Boolean>) {
        // This is a placeholder; specific ViewModels can override this
    }

    private val eventChannel = Channel<OneTimeEvent>(Channel.BUFFERED)
    val eventsFlow = eventChannel.receiveAsFlow()

    protected fun sendEvent(event: OneTimeEvent) {
        viewModelScope.launch {
            eventChannel.send(event)
        }
    }
}