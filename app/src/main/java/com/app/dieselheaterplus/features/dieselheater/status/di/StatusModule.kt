package com.app.dieselheaterplus.features.dieselheater.status.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [
        StatusSourceModule::class
    ]
)
@InstallIn(SingletonComponent::class)
class StatusModule