package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.data.TimeEntry

class TimeTrackerViewModel : ViewModel() {
    private val _timeEntries = mutableStateListOf<TimeEntry>()
    val timeEntries: List<TimeEntry> = _timeEntries

    fun startTimer(taskName: String) {
        // Stop any currently running timer
        val runningEntry = _timeEntries.find { it.isRunning }
        if (runningEntry != null) {
            stopTimer(runningEntry.id)
        }

        val newEntry = TimeEntry(
            taskName = taskName,
            startTime = System.currentTimeMillis(),
            isRunning = true
        )
        _timeEntries.add(0, newEntry)
    }

    fun stopTimer(entryId: String) {
        val index = _timeEntries.indexOfFirst { it.id == entryId }
        if (index != -1) {
            val entry = _timeEntries[index]
            if (entry.isRunning) {
                _timeEntries[index] = entry.copy(
                    endTime = System.currentTimeMillis(),
                    isRunning = false
                )
            }
        }
    }

    fun deleteEntry(entryId: String) {
        _timeEntries.removeIf { it.id == entryId }
    }

    fun getTotalTimeForTask(taskName: String): Long {
        return _timeEntries
            .filter { it.taskName.equals(taskName, ignoreCase = true) && !it.isRunning }
            .sumOf { it.getDurationMillis() }
    }

    fun getUniqueTaskNames(): List<String> {
        return _timeEntries.map { it.taskName }.distinct()
    }
}
