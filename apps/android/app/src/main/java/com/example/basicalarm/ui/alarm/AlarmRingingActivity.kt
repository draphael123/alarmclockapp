package com.example.basicalarm.ui.alarm

import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basicalarm.alarm.AlarmReceiver
import com.example.basicalarm.alarm.AlarmService
import com.example.basicalarm.ui.theme.BasicAlarmTheme
import java.text.SimpleDateFormat
import java.util.*

class AlarmRingingActivity : ComponentActivity() {
    private var alarmId: Long = -1
    private var alarmLabel: String = ""
    private var snoozeEnabled: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup window flags to show over lock screen
        setupWindow()
        
        // Get alarm info from intent
        alarmId = intent.getLongExtra(AlarmReceiver.EXTRA_ALARM_ID, -1)
        alarmLabel = intent.getStringExtra(AlarmReceiver.EXTRA_ALARM_LABEL) ?: ""
        snoozeEnabled = intent.getBooleanExtra(AlarmReceiver.EXTRA_ALARM_SNOOZE, true)

        setContent {
            BasicAlarmTheme {
                AlarmRingingScreen(
                    label = alarmLabel,
                    snoozeEnabled = snoozeEnabled,
                    onDismiss = { dismissAlarm() },
                    onSnooze = { snoozeAlarm() }
                )
            }
        }
    }

    private fun setupWindow() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
            val keyguardManager = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
            keyguardManager.requestDismissKeyguard(this, null)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD or
                WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }
    }

    private fun dismissAlarm() {
        val serviceIntent = Intent(this, AlarmService::class.java).apply {
            action = AlarmService.ACTION_DISMISS
        }
        startService(serviceIntent)
        finish()
    }

    private fun snoozeAlarm() {
        val serviceIntent = Intent(this, AlarmService::class.java).apply {
            action = AlarmService.ACTION_SNOOZE
        }
        startService(serviceIntent)
        finish()
    }

    override fun onBackPressed() {
        // Prevent back button from dismissing the alarm screen
        // User must use Dismiss or Snooze buttons
    }
}

@Composable
fun AlarmRingingScreen(
    label: String,
    snoozeEnabled: Boolean,
    onDismiss: () -> Unit,
    onSnooze: () -> Unit
) {
    val currentTime by remember {
        mutableStateOf(
            SimpleDateFormat("h:mm", Locale.getDefault()).format(Date())
        )
    }
    val amPm by remember {
        mutableStateOf(
            SimpleDateFormat("a", Locale.getDefault()).format(Date())
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            // Time display
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = currentTime,
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = amPm,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Label
            if (label.isNotEmpty()) {
                Text(
                    text = label,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            } else {
                Text(
                    text = "Alarm",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                if (snoozeEnabled) {
                    OutlinedButton(
                        onClick = onSnooze,
                        modifier = Modifier
                            .height(56.dp)
                            .width(140.dp)
                    ) {
                        Text(
                            text = "Snooze",
                            fontSize = 18.sp
                        )
                    }
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .height(56.dp)
                        .width(140.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        text = "Dismiss",
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

