package com.nammahasiru.plantation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.databinding.FragmentSpeciesGuideBinding
import com.nammahasiru.plantation.ui.adapters.SpeciesAdapter
import com.nammahasiru.plantation.utils.SpeciesData
import kotlinx.coroutines.launch

class SpeciesGuideFragment : Fragment() {

    private lateinit var binding: FragmentSpeciesGuideBinding
    private lateinit var speciesAdapter: SpeciesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSpeciesGuideBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        loadData()
    }

    private fun setupUI() {
        speciesAdapter = SpeciesAdapter()

        binding.rvSpecies.apply {
            adapter = speciesAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun loadData() {
        val topSpecies = SpeciesData.getTopSpeciesBySuccessRate(8)
        speciesAdapter.submitList(topSpecies)
    }
}
