package com.example.prueba_movil.ui.venta

<<<<<<< HEAD
import androidx.compose.foundation.clickable
=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
<<<<<<< HEAD
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
=======
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.prueba_movil.data.local.VentaEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaVentasScreen(
    ventas: List<VentaEntity>,
<<<<<<< HEAD
    onAgregarClick: () -> Unit,
    onCerrarSesion: () -> Unit,
    onEditarClick: (VentaEntity) -> Unit,    // Añadido para corregir el error
    onEliminarClick: (VentaEntity) -> Unit  // Añadido para corregir el error
=======
    onAgregarClick: () -> Unit
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
) {
    Scaffold(
        topBar = {
            TopAppBar(
<<<<<<< HEAD
                title = { Text("Gestión - Supervisor") },
                actions = {
                    TextButton(onClick = onCerrarSesion) {
                        Text("Salir", color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                },
=======
                title = { Text("Gestión de Ventas - RicardoContreras ENT ") },
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAgregarClick) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Venta")
            }
        }
    ) { innerPadding ->
        if (ventas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay ventas registradas todavía.\n¡Haz clic en el botón '+' para agregar una!",
                    style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.secondary),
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
                items(ventas) { venta ->
<<<<<<< HEAD
                    VentaItemCard(
                        venta = venta,
                        onEditarClick = { onEditarClick(venta) },
                        onEliminarClick = { onEliminarClick(venta) }
                    )
=======
                    VentaItemCard(venta = venta)
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
                }
            }
        }
    }
}

@Composable
<<<<<<< HEAD
fun VentaItemCard(
    venta: VentaEntity,
    onEditarClick: () -> Unit,
    onEliminarClick: () -> Unit
) {
    var expandido by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expandido = !expandido },
=======
fun VentaItemCard(venta: VentaEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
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
<<<<<<< HEAD
                    text = venta.categoria,
=======
                    text = venta.tipoServicio,
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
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
<<<<<<< HEAD
            Text(
                text = "Estado: ${venta.estado}",
                style = MaterialTheme.typography.labelMedium,
                color = if (venta.estado == "Validado") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
            )

            if (expandido) {
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Nº Transacción interna: ${venta.id}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Fecha: ${venta.fechaOperacion}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Código Autorización: ${venta.codigoAutorizacion}", style = MaterialTheme.typography.bodySmall)

                if (venta.observaciones.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Observaciones: ${venta.observaciones}", style = MaterialTheme.typography.bodySmall)
                }

                Spacer(modifier = Modifier.height(4.dp))
                if (venta.respaldoUri != null) {
                    Text(text = "📸 Foto de comprobante adjuntada", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                } else {
                    Text(text = "Sin foto de comprobante", style = MaterialTheme.typography.bodySmall)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botones de acción del supervisor (Editar / Eliminar)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(
                        onClick = onEliminarClick,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Eliminar")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = onEditarClick) {
                        Icon(Icons.Default.Edit, contentDescription = "Editar", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Editar")
                    }
                }
            }

            Text(
                text = if (expandido) "Ocultar detalles ▲" else "Ver todos los detalles ▼",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 8.dp)
=======
            Text(text = "Fecha: ${venta.fechaOperacion}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Código: ${venta.codigoAutorizacion}", style = MaterialTheme.typography.bodySmall)
            Text(
                text = "Estado: ${venta.estado}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.padding(top = 4.dp)
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
            )
        }
    }
}