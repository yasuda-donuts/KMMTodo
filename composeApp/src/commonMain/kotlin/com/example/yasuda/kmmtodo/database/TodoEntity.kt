package com.example.yasuda.kmmtodo.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val dueDate: Long,
    val createdAt: Long,
    val updatedAt: Long,
)