package com.nammahasiru.plantation.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PlantEntity::class,
        StatusUpdateEntity::class,
        SpeciesGuideEntity::class,
        NotificationEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class PlantationDatabase : RoomDatabase() {
    abstract fun plantDao(): PlantDao
    abstract fun statusUpdateDao(): StatusUpdateDao
    abstract fun speciesGuideDao(): SpeciesGuideDao
    abstract fun notificationDao(): NotificationDao

    companion object {
        @Volatile
        private var INSTANCE: PlantationDatabase? = null

        fun getDatabase(context: Context): PlantationDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PlantationDatabase::class.java,
                    "plantation_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
