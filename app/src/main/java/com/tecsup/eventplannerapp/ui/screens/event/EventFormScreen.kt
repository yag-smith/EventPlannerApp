package com.tecsup.eventplannerapp.ui.screens.event

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.eventplannerapp.data.model.Evento
import com.tecsup.eventplannerapp.ui.components.PrimaryButton
import com.tecsup.eventplannerapp.ui.theme.BackgroundColor
import com.tecsup.eventplannerapp.ui.theme.PrimaryColor
import com.tecsup.eventplannerapp.ui.theme.SecondaryColor
import com.tecsup.eventplannerapp.ui.theme.SurfaceColor
import com.tecsup.eventplannerapp.viewmodel.EventViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventFormScreen(
    navController: NavController,
    viewModel: EventViewModel,
    eventoAEditar: Evento?
) {
    var titulo by remember { mutableStateOf(eventoAEditar?.titulo ?: "") }
    var fecha by remember { mutableStateOf(eventoAEditar?.fecha ?: "") }
    var descripcion by remember { mutableStateOf(eventoAEditar?.descripcion ?: "") }

    val isEditMode = eventoAEditar != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditMode) "Editar Evento" else "Nuevo Evento",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryColor,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        },
        containerColor = BackgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SurfaceColor
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Informacion del Evento",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryColor
                    )

                    HorizontalDivider(color = SecondaryColor.copy(alpha = 0.2f))

                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = { Text("Titulo *") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Event,
                                contentDescription = null,
                                tint = PrimaryColor
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = SecondaryColor.copy(alpha = 0.5f)
                        ),
                        singleLine = true,
                        isError = titulo.isBlank()
                    )

                    OutlinedTextField(
                        value = fecha,
                        onValueChange = { fecha = it },
                        label = { Text("Fecha (DD/MM/AAAA)") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.CalendarMonth,
                                contentDescription = null,
                                tint = PrimaryColor
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = SecondaryColor.copy(alpha = 0.5f)
                        ),
                        singleLine = true,
                        placeholder = { Text("Ejemplo: 25/12/2024") }
                    )

                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripcion (Opcional)") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Description,
                                contentDescription = null,
                                tint = PrimaryColor
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = SecondaryColor.copy(alpha = 0.5f)
                        ),
                        maxLines = 4
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Bot�n Guardar
            PrimaryButton(
                text = if (isEditMode) "Actualizar Evento" else "Crear Evento",
                onClick = {
                    if (titulo.isNotBlank()) {
                        if (eventoAEditar == null) {
                            viewModel.agregarEvento(titulo, fecha, descripcion) {
                                navController.popBackStack()
                            }
                        } else {
                            viewModel.actualizarEvento(eventoAEditar.id, titulo, fecha, descripcion) {
                                navController.popBackStack()
                            }
                        }
                    }
                },
                enabled = titulo.isNotBlank()
            )
        }
    }
}
