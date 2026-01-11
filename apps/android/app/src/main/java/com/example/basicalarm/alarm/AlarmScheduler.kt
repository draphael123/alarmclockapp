package com.example.basicalarm.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import com.example.basicalarm.data.Alarm
import java.util.Calendar

object AlarmScheduler {
    private const val TAG = "AlarmScheduler"

    /**
     * Schedule an alarm using AlarmManager.
     * Uses setExactAndAllowWhileIdle for reliable alarm firing.
     */
    fun schedule(context: Context, alarm: Alarm) {
        if (!alarm.enabled) {
            Log.d(TAG, "Alarm ${alarm.id} is disabled, not scheduling")
            return
        }

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        
        // Check if we can schedule exact alarms (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                Log.w(TAG, "Cannot schedule exact alarms - permission not granted")
                return
            }
        }

        val triggerTime = calculateNextTriggerTime(alarm)
        val pendingIntent = createPendingIntent(context, alarm)

        try {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerTime,
                pendingIntent
            )
            Log.d(TAG, "Scheduled alarm ${alarm.id} for ${formatTime(triggerTime)}")
        } catch (e: SecurityException) {
            Log.e(TAG, "SecurityException scheduling alarm: ${e.message}")
        }
    }

    /**
     * Cancel a scheduled alarm.
     */
    fun cancel(context: Context, alarm: Alarm) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pendingIntent = createPendingIntent(context, alarm)
        alarmManager.cancel(pendingIntent)
        Log.d(TAG, "Cancelled alarm ${alarm.id}")
    }

    /**
     * Cancel alarm by ID only (when we don't have full alarm object).
     */
    fun cancelById(context: Context, alarmId: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = "com.example.basicalarm.ALARM_TRIGGER"
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            alarmId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
        Log.d(TAG, "Cancelled alarm by ID: $alarmId")
    }

    /**
     * Calculate the next trigger time for an alarm.
     * Handles both one-time and repeating alarms.
     */
    fun calculateNextTriggerTime(alarm: Alarm): Long {
        val now = Calendar.getInstance()
        val alarmTime = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, alarm.hour)
            set(Calendar.MINUTE, alarm.minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        if (alarm.isRepeating()) {
            // Find the next enabled day
            return findNextRepeatDay(now, alarmTime, alarm.repeatDays)
        } else {
            // One-time alarm: if time has passed today, schedule for tomorrow
            if (alarmTime.timeInMillis <= now.timeInMillis) {
                alarmTime.add(Calendar.DAY_OF_YEAR, 1)
            }
            return alarmTime.timeInMillis
        }
    }

    /**
     * Find the next occurrence of a repeating alarm.
     */
    private fun findNextRepeatDay(now: Calendar, alarmTime: Calendar, repeatDays: Int): Long {
        val currentDayOfWeek = now.get(Calendar.DAY_OF_WEEK) // 1 = Sunday, 7 = Saturday
        val currentBitIndex = currentDayOfWeek - 1

        // Check if alarm can fire today
        val canFireToday = (repeatDays and (1 shl currentBitIndex)) != 0
        if (canFireToday && alarmTime.timeInMillis > now.timeInMillis) {
            return alarmTime.timeInMillis
        }

        // Find the next day when alarm should fire
        for (daysAhead in 1..7) {
            val futureDayIndex = (currentBitIndex + daysAhead) % 7
            if ((repeatDays and (1 shl futureDayIndex)) != 0) {
                alarmTime.add(Calendar.DAY_OF_YEAR, daysAhead)
                return alarmTime.timeInMillis
            }
        }

        // Fallback (shouldn't happen if repeatDays > 0)
        alarmTime.add(Calendar.DAY_OF_YEAR, 1)
        return alarmTime.timeInMillis
    }

    /**
     * Create PendingIntent for alarm.
     */
    private fun createPendingIntent(context: Context, alarm: Alarm): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = "com.example.basicalarm.ALARM_TRIGGER"
            putExtra(AlarmReceiver.EXTRA_ALARM_ID, alarm.id)
            putExtra(AlarmReceiver.EXTRA_ALARM_LABEL, alarm.label)
            putExtra(AlarmReceiver.EXTRA_ALARM_VIBRATE, alarm.vibrate)
            putExtra(AlarmReceiver.EXTRA_ALARM_SNOOZE, alarm.snoozeEnabled)
            putExtra(AlarmReceiver.EXTRA_ALARM_SOUND_ID, alarm.soundId)
        }
        return PendingIntent.getBroadcast(
            context,
            alarm.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    /**
     * Get the next alarm time from a list of alarms.
     * Returns null if no alarms are enabled.
     */
    fun getNextAlarmTime(alarms: List<Alarm>): Long? {
        val enabledAlarms = alarms.filter { it.enabled }
        if (enabledAlarms.isEmpty()) return null

        return enabledAlarms.minOfOrNull { calculateNextTriggerTime(it) }
    }

    /**
     * Format timestamp for logging.
     */
    private fun formatTime(timeInMillis: Long): String {
        val cal = Calendar.getInstance().apply { timeInMillis = timeInMillis }
        return String.format(
            "%02d:%02d on %d/%d",
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }
}

