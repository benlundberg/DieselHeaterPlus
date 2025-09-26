package com.app.dieselheaterplus.features.settings.di

import com.app.dieselheaterplus.features.settings.data.source.SettingsRepositoryImpl
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class SettingsSourceModule {

    @Binds
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
}