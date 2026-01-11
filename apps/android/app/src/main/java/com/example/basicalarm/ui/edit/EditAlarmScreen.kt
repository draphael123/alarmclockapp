package com.example.basicalarm.ui.edit

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basicalarm.data.Alarm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAlarmScreen(
    alarm: Alarm?,
    onSave: (Alarm) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isEditing = alarm != null
    
    var hour by remember { mutableIntStateOf(alarm?.hour ?: 7) }
    var minute by remember { mutableIntStateOf(alarm?.minute ?: 0) }
    var label by remember { mutableStateOf(alarm?.label ?: "") }
    var repeatDays by remember { mutableIntStateOf(alarm?.repeatDays ?: 0) }
    var vibrate by remember { mutableStateOf(alarm?.vibrate ?: true) }
    var snoozeEnabled by remember { mutableStateOf(alarm?.snoozeEnabled ?: true) }

    val timePickerState = rememberTimePickerState(
        initialHour = hour,
        initialMinute = minute,
        is24Hour = false
    )

    // Update hour and minute when time picker changes
    LaunchedEffect(timePickerState.hour, timePickerState.minute) {
        hour = timePickerState.hour
        minute = timePickerState.minute
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Alarm" else "Add Alarm") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val newAlarm = Alarm(
                                id = alarm?.id ?: 0,
                                hour = hour,
                                minute = minute,
                                label = label,
                                enabled = true,
                                repeatDays = repeatDays,
                                vibrate = vibrate,
                                snoozeEnabled = snoozeEnabled,
                                createdAt = alarm?.createdAt ?: System.currentTimeMillis()
                            )
                            onSave(newAlarm)
                        }
                    ) {
                        Icon(Icons.Default.Check, contentDescription = "Save")
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Time Picker
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                TimePicker(
                    state = timePickerState,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            HorizontalDivider()

            // Label
            OutlinedTextField(
                value = label,
                onValueChange = { label = it },
                label = { Text("Label") },
                placeholder = { Text("Alarm") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                singleLine = true
            )

            HorizontalDivider()

            // Repeat Days
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Repeat",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(12.dp))
                DaySelector(
                    selectedDays = repeatDays,
                    onDaysChanged = { repeatDays = it }
                )
            }

            HorizontalDivider()

            // Vibrate toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { vibrate = !vibrate }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Vibrate",
                    style = MaterialTheme.typography.bodyLarge
                )
                Switch(
                    checked = vibrate,
                    onCheckedChange = { vibrate = it }
                )
            }

            HorizontalDivider()

            // Snooze toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { snoozeEnabled = !snoozeEnabled }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Snooze",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = "9 minutes",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }
                Switch(
                    checked = snoozeEnabled,
                    onCheckedChange = { snoozeEnabled = it }
                )
            }
        }
    }
}

@Composable
fun DaySelector(
    selectedDays: Int,
    onDaysChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val days = listOf(
        Pair("S", Alarm.SUNDAY),
        Pair("M", Alarm.MONDAY),
        Pair("T", Alarm.TUESDAY),
        Pair("W", Alarm.WEDNESDAY),
        Pair("T", Alarm.THURSDAY),
        Pair("F", Alarm.FRIDAY),
        Pair("S", Alarm.SATURDAY)
    )

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        days.forEach { (label, dayIndex) ->
            val isSelected = (selectedDays and Alarm.dayBit(dayIndex)) != 0
            
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                    .border(
                        width = 1.dp,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outline
                        },
                        shape = CircleShape
                    )
                    .clickable {
                        val newDays = if (isSelected) {
                            selectedDays and Alarm.dayBit(dayIndex).inv()
                        } else {
                            selectedDays or Alarm.dayBit(dayIndex)
                        }
                        onDaysChanged(newDays)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            }
        }
    }
}

