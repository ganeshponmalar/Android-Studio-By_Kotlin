package com.example.myapplication.repository

import com.example.myapplication.data.TodoProvider
import com.example.myapplication.model.TodoTask

class TodoRepository {
    fun getTasks(): List<TodoTask> = TodoProvider.tasks

    fun addTask(task: TodoTask) {
        TodoProvider.tasks.add(task)
    }

    fun updateTask(updatedTask: TodoTask) {
        val index = TodoProvider.tasks.indexOfFirst { it.id == updatedTask.id }
        if (index != -1) {
            TodoProvider.tasks[index] = updatedTask
        }
    }

    fun deleteTask(taskId: String) {
        TodoProvider.tasks.removeIf { it.id == taskId }
    }

    fun toggleTaskCompletion(taskId: String) {
        val index = TodoProvider.tasks.indexOfFirst { it.id == taskId }
        if (index != -1) {
            val task = TodoProvider.tasks[index]
            TodoProvider.tasks[index] = task.copy(isCompleted = !task.isCompleted)
        }
    }
}
