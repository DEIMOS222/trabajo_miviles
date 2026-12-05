package com.example.prueba_movil.data.remote

import com.example.prueba_movil.data.local.VentaEntity


data class VentaDto(
    val id: Long = 0L,
    val categoria: String,
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String = "Pendiente",
    val observaciones: String = "",
    val pin: Double
)

fun VentaDto.toEntity(): VentaEntity = VentaEntity(
    id = id,
    categoria = categoria,
    fechaOperacion = fechaOperacion,
    cliente = cliente,
    monto = monto,
    codigoAutorizacion = codigoAutorizacion,
    respaldoUri = respaldoUri,
    estado = estado,
    observaciones = observaciones,
    pin = pin
)

fun VentaEntity.toDto(): VentaDto = VentaDto(
    id = id,
    categoria = categoria,
    fechaOperacion = fechaOperacion,
    cliente = cliente,
    monto = monto,
    pin = pin ,
    codigoAutorizacion = codigoAutorizacion,
    respaldoUri = respaldoUri,
    estado = estado,
    observaciones = observaciones
)