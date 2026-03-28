package com.example.todoapp.model

import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun create(task: Task)
    suspend fun update(task: Task)
    suspend fun delete(task: Task)
    fun getTasks(): Flow<List<Task>>
}