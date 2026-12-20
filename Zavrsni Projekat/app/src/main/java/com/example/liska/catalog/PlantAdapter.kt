package com.example.liska.catalog

import androidx.core.graphics.toColorInt
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.liska.R
import com.example.liska.data.Plant
import com.example.liska.databinding.ItemPlantBinding

class PlantAdapter(private val open: (Long) -> Unit) :
    ListAdapter<Plant, PlantAdapter.Holder>(object : DiffUtil.ItemCallback<Plant>() {
        override fun areItemsTheSame(oldItem: Plant, newItem: Plant) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Plant, newItem: Plant) = oldItem == newItem
    }) {
    class Holder(val binding: ItemPlantBinding) : RecyclerView.ViewHolder(binding.root)

    private val images = listOf(R.drawable.plant_leaf, R.drawable.plant_aloe,
        R.drawable.plant_flower, R.drawable.plant_sword)
    private val colors = listOf("#E0ECDC", "#F7E6D4", "#F6E0DF", "#E2EBED")

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemPlantBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)
        with(holder.binding) {
            plant = item
            illustration.setImageResource(images[item.category])
            illustration.setBackgroundColor(colors[item.category].toColorInt())
            root.setOnClickListener { open(item.id) }
            executePendingBindings()
        }
    }
}
