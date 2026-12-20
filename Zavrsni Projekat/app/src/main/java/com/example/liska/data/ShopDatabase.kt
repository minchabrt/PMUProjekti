package com.example.liska.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Plant::class], version = 1)
abstract class ShopDatabase : RoomDatabase() {
    abstract fun plants(): PlantDao

    companion object {
        fun open(context: Context, file: String = "liska.db"): ShopDatabase =
            Room.databaseBuilder(context.applicationContext, ShopDatabase::class.java, file)
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        // Samo pri kreiranju baze. Obrisane biljke se ne vraćaju.
                        val examples = listOf(
                            Plant(0, "Zamija", 0, 45, 2100, 6, "Podnosi i manje svetla."),
                            Plant(0, "Eheverija", 1, 12, 650, 0, "Zaliti tek kada se zemlja osuši."),
                            Plant(0, "Orhideja", 2, 40, 1890, 4, "Voli indirektnu svetlost."),
                            Plant(0, "Sanseverija", 3, 55, 1450, 9, "Uspravni listovi. Zalivati štedljivo."),
                            Plant(0, "Aloja", 1, 25, 890, 12, "Odgovara joj svetlo mesto."),
                            Plant(0, "Monstera", 0, 60, 2490, 5, "Voli vlažan vazduh i polusenku.")
                        )
                        for (p in examples) {
                            db.execSQL(
                                "INSERT INTO plants (name,category,heightCm,priceRsd,stock,description) VALUES (?,?,?,?,?,?)",
                                arrayOf<Any>(p.name, p.category, p.heightCm, p.priceRsd, p.stock, p.description)
                            )
                        }
                    }
                }).build()
    }
}
