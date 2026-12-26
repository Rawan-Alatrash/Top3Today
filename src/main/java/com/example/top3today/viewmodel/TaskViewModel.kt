package com.example.top3today.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.top3today.Task
import com.example.top3today.data.model.repository.TaskRepository

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _tasks = mutableStateListOf<Task>()

    val tasks: SnapshotStateList<Task>
        get() = _tasks

    var nextTaskId: Int = 1
        private set

    fun loadTasks() {
        _tasks.clear()
        _tasks.addAll(repository.getTasks())
        nextTaskId = repository.getNextTaskId(_tasks)
    }

    fun addTask(title: String, note: String, date: String): Boolean {
        val tasksForDate = _tasks.count {
            it.date == date.trim()
        }

        if (tasksForDate >= 3 || title.isBlank()) {
            return false
        }

        _tasks.add(
            Task(
                id = nextTaskId++,
                title = title,
                note = note,
                date = date.trim()
            )
        )

        saveTasks()
        return true
    }

    fun updateTaskStatus(taskId: Int, checked: Boolean) {
        val index = _tasks.indexOfFirst {
            it.id == taskId
        }

        if (index != -1) {
            _tasks[index] = _tasks[index].copy(
                isDone = checked
            )
            saveTasks()
        }
    }

    fun deleteTask(taskId: Int) {
        _tasks.removeAll {
            it.id == taskId
        }
        saveTasks()
    }

    fun resetTasks() {
        _tasks.clear()

        val today = java.text.SimpleDateFormat(
            "dd/MM/yyyy",
            java.util.Locale.getDefault()
        ).format(java.util.Date())

        _tasks.addAll(
            listOf(
                Task(1, "Study Kotlin", "", today),
                Task(2, "Read a book", "", today),
                Task(3, "Finish assignment", "", today)
            )
        )

        nextTaskId = 4
        saveTasks()
    }

    private fun saveTasks() {
        repository.saveTasks(_tasks.toList(), nextTaskId)
    }
}