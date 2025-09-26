package com.app.dieselheaterplus.features.settings.data.local.mapper

import com.app.dieselheaterplus.features.settings.data.local.model.AppSettingsEntity
import com.app.dieselheaterplus.features.settings.domain.model.AppSettingsItem

fun AppSettingsItem.asEntity() = AppSettingsEntity(isNotificationEnabled = isNotificationEnabled, isSmsEnabled = isSmsEnabled)

fun AppSettingsEntity.asDomainModel() = AppSettingsItem(isNotificationEnabled = isNotificationEnabled, isSmsEnabled = isSmsEnabled)