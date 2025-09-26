package com.app.dieselheaterplus.features.settings.data.source

import com.app.dieselheaterplus.features.settings.data.local.dao.AppSettingsDao
import com.app.dieselheaterplus.features.settings.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.settings.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.settings.data.service.AppVersionService
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.features.settings.domain.model.AppSettingsItem
import com.app.dieselheaterplus.features.settings.domain.model.AppVersionInfoItem
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val appVersionService: AppVersionService,
    private val appSettingsDao: AppSettingsDao
) : SettingsRepository {

    override suspend fun getAppVersionInfo(): AppVersionInfoItem? {
        return appVersionService.getAppVersion()
    }

    override suspend fun getSettings(): AppSettingsItem? {
        return appSettingsDao.getAppSettings().firstOrNull()?.asDomainModel()
    }

    override suspend fun setSettings(settings: AppSettingsItem) {
        appSettingsDao.insertAppSettings(settings.asEntity())
    }
}