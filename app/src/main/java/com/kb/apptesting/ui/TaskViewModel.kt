package com.kb.apptesting.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kb.apptesting.data.Task
import com.kb.apptesting.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    val tasks: StateFlow<List<Task>> = repository.getTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.addTask(title)
        }
    }

    fun toggleTask(id: Int) {
        viewModelScope.launch {
            repository.toggleTaskCompletion(id)
        }
    }
}
