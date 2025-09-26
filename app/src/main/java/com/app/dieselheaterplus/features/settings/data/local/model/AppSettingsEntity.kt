package com.app.dieselheaterplus.features.settings.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey
    val id: Int = 1,
    val isNotificationEnabled: Boolean,
    val isSmsEnabled: Boolean
)