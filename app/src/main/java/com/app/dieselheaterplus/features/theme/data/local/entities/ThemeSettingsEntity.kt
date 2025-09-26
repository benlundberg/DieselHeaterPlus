package com.app.dieselheaterplus.features.theme.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "theme_settings")
data class ThemeSettingsEntity(
    @PrimaryKey
    val id: Int = 1,
    val isDarkTheme: Boolean
)