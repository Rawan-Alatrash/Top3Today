package com.example.top3today

/**
 * Project: Top 3 Today
 * Developer: Rawan Fuad Al-Atrash
 * Description: Daily task management application.
 */

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.top3today.data.model.repository.TaskRepository
import com.example.top3today.ui.screens.*
import com.example.top3today.ui.theme.Top3TodayTheme
import com.example.top3today.viewmodel.TaskViewModel

class TaskViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences(
            "Top3TodayPrefs",
            Context.MODE_PRIVATE
        )

        val repository = TaskRepository(applicationContext)

        val taskViewModel = ViewModelProvider(
            this,
            TaskViewModelFactory(repository)
        )[TaskViewModel::class.java]

        taskViewModel.loadTasks()

        setContent {

            var isDarkTheme by remember {
                mutableStateOf(
                    prefs.getBoolean("darkTheme", false)
                )
            }

            var reminderTime by remember {
                mutableStateOf(
                    prefs.getString("reminderTime", "09:00") ?: "09:00"
                )
            }

            Top3TodayTheme(
                darkTheme = isDarkTheme
            ) {

                AppNavigation(
                    taskViewModel = taskViewModel,

                    isDarkTheme = isDarkTheme,

                    onThemeChange = { enabled ->
                        isDarkTheme = enabled

                        prefs.edit()
                            .putBoolean("darkTheme", enabled)
                            .apply()
                    },

                    reminderTime = reminderTime,

                    onReminderTimeChange = { newTime ->
                        reminderTime = newTime

                        prefs.edit()
                            .putString("reminderTime", newTime)
                            .apply()
                    }
                )
            }
        }
    }
}

@Composable
fun AppNavigation(
    taskViewModel: TaskViewModel,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    reminderTime: String,
    onReminderTimeChange: (String) -> Unit
) {

    var currentScreen by remember {
        mutableStateOf("Today")
    }

    val tasks = taskViewModel.tasks

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        val screenModifier = Modifier.padding(innerPadding)

        when (currentScreen) {

            "Today" -> TodayScreen(
                tasks = tasks,

                onTaskCheckedChange = { taskId, checked ->
                    taskViewModel.updateTaskStatus(taskId, checked)
                },

                onAddTask = {
                    currentScreen = "AddTask"
                },

                onHistory = {
                    currentScreen = "History"
                },

                onStatistics = {
                    currentScreen = "Statistics"
                },

                onSettings = {
                    currentScreen = "Settings"
                },

                modifier = screenModifier
            )

            "AddTask" -> AddTaskScreen(

                onSave = { title, note, date ->

                    val added = taskViewModel.addTask(
                        title = title,
                        note = note,
                        date = date
                    )

                    if (added) {
                        currentScreen = "Today"
                    }

                    added
                },

                onBack = {
                    currentScreen = "Today"
                }
            )

            "History" -> HistoryScreen(
                tasks = tasks,

                onTaskCheckedChange = { taskId, checked ->
                    taskViewModel.updateTaskStatus(taskId, checked)
                },

                onDeleteTask = { taskId ->
                    taskViewModel.deleteTask(taskId)
                },

                onBack = {
                    currentScreen = "Today"
                }
            )

            "Statistics" -> StatisticsScreen(
                tasks = tasks,

                onBack = {
                    currentScreen = "Today"
                }
            )

            "Settings" -> SettingsScreen(

                onBack = {
                    currentScreen = "Today"
                },

                onResetTasks = {
                    taskViewModel.resetTasks()
                },

                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,

                reminderTime = reminderTime,
                onReminderTimeChange = onReminderTimeChange
            )
        }
    }
}