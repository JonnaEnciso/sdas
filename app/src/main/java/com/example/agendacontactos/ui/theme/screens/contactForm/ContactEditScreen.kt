package com.example.agendacontactos.ui.theme.screens.form

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.agendacontactos.model.ContactEntity
import com.example.agendacontactos.viewmodel.ContactViewModel

@Composable
fun ContactEditScreen(
    contactId: Int,
    viewModel: ContactViewModel,
    onSaved: () -> Unit,
    onCancel: () -> Unit
) {
    val name = remember { mutableStateOf("") }
    val lastName = remember { mutableStateOf("") }
    val phone = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }
    val address = remember { mutableStateOf("") }
    val company = remember { mutableStateOf("") }
    val notes = remember { mutableStateOf("") }

    LaunchedEffect(contactId) {
        val contact = viewModel.findContactByIdOnce(contactId)
        if (contact != null) {
            name.value = contact.name
            lastName.value = contact.lastName.orEmpty()
            phone.value = contact.phone
            email.value = contact.email.orEmpty()
            address.value = contact.address.orEmpty()
            company.value = contact.company.orEmpty()
            notes.value = contact.notes.orEmpty()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name.value,
            onValueChange = { name.value = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = lastName.value,
            onValueChange = { lastName.value = it },
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = phone.value,
            onValueChange = { phone.value = it },
            label = { Text("Teléfono") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = email.value,
            onValueChange = { email.value = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = address.value,
            onValueChange = { address.value = it },
            label = { Text("Dirección") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = company.value,
            onValueChange = { company.value = it },
            label = { Text("Compañía") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(6.dp))
        OutlinedTextField(
            value = notes.value,
            onValueChange = { notes.value = it },
            label = { Text("Notas") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.padding(12.dp))
        Button(
            onClick = {
                if (name.value.isNotBlank() && phone.value.isNotBlank()) {
                    val updated = ContactEntity(
                        id = contactId,
                        name = name.value.trim(),
                        lastName = lastName.value.ifBlank { null },
                        phone = phone.value.trim(),
                        email = email.value.ifBlank { null },
                        address = address.value.ifBlank { null },
                        company = company.value.ifBlank { null },
                        notes = notes.value.ifBlank { null }
                    )
                    viewModel.updateContact(updated)
                    onSaved()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar cambios")
        }
        Spacer(Modifier.padding(6.dp))
        Button(onClick = onCancel, modifier = Modifier.fillMaxWidth()) {
            Text("Cancelar")
        }
    }
}
