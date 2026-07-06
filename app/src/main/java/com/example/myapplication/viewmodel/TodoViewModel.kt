package com.example.myapplication.viewmodel

import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.TodoTask
import com.example.myapplication.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TodoViewModel(private val repository: TodoRepository = TodoRepository()) : ViewModel() {

    private val _tasks = MutableStateFlow<List<TodoTask>>(emptyList())
    val tasks: StateFlow<List<TodoTask>> = _tasks.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _filter = MutableStateFlow(TodoFilter.ALL)
    val filter: StateFlow<TodoFilter> = _filter.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        _tasks.value = repository.getTasks()
    }

    fun addTask(title: String, description: String) {
        val newTask = TodoTask(title = title, description = description)
        repository.addTask(newTask)
        loadTasks()
    }

    fun updateTask(task: TodoTask) {
        repository.updateTask(task)
        loadTasks()
    }

    fun deleteTask(taskId: String) {
        repository.deleteTask(taskId)
        loadTasks()
    }

    fun toggleTaskCompletion(taskId: String) {
        repository.toggleTaskCompletion(taskId)
        loadTasks()
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setFilter(filter: TodoFilter) {
        _filter.value = filter
    }

    fun getFilteredTasks(): List<TodoTask> {
        val query = _searchQuery.value.lowercase()
        return _tasks.value.filter {
            (it.title.lowercase().contains(query) || it.description.lowercase().contains(query)) &&
            when (_filter.value) {
                TodoFilter.ALL -> true
                TodoFilter.ACTIVE -> !it.isCompleted
                TodoFilter.COMPLETED -> it.isCompleted
            }
        }
    }
}

enum class TodoFilter {
    ALL, ACTIVE, COMPLETED
}
