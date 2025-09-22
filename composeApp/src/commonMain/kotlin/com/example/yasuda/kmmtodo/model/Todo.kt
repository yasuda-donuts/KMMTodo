package com.example.yasuda.kmmtodo.model

data class Todo(
    val id: Long = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val dueDate: Long,
    val createdAt: Long,
    val updatedAt: Long,
)