package com.app.dieselheaterplus.features.settings.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [
        SettingsSourceModule::class
    ]
)
@InstallIn(SingletonComponent::class)
class SettingsModule