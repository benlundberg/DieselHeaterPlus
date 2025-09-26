package com.app.dieselheaterplus.features.dieselheater.status.di

import com.app.dieselheaterplus.features.dieselheater.status.data.source.StatusRepositoryImpl
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class StatusSourceModule {

    @Binds
    abstract fun bindStatusRepository(impl: StatusRepositoryImpl): StatusRepository
}