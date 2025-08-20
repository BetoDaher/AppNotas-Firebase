package com.argumento.crud_firebaseapp

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.argumento.crud_firebaseapp.ui.theme.pink

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayAffirmationScreen(
    viewModel: AffirmationViewModel
) {
    var affirmationText by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }
    var editID by remember { mutableStateOf("") }
    var editText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Affirmations") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = pink,
                    titleContentColor = Color.White,
                )
            )
        }
    ) { paddingvalues ->
        Column(
            modifier = Modifier
                .padding(paddingvalues)
                .padding(16.dp).verticalScroll(ScrollState(1))
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = affirmationText,
                    onValueChange = { affirmationText = it },
                    placeholder = { Text(text = "Enter an affirmation") },
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        viewModel.addAffirmation(affirmationText)
                        affirmationText = ""
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = pink,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Save")
                }
                Spacer(modifier = Modifier.height(16.dp))
                viewModel.affirmations.forEach { (id, text) ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        ),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = text,
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            )
                            IconButton(
                                onClick = {
                                    isEditing = true
                                    editID = id
                                    editText = text
                                }
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = pink)
                            }
                            IconButton(
                                onClick = {
                                    viewModel.deleteAffirmation(id)
                                }
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = Color.Red
                                )
                            }
                        }
                    }
                }
                if (isEditing) {
                    AlertDialog(
                        onDismissRequest = { isEditing = false },
                        title = { Text(text = "Edit Affirmation") },
                        text = {
                            TextField(
                                value = editText,
                                onValueChange = { editText = it },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()

                            )
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    viewModel.updateAffirmation(editID, editText)
                                    isEditing = false
                                }) {
                                Text(text = "Update")
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = { isEditing = false }
                            ) {
                                Text(text = "Cancel")
                            }

                        }
                    )
                }
            }
        }
    }
}