package com.example.prueba_movil.data.local

import android.health.connect.datatypes.Vo2MaxRecord
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_ventas")
data class VentaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val categoria: String, // Dentista, Automotriz, Veterinaria
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val pin : Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String = "Pendiente", // Estado inicial
    val observaciones: String = ""
)