package com.example.yasuda.kmmtodo.repository

import com.example.yasuda.kmmtodo.database.TodoDao
import com.example.yasuda.kmmtodo.database.TodoEntity
import com.example.yasuda.kmmtodo.model.Todo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

interface TodoRepository {
    suspend fun getTodos(): Flow<List<Todo>>
    suspend fun addTodo(title: String, description: String)
    suspend fun deleteTodo(todo: Todo)
    suspend fun toggleDone(todo: Todo, isDone: Boolean)
}

@OptIn(ExperimentalTime::class)
class OfflineTodoRepository(
    private val todoDao: TodoDao,
) : TodoRepository {
    override suspend fun getTodos(): Flow<List<Todo>> {
        return todoDao.getAllAsFlow().map { entities ->
            entities.map(TodoEntity::asExternalModel)
        }
    }

    override suspend fun addTodo(title: String, description: String) {
        val currentTime = Clock.System.now().toEpochMilliseconds()
        val todo = Todo(
            title = title,
            description = description,
            isDone = false,
            createdAt = currentTime,
            updatedAt = currentTime
        )
        todoDao.insert(todo.asEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.delete(todo.asEntity())
    }

    override suspend fun toggleDone(todo: Todo, isDone: Boolean) {
        val currentTime = Clock.System.now().toEpochMilliseconds()
        val entity = todo.asEntity().copy(
            isDone = isDone,
            updatedAt = currentTime
        )
        todoDao.update(entity)
    }
}

private fun TodoEntity.asExternalModel(): Todo {
    return Todo(
        id = this.id,
        title = this.title,
        description = this.description,
        isDone = this.isDone,
        dueDate = this.dueDate,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}

private fun Todo.asEntity(): TodoEntity {
    return TodoEntity(
        id = this.id,
        title = this.title,
        description = this.description,
        isDone = this.isDone,
        dueDate = this.dueDate,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}