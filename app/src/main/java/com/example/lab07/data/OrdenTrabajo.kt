package com.example.lab07.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class OrdenTrabajo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "cliente") val cliente: String,
    @ColumnInfo(name = "titulo") val titulo: String,
    @ColumnInfo(name = "fechaEntrega") val fechaEntrega: String,
    @ColumnInfo(name = "estado") val estado: String = "Pendiente"
)
