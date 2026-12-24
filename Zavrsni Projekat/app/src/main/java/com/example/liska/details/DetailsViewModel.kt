package com.example.liska.details

import androidx.lifecycle.ViewModel
import com.example.liska.data.PlantRepository

class DetailsViewModel(repository: PlantRepository, plantId: Long) : ViewModel() {
    val plant = repository.observePlant(plantId)
}
