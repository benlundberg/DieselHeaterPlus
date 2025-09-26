package com.app.dieselheaterplus.features.dieselheater.data.service

import android.content.Context
import android.telephony.SmsManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SmsService @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        const val START = "START"
        const val STOP = "STOP"
        const val STATUS = "STATUS"
    }

    fun sendCommand(phoneNumber: String, message: String) {
        return
        val manager = context.getSystemService(SmsManager::class.java)
        manager?.sendTextMessage(phoneNumber, null, message, null, null)
    }
}