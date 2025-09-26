package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import com.app.dieselheaterplus.shared.data.ktx.convertTimestampToDateTime
import com.app.dieselheaterplus.shared.domain.manager.ScheduleManager
import java.util.Calendar
import javax.inject.Inject

class SetTimerUseCase @Inject constructor(
    private val removeTimerUseCase: RemoveTimerUseCase,
    private val dieselHeaterInfoRepository: DieselHeaterInfoRepository,
    private val scheduleManager: ScheduleManager
) {
    suspend operator fun invoke(hour: Int, minute: Int): Boolean {
        // Remove previous heater
        removeTimerUseCase()

        // First we get the exact time where the heater should start
        val calendarToStartHeater = getExactCalendarStartTime(hour, minute)
        val startDate = calendarToStartHeater.timeInMillis.convertTimestampToDateTime()
        val time = startDate.first
        val date = startDate.second

        // Save the start time in the database
        val id = dieselHeaterInfoRepository.saveDieselHeaterInfo(
            DieselHeaterInfoItem(
                id = 0,
                type = DieselHeaterInfoType.TIMER,
                time = time,
                date = date,
                timestamp = calendarToStartHeater.timeInMillis
            )
        )

        // Schedule the heater start
        val isScheduled = try {
            scheduleManager.scheduleHeaterStart(calendarToStartHeater.timeInMillis, id.toInt())
        } catch (e: Exception) {
            // Ignore exception
            false
        }

        if (!isScheduled) {
            // If not scheduled we should delete the start time from the database
            dieselHeaterInfoRepository.deleteDieselHeaterInfo(id)
        }

        return isScheduled
    }

    private fun getExactCalendarStartTime(hour: Int, minute: Int): Calendar {
        // Set up the target time
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
        }

        // Check if the time is in the past, if so, add one day
        if (calendar.timeInMillis <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_YEAR, 1)
        }

        return calendar
    }
}