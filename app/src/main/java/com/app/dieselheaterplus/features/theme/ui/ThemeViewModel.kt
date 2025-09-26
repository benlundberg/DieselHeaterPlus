package com.app.dieselheaterplus.features.theme.ui

import androidx.lifecycle.viewModelScope
import com.app.dieselheaterplus.features.theme.domain.ThemeRepository
import com.app.dieselheaterplus.features.theme.ui.model.ThemeUiState
import com.app.dieselheaterplus.shared.ui.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val themeRepository: ThemeRepository
) : BaseViewModel<ThemeUiState>(initialState = ThemeUiState()) {

    init {
        viewModelScope.launch {
            themeRepository.getThemePreference()?.collect {
                setState { currentState ->
                    currentState.copy(isDarkTheme = it?.isDarkTheme == true)
                }
            }
        }
    }
}