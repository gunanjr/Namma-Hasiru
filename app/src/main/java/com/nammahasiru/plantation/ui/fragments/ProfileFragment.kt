package com.nammahasiru.plantation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.databinding.FragmentProfileBinding
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadProfile()
    }

    private fun loadProfile() {
        lifecycleScope.launch {
            PlantationApplication.database.plantDao().getAllPlants().collect { plants ->
                val totalPlants = plants.size
                val healthyPlants = plants.count { it.status == "Healthy" || it.status == "Growing" }
                val deadPlants = plants.count { it.status == "Dead" }
                val strugglingPlants = plants.count { it.status == "Struggling" }
                val survivalRate = if (totalPlants > 0) (healthyPlants * 100) / totalPlants else 0

                with(binding) {
                    tvTotalPlants.text = totalPlants.toString()
                    tvHealthyPlants.text = healthyPlants.toString()
                    tvDeadPlants.text = deadPlants.toString()
                    tvStrugglingPlants.text = strugglingPlants.toString()
                    tvSurvivalRate.text = "$survivalRate%"
                    
                    tvProfileMessage.text = when {
                        survivalRate >= 90 -> "🌳 Excellent! You're a Green Hero!"
                        survivalRate >= 70 -> "🌱 Great job! Keep up the good work!"
                        survivalRate >= 50 -> "🌿 Good progress! Learn more to improve."
                        else -> "📈 Starting out? Every tree counts!"
                    }
                }
            }
        }
    }
}
