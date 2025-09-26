package com.app.dieselheaterplus.features.theme.data.local.mapper

import com.app.dieselheaterplus.features.theme.data.local.entities.ThemeSettingsEntity
import com.app.dieselheaterplus.features.theme.domain.model.ThemeSettingsItem

fun ThemeSettingsEntity.asDomainModel() = ThemeSettingsItem(isDarkTheme = isDarkTheme)

fun ThemeSettingsItem.asEntity() = ThemeSettingsEntity(isDarkTheme = isDarkTheme)