package com.example.basicalarm.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.basicalarm.BasicAlarmApp
import com.example.basicalarm.alarm.AlarmScheduler
import com.example.basicalarm.data.Alarm
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AlarmViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as BasicAlarmApp).repository

    val alarms: StateFlow<List<Alarm>> = repository.allAlarms
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val nextAlarmText: StateFlow<String?> = alarms.map { alarmList ->
        val nextTime = AlarmScheduler.getNextAlarmTime(alarmList)
        nextTime?.let { formatNextAlarmTime(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _editingAlarm = MutableStateFlow<Alarm?>(null)
    val editingAlarm: StateFlow<Alarm?> = _editingAlarm.asStateFlow()

    fun setEditingAlarm(alarm: Alarm?) {
        _editingAlarm.value = alarm
    }

    fun addAlarm(alarm: Alarm) {
        viewModelScope.launch {
            val id = repository.insert(alarm)
            val savedAlarm = alarm.copy(id = id)
            if (savedAlarm.enabled) {
                AlarmScheduler.schedule(getApplication(), savedAlarm)
            }
        }
    }

    fun updateAlarm(alarm: Alarm) {
        viewModelScope.launch {
            repository.update(alarm)
            // Cancel old schedule and reschedule if enabled
            AlarmScheduler.cancelById(getApplication(), alarm.id)
            if (alarm.enabled) {
                AlarmScheduler.schedule(getApplication(), alarm)
            }
        }
    }

    fun deleteAlarm(alarm: Alarm) {
        viewModelScope.launch {
            AlarmScheduler.cancel(getApplication(), alarm)
            repository.delete(alarm)
        }
    }

    fun toggleAlarmEnabled(alarm: Alarm) {
        viewModelScope.launch {
            val newEnabled = !alarm.enabled
            repository.setEnabled(alarm.id, newEnabled)
            
            if (newEnabled) {
                AlarmScheduler.schedule(getApplication(), alarm.copy(enabled = true))
            } else {
                AlarmScheduler.cancel(getApplication(), alarm)
            }
        }
    }

    suspend fun getAlarmById(id: Long): Alarm? {
        return repository.getAlarmById(id)
    }

    private fun formatNextAlarmTime(timeInMillis: Long): String {
        val now = System.currentTimeMillis()
        val diff = timeInMillis - now

        val calendar = Calendar.getInstance().apply { 
            this.timeInMillis = timeInMillis 
        }
        val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
        val timeStr = timeFormat.format(calendar.time)

        return when {
            diff < 60 * 60 * 1000 -> { // Less than 1 hour
                val minutes = (diff / (60 * 1000)).toInt()
                "in $minutes min ($timeStr)"
            }
            diff < 24 * 60 * 60 * 1000 -> { // Less than 24 hours
                val hours = (diff / (60 * 60 * 1000)).toInt()
                val minutes = ((diff % (60 * 60 * 1000)) / (60 * 1000)).toInt()
                if (minutes > 0) {
                    "in ${hours}h ${minutes}m ($timeStr)"
                } else {
                    "in ${hours}h ($timeStr)"
                }
            }
            else -> {
                val dayFormat = SimpleDateFormat("EEE", Locale.getDefault())
                val dayStr = dayFormat.format(calendar.time)
                "$dayStr $timeStr"
            }
        }
    }
}

