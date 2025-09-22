package com.example.yasuda.kmmtodo.feature.todo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.yasuda.kmmtodo.database.getDatabaseBuilder
import com.example.yasuda.kmmtodo.database.getRoomDatabase
import com.example.yasuda.kmmtodo.model.Todo
import com.example.yasuda.kmmtodo.repository.OfflineTodoRepository
import com.example.yasuda.kmmtodo.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val repository: TodoRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getTodos().collect { _uiState.value = it.asUiState() }
        }
    }

    fun addTodo(title: String, description: String, dueDate: Long) {
        viewModelScope.launch {
            repository.addTodo(title, description, dueDate)
        }
    }

    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }

    fun completeTodo(todo: Todo, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.completeTodo(todo, isCompleted)
        }
    }
}

val todoViewModelFactory = viewModelFactory {
    initializer {
        val dao = getRoomDatabase(getDatabaseBuilder()).getDao()
        val repository = OfflineTodoRepository(dao)
        TodoViewModel(repository)
    }
}

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
)

fun List<Todo>.asUiState(): TodoUiState {
    return TodoUiState(todos = this,)
}