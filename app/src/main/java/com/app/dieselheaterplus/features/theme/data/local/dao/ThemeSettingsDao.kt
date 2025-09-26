package com.app.dieselheaterplus.features.theme.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.dieselheaterplus.features.theme.data.local.entities.ThemeSettingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ThemeSettingsDao {

    @Query("SELECT * FROM theme_settings")
    fun getThemeSettings(): Flow<List<ThemeSettingsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertThemeSettings(themeSettings: ThemeSettingsEntity)
}