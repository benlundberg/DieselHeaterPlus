package com.app.dieselheaterplus.shared.di

import android.content.Context
import com.app.dieselheaterplus.shared.data.local.AppDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module(
    includes = [
        AppSourceModule::class
    ]
)
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext appContext: Context): AppDataBase {
        return AppDataBase.getDatabase(appContext)
    }

    @Provides
    fun provideDieselHeaterDao(appDataBase: AppDataBase) = appDataBase.dieselHeaterDao()

    @Provides
    fun provideStatusDao(appDataBase: AppDataBase) = appDataBase.statusDao()

    @Provides
    fun provideDieselHeaterInfoDao(appDataBase: AppDataBase) = appDataBase.dieselHeaterInfoDao()

    @Provides
    fun provideThemeSettingsDao(appDataBase: AppDataBase) = appDataBase.themeSettingsDao()

    @Provides
    fun provideAppSettingsDao(appDataBase: AppDataBase) = appDataBase.appSettingsDao()
}