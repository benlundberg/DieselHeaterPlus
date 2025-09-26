package com.app.dieselheaterplus.features.dieselheater.di

import com.app.dieselheaterplus.features.dieselheater.data.source.DieselHeaterInfoRepositoryImpl
import com.app.dieselheaterplus.features.dieselheater.data.source.DieselHeaterRepositoryImpl
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class DieselHeaterSourceModule {

    @Binds
    abstract fun bindDieselHeaterRepository(impl: DieselHeaterRepositoryImpl): DieselHeaterRepository

    @Binds
    abstract fun bindDieselHeaterInfoRepository(impl: DieselHeaterInfoRepositoryImpl): DieselHeaterInfoRepository
}