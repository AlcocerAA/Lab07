package com.example.lab07.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab07.data.User
import com.example.lab07.data.crearDatabase
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen() {
    val context = LocalContext.current
    val db = remember { crearDatabase(context) }
    val dao = db.userDao()
    val coroutineScope = rememberCoroutineScope()

    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var listado by remember { mutableStateOf("") }
    var statusMsg by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Usuarios - Room") },
                actions = {
                    IconButton(onClick = {
                        val u = User(
                            0,
                            firstName.ifBlank { null },
                            lastName.ifBlank { null }
                        )
                        coroutineScope.launch {
                            try {
                                dao.insert(u)
                                statusMsg = "Usuario agregado"
                            } catch (e: Exception) {
                                statusMsg = "Error insert: ${e.message}"
                                Log.e("UserScreen", "Error insert", e)
                            }
                        }
                    }) { Icon(Icons.Default.PersonAdd, contentDescription = "Agregar") }

                    IconButton(onClick = {
                        coroutineScope.launch {
                            val users = dao.getAll()
                            val sb = StringBuilder()
                            for (x in users) {
                                sb.append("${x.uid} - ${x.firstName ?: ""} ${x.lastName ?: ""}\n")
                            }
                            listado = sb.toString().ifBlank { "No hay usuarios" }
                        }
                    }) { Icon(Icons.Default.List, contentDescription = "Listar") }

                    IconButton(onClick = {
                        coroutineScope.launch {
                            val deleted = dao.deleteLast()
                            statusMsg = if (deleted > 0) "Último eliminado"
                            else "No había registros"
                        }
                    }) { Icon(Icons.Default.Delete, contentDescription = "Eliminar último") }
                }
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = { Text("First Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = { Text("Last Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                Text(text = "Estado: $statusMsg", fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Text(text = "Listado de usuarios:", fontSize = 16.sp)
                Spacer(Modifier.height(6.dp))
                Text(text = listado, fontSize = 14.sp)
            }
        }
    )
}
