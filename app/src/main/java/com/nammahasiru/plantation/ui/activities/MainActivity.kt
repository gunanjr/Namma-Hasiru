package com.nammahasiru.plantation.ui.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nammahasiru.plantation.R
import com.nammahasiru.plantation.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupNavigation()
        handleIntentData()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager.findFragmentById(binding.navHostFragment.id) as NavHostFragment
        navController = navHostFragment.navController
        
        NavigationUI.setupWithNavController(binding.bottomNavigation, navController)
    }

    private fun handleIntentData() {
        val plantId = intent.getIntExtra("plantId", -1)
        if (plantId != -1) {
            // Navigate to plant detail
            val bundle = Bundle().apply {
                putInt("plantId", plantId)
            }
            navController.navigate(R.id.plantDetailFragment, bundle)
        }
    }
}
