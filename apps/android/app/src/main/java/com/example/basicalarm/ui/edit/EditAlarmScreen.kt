package com.example.basicalarm.ui.edit

import android.media.MediaPlayer
import android.media.RingtoneManager
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.basicalarm.data.Alarm
import com.example.basicalarm.data.AlarmSound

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
    var soundId by remember { mutableStateOf(alarm?.soundId ?: AlarmSound.DEFAULT.id) }
    var showSoundPicker by remember { mutableStateOf(false) }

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
                                soundId = soundId,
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

            // Alarm Sound Selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showSoundPicker = true }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.MusicNote,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Alarm Sound",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = AlarmSound.getById(soundId).name,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = "Select sound",
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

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

    // Sound Picker Dialog
    if (showSoundPicker) {
        SoundPickerDialog(
            selectedSoundId = soundId,
            onSoundSelected = { selectedId ->
                soundId = selectedId
                showSoundPicker = false
            },
            onDismiss = { showSoundPicker = false }
        )
    }
}

@Composable
fun SoundPickerDialog(
    selectedSoundId: String,
    onSoundSelected: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var playingSound by remember { mutableStateOf<String?>(null) }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    // Cleanup media player when dialog closes
    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
        }
    }

    fun playPreview(sound: AlarmSound) {
        // Stop any playing sound
        mediaPlayer?.release()
        
        if (playingSound == sound.id) {
            playingSound = null
            mediaPlayer = null
            return
        }

        try {
            val uri = AlarmSound.getUri(context, sound)
            mediaPlayer = MediaPlayer().apply {
                setDataSource(context, uri)
                prepare()
                start()
                setOnCompletionListener {
                    playingSound = null
                }
            }
            playingSound = sound.id
        } catch (e: Exception) {
            playingSound = null
        }
    }

    Dialog(onDismissRequest = {
        mediaPlayer?.release()
        onDismiss()
    }) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 500.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column {
                // Header
                Text(
                    text = "Choose Alarm Sound",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )

                HorizontalDivider()

                // Sound List
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(AlarmSound.ALL_SOUNDS) { sound ->
                        val isSelected = sound.id == selectedSoundId
                        val isPlaying = sound.id == playingSound

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSoundSelected(sound.id) }
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surface
                                )
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { onSoundSelected(sound.id) }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = sound.name,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            }

                            // Preview button
                            IconButton(
                                onClick = { playPreview(sound) }
                            ) {
                                Icon(
                                    if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = if (isPlaying) "Stop" else "Preview",
                                    tint = if (isPlaying) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    }
                                )
                            }
                        }
                    }
                }

                HorizontalDivider()

                // Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = {
                        mediaPlayer?.release()
                        onDismiss()
                    }) {
                        Text("Cancel")
                    }
                }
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

