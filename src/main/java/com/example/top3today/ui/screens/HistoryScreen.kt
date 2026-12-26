package com.example.top3today.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.top3today.Task
import com.example.top3today.ui.components.BackButton
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun HistoryScreen(
    tasks: List<Task>,
    onTaskCheckedChange: (Int, Boolean) -> Unit,
    onDeleteTask: (Int) -> Unit,
    onBack: () -> Unit
) {

    var taskToDelete by remember {
        mutableStateOf<Task?>(null)
    }

    val colorScheme = MaterialTheme.colorScheme

    val completedTasks = tasks.filter { it.isDone }

    val dateFormat = remember {
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    }

    val groupedTasks = completedTasks
        .groupBy { it.date.ifBlank { "No date" } }
        .toList()
        .sortedByDescending { group ->
            runCatching {
                dateFormat.parse(group.first)?.time ?: 0L
            }.getOrDefault(0L)
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(20.dp)
    ) {

        BackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Task History",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (completedTasks.isEmpty()) {

            Text(
                text = "No completed tasks yet.",
                fontSize = 16.sp,
                color = colorScheme.onBackground.copy(alpha = 0.65f)
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                groupedTasks.forEach { (date, dateTasks) ->

                    item {
                        Text(
                            text = date,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.primary,
                            modifier = Modifier.padding(
                                top = 8.dp,
                                bottom = 4.dp
                            )
                        )
                    }

                    items(
                        items = dateTasks,
                        key = { it.id }
                    ) { task ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = colorScheme.surface
                            )
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Checkbox(
                                    checked = task.isDone,
                                    onCheckedChange = { checked ->
                                        onTaskCheckedChange(task.id, checked)
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = colorScheme.primary
                                    )
                                )

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = task.title,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = colorScheme.onSurface
                                    )

                                    if (task.note.isNotBlank()) {
                                        Text(
                                            text = task.note,
                                            fontSize = 13.sp,
                                            color = colorScheme.onSurface.copy(alpha = 0.65f)
                                        )
                                    }
                                }

                                TextButton(
                                    onClick = {
                                        taskToDelete = task
                                    }
                                ) {
                                    Text(
                                        text = "Delete",
                                        color = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (taskToDelete != null) {

        AlertDialog(
            onDismissRequest = {
                taskToDelete = null
            },

            title = {
                Text("Delete Task")
            },

            text = {
                Text("Are you sure you want to delete this task?")
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        taskToDelete?.let { task ->
                            onDeleteTask(task.id)
                        }
                        taskToDelete = null
                    }
                ) {
                    Text("Delete", color = Color.Red)
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        taskToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}