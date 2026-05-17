package com.nammahasiru.plantation.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.LocationServices
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.database.StatusUpdateEntity
import com.nammahasiru.plantation.databinding.ActivityUpdateStatusBinding
import com.nammahasiru.plantation.utils.DateUtil
import kotlinx.coroutines.launch
import java.io.File

class UpdateStatusActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateStatusBinding
    private var plantId: Int = -1
    private var photoPath: String? = null

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            takePhoto()
        } else {
            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private val cameraResultLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            binding.ivUpdatePhoto.setImageURI(Uri.parse(photoPath))
            Toast.makeText(this, "Photo captured", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityUpdateStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        plantId = intent.getIntExtra("plantId", -1)
        
        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        supportActionBar?.title = "Update Plant Status"
        
        val statusOptions = arrayOf("Healthy", "Growing", "Struggling", "Dead")
        val adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            statusOptions
        )
        binding.spinnerStatus.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnTakePhoto.setOnClickListener {
            requestCameraPermission()
        }

        binding.btnSave.setOnClickListener {
            saveStatusUpdate()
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
            "update_${System.currentTimeMillis()}",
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

    private fun saveStatusUpdate() {
        val status = binding.spinnerStatus.selectedItem.toString()
        val height = binding.etHeight.text.toString().toFloatOrNull() ?: 0f
        val notes = binding.etNotes.text.toString()
        val healthScore = binding.sliderHealth.value.toInt()

        val statusUpdate = StatusUpdateEntity(
            plantId = plantId,
            updateDate = DateUtil.getCurrentTimestamp(),
            status = status,
            height = height,
            notes = notes,
            photoPath = photoPath,
            healthScore = healthScore
        )

        lifecycleScope.launch {
            PlantationApplication.database.statusUpdateDao().insertStatusUpdate(statusUpdate)
            
            // Update plant status
            val plant = PlantationApplication.database.plantDao().getPlantById(plantId).collect { plant ->
                if (plant != null) {
                    val updatedPlant = plant.copy(status = status, healthScore = healthScore)
                    PlantationApplication.database.plantDao().updatePlant(updatedPlant)
                }
            }

            Toast.makeText(this@UpdateStatusActivity, "Status updated successfully!", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        }
    }
}
