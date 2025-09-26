package com.app.dieselheaterplus.features.dieselheater.ui.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.app.dieselheaterplus.features.dieselheater.data.worker.SmsReceivedWorker


class SmsReceiver : BroadcastReceiver() {

    companion object {
        const val KEY_SENDER = "sender"
        const val KEY_MESSAGE = "message"
        const val KEY_TIMESTAMP = "timestamp"
    }

    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) {
            return
        }

        val bundle = intent.extras
        if (bundle == null) {
            return
        }

        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION != intent.action) {
            return
        }

        try {
            @Suppress("DEPRECATION") val pdus = bundle.get("pdus") as Array<*>?
            if (pdus != null) {
                val format = bundle.getString("format")
                var sender: String? = null
                var messageBody: String? = null
                var timeStamp: Long = 0

                for (i in pdus.indices) {
                    val smsMessage: SmsMessage = if (format != null) {
                        SmsMessage.createFromPdu(pdus[i] as ByteArray, format)
                    } else {
                        // For older APIs that might not provide format
                        @Suppress("DEPRECATION")
                        SmsMessage.createFromPdu(pdus[i] as ByteArray)
                    }
                    sender = smsMessage.originatingAddress
                    messageBody = smsMessage.messageBody
                    timeStamp = smsMessage.timestampMillis
                }

                if (!sender.isNullOrEmpty()) {
                    val workData = Data.Builder()
                        .putString(KEY_SENDER, sender)
                        .putString(KEY_MESSAGE, messageBody)
                        .putLong(KEY_TIMESTAMP, timeStamp)
                        .build()

                    // Enqueue the WorkManager task to start the heater
                    val workRequest = OneTimeWorkRequestBuilder<SmsReceivedWorker>()
                        .setInputData(workData)
                        .build()

                    WorkManager.getInstance(context).enqueue(workRequest)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}