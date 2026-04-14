package com.gratchet.assignment10

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

// Opt-in to use experimental Material 3 API features, like the new Scaffold.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteScreen(viewModel: NoteViewModel) {
    // Collect the list of notes from the ViewModel as a State, so UI recomposes on changes.
    val notes by viewModel.notes.collectAsState()
    // State for the title input field.
    var title by remember { mutableStateOf("") }
    // State for the content input field.
    var content by remember { mutableStateOf("") }
    // State to hold the note currently being edited, if any.
    var editingNote by remember { mutableStateOf<Note?>(null) }
    // State to control the visibility of the delete confirmation dialog.
    var showDeleteDialog by remember { mutableStateOf<Note?>(null) }
    // Formatter for displaying dates in a consistent format.
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()) }
    // Error state for the title input field.
    var titleError by remember { mutableStateOf(false) }
    // Error state for the content input field.
    var contentError by remember { mutableStateOf(false) }

    // FocusRequester to handle bringing focus to the title field.
    val focusRequester = remember { FocusRequester() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Material Notes") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingNote = null
                    title = ""
                    content = ""
                    // When the floating action button is clicked, the app requests focus on a text
                    // field. Explain why this focus management is important for user experience?
                    focusRequester.requestFocus()
                },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
                elevation = FloatingActionButtonDefaults.elevation(8.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Note")
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { padding ->
        // Main column for arranging input fields, buttons, and the note list.
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Title for the note input section.
                    Text(
                        if (editingNote == null) "Create New Note" else "Edit Note",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    // Outlined text field for note title input.
                    OutlinedTextField(
                        value = title,
                        onValueChange = {
                            title = it
                            titleError = title.isBlank()
                        },
                        label = { Text("Title") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        isError = titleError,
                        supportingText = {
                            if (titleError) {
                                Text("Title cannot be empty", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    // Outlined text field for note content input.
                    OutlinedTextField(
                        value = content,
                        onValueChange = {
                            content = it
                            contentError = content.isBlank()
                        },
                        label = { Text("Content") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        isError = contentError,
                        supportingText = {
                            if (contentError) {
                                Text("Content cannot be empty", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Button to add a new note or update an existing one.
                        Button(
                            onClick = {
                                if (title.isNotBlank() && content.isNotBlank()) {
                                    if (editingNote == null) {
                                        // If not editing, add a new note.
                                        viewModel.addNote(title, content, dateFormat.format(Date()))
                                    } else {
                                        // If editing,
                                        viewModel.deleteNote(editingNote!!)
                                        viewModel.addNote(title, content, dateFormat.format(Date()))
                                        editingNote = null
                                    }
                                    // Clear input fields after action.
                                    title = ""
                                    content = ""
                                }
                            },
                            enabled = title.isNotBlank() && content.isNotBlank()
                        ) {
                            // Button text changes based on whether a note is being edited.
                            Text(if (editingNote == null) "Add Note" else "Update Note")
                        }
                        // Show "Cancel Edit" button only when a note is being edited.
                        if (editingNote != null) {
                            OutlinedButton(onClick = {
                                // Clear editing state and input fields on cancel.
                                editingNote = null
                                title = ""
                                content = ""
                            }) {
                                Text("Cancel Edit")
                            }
                        }
                    }
                }
            }
            // Title for the list of notes.
            Text(
                "Your Notes",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 8.dp)
            )
            // LazyColumn to efficiently display a scrollable list of notes.
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(notes, { it.id }) { note ->
                    // The app animates card colors and elevations when notes are marked as
                    // important. Explain the purpose of using animationSpec with tween() in these
                    // animations?
                    val backgroundColor by animateColorAsState(
                        targetValue = if (note.important) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        animationSpec = tween(durationMillis = 300),
                        label = "backgroundColor"
                    )
                    val elevation by animateDpAsState(
                        targetValue = if (note.important) 8.dp else 0.dp,
                        animationSpec = tween(durationMillis = 300),
                        label = "elevation"
                    )

                    val isExpanded = editingNote?.title == note.title && editingNote?.date == note.date

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                enabled = true,
                                onClick = {
                                    if (isExpanded) {
                                        editingNote = null
                                        title = ""
                                        content = ""
                                    } else {
                                        editingNote = note
                                        title = note.title
                                        content = note.content
                                    }
                                }
                            ),
                        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = backgroundColor)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            // The app uses AnimatedVisibility to show and hide note content when
                            // cards are clicked. Explain the difference between using
                            // AnimatedVisibility versus simply using an if statement to
                            // conditionally show content. What user experience benefit does the
                            // animation provide?
                            AnimatedVisibility(visible = isExpanded) {
                                Column {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = note.content,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    // Right-justified column for "Last updated" and action icons
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.End
                                    ) {
                                        Text(
                                            text = "Last updated: ${note.date}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    // favorite the note
                                                    viewModel.deleteNote(note)
                                                    viewModel.addNote(note.title, note.content, note.date, !note.important)
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = if (note.important) Icons.Filled.Star else Icons.Outlined.Star,
                                                    contentDescription = if (note.important) "Filled Star" else "Unfilled Star",
                                                    tint = if (note.important) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            IconButton(
                                                onClick = {
                                                    // delete the note
                                                    showDeleteDialog = note
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Delete,
                                                    contentDescription = "Delete",
                                                    tint = MaterialTheme.colorScheme.error
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        // Delete confirmation AlertDialog.
        if (showDeleteDialog != null) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = null },
                title = { Text("Delete Note") },
                text = { Text("Are you sure you want to delete this note: \"${showDeleteDialog?.title}\"?") },
                confirmButton = {
                    TextButton(onClick = {
                        // Delete the note, show snackbar, and reset states.
                        viewModel.deleteNote(showDeleteDialog!!)
                        // Reset to non-editing state and clear fields.
                        editingNote = null
                        title = ""
                        content = ""
                        showDeleteDialog = null
                    }) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = null }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
