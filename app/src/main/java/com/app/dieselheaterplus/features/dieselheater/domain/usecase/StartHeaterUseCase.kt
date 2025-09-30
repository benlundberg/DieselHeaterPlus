package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.data.service.SmsService
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.shared.data.ktx.convertTimestampToDateTime
import javax.inject.Inject

class StartHeaterUseCase @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository,
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val smsService: SmsService,
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke(): DieselHeaterInfoItem? {
        // Get current time
        val timestamp = System.currentTimeMillis()
        val startDate = timestamp.convertTimestampToDateTime()
        val time = startDate.first
        val date = startDate.second

        val infoItem = DieselHeaterInfoItem(
            id = 0,
            type = DieselHeaterInfoType.START_REQUEST,
            time = time,
            date = date,
            timestamp = timestamp
        )

        // Save start time in database
        dieselHeaterInfoRepository.saveDieselHeaterInfo(infoItem)

        // Check if sms is disabled
        val settings = settingsRepository.getSettings()
        if (settings?.isSmsEnabled != true) return infoItem

        // Get heater and send command START
        val heater = dieselHeaterRepository.getDieselHeater()
        val phoneNumber = heater?.fullPhoneNumber ?: return null
        smsService.sendCommand(phoneNumber, SmsService.START)
        return infoItem
    }
}