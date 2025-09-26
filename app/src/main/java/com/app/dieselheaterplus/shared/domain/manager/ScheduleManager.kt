package com.app.dieselheaterplus.shared.domain.manager

interface ScheduleManager {
    fun scheduleHeaterStart(triggerTime: Long, taskId: Int): Boolean
    fun cancelHeaterStart(taskId: Int)
    fun openScheduleExactAlarmSettings()
    fun canScheduleExactAlarms(): Boolean
}