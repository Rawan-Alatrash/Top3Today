package com.example.top3today.data.model.repository

import android.content.Context
import com.example.top3today.Task
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskRepository(context: Context) {

    private val prefs = context.getSharedPreferences(
        "Top3TodayPrefs",
        Context.MODE_PRIVATE
    )

    fun getTasks(): List<Task> {
        val savedTasks = prefs.getString("tasks", null)

        val today = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale.getDefault()
        ).format(Date())

        if (savedTasks == null) {
            return defaultTasks(today)
        }

        return try {
            val array = JSONArray(savedTasks)

            List(array.length()) { index ->
                val item = array.getJSONObject(index)

                Task(
                    id = item.getInt("id"),
                    title = item.getString("title"),
                    note = item.getString("note"),
                    date = item.getString("date").ifBlank { today },
                    isDone = item.getBoolean("isDone")
                )
            }
        } catch (e: Exception) {
            defaultTasks(today)
        }
    }

    fun saveTasks(tasks: List<Task>, nextId: Int) {
        val array = JSONArray()

        tasks.forEach { task ->
            val item = JSONObject().apply {
                put("id", task.id)
                put("title", task.title)
                put("note", task.note)
                put("date", task.date)
                put("isDone", task.isDone)
            }

            array.put(item)
        }

        prefs.edit()
            .putString("tasks", array.toString())
            .putInt("nextTaskId", nextId)
            .apply()
    }

    fun getNextTaskId(tasks: List<Task>): Int {
        return prefs.getInt(
            "nextTaskId",
            (tasks.maxOfOrNull { it.id } ?: 0) + 1
        )
    }

    private fun defaultTasks(today: String): List<Task> {
        return listOf(
            Task(1, "Study Kotlin", "", today),
            Task(2, "Read a book", "", today),
            Task(3, "Finish assignment", "", today)
        )
    }
}