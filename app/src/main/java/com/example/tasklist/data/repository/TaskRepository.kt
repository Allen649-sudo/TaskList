package com.example.tasklist.data.repository

import com.example.tasklist.domain.model.Task

interface TaskRepository {
    suspend fun insertTask(task: Task)
    suspend fun deleteTask(task: Task)
    suspend fun fetchTasks(): List<Task>
    suspend fun updateTask(task: Task)
}