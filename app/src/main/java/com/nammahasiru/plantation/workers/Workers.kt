package com.nammahasiru.plantation.workers

import android.content.Context
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.nammahasiru.plantation.R
import com.nammahasiru.plantation.ui.activities.MainActivity

class ReminderWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        return try {
            val plantId = inputData.getInt("plantId", -1)
            val plantSpecies = inputData.getString("plantSpecies") ?: "Your Plant"
            
            if (plantId != -1) {
                sendNotification(plantId, plantSpecies)
                Result.success()
            } else {
                Result.retry()
            }
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun sendNotification(plantId: Int, plantSpecies: String) {
        val context = applicationContext
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("plantId", plantId)
        }
        
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            context, 
            plantId,
            intent, 
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val notification = NotificationCompat.Builder(context, "plantation_channel")
            .setSmallIcon(R.drawable.ic_plant)
            .setContentTitle("Check Your Plant Status!")
            .setContentText("It's been 90 days since you planted $plantSpecies. Update its status.")
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("It's been 90 days since you planted $plantSpecies. How is it doing? Tap to update its status."))
            .build()
        
        notificationManager.notify(plantId, notification)
    }
}

class DailyReportWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        return try {
            val totalPlants = inputData.getInt("totalPlants", 0)
            val healthyPlants = inputData.getInt("healthyPlants", 0)
            
            if (totalPlants > 0) {
                sendDailyReportNotification(totalPlants, healthyPlants)
                Result.success()
            } else {
                Result.success() // No plants to report
            }
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun sendDailyReportNotification(totalPlants: Int, healthyPlants: Int) {
        val context = applicationContext
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            context, 
            1001,
            intent, 
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val survivalRate = if (totalPlants > 0) (healthyPlants * 100) / totalPlants else 0
        
        val notification = NotificationCompat.Builder(context, "plantation_channel")
            .setSmallIcon(R.drawable.ic_plant)
            .setContentTitle("Your Plantation Report")
            .setContentText("Total: $totalPlants | Healthy: $healthyPlants | Survival: $survivalRate%")
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        
        notificationManager.notify(1001, notification)
    }
}
