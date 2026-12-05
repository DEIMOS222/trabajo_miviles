package com.example.prueba_movil

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import com.example.prueba_movil.data.remote.MockApiService
import com.example.prueba_movil.data.repository.VentaRepository
import com.example.prueba_movil.ui.venta.VentaFormScreen
import com.example.prueba_movil.ui.venta.VentaViewModel
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import org.junit.Rule
import org.junit.Test

class VentaFormScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    private fun crearViewModel(): VentaViewModel {
        val mockRepo = mockk<VentaRepository>(relaxed = true) {
            every { todasLasVentas } returns flowOf(emptyList())
            every { ventasPendientes } returns flowOf(emptyList())
        }
        val mockApi = mockk<MockApiService> {
            coEvery { obtenerClientes() } returns emptyList()
        }
        return VentaViewModel(mockRepo, mockApi)
    }

    @Test
    fun el_formulario_debe_mostrar_errores_si_se_guarda_vacio() {
        val viewModel = crearViewModel()

        composeRule.setContent {
            VentaFormScreen(
                viewModel = viewModel,
                onVentaGuardada = {},
                onVolver = {},
                onEscanearQr = {}
            )
        }

        composeRule.onNodeWithText("Guardar Venta").performScrollTo().performClick()

        composeRule.onNodeWithText("La categoría es obligatoria").assertIsDisplayed()
        composeRule.onNodeWithText("Ingrese un monto válido mayor a 0").assertIsDisplayed()
        composeRule.onNodeWithText("El código de autorización es obligatorio").assertIsDisplayed()
    }

    @Test
    fun seleccionar_categoria_y_escribir_monto_actualiza_la_pantalla() {
        val viewModel = crearViewModel()

        composeRule.setContent {
            VentaFormScreen(
                viewModel = viewModel,
                onVentaGuardada = {},
                onVolver = {},
                onEscanearQr = {}
            )
        }

        composeRule.onNodeWithText("Categoría / Convenio").performClick()
        composeRule.onNodeWithText("SALUD").performClick()
        composeRule.onNodeWithText("Monto ($)").performTextInput("50000")

        composeRule.onNodeWithText("SALUD").assertIsDisplayed()
        composeRule.onNodeWithText("50000").assertIsDisplayed()
    }
}