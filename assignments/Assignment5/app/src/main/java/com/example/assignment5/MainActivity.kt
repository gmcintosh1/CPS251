package com.example.assignment5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check

/**
 * This project covers concepts from Chapter 8 lessons:
 * - "Lazy Column" - for creating scrollable contact lists
 * - "Handling Clicks and Selection" - for interactive contact selection
 * - "Combining LazyColumn and LazyRow" - for understanding list composition
 *
 * Students should review these lessons before starting:
 * - LazyColumn lesson for list implementation
 * - Clicks and Selection lesson for interactive behavior
 * - Combined lesson for understanding how lists work together
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ContactListApp()
                }
            }
        }
    }
}




@Composable
fun ContactListApp() {
    val contacts = listOf(
        Contact("Adam Andrews", "adam@example.com", "801-1312"),
        Contact("Bob Barker", "bob@example.com", "802-1312"),
        Contact("Carson Campbell", "carson@example.com", "803-1312"),
        Contact("Danny Davis", "danny@example.com", "804-1312"),
        Contact("Erika Ellis", "erika@example.com", "805-1312"),
        Contact("Frank Ferguson", "frank@example.com", "806-1312"),
        Contact("Georgia Gonzalez", "georgia@example.com", "807-1312"),
        Contact("Hannah Hanson", "hannah@example.com", "808-1312"),
        Contact("Ian Ingram", "ian@example.com", "809-1312"),
        Contact("Jessica Jackson", "jessica@example.com", "810-1312"),
        Contact("Kevin Kim", "kevin@example.com", "811-1312"),
        Contact("Laura Linney", "laura@example.com", "812-1312"),
        Contact("Michael Myers", "michael@example.com", "813-1312"),
        Contact("Nancy Newman", "nancy@example.com", "814-1312"),
        Contact("Oliver Olson", "oliver@example.com", "815-1312"),
        Contact("Peter Parker", "peter@example.com", "816-1312"),
        Contact("Quinn Querijero", "quinn@example.com", "817-1312"),
        Contact("Rachel Ray", "rachel@example.com", "818-1312"),
        Contact("Samira Sanchez", "samira@example.com", "819-1312"),
        Contact("Tammy Thompson", "tammy@example.com", "820-1312"),
        Contact("Ursula Underwood", "ursula@example.com", "821-1312"),
        Contact("Victor Vasquez", "victor@example.com", "822-1312"),
        Contact("Wendy Walker", "wendy@example.com", "823-1312"),
        Contact("Yolanda Yu", "yolanda@example.com", "824-1312"),
        Contact("Zachary Zamarron", "zachary@example.com", "825-1312")
    )
    ContactList(contacts)
}

@Composable
fun ContactList(contacts: List<Contact>) {
    var selectedContact by remember { mutableStateOf<Contact?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 50.dp)
    ) {
        Text(
            text = "Contact List",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = if (selectedContact != null) {
                "Selected Contact: ${selectedContact?.name}"
            } else {
                "No Contact Selected"
            },
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(contacts) { contact ->
                ContactItem(
                    contact = contact,
                    isSelected = selectedContact == contact,
                    onClick = {selectedContact = contact}
                )
            }
        }

        Button(
            onClick = {selectedContact = null},
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Clear Selection")
        }
    }
}

@Composable
fun ContactItem(
    contact: Contact,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = contact.name.first().toString() +
                            contact.name.substringAfter(" ").first().toString(),
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = contact.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.secondary
                    }
                )
                Text(
                    text = contact.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.secondary
                    }
                )
                Text(
                    text = contact.phone,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.secondary
                    }
                )
            }

            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

// Data class for contact information
data class Contact(
    val name: String,
    val email: String,
    val phone: String
)