package com.app.dieselheaterplus.features.dieselheater.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.app.dieselheaterplus.features.dieselheater.domain.usecase.StartHeaterUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class HeaterStarterWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val startHeaterUseCase: StartHeaterUseCase
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        try {
            startHeaterUseCase()
            return Result.success()

        } catch (_: Exception) {
            // If something went wrong, you can return a failure or a retry
            return Result.failure()
        }
    }
}