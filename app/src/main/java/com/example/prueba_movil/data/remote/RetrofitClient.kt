package com.example.prueba_movil.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // API externa (MockAPI) - tu URL real
    private const val MOCK_API_BASE_URL = "https://6aff7ad77fc363ccff093168.mockapi.io/"

    // Microservicio propio en Spring Boot:
    // 10.0.2.2 apunta al localhost de tu PC cuando usas el Emulador de Android Studio.
    // Si pruebas en celular físico por WiFi, cambia por la IPv4 de tu PC (ej: "http://192.168.1.50:8080/").
    private const val SPRING_BOOT_BASE_URL = "http://10.0.2.2:8080/"

    val apiService: MockApiService by lazy {
        Retrofit.Builder()
            .baseUrl(MOCK_API_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MockApiService::class.java)
    }
//
    val ventaApiService: VentaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(SPRING_BOOT_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VentaApiService::class.java)
    }
}