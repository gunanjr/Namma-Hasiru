package com.nammahasiru.plantation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.nammahasiru.plantation.PlantationApplication
import com.nammahasiru.plantation.databinding.FragmentMapBinding
import kotlinx.coroutines.launch

class MapFragment : Fragment() {

    private lateinit var binding: FragmentMapBinding
    private var googleMap: GoogleMap? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val mapFragment = childFragmentManager.findFragmentById(binding.map.id) as SupportMapFragment
        mapFragment.getMapAsync { map ->
            googleMap = map
            loadPlantMarkers()
        }
    }

    private fun loadPlantMarkers() {
        lifecycleScope.launch {
            PlantationApplication.database.plantDao().getAllPlants().collect { plants ->
                googleMap?.clear()
                
                var lastLat: Double? = null
                var lastLng: Double? = null

                plants.forEach { plant ->
                    val location = LatLng(plant.latitude, plant.longitude)
                    lastLat = plant.latitude
                    lastLng = plant.longitude

                    val markerOptions = MarkerOptions()
                        .position(location)
                        .title(plant.speciesName)
                        .snippet("Status: ${plant.status}")

                    googleMap?.addMarker(markerOptions)
                }

                if (lastLat != null && lastLng != null) {
                    googleMap?.moveCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(lastLat!!, lastLng!!),
                            12f
                        )
                    )
                }
            }
        }
    }
}
