package com.nammahasiru.plantation.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.database.PlantEntity
import com.nammahasiru.plantation.databinding.ActivityAddPlantBinding
import com.nammahasiru.plantation.utils.DateUtil
import com.nammahasiru.plantation.utils.LocationUtil
import com.nammahasiru.plantation.utils.SpeciesData
import com.nammahasiru.plantation.utils.WorkManagerUtil
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddPlantActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPlantBinding
    private var photoPath: String? = null
    private var currentLatitude: Double? = null
    private var currentLongitude: Double? = null
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            takePhoto()
        } else {
            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
            getCurrentLocation()
        } else {
            Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private val cameraResultLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            binding.ivPlantPhoto.setImageURI(Uri.parse(photoPath))
            Toast.makeText(this, "Photo captured", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Failed to capture photo", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityAddPlantBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        
        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        supportActionBar?.title = "Add New Plant"
        
        // Setup species spinner
        val speciesList = SpeciesData.getAllSpecies().map { it.commonName }
        val adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            speciesList
        )
        binding.spinnerSpecies.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnTakePhoto.setOnClickListener {
            requestCameraPermission()
        }

        binding.btnGetLocation.setOnClickListener {
            requestLocationPermission()
        }

        binding.btnSave.setOnClickListener {
            savePlant()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun requestCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                takePhoto()
            }
            else -> {
                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun takePhoto() {
        val photoFile = File.createTempFile(
            "plant_${System.currentTimeMillis()}",
            ".jpg",
            cacheDir
        )
        photoPath = photoFile.absolutePath
        
        val photoUri = FileProvider.getUriForFile(
            this,
            "${packageName}.fileprovider",
            photoFile
        )
        
        cameraResultLauncher.launch(photoUri)
    }

    private fun requestLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                getCurrentLocation()
            }
            else -> {
                locationPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    private fun getCurrentLocation() {
        lifecycleScope.launch {
            val location = LocationUtil.getCurrentLocation(this@AddPlantActivity)
            if (location != null) {
                currentLatitude = location.latitude
                currentLongitude = location.longitude
                binding.tvLocationStatus.text = 
                    "📍 Location: ${String.format("%.4f, %.4f", currentLatitude, currentLongitude)}"
                Toast.makeText(this@AddPlantActivity, "Location captured", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this@AddPlantActivity, "Failed to get location", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun savePlant() {
        val speciesName = binding.spinnerSpecies.selectedItem.toString()
        val soilType = binding.etSoilType.text.toString().ifEmpty { "Unknown" }
        val notes = binding.etNotes.text.toString()
        
        if (currentLatitude == null || currentLongitude == null) {
            Toast.makeText(this, "Please capture location first", Toast.LENGTH_SHORT).show()
            return
        }

        val plant = PlantEntity(
            speciesName = speciesName,
            dateAdded = DateUtil.getCurrentTimestamp(),
            latitude = currentLatitude!!,
            longitude = currentLongitude!!,
            soilType = soilType,
            notes = notes,
            photoPath = photoPath,
            status = "Growing"
        )

        lifecycleScope.launch {
            val plantId = PlantationApplication.database.plantDao().insertPlant(plant).toInt()
            
            // Schedule 90-day reminder
            WorkManagerUtil.scheduleReminderForPlant(this@AddPlantActivity, plantId, speciesName)
            
            Toast.makeText(this@AddPlantActivity, "Plant added successfully!", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        }
    }
}
