package com.nammahasiru.plantation.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.databinding.ActivityPlantDetailBinding
import com.nammahasiru.plantation.utils.DateUtil
import kotlinx.coroutines.launch

class PlantDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlantDetailBinding
    private var plantId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityPlantDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        plantId = intent.getIntExtra("plantId", -1)
        
        if (plantId != -1) {
            loadPlantDetails()
        } else {
            finish()
        }
    }

    private fun loadPlantDetails() {
        lifecycleScope.launch {
            PlantationApplication.database.plantDao().getPlantById(plantId).collect { plant ->
                if (plant != null) {
                    with(binding) {
                        tvSpeciesName.text = plant.speciesName
                        tvLocation.text = "Location: ${plant.latitude}, ${plant.longitude}"
                        tvSoilType.text = "Soil: ${plant.soilType}"
                        tvStatus.text = "Status: ${plant.status}"
                        tvDateAdded.text = "Planted: ${DateUtil.formatDate(plant.dateAdded)}"
                        tvDaysSincePlanted.text = "Days since planted: ${DateUtil.getDaysSincePlanted(plant.dateAdded)}"
                        tvNotes.text = plant.notes
                        
                        btnUpdateStatus.setOnClickListener {
                            startActivity(android.content.Intent(this@PlantDetailActivity, UpdateStatusActivity::class.java).apply {
                                putExtra("plantId", plantId)
                            })
                        }
                    }
                }
            }
        }
    }
}
