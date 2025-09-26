package com.app.dieselheaterplus.features.settings.domain.model

data class AppVersionInfoItem(
    val versionName: String,
    val versionCode: Long, // Use Long for versionCode as it can exceed Int.MAX_VALUE with app bundles
    val formattedVersion: String
)