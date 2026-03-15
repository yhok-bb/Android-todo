package com.example.todoapp.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel: ViewModel() {
    private var _tasks = MutableStateFlow<List<Task>>(listOf(
        Task(title = "掃除する"),
        Task(title = "勉強する"),
    ))
    val tasks: StateFlow<List<Task>> = _tasks

    fun addTask(task: Task) {
        viewModelScope.launch {
            _tasks.value = _tasks.value + task
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            _tasks.value = _tasks.value.map { t ->
                if(t == task) {
                    t.copy(isDone = !t.isDone)
                } else {
                    t
                }
            }
        }
    }

    fun removeTask(task: Task) {
        viewModelScope.launch {
            _tasks.value = _tasks.value.filter { it != task }
        }
    }
}