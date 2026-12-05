package com.example.prueba_movil.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface VentaApiService {
    @GET("api/ventas")
    suspend fun obtenerVentas(): List<VentaDto>

    @POST("api/ventas")
    suspend fun crearVenta(@Body venta: VentaDto): VentaDto

    @PUT("api/ventas/{id}")
    suspend fun actualizarVenta(@Path("id") id: Long, @Body venta: VentaDto): VentaDto

    @PATCH("api/ventas/{id}/estado")
    suspend fun cambiarEstado(@Path("id") id: Long, @Body body: Map<String, String>): VentaDto

    @DELETE("api/ventas/{id}")
    suspend fun eliminarVenta(@Path("id") id: Long): Response<Unit>
}