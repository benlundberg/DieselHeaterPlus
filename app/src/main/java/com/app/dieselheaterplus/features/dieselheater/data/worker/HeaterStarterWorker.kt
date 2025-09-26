package com.app.dieselheaterplus.features.dieselheater.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.StartHeaterUseCase
import com.app.dieselheaterplus.features.settings.domain.SettingsRepository
import com.app.dieselheaterplus.shared.domain.service.NotificationService
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class HeaterStarterWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val startHeaterUseCase: StartHeaterUseCase,
    private val settingsRepository: SettingsRepository,
    private val notificationService: NotificationService
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        try {
            val info = startHeaterUseCase()

            // Send notification as well
            val settings = settingsRepository.getSettings()
            if (settings?.isNotificationEnabled == true) {
                val res = notificationService.sendNotification(
                    title = "Heater started",
                    message = "Heater started at ${info?.time}"
                )

                if (!res) return Result.failure()
            }

            // If the heater started successfully
            return Result.success()

        } catch (e: Exception) {
            // If something went wrong, you can return a failure or a retry
            return Result.failure()
        }
    }
}