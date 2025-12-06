package com.tecsup.eventplannerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.eventplannerapp.ui.screens.event.EventFormScreen
import com.tecsup.eventplannerapp.ui.screens.home.HomeScreen
import com.tecsup.eventplannerapp.ui.screens.login.LoginScreen
import com.tecsup.eventplannerapp.ui.screens.register.RegisterScreen
import com.tecsup.eventplannerapp.ui.theme.EventPlannerAppTheme
import com.tecsup.eventplannerapp.viewmodel.AuthViewModel
import com.tecsup.eventplannerapp.viewmodel.EventViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EventPlannerAppTheme {
                EventPlannerApp()
            }
        }
    }
}


@Composable
fun EventPlannerApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val eventViewModel: EventViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController, authViewModel)
        }

        composable("register") {
            RegisterScreen(navController, authViewModel)
        }

        composable("home") {
            HomeScreen(navController, authViewModel, eventViewModel)
        }

        composable("create_event") {
            EventFormScreen(navController, eventViewModel, null)
        }

        composable("edit_event/{eventId}") { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            val evento = eventViewModel.eventos.collectAsState().value.find { it.id == eventId }
            if (evento != null) {
                EventFormScreen(navController, eventViewModel, evento)
            }
        }
    }
}
