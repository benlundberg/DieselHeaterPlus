package com.app.dieselheaterplus.shared.domain.service

interface NotificationService {
    fun sendNotification(title: String, message: String): Boolean
}