package com.example.prueba_movil.ui.venta

<<<<<<< HEAD
import android.R
=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VentaFormScreen(
    viewModel: VentaViewModel,
    onVentaGuardada: () -> Unit,
    onVolver: () -> Unit,
    onEscanearQr: () -> Unit = {}
) {
    val uiState = viewModel.uiState

<<<<<<< HEAD
    // Variables para controlar el menú desplegable del convenio
    var expanded by remember { mutableStateOf(false) }
    val opcionesConvenio = listOf("SALUD", "AUTOMOTRIZ", "VETERINARIA")

=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    // Recurso Nativo: Selector de imágenes de la galería
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        viewModel.onRespaldoUriChanged(uri?.toString())
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Nueva Venta") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
<<<<<<< HEAD

            // Campo Categoría / Convenio (Menú Desplegable)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = uiState.categoria,
                    onValueChange = {}, // Vacío porque el usuario selecciona de la lista, no escribe
                    readOnly = true,
                    label = { Text("Categoría / Convenio") },
                    leadingIcon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                    isError = uiState.categoriaError != null,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    opcionesConvenio.forEach { opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                // Guarda la opción siempre en MAYÚSCULAS
                                viewModel.onCategoriaChanged(opcion.uppercase())
                                expanded = false
                            }
                        )
                    }
                }
            }
            uiState.categoriaError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            // Campo Cliente (Descargado de MockAPI o Escrito a Mano)
            var expandedClientes by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = expandedClientes,
                onExpandedChange = { expandedClientes = !expandedClientes }
            ) {
                OutlinedTextField(
                    value = uiState.cliente,
                    onValueChange = { viewModel.onClienteChanged(it.uppercase()) },
                    readOnly = false, // Permite escribir libremente
                    label = { Text("Nombre del Cliente") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    trailingIcon = {
                        if (viewModel.cargandoClientes) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                        } else {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedClientes)
                        }
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedClientes,
                    onDismissRequest = { expandedClientes = false },
                    modifier = Modifier.heightIn(max = 250.dp) // NUEVO: Limita la altura y permite scroll
                ) {
                    if (viewModel.listaClientes.isEmpty() && !viewModel.cargandoClientes) {
                        DropdownMenuItem(
                            text = { Text("No hay clientes disponibles") },
                            onClick = { expandedClientes = false }
                        )
                    } else {
                        viewModel.listaClientes.forEach { cliente ->
                            DropdownMenuItem(
                                text = { Text("${cliente.nombre} (RUT: ${cliente.rut})") },
                                onClick = {
                                    viewModel.onClienteChanged(cliente.nombre.uppercase())
                                    expandedClientes = false
                                }
                            )
                        }
                    }
                }
            }
=======
            // Campo Tipo de Servicio / Producto
            OutlinedTextField(
                value = uiState.tipoServicio,
                onValueChange = { viewModel.onTipoServicioChanged(it) },
                label = { Text("Tipo de Servicio / Producto") },
                leadingIcon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                isError = uiState.tipoServicioError != null,
                modifier = Modifier.fillMaxWidth()
            )
            uiState.tipoServicioError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            // Campo Cliente
            OutlinedTextField(
                value = uiState.cliente,
                onValueChange = { viewModel.onClienteChanged(it) },
                label = { Text("Nombre del Cliente") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23

            // Campo Monto
            OutlinedTextField(
                value = uiState.monto,
                onValueChange = { viewModel.onMontoChanged(it) },
                label = { Text("Monto ($)") },
                leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = uiState.montoError != null,
                modifier = Modifier.fillMaxWidth()
            )
            uiState.montoError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

<<<<<<< HEAD
            //campo pin
            OutlinedTextField(
                value =  uiState.pin,
                onValueChange = {viewModel.onPinChange( it)},
                label = {Text("Pin")},
                leadingIcon = {Icon(Icons.Default.Check, contentDescription = null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = uiState.pinError !=null,
                modifier = Modifier.fillMaxWidth()
            )
            uiState.pinError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }


            // Campo Código de Autorización
            OutlinedTextField(
                value = uiState.codigoAutorizacion,
                onValueChange = { viewModel.onCodigoAutorizacionChanged(it.uppercase()) }, // Fuerza a mayúsculas
=======
            // Campo Código de Autorización
            OutlinedTextField(
                value = uiState.codigoAutorizacion,
                onValueChange = { viewModel.onCodigoAutorizacionChanged(it) },
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
                label = { Text("Código de Autorización") },
                leadingIcon = { Icon(Icons.Default.Check, contentDescription = null) },
                isError = uiState.codigoError != null,
                modifier = Modifier.fillMaxWidth()
            )
            uiState.codigoError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            // Campo Observaciones
            OutlinedTextField(
                value = uiState.observaciones,
                onValueChange = { viewModel.onObservacionesChanged(it) },
                label = { Text("Observaciones") },
                leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            // Recurso Nativo: Escaneo de Código QR
            OutlinedButton(
                onClick = onEscanearQr,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Escanear Comprobante QR")
            }

            // Recurso Nativo: Adjuntar comprobante / foto
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Comprobante de Venta (Foto)", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))

                    uiState.respaldoUri?.let { uriString ->
                        Image(
                            painter = rememberAsyncImagePainter(uriString),
                            contentDescription = "Comprobante",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Button(onClick = { imagePickerLauncher.launch("image/*") }) {
                        Icon(Icons.Default.Image, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (uiState.respaldoUri == null) "Seleccionar Foto" else "Cambiar Foto")
                    }
                }
<<<<<<< HEAD

=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botón de Guardar
            Button(
                onClick = {
                    viewModel.guardarVenta(onSuccess = onVentaGuardada)
                },
                enabled = !uiState.guardando,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                if (uiState.guardando) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Guardar Venta", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}