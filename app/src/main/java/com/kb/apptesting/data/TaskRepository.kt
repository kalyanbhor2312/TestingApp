package com.kb.apptesting.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

interface TaskRepository {
    fun getTasks(): Flow<List<Task>>
    suspend fun addTask(title: String)
    suspend fun toggleTaskCompletion(id: Int)
}

class TaskRepositoryImpl : TaskRepository {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    private var nextId = 1

    override fun getTasks(): Flow<List<Task>> = _tasks.asStateFlow()

    override suspend fun addTask(title: String) {
        _tasks.update { currentTasks ->
            currentTasks + Task(id = nextId++, title = title)
        }
    }

    override suspend fun toggleTaskCompletion(id: Int) {
        _tasks.update { currentTasks ->
            currentTasks.map { task ->
                if (task.id == id) task.copy(isCompleted = !task.isCompleted) else task
            }
        }
    }
}
