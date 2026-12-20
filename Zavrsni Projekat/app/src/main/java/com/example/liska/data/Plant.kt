package com.example.liska.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Locale

@Entity(tableName = "plants")
data class Plant(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: Int,
    val heightCm: Int,
    val priceRsd: Int,
    val stock: Int,
    val description: String
) {
    fun priceLabel(): String = String.format(Locale.GERMANY, "%,d RSD", priceRsd)
}
