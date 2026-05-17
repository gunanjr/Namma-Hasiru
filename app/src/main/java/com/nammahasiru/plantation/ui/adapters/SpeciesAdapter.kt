package com.nammahasiru.plantation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammahasiru.plantation.databinding.ItemSpeciesBinding
import com.nammahasiru.plantation.utils.SpeciesData

class SpeciesAdapter : ListAdapter<SpeciesData.Species, SpeciesAdapter.SpeciesViewHolder>(SpeciesDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SpeciesViewHolder {
        val binding = ItemSpeciesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SpeciesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SpeciesViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SpeciesViewHolder(
        private val binding: ItemSpeciesBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(species: SpeciesData.Species) {
            with(binding) {
                tvSpeciesName.text = species.commonName
                tvScientificName.text = species.scientificName
                tvDescription.text = species.description
                tvBestSoil.text = "Best Soil: ${species.bestSoilType}"
                tvSuccessRate.text = "Success Rate: ${species.successRate.toInt()}%"
                tvWater.text = "Water: ${species.waterRequirement}"
                tvGrowth.text = "Growth: ${species.growthRate}"
                
                val benefitsText = "Benefits: ${species.benefits.joinToString(", ")}"
                tvBenefits.text = benefitsText
            }
        }
    }

    class SpeciesDiffCallback : DiffUtil.ItemCallback<SpeciesData.Species>() {
        override fun areItemsTheSame(oldItem: SpeciesData.Species, newItem: SpeciesData.Species) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: SpeciesData.Species, newItem: SpeciesData.Species) =
            oldItem == newItem
    }
}
