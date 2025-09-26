package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.shared.domain.manager.ScheduleManager
import javax.inject.Inject

class RemoveTimerUseCase @Inject constructor(
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val scheduleManager: ScheduleManager
) {
    suspend operator fun invoke() {
        val timers = dieselHeaterInfoRepository.getDieselHeaterInfo().filter { it.type == DieselHeaterInfoType.TIMER }

        timers.forEach {
            scheduleManager.cancelHeaterStart(it.id.toInt())
            dieselHeaterInfoRepository.deleteDieselHeaterInfo(it.id)
        }
    }
}