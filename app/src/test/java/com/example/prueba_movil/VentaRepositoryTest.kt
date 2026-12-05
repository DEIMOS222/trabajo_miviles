package com.example.prueba_movil

import com.example.prueba_movil.data.local.VentaDao
import com.example.prueba_movil.data.local.VentaEntity
import com.example.prueba_movil.data.remote.VentaApiService
import com.example.prueba_movil.data.remote.toDto
import com.example.prueba_movil.data.repository.VentaRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest

class VentaRepositoryTest : StringSpec({

    val fakeVenta1 = VentaEntity(
        id = 1L,
        categoria = "SALUD",
        fechaOperacion = "14/11/2026 10:00",
        cliente = "CLIENTE A",
        monto = 15000.0,
        codigoAutorizacion = "AUTH01",
        estado = "Pendiente",
        observaciones = ""
    )

    val fakeVenta2 = VentaEntity(
        id = 2L,
        categoria = "AUTOMOTRIZ",
        fechaOperacion = "15/11/2026 11:00",
        cliente = "CLIENTE B",
        monto = 30000.0,
        codigoAutorizacion = "AUTH02",
        estado = "Validado",
        observaciones = "Ok"
    )

    "todasLasVentas y ventasPendientes retornan los Flow del DAO" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        every { mockDao.obtenerTodasLasVentas() } returns flowOf(listOf(fakeVenta1, fakeVenta2))
        every { mockDao.obtenerVentasPendientes() } returns flowOf(listOf(fakeVenta1))

        val repository = VentaRepository(ventaDao = mockDao)

        runTest {
            repository.todasLasVentas.first() shouldContainExactly listOf(fakeVenta1, fakeVenta2)
            repository.ventasPendientes.first() shouldContainExactly listOf(fakeVenta1)
        }
    }

    "insertar envía la venta al microservicio y la guarda en Room" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>()
        coEvery { mockApi.crearVenta(any()) } returns fakeVenta1.toDto()

        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.insertar(fakeVenta1)
            coVerify { mockApi.crearVenta(fakeVenta1.toDto()) }
            coVerify { mockDao.insertarVenta(fakeVenta1) }
        }
    }

    "insertar guarda localmente en Room si el microservicio falla" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>()
        coEvery { mockApi.crearVenta(any()) } throws RuntimeException("Sin conexión")

        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.insertar(fakeVenta1)
            coVerify { mockDao.insertarVenta(fakeVenta1) }
        }
    }

    "actualizarVenta actualiza en Room y en el microservicio" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>(relaxed = true)
        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.actualizarVenta(fakeVenta1)
            coVerify { mockDao.actualizarVenta(fakeVenta1) }
            coVerify { mockApi.actualizarVenta(1L, fakeVenta1.toDto()) }
        }
    }

    "cambiarEstado actualiza estado en Room y llama a PATCH en el microservicio" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>(relaxed = true)
        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.cambiarEstado(fakeVenta1, "Validado")
            coVerify { mockDao.actualizarVenta(fakeVenta1.copy(estado = "Validado")) }
            coVerify { mockApi.cambiarEstado(1L, mapOf("estado" to "Validado")) }
        }
    }

    "eliminarVenta borra en Room y en el microservicio" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>(relaxed = true)
        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.eliminarVenta(fakeVenta1)
            coVerify { mockDao.eliminarVenta(fakeVenta1) }
            coVerify { mockApi.eliminarVenta(1L) }
        }
    }

    "sincronizarVentas descarga desde el microservicio e inserta en Room" {
        val mockDao = mockk<VentaDao>(relaxed = true)
        val mockApi = mockk<VentaApiService>()
        coEvery { mockApi.obtenerVentas() } returns listOf(fakeVenta1.toDto(), fakeVenta2.toDto())

        val repository = VentaRepository(ventaDao = mockDao, ventaApiService = mockApi)

        runTest {
            repository.sincronizarVentas()
            coVerify { mockDao.insertarVenta(fakeVenta1) }
            coVerify { mockDao.insertarVenta(fakeVenta2) }
        }
    }
})