package com.example.yasuda.kmmtodo.feature.todo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.yasuda.kmmtodo.model.Todo
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.ui.tooling.preview.PreviewParameter
import org.jetbrains.compose.ui.tooling.preview.PreviewParameterProvider
import kotlin.time.ExperimentalTime

@Composable
fun TodoScreen(
    viewModel: TodoViewModel = viewModel(factory = todoViewModelFactory),
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    TodoScreenContent(
        uiState = uiState,
        onClickAddButton = { showDialog = true },
        onDeleteTodo = viewModel::deleteTodo,
        onToggleDone = viewModel::onToggleDone,
    )

    if (showDialog) {
        AddTodoDialog(
            onAddTodo = { title, description ->
                viewModel.addTodo(title, description)
                showDialog = false
            },
            onDismissRequest = { showDialog = false }
        )
    }
}

@OptIn(ExperimentalTime::class)
@Composable
fun TodoScreenContent(
    uiState: TodoUiState,
    onClickAddButton: () -> Unit = {},
    onDeleteTodo: (Todo) -> Unit = {},
    onToggleDone: (Todo, Boolean) -> Unit = { _, _ -> },
) {
    Box(
        modifier = Modifier
        .background(color = MaterialTheme.colorScheme.background)
        .safeContentPadding()
    ) {
        if (uiState.todos.isEmpty()) {
            Empty()
        } else {
            TodoItems(
                todos = uiState.todos,
                onToggleDone = onToggleDone,
                onDeleteTodo = onDeleteTodo
            )
        }
        FloatingActionButton(
            onClick = onClickAddButton,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            modifier = Modifier.align(Alignment.BottomEnd)
        ) {
            Icon(Icons.Filled.Add, null)
        }
    }
}

@Composable
fun TodoItems(
    todos: List<Todo>,
    onToggleDone: (Todo, Boolean) -> Unit,
    onDeleteTodo: (Todo) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = rememberLazyListState(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        items(todos, key = { it.id }) { todo ->
            TodoItem(
                todo = todo,
                modifier = Modifier.animateItem(),
                onToggleDone = onToggleDone,
                onDeleteTodo = onDeleteTodo
            )
        }
    }
}

@Composable
fun Empty() {
    Text(
        text = "No todos available. Click the + button to add a new todo.",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .padding(16.dp)
    )
}

@Composable
fun TodoItem(
    todo: Todo,
    modifier: Modifier = Modifier,
    onToggleDone: (Todo, Boolean) -> Unit = { _, _ -> },
    onDeleteTodo: (Todo) -> Unit = {},
) {
    val swipeToDismissBoxState = rememberSwipeToDismissBoxState(
        initialValue = SwipeToDismissBoxValue.Settled,
        positionalThreshold = SwipeToDismissBoxDefaults.positionalThreshold,
        confirmValueChange = {
            return@rememberSwipeToDismissBoxState when (it) {
                SwipeToDismissBoxValue.EndToStart -> {
                    onDeleteTodo(todo)
                    true
                }
                else -> false
            }
        }
    )

    SwipeToDismissBox(
        state = swipeToDismissBoxState,
        backgroundContent = {
            when (swipeToDismissBoxState.dismissDirection) {
                SwipeToDismissBoxValue.EndToStart -> {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove item",
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = MaterialTheme.colorScheme.error, shape = MaterialTheme.shapes.medium)
                            .wrapContentSize(Alignment.CenterEnd)
                            .padding(12.dp),
                        tint = MaterialTheme.colorScheme.onError,
                    )
                }
                else -> {}
            }
        },
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = true,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.todoItemBackground(todo.isDone)
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(
                checked = todo.isDone,
                colors = CheckboxDefaults.colors(),
                onCheckedChange = { isChecked -> onToggleDone(todo, isChecked) },
                modifier = Modifier.padding(end = 16.dp)
            )
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start,
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(textDecoration = if (todo.isDone) TextDecoration.LineThrough else TextDecoration.None)
                        ) {
                            append(todo.title)
                        }
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                if (todo.description.isNotBlank()) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                style = SpanStyle(textDecoration = if (todo.isDone) TextDecoration.LineThrough else TextDecoration.None)
                            ) {
                                append(todo.description)
                            }
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
            }
        }
    }
}

@Composable
fun Modifier.todoItemBackground(isDone: Boolean) = this then if (isDone) {
    this.background(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium
    )
} else {
    this.background(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium
    )
}

class TodoItemProvider : PreviewParameterProvider<Todo> {
    override val values: Sequence<Todo>
        get() = sequenceOf(
            Todo(
                id = 1,
                title = "Sample Todo 1",
                description = "This is a sample todo item.",
                isDone = false,
            ),
            Todo(
                id = 2,
                title = "Sample Todo 2",
                description = "This is another sample todo item.",
                isDone = true,
            ),
        )
}

@Preview
@Composable
fun TodoItemPreview(
    @PreviewParameter(TodoItemProvider ::class) todo: Todo
) {
    TodoItem(todo = todo)
}