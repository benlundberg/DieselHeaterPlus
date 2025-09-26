package com.app.dieselheaterplus.features.theme.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [
        ThemeSourceModule::class
    ]
)
@InstallIn(SingletonComponent::class)
class ThemeModule