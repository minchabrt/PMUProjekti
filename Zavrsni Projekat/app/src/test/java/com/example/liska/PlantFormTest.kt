package com.example.liska

import com.example.liska.editor.PlantForm
import com.example.liska.editor.PlantForm.Field
import org.junit.Assert.*
import org.junit.Test

class PlantFormTest {
    private val valid = PlantForm("  Fikus  ", 0, "120", "4590", "0", "  Opis  ")

    @Test fun zeroStockAndTrim() {
        val plant = valid.toPlant(17L)
        assertEquals(17L, plant.id)
        assertEquals("Fikus", plant.name)
        assertEquals("Opis", plant.description)
        assertEquals(0, plant.stock)
        assertEquals("4.590 RSD", plant.priceLabel())
    }

    @Test fun emptyFields() {
        assertEquals(Field.entries.toSet(), PlantForm(" ", 0, "", "", "", "").errors())
    }

    @Test fun invalidNumbers() {
        for (text in listOf("-1", "1.2", "x", "2147483648")) {
            assertEquals(setOf(Field.STOCK, Field.HEIGHT, Field.PRICE),
                valid.copy(height = text, stock = text, price = text).errors())
        }
        assertEquals(setOf(Field.HEIGHT, Field.PRICE), valid.copy(height = "0", price = "0").errors())
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidCategory() {
        valid.copy(category = 4).toPlant(0)
    }
}
