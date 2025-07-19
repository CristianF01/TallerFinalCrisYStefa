package com.example.tallerfinal.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [EntradaDiarioEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun entradaDao(): EntradaDao
}
