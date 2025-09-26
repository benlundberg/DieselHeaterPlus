package com.app.dieselheaterplus.shared.data.ktx

import android.os.Build
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

fun Long.convertTimestampToDateTime(): Pair<String, String> {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        // 1. Convert the timestamp to an Instant
        val instant = Instant.ofEpochMilli(this)

        // 2. Convert the Instant to LocalDateTime using the system's default time zone
        val localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault())

        // 3. Define formatters for time and date
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

        // 4. Format the LocalDateTime object
        val time = localDateTime.format(timeFormatter)
        val date = localDateTime.format(dateFormatter)

        return Pair(time, date)
    } else {
        val date = Date(this)

        val timeFormatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        val time = timeFormatter.format(date)
        val dateString = dateFormatter.format(date)

        return Pair(time, dateString)
    }
}
