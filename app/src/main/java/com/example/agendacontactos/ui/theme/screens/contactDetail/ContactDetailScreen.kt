package com.example.agendacontactos.ui.theme.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
fun ContactDetailScreen(
    contactId: Int,
    viewModel: ContactViewModel,
    onBack: () -> Unit,
    onEdit: () -> Unit
) {
    val contactState = remember { mutableStateOf<ContactEntity?>(null) }

    LaunchedEffect(contactId) {
        contactState.value = viewModel.findContactByIdOnce(contactId)
    }

    val contact = contactState.value

    Column(modifier = Modifier.padding(16.dp)) {
        if (contact == null) {
            Text("Cargando...")
        } else {
            Card(
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "${contact.name} ${contact.lastName.orEmpty()}",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(Modifier.padding(6.dp))
                    Text(text = "Teléfono: ${contact.phone}")
                    contact.email?.let {
                        Spacer(Modifier.padding(4.dp))
                        Text(text = "Email: $it")
                    }
                    contact.address?.let {
                        Spacer(Modifier.padding(4.dp))
                        Text(text = "Dirección: $it")
                    }
                    contact.company?.let {
                        Spacer(Modifier.padding(4.dp))
                        Text(text = "Compañía: $it")
                    }
                    contact.notes?.let {
                        Spacer(Modifier.padding(4.dp))
                        Text(text = "Notas: $it")
                    }
                }
            }
            Spacer(Modifier.padding(12.dp))
            Button(onClick = onEdit, modifier = Modifier.fillMaxWidth()) {
                Text("Editar")
            }
            Spacer(Modifier.padding(6.dp))
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Volver")
            }
        }
    }
}
