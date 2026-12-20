package com.example.pristupdomacimaapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class RezultatViewModel(val igra: String, val rezultat: String) : ViewModel()

class RezultatViewModelFactory(
    private val igra: String,
    private val rezultat: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass == RezultatViewModel::class.java)
        @Suppress("UNCHECKED_CAST")
        return RezultatViewModel(igra, rezultat) as T
    }
}
