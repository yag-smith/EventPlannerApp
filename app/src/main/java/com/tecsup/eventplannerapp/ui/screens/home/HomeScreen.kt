package com.tecsup.eventplannerapp.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.eventplannerapp.ui.components.EventCard
import com.tecsup.eventplannerapp.ui.theme.BackgroundColor
import com.tecsup.eventplannerapp.ui.theme.PrimaryColor
import com.tecsup.eventplannerapp.ui.theme.SecondaryColor
import com.tecsup.eventplannerapp.viewmodel.AuthViewModel
import com.tecsup.eventplannerapp.viewmodel.EventViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    authVM: AuthViewModel,
    eventVM: EventViewModel
) {
    val eventos by eventVM.eventos.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mis Eventos",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryColor,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                actions = {
                    IconButton(
                        onClick = {
                            authVM.signOut()
                            navController.navigate("login") { popUpTo(0) }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Cerrar Sesion"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate("create_event") },
                containerColor = PrimaryColor,
                contentColor = Color.White,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                },
                text = { Text("Nuevo Evento") }
            )
        },
        containerColor = BackgroundColor
    ) { padding ->
        if (eventos.isEmpty()) {
            // Estado vac�o
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Outlined.Event,
                    contentDescription = null,
                    tint = SecondaryColor.copy(alpha = 0.3f),
                    modifier = Modifier.size(120.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No tienes eventos",
                    style = MaterialTheme.typography.titleLarge,
                    color = SecondaryColor,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Presiona el boton + para crear tu primer evento",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryColor.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(eventos) { evento ->
                    EventCard(
                        evento = evento,
                        onEdit = { navController.navigate("edit_event/${evento.id}") },
                        onDelete = { eventVM.eliminarEvento(evento.id) }
                    )
                }
            }
        }
    }
}
