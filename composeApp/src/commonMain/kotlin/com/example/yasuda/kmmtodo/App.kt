package com.example.yasuda.kmmtodo

import androidx.compose.runtime.Composable
import com.example.yasuda.kmmtodo.designsystem.TodoTheme
import com.example.yasuda.kmmtodo.feature.todo.TodoScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    TodoTheme {
        TodoScreen()
    }
}