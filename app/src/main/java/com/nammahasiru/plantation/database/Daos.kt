package com.nammahasiru.plantation.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantDao {
    @Insert
    suspend fun insertPlant(plant: PlantEntity): Long

    @Update
    suspend fun updatePlant(plant: PlantEntity)

    @Delete
    suspend fun deletePlant(plant: PlantEntity)

    @Query("SELECT * FROM plants WHERE id = :id")
    fun getPlantById(id: Int): Flow<PlantEntity?>

    @Query("SELECT * FROM plants ORDER BY dateAdded DESC")
    fun getAllPlants(): Flow<List<PlantEntity>>

    @Query("SELECT COUNT(*) FROM plants")
    fun getTotalPlantCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM plants WHERE status = 'Healthy' OR status = 'Growing'")
    fun getHealthyPlantCount(): Flow<Int>

    @Query("SELECT * FROM plants WHERE status = :status ORDER BY dateAdded DESC")
    fun getPlantsByStatus(status: String): Flow<List<PlantEntity>>
}

@Dao
interface StatusUpdateDao {
    @Insert
    suspend fun insertStatusUpdate(update: StatusUpdateEntity): Long

    @Update
    suspend fun updateStatusUpdate(update: StatusUpdateEntity)

    @Delete
    suspend fun deleteStatusUpdate(update: StatusUpdateEntity)

    @Query("SELECT * FROM status_updates WHERE plantId = :plantId ORDER BY updateDate DESC")
    fun getUpdatesForPlant(plantId: Int): Flow<List<StatusUpdateEntity>>

    @Query("SELECT * FROM status_updates WHERE plantId = :plantId ORDER BY updateDate DESC LIMIT 1")
    fun getLatestUpdateForPlant(plantId: Int): Flow<StatusUpdateEntity?>

    @Query("SELECT * FROM status_updates ORDER BY updateDate DESC")
    fun getAllStatusUpdates(): Flow<List<StatusUpdateEntity>>
}

@Dao
interface SpeciesGuideDao {
    @Insert
    suspend fun insertSpecies(species: SpeciesGuideEntity): Long

    @Update
    suspend fun updateSpecies(species: SpeciesGuideEntity)

    @Delete
    suspend fun deleteSpecies(species: SpeciesGuideEntity)

    @Query("SELECT * FROM species_guide WHERE id = :id")
    fun getSpeciesById(id: Int): Flow<SpeciesGuideEntity?>

    @Query("SELECT * FROM species_guide ORDER BY successRate DESC")
    fun getAllSpecies(): Flow<List<SpeciesGuideEntity>>

    @Query("SELECT * FROM species_guide WHERE bestSoilType = :soilType ORDER BY successRate DESC")
    fun getSpeciesBySoilType(soilType: String): Flow<List<SpeciesGuideEntity>>
}

@Dao
interface NotificationDao {
    @Insert
    suspend fun insertNotification(notification: NotificationEntity): Long

    @Update
    suspend fun updateNotification(notification: NotificationEntity)

    @Delete
    suspend fun deleteNotification(notification: NotificationEntity)

    @Query("SELECT * FROM notifications WHERE isDismissed = 0 ORDER BY createdDate DESC")
    fun getUnreadNotifications(): Flow<List<NotificationEntity>>

    @Query("SELECT * FROM notifications WHERE plantId = :plantId ORDER BY createdDate DESC")
    fun getNotificationsForPlant(plantId: Int): Flow<List<NotificationEntity>>

    @Query("DELETE FROM notifications WHERE id = :notificationId")
    suspend fun dismissNotification(notificationId: Int)
}
