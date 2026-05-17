package com.nammahasiru.plantation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammahasiru.plantation.database.PlantEntity
import com.nammahasiru.plantation.databinding.ItemPlantBinding
import com.nammahasiru.plantation.utils.DateUtil

class PlantAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<PlantEntity, PlantAdapter.PlantViewHolder>(PlantDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantViewHolder {
        val binding = ItemPlantBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PlantViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: PlantViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PlantViewHolder(
        private val binding: ItemPlantBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(plant: PlantEntity) {
            with(binding) {
                tvSpeciesName.text = plant.speciesName
                tvStatus.text = plant.status
                tvDateAdded.text = DateUtil.formatDate(plant.dateAdded)
                tvDaysSincePlanted.text = "${DateUtil.getDaysSincePlanted(plant.dateAdded)} days"
                
                val statusColor = when (plant.status) {
                    "Healthy" -> binding.root.context.getColor(android.R.color.holo_green_light)
                    "Growing" -> binding.root.context.getColor(android.R.color.holo_green_light)
                    "Struggling" -> binding.root.context.getColor(android.R.color.holo_orange_light)
                    "Dead" -> binding.root.context.getColor(android.R.color.holo_red_light)
                    else -> binding.root.context.getColor(android.R.color.darker_gray)
                }
                tvStatus.setTextColor(statusColor)
                
                root.setOnClickListener {
                    onItemClick(plant.id)
                }
            }
        }
    }

    class PlantDiffCallback : DiffUtil.ItemCallback<PlantEntity>() {
        override fun areItemsTheSame(oldItem: PlantEntity, newItem: PlantEntity) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PlantEntity, newItem: PlantEntity) =
            oldItem == newItem
    }
}
