package com.example.tasklist.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tasklist.DeleteTaskUseCase
import com.example.tasklist.FetchTasksUseCase
import com.example.tasklist.InsertTaskUseCase
import com.example.tasklist.UpdateTaskUseCase
import com.example.tasklist.domain.model.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val insertTaskUseCase: InsertTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val fetchTasksUseCase: FetchTasksUseCase,
    private val updateTask: UpdateTaskUseCase,
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> get() = _tasks

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> get() = _selectedTask

    // выбранная задача для удаления
    private val _taskToDelete = MutableStateFlow<Task?>(null)
    val taskToDelete: StateFlow<Task?> = _taskToDelete

    fun insertTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                insertTaskUseCase(task)
                fetchTasks()
            } catch (e: Exception) {
                Log.e("InsertTaskError", "Couldn't insert task", e)
            }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _taskToDelete.value?.let { task ->
                    deleteTaskUseCase(task)
                    fetchTasks()
                    cancelDelete()
                }
            } catch (e: Exception) {
                Log.e("DeleteTaskError", "Couldn't delete task", e)
            }
        }
    }

    fun requestDelete(task: Task) {
        _taskToDelete.value = task
    }

    fun cancelDelete() {
        _taskToDelete.value = null
    }

    fun fetchTasks() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = fetchTasksUseCase()
                _tasks.value = result
            } catch (e: Exception) {
                Log.e("FetchTasksError", "Couldn't fetch tasks", e)
            }
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                updateTask(task)
                fetchTasks()
            } catch (e: Exception) {
                Log.e("UpdateTaskError", "Couldn't update task", e)
            }
        }
    }


    fun showEditText(task: Task) {
        viewModelScope.launch {
            try {
                _selectedTask.value = task
            } catch (e: Exception) {
                Log.e("SelectTaskError", "Couldn't select task", e)
            }
        }
    }
}