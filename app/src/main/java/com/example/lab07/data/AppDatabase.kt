package com.example.lab07.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [User::class, OrdenTrabajo::class],
    version = 2, // 🔹 Subimos la versión de 1 a 2
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun ordenTrabajoDao(): OrdenTrabajoDao
}

fun crearDatabase(context: Context): AppDatabase {
    return Room.databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java,
        "app_db"
    )
        .fallbackToDestructiveMigration() // 🔹 Borra y recrea la DB si cambia el schema
        .build()
}
