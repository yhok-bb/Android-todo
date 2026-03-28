package com.example.todoapp.model

import android.content.Context
import android.text.Editable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(val repository: TaskRepository): ViewModel() {
    val tasks: StateFlow<List<Task>> = repository.getTasks().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = listOf()
    )

    fun addTask(task: Task) {
        viewModelScope.launch {
           repository.create(task)
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            val updateTask = task.copy(isDone = !task.isDone)
            repository.update(updateTask)
        }
    }

    fun removeTask(task: Task) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }
    
    companion object {
        fun Factory(context: Context): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val db =
                        AppDatabase.getDatabase(context)
                    val repository = TaskRepositoryImpl(db.taskDao())
                    @Suppress("UNCHECKED_CAST")
                    return TaskViewModel(repository) as T
                }
            }

        }
    }
}