package com.example.basicalarm.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Alarm entity stored in Room database.
 * 
 * @param id Unique identifier (auto-generated)
 * @param hour Hour of the alarm (0-23)
 * @param minute Minute of the alarm (0-59)
 * @param label Optional label for the alarm
 * @param enabled Whether the alarm is active
 * @param repeatDays Bitmask for repeat days (bit 0 = Sunday, bit 1 = Monday, etc.)
 * @param vibrate Whether to vibrate when alarm fires
 * @param snoozeEnabled Whether snooze is available
 * @param soundId Identifier for the alarm sound (see AlarmSound)
 * @param createdAt Timestamp when alarm was created
 */
@Entity(tableName = "alarms")
data class Alarm(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val hour: Int,
    val minute: Int,
    val label: String = "",
    val enabled: Boolean = true,
    val repeatDays: Int = 0, // Bitmask: bit 0 = Sun, 1 = Mon, ... 6 = Sat
    val vibrate: Boolean = true,
    val snoozeEnabled: Boolean = true,
    val soundId: String = AlarmSound.DEFAULT.id, // Selected alarm sound
    val createdAt: Long = System.currentTimeMillis()
) {
    /**
     * Returns true if this is a repeating alarm (at least one day selected)
     */
    fun isRepeating(): Boolean = repeatDays != 0

    /**
     * Returns the formatted time string (e.g., "07:30 AM")
     */
    fun getTimeString(): String {
        val hourIn12 = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        val amPm = if (hour < 12) "AM" else "PM"
        return String.format("%d:%02d %s", hourIn12, minute, amPm)
    }

    /**
     * Returns a summary of repeat days (e.g., "Mon, Tue, Wed" or "Every day" or "")
     */
    fun getRepeatDaysSummary(): String {
        if (repeatDays == 0) return ""
        if (repeatDays == 0b1111111) return "Every day"
        if (repeatDays == 0b0111110) return "Weekdays"
        if (repeatDays == 0b1000001) return "Weekends"

        val days = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
        return days.filterIndexed { index, _ -> 
            (repeatDays and (1 shl index)) != 0 
        }.joinToString(", ")
    }

    /**
     * Check if a specific day is selected
     * @param dayOfWeek Calendar day of week (1 = Sunday, 7 = Saturday)
     */
    fun isDayEnabled(dayOfWeek: Int): Boolean {
        val bitIndex = dayOfWeek - 1 // Convert to 0-indexed
        return (repeatDays and (1 shl bitIndex)) != 0
    }

    companion object {
        const val SUNDAY = 0
        const val MONDAY = 1
        const val TUESDAY = 2
        const val WEDNESDAY = 3
        const val THURSDAY = 4
        const val FRIDAY = 5
        const val SATURDAY = 6

        fun dayBit(day: Int): Int = 1 shl day
    }
}

