package com.example.liska.data

class PlantRepository(private val dao: PlantDao) {
    val plants = dao.observeAll()
    fun observePlant(id: Long) = dao.observePlant(id)
    suspend fun find(id: Long) = dao.find(id)

    suspend fun save(plant: Plant) {
        if (plant.id == 0L) dao.insert(plant)
        else check(dao.update(plant) == 1)
    }

    suspend fun delete(id: Long) {
        check(dao.delete(id) == 1)
    }
}
