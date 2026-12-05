package com.example.prueba_movil.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

<<<<<<< HEAD
@Database(entities = [VentaEntity::class], version = 1 + 1, exportSchema = false)
=======
@Database(entities = [VentaEntity::class], version = 1, exportSchema = false)
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
abstract class AppDatabase : RoomDatabase() {
    abstract fun ventaDao(): VentaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDeDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "db_gestion_ventas"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}