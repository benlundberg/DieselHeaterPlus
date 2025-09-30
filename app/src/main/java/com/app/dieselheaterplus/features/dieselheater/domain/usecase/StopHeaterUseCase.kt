package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.data.service.SmsService
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import javax.inject.Inject

class StopHeaterUseCase @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val smsService: SmsService,
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke() {
        val settings = settingsRepository.getSettings()

        if (settings?.isSmsEnabled != true) {
            // Send command to start the heater
            dieselHeaterRepository.getDieselHeater()?.fullPhoneNumber?.let { phoneNumber ->
                smsService.sendCommand(phoneNumber, SmsService.STOP)
            }
        }

        // Remote status info in the database
        dieselHeaterInfoRepository.deleteDieselHeaterInfo(listOf(DieselHeaterInfoType.STARTED, DieselHeaterInfoType.START_REQUEST))
    }
}