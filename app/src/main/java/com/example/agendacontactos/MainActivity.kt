package com.example.agendacontactos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.agendacontactos.navigation.NavGraph
import com.example.agendacontactos.ui.theme.AgendaContactosTheme
import com.example.agendacontactos.viewmodel.ContactViewModel
import com.example.agendacontactos.viewmodel.ContactViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AgendaContactosTheme {
                val navController = rememberNavController()
                val viewModel: ContactViewModel = viewModel(
                    factory = ContactViewModelFactory(applicationContext)
                )
                NavGraph(navController = navController, viewModel = viewModel)
            }
        }
    }
}
