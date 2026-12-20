package com.example.liska

import android.app.Application
import com.example.liska.data.PlantRepository
import com.example.liska.data.ShopDatabase

class LiskaApp : Application() {
    val repository by lazy { PlantRepository(ShopDatabase.open(this).plants()) }
}
