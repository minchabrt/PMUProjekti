package com.example.liska.editor

import com.example.liska.data.Plant

data class PlantForm(
    val name: String, val category: Int, val height: String,
    val price: String, val stock: String, val description: String
) {
    enum class Field { NAME, HEIGHT, PRICE, STOCK }

    fun errors(): Set<Field> = buildSet {
        if (name.isBlank()) add(Field.NAME)
        if ((height.toIntOrNull() ?: 0) <= 0) add(Field.HEIGHT)
        if ((price.toIntOrNull() ?: 0) <= 0) add(Field.PRICE)
        if ((stock.toIntOrNull() ?: -1) < 0) add(Field.STOCK)
    }

    fun toPlant(id: Long): Plant {
        require(errors().isEmpty() && category in 0..3)
        return Plant(id, name.trim(), category, height.toInt(), price.toInt(), stock.toInt(), description.trim())
    }
}
