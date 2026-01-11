package com.example.basicalarm.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log

class AlarmReceiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "AlarmReceiver"
        const val EXTRA_ALARM_ID = "alarm_id"
        const val EXTRA_ALARM_LABEL = "alarm_label"
        const val EXTRA_ALARM_VIBRATE = "alarm_vibrate"
        const val EXTRA_ALARM_SNOOZE = "alarm_snooze"
        const val EXTRA_ALARM_SOUND_ID = "alarm_sound_id"
    }

    override fun onReceive(context: Context, intent: Intent) {
        Log.d(TAG, "Alarm received: ${intent.action}")

        val alarmId = intent.getLongExtra(EXTRA_ALARM_ID, -1)
        if (alarmId == -1L) {
            Log.e(TAG, "No alarm ID in intent")
            return
        }

        val label = intent.getStringExtra(EXTRA_ALARM_LABEL) ?: ""
        val vibrate = intent.getBooleanExtra(EXTRA_ALARM_VIBRATE, true)
        val snoozeEnabled = intent.getBooleanExtra(EXTRA_ALARM_SNOOZE, true)
        val soundId = intent.getStringExtra(EXTRA_ALARM_SOUND_ID) ?: "default"

        Log.d(TAG, "Firing alarm ID: $alarmId, label: $label, sound: $soundId")

        // Start foreground service to play alarm
        val serviceIntent = Intent(context, AlarmService::class.java).apply {
            action = AlarmService.ACTION_START_ALARM
            putExtra(EXTRA_ALARM_ID, alarmId)
            putExtra(EXTRA_ALARM_LABEL, label)
            putExtra(EXTRA_ALARM_VIBRATE, vibrate)
            putExtra(EXTRA_ALARM_SNOOZE, snoozeEnabled)
            putExtra(EXTRA_ALARM_SOUND_ID, soundId)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(serviceIntent)
        } else {
            context.startService(serviceIntent)
        }
    }
}

