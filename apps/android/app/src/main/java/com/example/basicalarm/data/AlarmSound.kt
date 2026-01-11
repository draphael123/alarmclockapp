package com.example.basicalarm.data

import android.content.Context
import android.media.RingtoneManager
import android.net.Uri

/**
 * Represents an alarm sound that users can select.
 */
data class AlarmSound(
    val id: String,
    val name: String,
    val isSystem: Boolean = false,
    val resourceId: Int? = null // For bundled sounds
) {
    companion object {
        // System default alarm
        val DEFAULT = AlarmSound(
            id = "default",
            name = "Default Alarm",
            isSystem = true
        )

        // Bundled alarm sounds
        val GENTLE_RISE = AlarmSound(
            id = "gentle_rise",
            name = "Gentle Rise"
        )
        
        val MORNING_GLORY = AlarmSound(
            id = "morning_glory",
            name = "Morning Glory"
        )
        
        val CLASSIC_BELL = AlarmSound(
            id = "classic_bell",
            name = "Classic Bell"
        )
        
        val DIGITAL_BEEP = AlarmSound(
            id = "digital_beep",
            name = "Digital Beep"
        )
        
        val NATURE_BIRDS = AlarmSound(
            id = "nature_birds",
            name = "Nature Birds"
        )
        
        val OCEAN_WAVES = AlarmSound(
            id = "ocean_waves",
            name = "Ocean Waves"
        )
        
        val SOFT_CHIMES = AlarmSound(
            id = "soft_chimes",
            name = "Soft Chimes"
        )
        
        val ENERGETIC_BUZZ = AlarmSound(
            id = "energetic_buzz",
            name = "Energetic Buzz"
        )
        
        val PIANO_MELODY = AlarmSound(
            id = "piano_melody",
            name = "Piano Melody"
        )
        
        val ROOSTER_CROW = AlarmSound(
            id = "rooster_crow",
            name = "Rooster Crow"
        )

        // All available sounds
        val ALL_SOUNDS = listOf(
            DEFAULT,
            GENTLE_RISE,
            MORNING_GLORY,
            CLASSIC_BELL,
            DIGITAL_BEEP,
            NATURE_BIRDS,
            OCEAN_WAVES,
            SOFT_CHIMES,
            ENERGETIC_BUZZ,
            PIANO_MELODY,
            ROOSTER_CROW
        )

        /**
         * Get AlarmSound by ID
         */
        fun getById(id: String): AlarmSound {
            return ALL_SOUNDS.find { it.id == id } ?: DEFAULT
        }

        /**
         * Get the URI for a sound to play
         */
        fun getUri(context: Context, sound: AlarmSound): Uri {
            return when (sound.id) {
                "default" -> {
                    RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                        ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                }
                else -> {
                    // For bundled sounds, use raw resources
                    val resourceId = getSoundResourceId(context, sound.id)
                    if (resourceId != 0) {
                        Uri.parse("android.resource://${context.packageName}/$resourceId")
                    } else {
                        // Fallback to default
                        RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                            ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                    }
                }
            }
        }

        /**
         * Get resource ID for bundled sound.
         * Returns 0 if resource doesn't exist.
         */
        fun getSoundResourceId(context: Context, soundId: String): Int {
            val resourceName = soundId.lowercase().replace(" ", "_")
            return try {
                context.resources.getIdentifier(resourceName, "raw", context.packageName)
            } catch (e: Exception) {
                0
            }
        }

        /**
         * Check if a sound resource exists
         */
        fun soundExists(context: Context, soundId: String): Boolean {
            if (soundId == "default") return true
            return getSoundResourceId(context, soundId) != 0
        }
    }
}

