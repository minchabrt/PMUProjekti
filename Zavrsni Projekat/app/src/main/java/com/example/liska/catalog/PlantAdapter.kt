package com.example.liska.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.liska.data.Plant
import com.example.liska.databinding.ItemPlantBinding
import com.example.liska.ui.showPlant

class PlantAdapter(private val open: (Long) -> Unit) :
    ListAdapter<Plant, PlantAdapter.Holder>(object : DiffUtil.ItemCallback<Plant>() {
        override fun areItemsTheSame(oldItem: Plant, newItem: Plant) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Plant, newItem: Plant) =
            oldItem.name == newItem.name && oldItem.category == newItem.category
    }) {
    class Holder(val binding: ItemPlantBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemPlantBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)
        with(holder.binding) {
            plant = item
            illustration.showPlant(item.category)
            root.setOnClickListener { open(item.id) }
            executePendingBindings()
        }
    }
}
