package com.forgo7ten.vulnerableapp.utils

import android.content.Context
import android.provider.Settings

object SecurityUtils {
    /**
     * Returns true when USB debugging (ADB) is enabled on the device.
     */
    fun isAdbEnabled(context: Context): Boolean {
        return Settings.Global.getInt(
            context.contentResolver,
            Settings.Global.ADB_ENABLED,
            0
        ) == 1
    }
}
