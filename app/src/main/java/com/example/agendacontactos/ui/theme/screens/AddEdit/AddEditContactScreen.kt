package com.example.agendacontactos.ui.theme.screens.addedit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.agendacontactos.model.ContactEntity
import com.example.agendacontactos.viewmodel.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditContactScreen(
    navController: NavController,
    viewModel: ContactViewModel,
    contactId: Int? = null
) {
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var company by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    LaunchedEffect(contactId) {
        if (contactId != null && contactId != 0) {
            val contact = viewModel.findContactByIdOnce(contactId)
            contact?.let {
                name = it.name
                lastName = it.lastName.orEmpty()
                phone = it.phone
                email = it.email.orEmpty()
                address = it.address.orEmpty()
                company = it.company.orEmpty()
                notes = it.notes.orEmpty()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (contactId != null && contactId != 0) "Editar Contacto" else "Nuevo Contacto") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Apellido") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Dirección") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = company, onValueChange = { company = it }, label = { Text("Compañía") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Notas") }, modifier = Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (contactId != null && contactId != 0) {
                        viewModel.updateContact(
                            ContactEntity(
                                id = contactId,
                                name = name,
                                lastName = lastName,
                                phone = phone,
                                email = email,
                                address = address,
                                company = company,
                                notes = notes
                            )
                        )
                    } else {
                        viewModel.addContact(
                            ContactEntity(
                                name = name,
                                lastName = lastName,
                                phone = phone,
                                email = email,
                                address = address,
                                company = company,
                                notes = notes
                            )
                        )
                    }
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (contactId != null && contactId != 0) "Actualizar" else "Guardar")
            }
        }
    }
}
