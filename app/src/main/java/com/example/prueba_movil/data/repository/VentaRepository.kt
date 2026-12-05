package com.example.prueba_movil.data.repository

<<<<<<< HEAD
import com.example.prueba_movil.data.local.VentaDao
import com.example.prueba_movil.data.local.VentaEntity
import com.example.prueba_movil.data.remote.VentaApiService
import com.example.prueba_movil.data.remote.toDto
import com.example.prueba_movil.data.remote.toEntity
import kotlinx.coroutines.flow.Flow

class VentaRepository(
    private val ventaDao: VentaDao,
    private val ventaApiService: VentaApiService? = null
) {

    val todasLasVentas: Flow<List<VentaEntity>> = ventaDao.obtenerTodasLasVentas()
    val ventasPendientes: Flow<List<VentaEntity>> = ventaDao.obtenerVentasPendientes()

    suspend fun sincronizarVentas() {
        val api = ventaApiService ?: return
        try {
            val ventasRemotas = api.obtenerVentas()
            ventasRemotas.forEach { dto ->
                ventaDao.insertarVenta(dto.toEntity())
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun insertar(venta: VentaEntity) {
        val ventaAGuardar = try {
            ventaApiService?.crearVenta(venta.toDto())?.toEntity() ?: venta
        } catch (e: Exception) {
            e.printStackTrace()
            venta
        }
        ventaDao.insertarVenta(ventaAGuardar)
    }

    suspend fun actualizarVenta(venta: VentaEntity) {
        ventaDao.actualizarVenta(venta)
        try {
            ventaApiService?.actualizarVenta(venta.id, venta.toDto())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun cambiarEstado(venta: VentaEntity, nuevoEstado: String) {
        val ventaActualizada = venta.copy(estado = nuevoEstado)
        ventaDao.actualizarVenta(ventaActualizada)
        try {
            ventaApiService?.cambiarEstado(venta.id, mapOf("estado" to nuevoEstado))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun eliminarVenta(venta: VentaEntity) {
        ventaDao.eliminarVenta(venta)
        try {
            ventaApiService?.eliminarVenta(venta.id)
        } catch (e: Exception) {
            e.printStackTrace()
        }
=======


import com.example.prueba_movil.data.local.VentaDao
import com.example.prueba_movil.data.local.VentaEntity
import kotlinx.coroutines.flow.Flow

class VentaRepository(private val ventaDao: VentaDao) {

    // Obtiene todas las ventas de forma reactiva
    val todasLasVentas: Flow<List<VentaEntity>> = ventaDao.obtenerTodasLasVentas()

    // Inserta una nueva venta en la base de datos local
    suspend fun insertar(venta: VentaEntity) {
        ventaDao.insertarVenta(venta)
    }

    // Actualiza una venta existente
    suspend fun actualizar(venta: VentaEntity) {
        ventaDao.actualizarVenta(venta)
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    }
}