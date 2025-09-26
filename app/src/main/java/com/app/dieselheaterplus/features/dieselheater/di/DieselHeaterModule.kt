package com.app.dieselheaterplus.features.dieselheater.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [
        DieselHeaterSourceModule::class
    ]
)
@InstallIn(SingletonComponent::class)
class DieselHeaterModule