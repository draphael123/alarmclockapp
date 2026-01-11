package com.example.basicalarm.alarm

import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.IBinder
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.basicalarm.BasicAlarmApp
import com.example.basicalarm.R
import com.example.basicalarm.data.AlarmSound
import com.example.basicalarm.ui.alarm.AlarmRingingActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlarmService : Service() {
    companion object {
        private const val TAG = "AlarmService"
        const val ACTION_START_ALARM = "com.example.basicalarm.START_ALARM"
        const val ACTION_DISMISS = "com.example.basicalarm.DISMISS"
        const val ACTION_SNOOZE = "com.example.basicalarm.SNOOZE"
        const val NOTIFICATION_ID = 1001
        const val SNOOZE_MINUTES = 9
    }

    private var mediaPlayer: MediaPlayer? = null
    private var vibrator: Vibrator? = null
    private var currentAlarmId: Long = -1
    private var currentSnoozeEnabled: Boolean = true
    private var currentSoundId: String = "default"

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "onStartCommand: ${intent?.action}")

        when (intent?.action) {
            ACTION_START_ALARM -> {
                val alarmId = intent.getLongExtra(AlarmReceiver.EXTRA_ALARM_ID, -1)
                val label = intent.getStringExtra(AlarmReceiver.EXTRA_ALARM_LABEL) ?: ""
                val vibrate = intent.getBooleanExtra(AlarmReceiver.EXTRA_ALARM_VIBRATE, true)
                val snoozeEnabled = intent.getBooleanExtra(AlarmReceiver.EXTRA_ALARM_SNOOZE, true)
                val soundId = intent.getStringExtra(AlarmReceiver.EXTRA_ALARM_SOUND_ID) ?: "default"
                
                currentAlarmId = alarmId
                currentSnoozeEnabled = snoozeEnabled
                currentSoundId = soundId
                
                startAlarm(alarmId, label, vibrate, snoozeEnabled, soundId)
            }
            ACTION_DISMISS -> {
                dismissAlarm()
            }
            ACTION_SNOOZE -> {
                snoozeAlarm()
            }
        }

        return START_STICKY
    }

    private fun startAlarm(alarmId: Long, label: String, vibrate: Boolean, snoozeEnabled: Boolean, soundId: String) {
        Log.d(TAG, "Starting alarm: $alarmId with sound: $soundId")

        // Create and show notification first (required for foreground service)
        val notification = createNotification(alarmId, label, snoozeEnabled)
        startForeground(NOTIFICATION_ID, notification)

        // Launch full-screen ringing activity
        val ringingIntent = Intent(this, AlarmRingingActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra(AlarmReceiver.EXTRA_ALARM_ID, alarmId)
            putExtra(AlarmReceiver.EXTRA_ALARM_LABEL, label)
            putExtra(AlarmReceiver.EXTRA_ALARM_SNOOZE, snoozeEnabled)
        }
        startActivity(ringingIntent)

        // Play alarm sound
        playAlarmSound(soundId)

        // Start vibration if enabled
        if (vibrate) {
            startVibration()
        }
    }

    private fun createNotification(alarmId: Long, label: String, snoozeEnabled: Boolean): Notification {
        // Full screen intent
        val fullScreenIntent = Intent(this, AlarmRingingActivity::class.java).apply {
            putExtra(AlarmReceiver.EXTRA_ALARM_ID, alarmId)
            putExtra(AlarmReceiver.EXTRA_ALARM_LABEL, label)
            putExtra(AlarmReceiver.EXTRA_ALARM_SNOOZE, snoozeEnabled)
        }
        val fullScreenPendingIntent = PendingIntent.getActivity(
            this,
            0,
            fullScreenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Dismiss action
        val dismissIntent = Intent(this, AlarmService::class.java).apply {
            action = ACTION_DISMISS
        }
        val dismissPendingIntent = PendingIntent.getService(
            this,
            1,
            dismissIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(this, BasicAlarmApp.ALARM_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(getString(R.string.alarm_firing_title))
            .setContentText(if (label.isNotEmpty()) label else getString(R.string.alarm_firing_text))
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setFullScreenIntent(fullScreenPendingIntent, true)
            .setOngoing(true)
            .setAutoCancel(false)
            .addAction(0, getString(R.string.action_dismiss), dismissPendingIntent)

        // Add snooze action if enabled
        if (snoozeEnabled) {
            val snoozeIntent = Intent(this, AlarmService::class.java).apply {
                action = ACTION_SNOOZE
            }
            val snoozePendingIntent = PendingIntent.getService(
                this,
                2,
                snoozeIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.addAction(0, getString(R.string.action_snooze), snoozePendingIntent)
        }

        return builder.build()
    }

    private fun playAlarmSound(soundId: String) {
        try {
            val sound = AlarmSound.getById(soundId)
            val alarmUri = AlarmSound.getUri(this, sound)

            mediaPlayer = MediaPlayer().apply {
                setDataSource(this@AlarmService, alarmUri)
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ALARM)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                isLooping = true
                prepare()
                start()
            }
            Log.d(TAG, "Alarm sound started: ${sound.name}")
        } catch (e: Exception) {
            Log.e(TAG, "Error playing alarm sound: ${e.message}")
            // Fallback to default system alarm
            try {
                val fallbackUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                    ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                mediaPlayer = MediaPlayer().apply {
                    setDataSource(this@AlarmService, fallbackUri)
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ALARM)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    isLooping = true
                    prepare()
                    start()
                }
                Log.d(TAG, "Fallback alarm sound started")
            } catch (fallbackError: Exception) {
                Log.e(TAG, "Error playing fallback sound: ${fallbackError.message}")
            }
        }
    }

    private fun startVibration() {
        vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        val pattern = longArrayOf(0, 500, 500) // Wait, vibrate, pause pattern
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator?.vibrate(VibrationEffect.createWaveform(pattern, 0))
        } else {
            @Suppress("DEPRECATION")
            vibrator?.vibrate(pattern, 0)
        }
        Log.d(TAG, "Vibration started")
    }

    private fun dismissAlarm() {
        Log.d(TAG, "Dismissing alarm")
        stopAlarmSound()
        stopVibration()
        
        // Handle alarm disable/reschedule
        handleAlarmAfterDismiss()
        
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun snoozeAlarm() {
        Log.d(TAG, "Snoozing alarm for $SNOOZE_MINUTES minutes")
        stopAlarmSound()
        stopVibration()
        
        // Schedule snooze alarm
        scheduleSnooze()
        
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun stopAlarmSound() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        mediaPlayer = null
    }

    private fun stopVibration() {
        vibrator?.cancel()
        vibrator = null
    }

    private fun handleAlarmAfterDismiss() {
        if (currentAlarmId == -1L) return
        
        val app = application as BasicAlarmApp
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val alarm = app.repository.getAlarmById(currentAlarmId)
                if (alarm != null) {
                    if (alarm.isRepeating()) {
                        // Reschedule for next occurrence
                        AlarmScheduler.schedule(this@AlarmService, alarm)
                    } else {
                        // Disable one-time alarm
                        app.repository.setEnabled(currentAlarmId, false)
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error handling alarm after dismiss: ${e.message}")
            }
        }
    }

    private fun scheduleSnooze() {
        if (currentAlarmId == -1L) return
        
        val app = application as BasicAlarmApp
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val alarm = app.repository.getAlarmById(currentAlarmId)
                if (alarm != null) {
                    // Calculate snooze time
                    val snoozeTime = System.currentTimeMillis() + (SNOOZE_MINUTES * 60 * 1000)
                    val calendar = java.util.Calendar.getInstance().apply {
                        timeInMillis = snoozeTime
                    }
                    
                    // Create a temporary snooze alarm
                    val snoozeAlarm = alarm.copy(
                        hour = calendar.get(java.util.Calendar.HOUR_OF_DAY),
                        minute = calendar.get(java.util.Calendar.MINUTE),
                        repeatDays = 0 // One-time snooze
                    )
                    
                    AlarmScheduler.schedule(this@AlarmService, snoozeAlarm)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error scheduling snooze: ${e.message}")
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAlarmSound()
        stopVibration()
    }
}

