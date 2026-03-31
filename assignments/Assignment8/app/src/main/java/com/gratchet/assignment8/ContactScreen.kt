package com.gratchet.assignment8

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.window.DialogProperties

@Composable
fun ContactScreen(viewModel: ContactViewModel) {
    val contacts by viewModel.allContacts.collectAsState(initial = emptyList())
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var deleteDialogVisible: Contact? by remember { mutableStateOf(null) }
    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .padding(top = 50.dp)
            .fillMaxSize()
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            isError = nameError,
            supportingText = {
                if (nameError) {
                    Text("Name is required")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number (10 Digits)") },
            isError = phoneError,
            supportingText = {
                if (phoneError) {
                    Text("Invalid phone number. Correct format: ###.###.####")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Button(
                onClick = {
                    nameError = name.isBlank()
                    phoneError = !viewModel.isValidPhoneNumber(phone)
                    if (!nameError && !phoneError) {
                        viewModel.insert(Contact(
                            name = name,
                            phoneNumber = phone
                        ))
                        name = ""
                        phone = ""
                    }
                }
            ) {
                Text("Add")
            }
            Button(
                onClick = {
                    viewModel.onSortOrderChange(SortOrder.DESC)
                }
            ) {
                Text("Sort Desc")
            }
            Button(
                onClick = {
                    viewModel.onSortOrderChange(SortOrder.ASC)
                }
            ) {
                Text("Sort Asc")
            }
        }
        // Having the list update as you type the letters in the search box was not discussed in class.
        // Go through the code and explain how you implemented that functionality?
        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                searchQuery = it
                viewModel.onSearchQueryChange(it)
            },
            label = { Text("Search") },
            modifier = Modifier.fillMaxWidth()
        )
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Contacts",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(contacts) { contact ->
                ContactItem(
                    contact = contact,
                    onClick = {
                        deleteDialogVisible = contact
                    }
                )
            }
        }
    }

    if (deleteDialogVisible != null) {
        DeleteDialog(
            viewModel = viewModel,
            onDismiss = { deleteDialogVisible = null },
            contact = deleteDialogVisible!!
        )
    }
}

@Composable
fun ContactItem(contact: Contact, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Text(text = contact.name)
            Text(text = contact.phoneNumber)
        }
        Spacer(modifier = Modifier.weight(1f))
        IconButton(
            onClick = { onClick() }
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete"
            )
        }
    }
    HorizontalDivider()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeleteDialog(
    viewModel: ContactViewModel,
    onDismiss: () -> Unit,
    contact: Contact
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties()
    ) {
        Card {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Delete Contact")
                Text("Are you sure you want to delete this contact?")
                Row(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Button(
                        onClick = {
                            viewModel.delete(contact)
                            onDismiss()
                        }
                    ) {
                        Text("Confirm")
                    }
                    Button(
                        onClick = {
                            onDismiss()
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            }
        }
    }
}