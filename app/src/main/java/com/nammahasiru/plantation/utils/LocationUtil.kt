package com.nammahasiru.plantation.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume

object LocationUtil {

    private var fusedLocationClient: FusedLocationProviderClient? = null

    fun initialize(context: Context) {
        if (fusedLocationClient == null) {
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        }
    }

    suspend fun getCurrentLocation(context: Context): Location? = withContext(Dispatchers.Default) {
        initialize(context)
        
        try {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return@withContext null
            }

            val locationTask: Task<Location> = fusedLocationClient!!.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            )

            return@withContext suspendCancellableCoroutine { continuation ->
                locationTask.addOnSuccessListener { location ->
                    continuation.resume(location)
                }
                locationTask.addOnFailureListener {
                    continuation.resume(null)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun hasLocationPermission(context: Context): Boolean {
        return ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
    }

    fun getLocationPermissions(): Array<String> {
        return arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    }

    fun calculateDistance(
        lat1: Double,
        lon1: Double,
        lat2: Double,
        lon2: Double
    ): Float {
        val results = FloatArray(1)
        Location.distanceBetween(lat1, lon1, lat2, lon2, results)
        return results[0]
    }

    fun getAddressFromCoordinates(context: Context, latitude: Double, longitude: Double): String {
        return try {
            val geocoder = android.location.Geocoder(context)
            val addresses = geocoder.getFromLocation(latitude, longitude, 1)
            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]
                "${address.locality ?: ""}, ${address.adminArea ?: ""}"
            } else {
                "Location ($latitude, $longitude)"
            }
        } catch (e: Exception) {
            "Location ($latitude, $longitude)"
        }
    }
}
