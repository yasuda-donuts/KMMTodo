package com.example.yasuda.kmmtodo.feature.todo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.yasuda.kmmtodo.model.Todo
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.ExperimentalTime

@Composable
fun TodoScreen(
    viewModel: TodoViewModel = viewModel(factory = todoViewModelFactory),
) {
    val uiState by viewModel.uiState.collectAsState()
    TodoScreenContent(
        uiState = uiState,
        onAddTodo = viewModel::addTodo,
        onDeleteTodo = viewModel::deleteTodo,
        onCompleteTodo = viewModel::completeTodo,
    )
}

@OptIn(ExperimentalTime::class)
@Composable
fun TodoScreenContent(
    uiState: TodoUiState,
    onAddTodo: (String, String, Long) -> Unit = { _, _, _ -> },
    onDeleteTodo: (Todo) -> Unit = {},
    onCompleteTodo: (Todo, Boolean) -> Unit = { _, _ -> },
) {
    Box(modifier = Modifier) {
        TodoItems(todos = uiState.todos)
        FloatingActionButton(
            onClick = { onAddTodo("New Todo ${Random.nextLong()}", "Description", Clock.System.now().toEpochMilliseconds() + 3.days.inWholeMilliseconds) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .safeContentPadding()
        ) {
            Text("+")
        }
    }
}

@Composable
fun TodoItems(
    todos: List<Todo>,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        items(todos.size) { index ->
            val todo = todos[index]
            TodoItem(todo)
        }
    }
}

@Composable
fun TodoItem(
    todo: Todo,
) {
    Text(
        text = todo.title,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground,
    )
}