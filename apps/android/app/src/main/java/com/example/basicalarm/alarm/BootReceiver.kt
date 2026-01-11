package com.example.basicalarm.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.basicalarm.BasicAlarmApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "BootReceiver"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON") {
            Log.d(TAG, "Boot completed, rescheduling alarms")
            rescheduleAlarms(context)
        }
    }

    private fun rescheduleAlarms(context: Context) {
        val app = context.applicationContext as BasicAlarmApp
        val repository = app.repository

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val enabledAlarms = repository.getEnabledAlarmsOnce()
                Log.d(TAG, "Rescheduling ${enabledAlarms.size} alarms")
                
                enabledAlarms.forEach { alarm ->
                    AlarmScheduler.schedule(context, alarm)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error rescheduling alarms: ${e.message}")
            }
        }
    }
}

