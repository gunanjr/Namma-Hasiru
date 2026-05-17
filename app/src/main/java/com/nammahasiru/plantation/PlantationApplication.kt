package com.nammahasiru.plantation

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.nammahasiru.plantation.database.PlantationDatabase
import com.nammahasiru.plantation.utils.LocationUtil
import com.nammahasiru.plantation.utils.WorkManagerUtil

class PlantationApplication : Application() {

    companion object {
        lateinit var database: PlantationDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()
        
        // Initialize database
        database = PlantationDatabase.getDatabase(this)
        
        // Initialize location services
        LocationUtil.initialize(this)
        
        // Create notification channels
        createNotificationChannels()
        
        // Schedule daily reports
        WorkManagerUtil.scheduleDailyReport(this)
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val plantationChannel = NotificationChannel(
                "plantation_channel",
                "Plantation Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications about plant status updates and reminders"
            }

            val reminderChannel = NotificationChannel(
                "reminder_channel",
                "Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Reminder notifications for plant status checks"
            }

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(plantationChannel)
            notificationManager.createNotificationChannel(reminderChannel)
        }
    }
}
