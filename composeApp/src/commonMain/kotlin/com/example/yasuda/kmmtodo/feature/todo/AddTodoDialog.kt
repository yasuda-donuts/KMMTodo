package com.example.yasuda.kmmtodo.feature.todo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddTodoDialog(
    onAddTodo: (String, String) -> Unit,
    onDismissRequest: () -> Unit
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            AddTodoContent(
                onAddTodo = { title, description ->
                    onAddTodo(title, description)
                    onDismissRequest()
                },
                onCancel = onDismissRequest
            )
        }
    }
}

@Composable
fun AddTodoContent(
    onAddTodo: (String, String) -> Unit = { _, _ -> },
    onCancel: () -> Unit = { }
) {
    var title by remember { mutableStateOf("") }
    var isTitleEmpty by remember { mutableStateOf(false) }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Add Todo",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(top = 16.dp)
        )
        OutlinedTextField(
            value = title,
            onValueChange = {
                if (isTitleEmpty && it.isNotBlank()) isTitleEmpty = false
                title = it
            },
            isError = isTitleEmpty,
            singleLine = true,
            label = { Text("Title") },
            trailingIcon = {
                if (isTitleEmpty) {
                    Icon(
                        imageVector = Icons.Default.Error,
                        contentDescription = "error",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            singleLine = true,
            label = { Text("Description") }
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(
                onClick = onCancel,
                modifier = Modifier.padding(8.dp),
            ) {
                Text("Cancel")
            }
            TextButton(
                onClick = {
                    if (title.isBlank()) {
                        isTitleEmpty = true
                        return@TextButton
                    }
                    onAddTodo(title, description)
                },
                modifier = Modifier.padding(8.dp),
            ) {
                Text("Add")
            }
        }
    }
}

@Preview
@Composable
fun AddTodoContentPreview() {
    Surface {
        AddTodoContent()
    }
}