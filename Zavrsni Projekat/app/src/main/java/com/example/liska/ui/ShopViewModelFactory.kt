package com.example.liska.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.liska.catalog.CatalogViewModel
import com.example.liska.data.PlantRepository
import com.example.liska.details.DetailsViewModel
import com.example.liska.editor.EditorViewModel

class ShopViewModelFactory(
    private val repository: PlantRepository,
    private val plantId: Long = 0
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when (modelClass) {
        CatalogViewModel::class.java -> CatalogViewModel(repository)
        DetailsViewModel::class.java -> DetailsViewModel(repository, plantId)
        EditorViewModel::class.java -> EditorViewModel(repository, plantId)
        else -> throw IllegalArgumentException(modelClass.name)
    } as T
}
