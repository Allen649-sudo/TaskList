package com.example.tasklist

import com.example.tasklist.data.repository.TaskRepository
import jakarta.inject.Inject

class FetchTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke() = repository.fetchTasks()
}