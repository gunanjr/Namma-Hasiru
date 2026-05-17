package com.nammahasiru.plantation.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.databinding.FragmentHomeBinding
import com.nammahasiru.plantation.ui.activities.AddPlantActivity
import com.nammahasiru.plantation.ui.adapters.PlantAdapter
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var plantAdapter: PlantAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        loadData()
    }

    private fun setupUI() {
        plantAdapter = PlantAdapter { plantId ->
            // Navigate to plant detail
            val intent = Intent(requireActivity(), com.nammahasiru.plantation.ui.activities.PlantDetailActivity::class.java).apply {
                putExtra("plantId", plantId)
            }
            startActivity(intent)
        }

        binding.rvPlants.apply {
            adapter = plantAdapter
            layoutManager = LinearLayoutManager(context)
        }

        binding.fabAddPlant.setOnClickListener {
            startActivity(Intent(requireActivity(), AddPlantActivity::class.java))
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            PlantationApplication.database.plantDao().getAllPlants().collect { plants ->
                plantAdapter.submitList(plants)
                
                // Update stats
                val totalPlants = plants.size
                val healthyPlants = plants.count { it.status == "Healthy" || it.status == "Growing" }
                val survivalRate = if (totalPlants > 0) (healthyPlants * 100) / totalPlants else 0

                binding.tvTotalPlants.text = totalPlants.toString()
                binding.tvHealthyTrees.text = healthyPlants.toString()
                binding.tvSurvivalRate.text = "$survivalRate%"
            }
        }
    }
}
