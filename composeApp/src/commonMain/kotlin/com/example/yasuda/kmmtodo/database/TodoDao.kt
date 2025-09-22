package com.example.yasuda.kmmtodo.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    @Insert
    suspend fun insert(vararg item: TodoEntity)

    @Update
    suspend fun update(vararg items: TodoEntity)

    @Delete
    suspend fun delete(vararg items: TodoEntity)

    @Query("SELECT * FROM TodoEntity")
    fun getAllAsFlow(): Flow<List<TodoEntity>>
}