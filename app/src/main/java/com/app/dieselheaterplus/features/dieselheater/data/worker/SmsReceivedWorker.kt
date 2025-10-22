package com.app.dieselheaterplus.features.dieselheater.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import com.app.dieselheaterplus.features.dieselheater.ui.receiver.SmsReceiver
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.shared.data.ktx.convertTimestampToDateTime
import com.app.dieselheaterplus.shared.domain.service.NotificationService
import com.app.dieselheaterplus.shared.util.LocalizedResources.localized
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SmsReceivedWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val heaterRepository: DieselHeaterRepository,
    private val statusRepository: StatusRepository,
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val settingsRepository: SettingsRepository,
    private val notificationService: NotificationService
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        try {
            // Get message data
            val sender = inputData.getString(SmsReceiver.KEY_SENDER)
            val messageBody = inputData.getString(SmsReceiver.KEY_MESSAGE)
            val timestamp = inputData.getLong(SmsReceiver.KEY_TIMESTAMP, 0L)

            // Get and verify heaters phone number
            val heater = heaterRepository.getDieselHeater()
            if (heater?.phoneNumber.isNullOrEmpty() || sender.isNullOrEmpty()) {
                return Result.failure()
            }

            // Return if heater is not the sender
            val normalizedSender = normalizeNumber(sender)
            val normalizedHeater = normalizeNumber(heater.phoneNumber)

            if (normalizedSender != normalizedHeater) {
                return Result.failure()
            }

            // Get time and date
            val timeAndDate = timestamp.convertTimestampToDateTime()
            val time = timeAndDate.first
            val date = timeAndDate.second

            // Save the status
            statusRepository.saveStatus(
                StatusItem(
                    id = 0,
                    time = time,
                    date = date,
                    message = messageBody ?: ""
                )
            )

            if (messageBody?.uppercase()?.contains("START") == true) {
                // If heater is sending start, we delete all start requests
                dieselHeaterInfoRepository.deleteDieselHeaterInfo(
                    listOf(
                        DieselHeaterInfoType.START_REQUEST
                    )
                )

                // Save start time in database
                val infoItem = saveDieselHeaterInfo(
                    type = DieselHeaterInfoType.STARTED,
                    timestamp = timestamp,
                    time = time,
                    date = date
                )

                // Send notification as well
                val settings = settingsRepository.getSettings()
                if (settings?.isNotificationEnabled == true) {
                    notificationService.sendNotification(
                        title = R.string.notification_heater_started_title.localized(),
                        message = R.string.notification_heater_started_msg.localized() + infoItem.time
                    )
                }
            } else if (messageBody?.uppercase()?.contains("STOP") == true) {
                // If heater is stopped we delete all started items
                dieselHeaterInfoRepository.deleteDieselHeaterInfo(
                    listOf(
                        DieselHeaterInfoType.STARTED,
                        DieselHeaterInfoType.START_REQUEST
                    )
                )
            }

            return Result.success()
        } catch (_: Exception) {
            return Result.failure()
        }
    }

    private suspend fun saveDieselHeaterInfo(
        type: DieselHeaterInfoType,
        timestamp: Long,
        time: String,
        date: String
    ): DieselHeaterInfoItem {
        val infoItem = DieselHeaterInfoItem(
            id = 0,
            type = type,
            time = time,
            date = date,
            timestamp = timestamp
        )

        // Save start time in database
        dieselHeaterInfoRepository.saveDieselHeaterInfo(infoItem)

        return infoItem
    }

    private fun normalizeNumber(number: String): String {
        return number
            .replace("\\s".toRegex(), "")  // remove spaces
            .replace("-", "")              // remove dashes
            .replace("(", "")
            .replace(")", "")
            .replace("^00".toRegex(), "+") // convert 00-prefix to +
    }
}