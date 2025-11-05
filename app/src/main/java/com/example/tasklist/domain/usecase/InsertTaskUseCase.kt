package com.example.tasklist

import com.example.tasklist.data.repository.TaskRepository
import com.example.tasklist.domain.model.Task
import jakarta.inject.Inject

class InsertTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) = repository.insertTask(task)
}