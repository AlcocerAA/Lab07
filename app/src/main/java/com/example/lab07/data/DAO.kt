package com.example.lab07.data

import androidx.room.*

@Dao
interface OrdenTrabajoDao {
    @Query("SELECT * FROM OrdenTrabajo")
    suspend fun getAll(): List<OrdenTrabajo>

    @Query("SELECT * FROM OrdenTrabajo WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): OrdenTrabajo?

    @Insert
    suspend fun insert(orden: OrdenTrabajo): Long

    @Update
    suspend fun update(orden: OrdenTrabajo): Int

    @Delete
    suspend fun delete(orden: OrdenTrabajo): Int

    @Query("DELETE FROM OrdenTrabajo WHERE id = :id")
    suspend fun deleteById(id: Int): Int
}
