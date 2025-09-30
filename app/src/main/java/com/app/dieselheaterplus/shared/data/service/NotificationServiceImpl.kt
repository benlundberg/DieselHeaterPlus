package com.app.dieselheaterplus.shared.data.service

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.app.dieselheaterplus.R
import com.app.dieselheaterplus.shared.domain.service.NotificationService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NotificationServiceImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : NotificationService {

    @SuppressLint("MissingPermission")
    override fun sendNotification(title: String, message: String): Boolean {
        if (!hasNotificationPermission()) return false

        val notificationId = 1
        val channel = "heater_channel"

        createNotificationChannels()

        val builder = NotificationCompat.Builder(context, channel)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        with(NotificationManagerCompat.from(context)) {
            notify(notificationId, builder.build())
        }

        return true
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val heaterChannelId = "heater_channel" // Same ID as in your service
            val heaterChannelName = "Heater Alerts" // User-visible name
            val heaterChannelDescription = "Notifications for heater status and timers" // User-visible description
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel =
                NotificationChannel(heaterChannelId, heaterChannelName, importance).apply {
                    description = heaterChannelDescription
                    // You can set other channel properties here, like sound, vibration, etc.
                    // enableLights(true)
                    // lightColor = Color.RED
                    // enableVibration(true)
                }
            // Register the channel with the system
            with(NotificationManagerCompat.from(context)) {
                createNotificationChannel(channel)
            }
        }
    }

    private fun hasNotificationPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            // Permission is granted automatically on older Android versions
            true
        }
    }
}