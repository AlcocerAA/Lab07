package com.example.lab07.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab07.data.OrdenTrabajo
import com.example.lab07.data.crearDatabase
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdenTrabajoScreen() {
    val context = LocalContext.current
    val db = remember { crearDatabase(context) }
    val dao = db.ordenTrabajoDao()
    val scope = rememberCoroutineScope()

    var cliente by remember { mutableStateOf("") }
    var titulo by remember { mutableStateOf("") }
    var fechaEntrega by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("Pendiente") }
    var listado by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Órdenes de Trabajo") },
                actions = {
                    IconButton(onClick = {
                        val ot = OrdenTrabajo(0, cliente, titulo, fechaEntrega, estado)
                        scope.launch {
                            dao.insert(ot)
                            status = "Orden registrada"
                            cliente = ""
                            titulo = ""
                            fechaEntrega = ""
                        }
                    }) { Icon(Icons.Default.Add, contentDescription = "Agregar") }

                    IconButton(onClick = {
                        scope.launch {
                            val all = dao.getAll()
                            listado = all.joinToString("\n") {
                                "${it.id} - ${it.cliente} - ${it.titulo} - ${it.estado}"
                            }
                        }
                    }) { Icon(Icons.Default.List, contentDescription = "Listar") }

                    IconButton(onClick = {
                        scope.launch {
                            val all = dao.getAll()
                            if (all.isNotEmpty()) {
                                dao.delete(all.last())
                                status = "Última OT eliminada"
                            }
                        }
                    }) { Icon(Icons.Default.Delete, contentDescription = "Eliminar") }
                }
            )
        },
        content = { padding ->
            Column(modifier = Modifier
                .padding(padding)
                .padding(16.dp)) {
                OutlinedTextField(
                    value = cliente,
                    onValueChange = { cliente = it },
                    label = { Text("Cliente") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título de la OT") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = fechaEntrega,
                    onValueChange = { fechaEntrega = it },
                    label = { Text("Fecha de entrega") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Text(text = "Estado actual: $estado", fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Text(text = "Resultado:", fontSize = 16.sp)
                Text(listado, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text("Estado: $status", fontSize = 14.sp)
            }
        }
    )
}
