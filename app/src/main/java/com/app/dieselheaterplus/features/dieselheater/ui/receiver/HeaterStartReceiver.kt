package com.app.dieselheaterplus.features.dieselheater.ui.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.app.dieselheaterplus.features.dieselheater.data.worker.HeaterStarterWorker

class HeaterStartReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        // Ensure context is not null
        context?.let {
            // Enqueue the WorkManager task to start the heater
            val workRequest = OneTimeWorkRequestBuilder<HeaterStarterWorker>().build()
            WorkManager.getInstance(it).enqueue(workRequest)
        }
    }
}