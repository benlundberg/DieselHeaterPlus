package com.app.dieselheaterplus.features.theme.domain

import com.app.dieselheaterplus.features.theme.domain.model.ThemeSettingsItem
import kotlinx.coroutines.flow.Flow

interface ThemeRepository {
    suspend fun getThemePreference(): Flow<ThemeSettingsItem?>?
    suspend fun setThemePreference(isDarkTheme: Boolean)
}