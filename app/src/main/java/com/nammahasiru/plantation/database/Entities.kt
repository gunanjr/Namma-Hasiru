package com.nammahasiru.plantation.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val speciesName: String,
    val dateAdded: Long,
    val latitude: Double,
    val longitude: Double,
    val soilType: String,
    val notes: String = "",
    val plantedBy: String = "",
    val photoPath: String? = null,
    val status: String = "Healthy", // Healthy, Growing, Struggling, Dead
    val healthScore: Int = 100,
    var isSyncedToCloud: Boolean = false
) : Serializable

@Entity(tableName = "status_updates")
data class StatusUpdateEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val plantId: Int,
    val updateDate: Long,
    val status: String,
    val height: Float = 0f,
    val notes: String = "",
    val photoPath: String? = null,
    val healthScore: Int = 100
)

@Entity(tableName = "species_guide")
data class SpeciesGuideEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val commonName: String,
    val scientificName: String,
    val description: String,
    val bestSoilType: String,
    val waterRequirement: String,
    val sunlight: String,
    val growthRate: String,
    val successRate: Float = 0f,
    val imageResId: Int = 0
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val plantId: Int,
    val plantSpecies: String,
    val notificationType: String, // "90day_reminder", "watering_reminder", etc.
    val createdDate: Long,
    val isDismissed: Boolean = false
)
