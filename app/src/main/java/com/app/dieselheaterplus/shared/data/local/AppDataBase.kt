package com.app.dieselheaterplus.shared.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.app.dieselheaterplus.features.dieselheater.data.local.dao.DieselHeaterDao
import com.app.dieselheaterplus.features.dieselheater.data.local.dao.DieselHeaterInfoDao
import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterEntity
import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterInfoEntity
import com.app.dieselheaterplus.features.dieselheater.status.data.local.dao.StatusDao
import com.app.dieselheaterplus.features.dieselheater.status.data.local.entities.StatusEntity
import com.app.dieselheaterplus.features.settings.data.local.dao.AppSettingsDao
import com.app.dieselheaterplus.features.settings.data.local.model.AppSettingsEntity
import com.app.dieselheaterplus.features.theme.data.local.dao.ThemeSettingsDao
import com.app.dieselheaterplus.features.theme.data.local.entities.ThemeSettingsEntity

@Database(
    entities = [
        DieselHeaterEntity::class,
        StatusEntity::class,
        DieselHeaterInfoEntity::class,
        ThemeSettingsEntity::class,
        AppSettingsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun dieselHeaterDao(): DieselHeaterDao
    abstract fun statusDao(): StatusDao
    abstract fun dieselHeaterInfoDao(): DieselHeaterInfoDao
    abstract fun themeSettingsDao(): ThemeSettingsDao
    abstract fun appSettingsDao(): AppSettingsDao

    companion object {
        @Volatile
        private var Instance: AppDataBase? = null

        fun getDatabase(context: Context): AppDataBase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDataBase::class.java, "diesel_heater_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}