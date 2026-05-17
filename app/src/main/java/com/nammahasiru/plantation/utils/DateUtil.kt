package com.nammahasiru.plantation.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtil {
    
    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val dateTimeFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

    fun getCurrentTimestamp(): Long = System.currentTimeMillis()

    fun formatDate(timestamp: Long): String {
        return dateFormat.format(Date(timestamp))
    }

    fun formatDateTime(timestamp: Long): String {
        return dateTimeFormat.format(Date(timestamp))
    }

    fun formatTime(timestamp: Long): String {
        return timeFormat.format(Date(timestamp))
    }

    fun getDaysSincePlanted(plantedDate: Long): Int {
        val currentTime = System.currentTimeMillis()
        val diffInMillis = currentTime - plantedDate
        return (diffInMillis / (1000 * 60 * 60 * 24)).toInt()
    }

    fun isNotificationDue(plantedDate: Long, dayThreshold: Int = 90): Boolean {
        return getDaysSincePlanted(plantedDate) >= dayThreshold
    }

    fun getNextReminderDate(plantedDate: Long, dayThreshold: Int = 90): Long {
        return plantedDate + (dayThreshold * 24 * 60 * 60 * 1000L)
    }

    fun getDaysUntilReminder(plantedDate: Long, dayThreshold: Int = 90): Int {
        val daysElapsed = getDaysSincePlanted(plantedDate)
        return maxOf(0, dayThreshold - daysElapsed)
    }

    fun getRelativeTime(timestamp: Long): String {
        val currentTime = System.currentTimeMillis()
        val diffInMillis = currentTime - timestamp
        
        return when {
            diffInMillis < 60000 -> "Just now"
            diffInMillis < 3600000 -> "${diffInMillis / 60000} minutes ago"
            diffInMillis < 86400000 -> "${diffInMillis / 3600000} hours ago"
            diffInMillis < 604800000 -> "${diffInMillis / 86400000} days ago"
            else -> formatDate(timestamp)
        }
    }
}
