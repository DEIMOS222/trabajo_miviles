package com.example.prueba_movil.data.local

import androidx.room.Dao
<<<<<<< HEAD
import androidx.room.Delete
=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VentaDao {
    @Query("SELECT * FROM tabla_ventas")
    fun obtenerTodasLasVentas(): Flow<List<VentaEntity>>

<<<<<<< HEAD
    @Query("SELECT * FROM tabla_ventas WHERE estado = 'Pendiente'")
    fun obtenerVentasPendientes(): Flow<List<VentaEntity>>

=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVenta(venta: VentaEntity)

    @Update
    suspend fun actualizarVenta(venta: VentaEntity)
<<<<<<< HEAD

    // ¡NUEVO! Función para que el supervisor elimine la venta por completo
    @Delete
    suspend fun eliminarVenta(venta: VentaEntity)
=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
}