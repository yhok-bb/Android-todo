package com.example.todoapp.model

import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(private val dao: TaskDao) : TaskRepository {
    override suspend fun create(task: Task) {
        dao.create(task)
    }

    override suspend fun update(task: Task) {
        dao.update(task)
    }

    override suspend fun delete(task: Task) {
        dao.delete(task)
    }

    override fun getTasks(): Flow<List<Task>> {
        return dao.getTasks()
    }
}