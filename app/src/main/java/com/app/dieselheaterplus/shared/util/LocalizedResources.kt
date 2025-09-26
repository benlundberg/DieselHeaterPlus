package com.app.dieselheaterplus.shared.util

import android.app.Application
import android.content.res.Resources
import androidx.annotation.StringRes

object LocalizedResources {

    @Volatile
    private var res: Resources? = null

    @Synchronized
    @JvmStatic
    fun init(application: Application) {
        if (res == null) {
            res = application.resources
        }
    }

    fun @receiver:StringRes Int.localized(): String {
        return res?.getString(this) ?: ""
    }
}