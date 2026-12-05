package com.example.prueba_movil

import com.example.prueba_movil.data.local.VentaEntity
import com.example.prueba_movil.data.remote.ClienteApi
import com.example.prueba_movil.data.remote.MockApiService
import com.example.prueba_movil.data.repository.VentaRepository
import com.example.prueba_movil.ui.venta.VentaViewModel
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class VentaViewModelTest : StringSpec({

    val testDispatcher = UnconfinedTestDispatcher()

    beforeTest { Dispatchers.setMain(testDispatcher) }
    afterTest { Dispatchers.resetMain() }

    fun crearMockRepo(): VentaRepository = mockk(relaxed = true) {
        every { todasLasVentas } returns flowOf(emptyList())
        every { ventasPendientes } returns flowOf(emptyList())
    }

    fun crearMockApi(clientes: List<ClienteApi> = emptyList()): MockApiService = mockk {
        coEvery { obtenerClientes() } returns clientes
    }

    "init descarga clientes desde la API externa" {
        val clientesFake = listOf(ClienteApi("1", "Juan Perez", "12.345.678-9"))
        val viewModel = VentaViewModel(crearMockRepo(), crearMockApi(clientesFake))

        viewModel.listaClientes shouldHaveSize 1
        viewModel.listaClientes.first().nombre shouldBe "Juan Perez"
        viewModel.cargandoClientes shouldBe false
    }

    "guardarVenta genera errores si los campos obligatorios están vacíos" {
        val viewModel = VentaViewModel(crearMockRepo(), crearMockApi())

        viewModel.guardarVenta(onSuccess = {})

        viewModel.uiState.categoriaError.shouldNotBeNull()
        viewModel.uiState.montoError.shouldNotBeNull()
        viewModel.uiState.codigoError.shouldNotBeNull()
        viewModel.uiState.pin.shouldNotBeNull()
    }

    "los setters actualizan el uiState y limpian los errores" {
        val viewModel = VentaViewModel(crearMockRepo(), crearMockApi())
        viewModel.guardarVenta(onSuccess = {})

        viewModel.onCategoriaChanged("SALUD")
        viewModel.onClienteChanged("MARIA LOPEZ")
        viewModel.onMontoChanged("25000")
        viewModel.onCodigoAutorizacionChanged("AUTH999")
        viewModel.onFechaOperacionChanged("25/11/2026 12:00")
        viewModel.onObservacionesChanged("Sin novedades")
        viewModel.onRespaldoUriChanged("content://foto/1")

        viewModel.uiState.categoria shouldBe "SALUD"
        viewModel.uiState.categoriaError shouldBe null
        viewModel.uiState.cliente shouldBe "MARIA LOPEZ"
        viewModel.uiState.monto shouldBe "25000"
        viewModel.uiState.montoError shouldBe null
        viewModel.uiState.codigoAutorizacion shouldBe "AUTH999"
        viewModel.uiState.codigoError shouldBe null
        viewModel.uiState.observaciones shouldBe "Sin novedades"
        viewModel.uiState.respaldoUri shouldBe "content://foto/1"
    }

    "guardarVenta inserta nueva venta y ejecuta onSuccess cuando los datos son válidos" {
        val mockRepo = crearMockRepo()
        val viewModel = VentaViewModel(mockRepo, crearMockApi())
        var exito = false

        viewModel.onCategoriaChanged("VETERINARIA")
        viewModel.onClienteChanged("PEDRO")
        viewModel.onMontoChanged("18000")
        viewModel.onCodigoAutorizacionChanged("COD123")
        viewModel.guardarVenta(onSuccess = { exito = true })

        exito shouldBe true
        coVerify { mockRepo.insertar(match { it.categoria == "VETERINARIA" && it.monto == 18000.0 }) }
    }

    "cargarVentaParaEdicion y guardarVenta actualiza la venta existente" {
        val mockRepo = crearMockRepo()
        val viewModel = VentaViewModel(mockRepo, crearMockApi())
        val ventaExistente = VentaEntity(
            id = 10L,
            categoria = "SALUD",
            fechaOperacion = "20/11/2026 09:00",
            cliente = "ANA",
            monto = 10000.0,
            codigoAutorizacion = "COD10",
            estado = "Pendiente",
            observaciones = "",
        )

        viewModel.cargarVentaParaEdicion(ventaExistente)
        viewModel.onMontoChanged("15000")
        viewModel.guardarVenta(onSuccess = {})

        coVerify { mockRepo.actualizarVenta(match { it.id == 10L && it.monto == 15000.0 }) }
    }

    "validarVenta, rechazarVenta y eliminarVenta llaman al repositorio" {
        val mockRepo = crearMockRepo()
        val viewModel = VentaViewModel(mockRepo, crearMockApi())
        val venta = VentaEntity(
            id = 5L,
            categoria = "AUTOMOTRIZ",
            fechaOperacion = "25/11/2026 10:00",
            cliente = "LUIS",
            monto = 40000.0,
            codigoAutorizacion = "COD5",
            estado = "Pendiente",
            observaciones = ""
        )

        viewModel.validarVenta(venta)
        viewModel.rechazarVenta(venta)
        viewModel.eliminarVenta(venta)

        coVerify { mockRepo.cambiarEstado(venta, "Validado") }
        coVerify { mockRepo.cambiarEstado(venta, "Rechazado") }
        coVerify { mockRepo.eliminarVenta(venta) }
    }
})