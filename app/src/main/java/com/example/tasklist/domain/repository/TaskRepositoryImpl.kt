package com.example.tasklist.domain.repository

import com.example.tasklist.data.local.TaskDao
import com.example.tasklist.data.repository.TaskRepository
import com.example.tasklist.domain.model.Task
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override suspend fun insertTask(task: Task)
    {
        taskDao.insert(task)
    }

    override suspend fun deleteTask(task: Task)
    {
        taskDao.delete(task)
    }

    override suspend fun fetchTasks() : List<Task>
    {
        return taskDao.getAllTasks()
    }

    override suspend fun updateTask(task: Task)
    {
        taskDao.update(task)
    }
}