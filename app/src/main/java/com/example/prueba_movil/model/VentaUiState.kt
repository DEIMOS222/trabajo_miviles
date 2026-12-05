package com.example.prueba_movil.model

data class VentaUiState(
<<<<<<< HEAD
    val categoria: String = "",
=======
    val tipoServicio: String = "",
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    val fechaOperacion: String = "",
    val cliente: String = "",
    val monto: String = "",
    val codigoAutorizacion: String = "",
    val respaldoUri: String? = null,
    val estado: String = "Borrador",
    val observaciones: String = "",
<<<<<<< HEAD
    val categoriaError: String? = null,
    val montoError: String? = null,
    val codigoError: String? = null,
    val guardando: Boolean = false,
    val guardadoExitosamente: Boolean = false,
    val  pin : String= "",
    val pinError: String? = null
=======
    val tipoServicioError: String? = null,
    val montoError: String? = null,
    val codigoError: String? = null,
    val guardando: Boolean = false,
    val guardadoExitosamente: Boolean = false
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
)