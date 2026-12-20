package com.example.liska

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.liska.data.Plant
import com.example.liska.data.ShopDatabase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DatabaseTest {
    @Test fun crudAndReopen() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val file = "test-${System.nanoTime()}.db"
        var db = ShopDatabase.open(context, file)
        try {
            val plant = Plant(0, "Fikus", 0, 40, 1900, 5, "Opis")
            val id = db.plants().insert(plant)
            assertTrue(id > 6)
            assertEquals(plant.copy(id = id), db.plants().find(id))
            val changed = plant.copy(id = id, stock = 0, priceRsd = 2000)
            assertEquals(1, db.plants().update(changed))
            db.close()
            db = ShopDatabase.open(context, file)
            assertEquals(changed, db.plants().find(id))
            for (key in 1L..id) assertEquals(1, db.plants().delete(key))
            db.close()
            db = ShopDatabase.open(context, file)
            for (key in 1L..id) assertNull(db.plants().find(key))
            assertEquals(0, db.plants().update(changed))
            assertEquals(0, db.plants().delete(id))
        } finally {
            db.close()
            context.deleteDatabase(file)
        }
    }
}
