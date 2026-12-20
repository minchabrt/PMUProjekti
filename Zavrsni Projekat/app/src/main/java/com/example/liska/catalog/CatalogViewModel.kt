package com.example.liska.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.liska.data.Plant
import com.example.liska.data.PlantRepository

class CatalogViewModel(repository: PlantRepository) : ViewModel() {
    val query = MutableLiveData("")
    private val source = repository.plants
    val items: LiveData<List<Plant>> = MediatorLiveData<List<Plant>>().apply {
        fun filter() {
            val all = source.value ?: return
            val text = query.value.orEmpty().trim()
            value = all.filter { it.name.contains(text, ignoreCase = true) }
        }
        addSource(source) { filter() }
        addSource(query) { filter() }
    }
}
