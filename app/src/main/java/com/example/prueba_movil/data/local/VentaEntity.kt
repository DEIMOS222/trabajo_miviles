package com.example.prueba_movil.data.local

<<<<<<< HEAD
import android.health.connect.datatypes.Vo2MaxRecord
=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_ventas")
data class VentaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
<<<<<<< HEAD
    val categoria: String, // Dentista, Automotriz, Veterinaria
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val pin : Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String = "Pendiente", // Estado inicial
=======
    val tipoServicio: String,
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String = "Borrador",
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    val observaciones: String = ""
)