package com.app.dieselheaterplus.features.settings.domain

import com.app.dieselheaterplus.features.settings.domain.model.AppSettingsItem
import com.app.dieselheaterplus.features.settings.domain.model.AppVersionInfoItem

interface SettingsRepository {
    suspend fun getAppVersionInfo(): AppVersionInfoItem?
    suspend fun getSettings(): AppSettingsItem?
    suspend fun setSettings(settings: AppSettingsItem)
}