package com.example.prueba_movil.data.remote

import retrofit2.http.GET

interface MockApiService {
    @GET("clientes")
    suspend fun obtenerClientes(): List<ClienteApi>
}