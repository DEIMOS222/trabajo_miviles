package com.example.prueba_movil.ui.navigation

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.prueba_movil.ui.login.LoginScreen
import com.example.prueba_movil.ui.venta.DigitadorScreen
import com.example.prueba_movil.ui.venta.ListaVentasScreen
import com.example.prueba_movil.ui.venta.QrScannerScreen
import com.example.prueba_movil.ui.venta.QrViewModel
import com.example.prueba_movil.ui.venta.VendedorScreen
import com.example.prueba_movil.ui.venta.VentaFormScreen
import com.example.prueba_movil.ui.venta.VentaViewModel
import com.example.prueba_movil.utils.CameraPermissionHelper

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object VendedorDash : Screen("vendedor_dashboard")
    object SupervisorDash : Screen("supervisor_dashboard")
    object DigitadorDash : Screen("digitador_dashboard")
    object Formulario : Screen("formulario_venta")
    object QrScanner : Screen("qr_scanner")
}

@Composable
fun AppNavigation(
    viewModel: VentaViewModel,
    qrViewModel: QrViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLimpiarFormulario = { viewModel.limpiarFormulario() },
                onLoginSuccess = { perfil ->
                    when (perfil.trim()) {
                        "vendedor" -> navController.navigate(Screen.VendedorDash.route)
                        "digitador" -> navController.navigate(Screen.DigitadorDash.route)
                        "supervisor" -> navController.navigate(Screen.SupervisorDash.route)
                        else -> navController.navigate(Screen.VendedorDash.route)
                    }
                }
            )
        }

        composable(Screen.VendedorDash.route) {
            LaunchedEffect(Unit) { viewModel.sincronizarVentas() }
            val ventas by viewModel.ventas.collectAsState()
            VendedorScreen(
                ventas = ventas,
                onNuevaVentaClick = {
                    viewModel.limpiarFormulario()
                    navController.navigate(Screen.Formulario.route)
                },
                onCerrarSesion = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Screen.Formulario.route) {
            VentaFormScreen(
                viewModel = viewModel,
                onVentaGuardada = { navController.popBackStack() },
                onVolver = { navController.popBackStack() },
                onEscanearQr = { navController.navigate(Screen.QrScanner.route) }
            )
        }

        composable(Screen.SupervisorDash.route) {
            LaunchedEffect(Unit) { viewModel.sincronizarVentas() }
            val ventas by viewModel.ventas.collectAsState()
            ListaVentasScreen(
                ventas = ventas,
                onAgregarClick = {
                    viewModel.limpiarFormulario()
                    navController.navigate(Screen.Formulario.route)
                },
                onCerrarSesion = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                },
                onEditarClick = { venta ->
                    viewModel.cargarVentaParaEdicion(venta)
                    navController.navigate(Screen.Formulario.route)
                },
                onEliminarClick = { venta ->
                    viewModel.eliminarVenta(venta)
                }
            )
        }

        composable(Screen.DigitadorDash.route) {
            LaunchedEffect(Unit) { viewModel.sincronizarVentas() }
            DigitadorScreen(
                viewModel = viewModel,
                onCerrarSesion = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Screen.QrScanner.route) {
            val context = LocalContext.current
            var hasPermission by remember { mutableStateOf(CameraPermissionHelper.hasCameraPermission(context)) }

            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                hasPermission = isGranted
            }

            val qrResult by qrViewModel.qrResult.collectAsState()
            LaunchedEffect(qrResult) {
                qrResult?.let { qr ->
                    try {
                        val json = org.json.JSONObject(qr.content)

                        if (json.has("categoria")) viewModel.onCategoriaChanged(json.getString("categoria").uppercase())
                        if (json.has("cliente")) viewModel.onClienteChanged(json.getString("cliente").uppercase())
                        if (json.has("monto")) viewModel.onMontoChanged(json.getString("monto"))
                        if (json.has("codigoAutorizacion")) viewModel.onCodigoAutorizacionChanged(json.getString("codigoAutorizacion").uppercase())
                        if (json.has("observaciones")) viewModel.onObservacionesChanged(json.getString("observaciones"))
                    } catch (e: Exception) {
                        viewModel.onCodigoAutorizacionChanged(qr.content.uppercase())
                    }

                    qrViewModel.clearResult()
                    navController.popBackStack()
                }
            }

            QrScannerScreen(
                hasCameraPermission = hasPermission,
                onRequestPermission = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                onQrDetected = { qrContent ->
                    qrViewModel.onQrDetected(qrContent)
                },
                onVolver = { navController.popBackStack() }
            )
        }
    }
}