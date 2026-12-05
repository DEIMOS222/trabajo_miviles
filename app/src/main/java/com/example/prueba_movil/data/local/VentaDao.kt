package com.example.prueba_movil.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VentaDao {
    @Query("SELECT * FROM tabla_ventas")
    fun obtenerTodasLasVentas(): Flow<List<VentaEntity>>

    @Query("SELECT * FROM tabla_ventas WHERE estado = 'Pendiente'")
    fun obtenerVentasPendientes(): Flow<List<VentaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVenta(venta: VentaEntity)

    @Update
    suspend fun actualizarVenta(venta: VentaEntity)

    // ¡NUEVO! Función para que el supervisor elimine la venta por completo
    @Delete
    suspend fun eliminarVenta(venta: VentaEntity)
}