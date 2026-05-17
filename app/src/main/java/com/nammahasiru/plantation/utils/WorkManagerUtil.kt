package com.nammahasiru.plantation.utils

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Data
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.nammahasiru.plantation.workers.ReminderWorker
import com.nammahasiru.plantation.workers.DailyReportWorker
import java.util.concurrent.TimeUnit

object WorkManagerUtil {
    
    const val REMINDER_WORK_TAG = "plantation_reminder"
    const val DAILY_REPORT_WORK_TAG = "daily_report"

    fun scheduleReminderForPlant(context: Context, plantId: Int, plantSpecies: String, delayDays: Long = 90) {
        val inputData = Data.Builder()
            .putInt("plantId", plantId)
            .putString("plantSpecies", plantSpecies)
            .build()

        val reminderWork = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayDays, TimeUnit.DAYS)
            .setInputData(inputData)
            .addTag("$REMINDER_WORK_TAG:$plantId")
            .setBackoffPolicy(BackoffPolicy.EXPONENTIAL, 15, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "reminder_$plantId",
            ExistingPeriodicWorkPolicy.KEEP,
            reminderWork
        )
    }

    fun cancelReminderForPlant(context: Context, plantId: Int) {
        WorkManager.getInstance(context).cancelUniqueWork("reminder_$plantId")
    }

    fun scheduleDailyReport(context: Context) {
        val dailyReportWork = PeriodicWorkRequestBuilder<DailyReportWorker>(
            1, TimeUnit.DAYS
        )
            .addTag(DAILY_REPORT_WORK_TAG)
            .setBackoffPolicy(BackoffPolicy.LINEAR, 15, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "daily_report",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyReportWork
        )
    }

    fun cancelDailyReport(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork("daily_report")
    }

    fun getAllWorkInfo(context: Context) {
        WorkManager.getInstance(context).getWorkInfosByTag(REMINDER_WORK_TAG)
    }
}
