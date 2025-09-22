package com.example.yasuda.kmmtodo.model

data class Todo(
    val id: Long = 0,
    val title: String,
    val description: String,
    val isDone: Boolean,
    val dueDate: Long = 0L,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
)