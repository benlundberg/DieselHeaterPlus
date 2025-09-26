package com.app.dieselheaterplus.features.theme.di

import com.app.dieselheaterplus.features.theme.data.source.ThemeRepositoryImpl
import com.app.dieselheaterplus.features.theme.domain.ThemeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class ThemeSourceModule {

    @Binds
    abstract fun bindThemeRepository(impl: ThemeRepositoryImpl): ThemeRepository
}