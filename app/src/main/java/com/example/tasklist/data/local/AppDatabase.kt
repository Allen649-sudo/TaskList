package com.example.tasklist.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tasklist.domain.model.Task
import com.example.tasklist.data.local.TaskDao

@Database(entities = [Task::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}