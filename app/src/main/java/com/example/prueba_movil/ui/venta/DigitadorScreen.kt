package com.example.prueba_movil.ui.venta

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.prueba_movil.data.local.VentaEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DigitadorScreen(
    viewModel: VentaViewModel,
    onCerrarSesion: () -> Unit
) {
    val ventasPendientes by viewModel.ventasPendientes.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panel de Revisión - Digitador") },
                actions = {
                    TextButton(onClick = onCerrarSesion) {
                        Text("Salir", color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        if (ventasPendientes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "¡Todo al día!\nNo hay ventas pendientes de validación.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ventasPendientes) { venta ->
                    VentaPendienteCard(
                        venta = venta,
                        onValidar = { viewModel.validarVenta(venta) },
                        onRechazar = { viewModel.rechazarVenta(venta) }
                    )
                }
            }
        }
    }
}

@Composable
fun VentaPendienteCard(
    venta: VentaEntity,
    onValidar: () -> Unit,
    onRechazar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = venta.categoria,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$${venta.monto}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Cliente: ${venta.cliente}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Fecha: ${venta.fechaOperacion}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Código: ${venta.codigoAutorizacion}", style = MaterialTheme.typography.bodySmall)
            if (venta.observaciones.isNotBlank()) {
                Text(text = "Obs: ${venta.observaciones}", style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botones de acción
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onRechazar,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Icon(Icons.Default.Close, contentDescription = "Rechazar")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Rechazar")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = onValidar,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Default.Check, contentDescription = "Validar")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Validar")
                }
            }
        }
    }
}