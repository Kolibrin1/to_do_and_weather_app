@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.todoweathercompose.presentation.ui.notes.addedit

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest

val noteColors = listOf(
    0xFFFFFFFF, // White
    0xFFFFCDD2, // Red
    0xFFF8BBD0, // Pink
    0xFFE1BEE7, // Purple
    0xFFBBDEFB, // Blue
    0xFFB2DFDB, // Teal
    0xFFB3E5FC, // Light Blue
    0xFFFFF9C4  // Yellow
)

@Composable
fun AddEditNoteScreen(
    navController: NavController,
    noteId: Int = -1,
    viewModel: AddEditNoteViewModel = hiltViewModel()
) {
    val titleState = viewModel.noteTitle.value
    val contentState = viewModel.noteContent.value
    val colorState = viewModel.noteColor.value

    LaunchedEffect(Unit) {
        viewModel.getNoteIfExists(noteId)
    }

    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                AddEditNoteViewModel.UiEvent.SaveNote -> {
                    navController.navigateUp()
                }
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.onEvent(AddEditNoteEvent.SaveNote) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Save note")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            TextField(
                value = titleState.text,
                onValueChange = {
                    viewModel.onEvent(AddEditNoteEvent.EnteredTitle(it))
                },
                label = { Text("Title") },
                maxLines = 1,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = contentState.text,
                onValueChange = {
                    viewModel.onEvent(AddEditNoteEvent.EnteredContent(it))
                },
                label = { Text("Content") },
                maxLines = 10,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Choose color")
            LazyRow {
                items(noteColors.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(noteColors[index]), CircleShape)
                            .clickable { viewModel.onEvent(AddEditNoteEvent.ChangeColor(noteColors[index])) }
                            .padding(4.dp)
                    ) {
                        if (noteColors[index] == colorState) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        }
    }
}