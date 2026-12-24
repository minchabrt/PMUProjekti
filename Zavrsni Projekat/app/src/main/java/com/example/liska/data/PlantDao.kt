package com.example.liska.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface PlantDao {
    @Query("SELECT * FROM plants ORDER BY id DESC")
    fun observeAll(): LiveData<List<Plant>>

    @Query("SELECT * FROM plants WHERE id = :id")
    suspend fun find(id: Long): Plant?

    @Query("SELECT * FROM plants WHERE id = :id")
    fun observePlant(id: Long): LiveData<Plant?>

    @Insert
    suspend fun insert(plant: Plant): Long

    @Update
    suspend fun update(plant: Plant): Int

    @Query("DELETE FROM plants WHERE id = :id")
    suspend fun delete(id: Long): Int
}
