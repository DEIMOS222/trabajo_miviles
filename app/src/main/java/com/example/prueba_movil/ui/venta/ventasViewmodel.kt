<<<<<<< HEAD
    package com.example.prueba_movil.ui.venta

    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.setValue
    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.ViewModelProvider
    import androidx.lifecycle.viewModelScope
    import com.example.prueba_movil.data.local.VentaEntity
    import com.example.prueba_movil.data.remote.ClienteApi
    import com.example.prueba_movil.data.remote.MockApiService
    import com.example.prueba_movil.data.remote.RetrofitClient
    import com.example.prueba_movil.data.repository.VentaRepository
    import com.example.prueba_movil.model.VentaUiState
    import kotlinx.coroutines.flow.SharingStarted
    import kotlinx.coroutines.flow.StateFlow
    import kotlinx.coroutines.flow.stateIn
    import kotlinx.coroutines.launch
    import java.text.SimpleDateFormat
    import java.util.Date
    import java.util.Locale

    class VentaViewModel(
        private val repository: VentaRepository,
        private val mockApiService: MockApiService = RetrofitClient.apiService
    ) : ViewModel() {

        var uiState by mutableStateOf(VentaUiState())
            private set

        var listaClientes by mutableStateOf<List<ClienteApi>>(emptyList())
            private set

        var cargandoClientes by mutableStateOf(false)
            private set

        private var idVentaEnEdicion: Long? = null
        private var estadoVentaEnEdicion: String = "Pendiente"

        val ventas: StateFlow<List<VentaEntity>> = repository.todasLasVentas
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        val ventasPendientes: StateFlow<List<VentaEntity>> = repository.ventasPendientes
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        init {
            descargarClientes()
            sincronizarVentas()
        }

        fun sincronizarVentas() {
            viewModelScope.launch {
                repository.sincronizarVentas()
            }
        }

        fun descargarClientes() {
            viewModelScope.launch {
                cargandoClientes = true
                try {
                    listaClientes = mockApiService.obtenerClientes()
                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    cargandoClientes = false
                }
            }
        }

        fun onCategoriaChanged(valor: String) { uiState = uiState.copy(categoria = valor, categoriaError = null) }
        fun onFechaOperacionChanged(valor: String) { uiState = uiState.copy(fechaOperacion = valor) }
        fun onClienteChanged(valor: String) { uiState = uiState.copy(cliente = valor) }
        fun onMontoChanged(valor: String) { uiState = uiState.copy(monto = valor, montoError = null) }
        fun onCodigoAutorizacionChanged(valor: String) { uiState = uiState.copy(codigoAutorizacion = valor, codigoError = null) }
        fun onRespaldoUriChanged(valor: String?) { uiState = uiState.copy(respaldoUri = valor) }
        fun onObservacionesChanged(valor: String) { uiState = uiState.copy(observaciones = valor) }

        fun onPinChange(valor: String){uiState = uiState.copy(pin = valor , pinError = null)}

        fun cargarVentaParaEdicion(venta: VentaEntity) {
            idVentaEnEdicion = venta.id
            estadoVentaEnEdicion = venta.estado
            uiState = uiState.copy(
                categoria = venta.categoria,
                fechaOperacion = venta.fechaOperacion,
                cliente = venta.cliente,
                monto = venta.monto.toString(),
                codigoAutorizacion = venta.codigoAutorizacion,
                respaldoUri = venta.respaldoUri,
                observaciones = venta.observaciones,
                pin = venta.pin.toString()
            )
        }

        fun limpiarFormulario() {
            idVentaEnEdicion = null
            estadoVentaEnEdicion = "Pendiente"
            uiState = VentaUiState()
        }

        fun guardarVenta(onSuccess: () -> Unit) {
            val categoriaValida = uiState.categoria.isNotBlank()
            val montoDouble = uiState.monto.toDoubleOrNull()
            val montoValido = montoDouble != null && montoDouble > 0.0
            val codigoValido = uiState.codigoAutorizacion.isNotBlank()
            val  pinDouble = uiState.pin.toDoubleOrNull()
            val pinValido = pinDouble != null && pinDouble >4.0

            if (!categoriaValida || !montoValido || !codigoValido || !pinValido) {
                uiState = uiState.copy(
                    categoriaError = if (!categoriaValida) "La categoría es obligatoria" else null,
                    montoError = if (!montoValido) "Ingrese un monto válido mayor a 0" else null,
                    codigoError = if (!codigoValido) "El código de autorización es obligatorio" else null,
                    pinError = if  (!pinValido)"El pin tiene que ser mayor o igual a 5" else null
                )
                return
            }

            viewModelScope.launch {
                uiState = uiState.copy(guardando = true)

                val formatoFecha = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                val fechaRealActual = formatoFecha.format(Date())

                val nuevaVenta = VentaEntity(
                    id = idVentaEnEdicion ?: 0L,
                    categoria = uiState.categoria,
                    fechaOperacion = uiState.fechaOperacion.ifBlank { fechaRealActual },
                    cliente = uiState.cliente.ifBlank { "Cliente Ficticio" },
                    monto = montoDouble ?: 0.0,
                    codigoAutorizacion = uiState.codigoAutorizacion,
                    respaldoUri = uiState.respaldoUri,
                    estado = estadoVentaEnEdicion,
                    observaciones = uiState.observaciones,
                    pin = pinDouble ?: 0.0
                )

                if (idVentaEnEdicion != null) {
                    repository.actualizarVenta(nuevaVenta)
                } else {
                    repository.insertar(nuevaVenta)
                }

                limpiarFormulario()
                onSuccess()
            }
        }

        fun validarVenta(venta: VentaEntity) {
            viewModelScope.launch { repository.cambiarEstado(venta, "Validado") }
        }

        fun rechazarVenta(venta: VentaEntity) {
            viewModelScope.launch { repository.cambiarEstado(venta, "Rechazado") }
        }

        fun eliminarVenta(venta: VentaEntity) {
            viewModelScope.launch { repository.eliminarVenta(venta) }
        }
    }

    class VentaViewModelFactory(
        private val repository: VentaRepository,
        private val mockApiService: MockApiService = RetrofitClient.apiService
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(VentaViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return VentaViewModel(repository, mockApiService) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
=======
package com.example.prueba_movil.ui.venta


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.prueba_movil.data.local.VentaEntity
import com.example.prueba_movil.data.repository.VentaRepository
import com.example.prueba_movil.model.VentaUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VentaViewModel(private val repository: VentaRepository) : ViewModel() {

    // Estado reactivo de la UI para el formulario
    var uiState by mutableStateOf(VentaUiState())
        private set

    // Lista de ventas obtenidas desde Room de forma reactiva (StateFlow)
    val ventas: StateFlow<List<VentaEntity>> = repository.todasLasVentas
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Actualizar campos del formulario dinámicamente
    fun onTipoServicioChanged(valor: String) { uiState = uiState.copy(tipoServicio = valor, tipoServicioError = null) }
    fun onFechaOperacionChanged(valor: String) { uiState = uiState.copy(fechaOperacion = valor) }
    fun onClienteChanged(valor: String) { uiState = uiState.copy(cliente = valor) }
    fun onMontoChanged(valor: String) { uiState = uiState.copy(monto = valor, montoError = null) }
    fun onCodigoAutorizacionChanged(valor: String) { uiState = uiState.copy(codigoAutorizacion = valor, codigoError = null) }
    fun onRespaldoUriChanged(valor: String?) { uiState = uiState.copy(respaldoUri = valor) }
    fun onObservacionesChanged(valor: String) { uiState = uiState.copy(observaciones = valor) }

    // Validación y guardado de la venta cumpliendo las reglas del caso
    fun guardarVenta(onSuccess: () -> Unit) {
        val servicioValido = uiState.tipoServicio.isNotBlank()
        val montoDouble = uiState.monto.toDoubleOrNull()
        val montoValido = montoDouble != null && montoDouble > 0.0
        val codigoValido = uiState.codigoAutorizacion.isNotBlank()

        if (!servicioValido || !montoValido || !codigoValido) {
            uiState = uiState.copy(
                tipoServicioError = if (!servicioValido) "El tipo de servicio es obligatorio" else null,
                montoError = if (!montoValido) "Ingrese un monto válido mayor a 0" else null,
                codigoError = if (!codigoValido) "El código de autorización es obligatorio" else null
            )
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(guardando = true)
            val nuevaVenta = VentaEntity(
                tipoServicio = uiState.tipoServicio,
                fechaOperacion = uiState.fechaOperacion.ifBlank { "Fecha actual" },
                cliente = uiState.cliente.ifBlank { "Cliente Ficticio" },
                monto = montoDouble ?: 0.0,
                codigoAutorizacion = uiState.codigoAutorizacion,
                respaldoUri = uiState.respaldoUri,
                estado = "Borrador",
                observaciones = uiState.observaciones
            )
            repository.insertar(nuevaVenta)
            uiState = VentaUiState() // Reiniciar formulario
            onSuccess()
        }
    }
}

// Factory para instanciar el ViewModel inyectando el Repositorio
class VentaViewModelFactory(private val repository: VentaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VentaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return VentaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
