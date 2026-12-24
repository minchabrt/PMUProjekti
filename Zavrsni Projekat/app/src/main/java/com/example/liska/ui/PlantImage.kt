package com.example.liska.ui

import android.widget.ImageView
import androidx.core.graphics.toColorInt
import com.example.liska.R

private val images = listOf(R.drawable.plant_leaf, R.drawable.plant_aloe,
    R.drawable.plant_flower, R.drawable.plant_sword)
private val colors = listOf("#E0ECDC", "#F7E6D4", "#F6E0DF", "#E2EBED")

fun ImageView.showPlant(category: Int) {
    setImageResource(images[category])
    setBackgroundColor(colors[category].toColorInt())
}
