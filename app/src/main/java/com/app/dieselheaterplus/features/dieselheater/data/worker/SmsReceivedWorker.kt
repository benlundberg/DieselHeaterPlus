package com.app.dieselheaterplus.features.dieselheater.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import com.app.dieselheaterplus.features.dieselheater.ui.receiver.SmsReceiver
import com.app.dieselheaterplus.shared.data.ktx.convertTimestampToDateTime
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SmsReceivedWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val heaterRepository: DieselHeaterRepository,
    private val statusRepository: StatusRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        try {
            val sender = inputData.getString(SmsReceiver.KEY_SENDER)
            val messageBody = inputData.getString(SmsReceiver.KEY_MESSAGE)
            val timestamp = inputData.getLong(SmsReceiver.KEY_TIMESTAMP, 0L)

            val heater = heaterRepository.getDieselHeater()
            if (heater?.phoneNumber.isNullOrEmpty()) {
                return Result.failure()
            }

            if (sender != heater.phoneNumber) {
                return Result.failure()
            }

            val timeAndDate = timestamp.convertTimestampToDateTime()
            val time = timeAndDate.first
            val date = timeAndDate.second

            statusRepository.saveStatus(
                StatusItem(
                    id = 0,
                    time = time,
                    date = date,
                    message = messageBody ?: ""
                )
            )

            return Result.success()
        } catch (e: Exception) {
            return Result.failure()
        }
    }
}