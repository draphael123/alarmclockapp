package com.example.basicalarm.data

import kotlinx.coroutines.flow.Flow

class AlarmRepository(private val alarmDao: AlarmDao) {
    val allAlarms: Flow<List<Alarm>> = alarmDao.getAllAlarms()
    val enabledAlarms: Flow<List<Alarm>> = alarmDao.getEnabledAlarms()

    suspend fun getEnabledAlarmsOnce(): List<Alarm> = alarmDao.getEnabledAlarmsOnce()

    suspend fun getAlarmById(id: Long): Alarm? = alarmDao.getAlarmById(id)

    suspend fun insert(alarm: Alarm): Long = alarmDao.insert(alarm)

    suspend fun update(alarm: Alarm) = alarmDao.update(alarm)

    suspend fun delete(alarm: Alarm) = alarmDao.delete(alarm)

    suspend fun deleteById(id: Long) = alarmDao.deleteById(id)

    suspend fun setEnabled(id: Long, enabled: Boolean) = alarmDao.setEnabled(id, enabled)
}

