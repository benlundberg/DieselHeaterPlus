package com.app.dieselheaterplus.shared.di

import com.app.dieselheaterplus.shared.data.manager.ScheduleManagerImpl
import com.app.dieselheaterplus.shared.data.service.NotificationServiceImpl
import com.app.dieselheaterplus.shared.data.source.CountryRepositoryImpl
import com.app.dieselheaterplus.shared.data.validator.PhoneNumberValidatorImpl
import com.app.dieselheaterplus.shared.domain.CountryRepository
import com.app.dieselheaterplus.shared.domain.manager.ScheduleManager
import com.app.dieselheaterplus.shared.domain.service.NotificationService
import com.app.dieselheaterplus.shared.domain.validator.PhoneNumberValidator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class AppSourceModule {

    @Binds
    abstract fun bindScheduleManager(impl: ScheduleManagerImpl): ScheduleManager

    @Binds
    abstract fun bindCountryRepository(impl: CountryRepositoryImpl): CountryRepository

    @Binds
    abstract fun bindPhoneNumberValidator(impl: PhoneNumberValidatorImpl): PhoneNumberValidator

    @Binds
    abstract fun bindNotificationService(impl: NotificationServiceImpl): NotificationService
}