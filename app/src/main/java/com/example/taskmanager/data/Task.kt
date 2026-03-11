package com.example.taskmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task_table")
data class Task(
    @PrimaryKey(autoGenerate = true) val taskId: Int = 0,
    val title: String,
    val description: String,
    val dueDate: String,
    val isCompleted: Boolean = false,
    val priority: String = "Medium"  // "High", "Medium", "Low"
)
