package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.data.service.SmsService
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import javax.inject.Inject

class ReadHeaterStatusUseCase @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val smsService: SmsService,
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke() {
        val settings = settingsRepository.getSettings()
        if (settings?.isSmsEnabled != true) return

        dieselHeaterRepository.getDieselHeater()?.fullPhoneNumber?.let { phoneNumber ->
            smsService.sendCommand(phoneNumber, SmsService.STATUS)
        }
    }
}