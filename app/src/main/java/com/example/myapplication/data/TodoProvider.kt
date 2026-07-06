package com.example.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import com.example.myapplication.model.TodoTask

object TodoProvider {
    val tasks = mutableStateListOf<TodoTask>(
        TodoTask(title = "Welcome to your Todo List!"),
        TodoTask(title = "Tap the + button to add a task", description = "You can add descriptions too"),
        TodoTask(title = "Swipe or tap to complete", isCompleted = true)
    )
}


