package com.app.dieselheaterplus.features.settings.data.service

import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import com.app.dieselheaterplus.features.settings.domain.model.AppVersionInfoItem
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AppVersionService @Inject constructor(@ApplicationContext private val context: Context) {

    fun getAppVersion(): AppVersionInfoItem? {
        return try {
            val packageManager = context.packageManager
            val packageName = context.packageName
            val packageInfo: PackageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION") // Suppress deprecation for older SDKs
                packageManager.getPackageInfo(packageName, 0)
            }

            val versionName = packageInfo.versionName ?: "N/A"
            val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                packageInfo.longVersionCode
            } else {
                @Suppress("DEPRECATION")
                packageInfo.versionCode.toLong()
            }
            val formatted = "Version $versionName ($versionCode)"

            AppVersionInfoItem(versionName, versionCode, formatted)
        } catch (e: PackageManager.NameNotFoundException) {
            e.printStackTrace()
            // Handle the exception, e.g., return a default or log an error
            null // Or a default AppVersionInfo object
        }
    }
}