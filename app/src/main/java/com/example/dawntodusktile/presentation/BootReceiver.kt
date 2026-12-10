package com.example.dawntodusktile.presentation

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == Intent.ACTION_MY_PACKAGE_REPLACED
        ) {
            Log.d(TAG, "Boot or package replaced received. Scheduling periodic background refresh.")
            SolarDataUtils.schedulePeriodicRefresh(context)
        }
    }

    companion object {
        private const val TAG = "DawnDuskBootReceiver"
    }
}
