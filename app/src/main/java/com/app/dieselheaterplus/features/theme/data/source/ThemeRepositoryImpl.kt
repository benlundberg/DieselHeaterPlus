package com.app.dieselheaterplus.features.theme.data.source

import com.app.dieselheaterplus.features.theme.data.local.dao.ThemeSettingsDao
import com.app.dieselheaterplus.features.theme.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.theme.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.theme.domain.ThemeRepository
import com.app.dieselheaterplus.features.theme.domain.model.ThemeSettingsItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ThemeRepositoryImpl @Inject constructor(
    private val themeSettingsDao: ThemeSettingsDao
) : ThemeRepository {
    override suspend fun getThemePreference(): Flow<ThemeSettingsItem?>? {
        return themeSettingsDao.getThemeSettings().map {
            it.firstOrNull()?.asDomainModel()
        }
    }

    override suspend fun setThemePreference(isDarkTheme: Boolean) {
        themeSettingsDao.insertThemeSettings(ThemeSettingsItem(isDarkTheme = isDarkTheme).asEntity())
    }
}