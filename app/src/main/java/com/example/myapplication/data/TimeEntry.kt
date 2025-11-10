package com.example.myapplication.data

import java.util.UUID

data class TimeEntry(
    val id: String = UUID.randomUUID().toString(),
    val taskName: String,
    val startTime: Long,
    val endTime: Long? = null,
    val isRunning: Boolean = false
) {
    fun getDurationMillis(): Long {
        return if (isRunning) {
            System.currentTimeMillis() - startTime
        } else {
            (endTime ?: startTime) - startTime
        }
    }

    fun getDurationFormatted(): String {
        val durationMillis = getDurationMillis()
        val seconds = (durationMillis / 1000) % 60
        val minutes = (durationMillis / (1000 * 60)) % 60
        val hours = (durationMillis / (1000 * 60 * 60))

        return String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }
}
