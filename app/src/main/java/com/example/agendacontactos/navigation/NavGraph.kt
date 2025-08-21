package com.example.agendacontactos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.agendacontactos.ui.theme.screens.home.HomeScreen
import com.example.agendacontactos.ui.theme.screens.detail.ContactDetailScreen
import com.example.agendacontactos.ui.theme.screens.addedit.AddEditContactScreen
import com.example.agendacontactos.ui.theme.screens.splash.SplashScreen
import com.example.agendacontactos.viewmodel.ContactViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ContactViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("home") {
            HomeScreen(navController = navController, viewModel = viewModel)
        }
        composable("addContact") {
            AddEditContactScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
        composable("editContact/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
            AddEditContactScreen(
                navController = navController,
                viewModel = viewModel,
                contactId = id
            )
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
            ContactDetailScreen(
                contactId = id,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate("editContact/$id") }
            )
        }
    }

}
