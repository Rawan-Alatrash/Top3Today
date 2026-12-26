package com.example.top3today.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.top3today.Task
import com.example.top3today.ui.components.TaskCard
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TodayScreen(
    tasks: List<Task>,
    onTaskCheckedChange: (Int, Boolean) -> Unit,
    onAddTask: () -> Unit = {},
    onHistory: () -> Unit = {},
    onStatistics: () -> Unit = {},
    onSettings: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val todayDate = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    ).format(Date())

    val todayTasks = tasks.filter {
        it.date == todayDate && !it.isDone
    }

    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(20.dp)
    ) {
        Text(
            "Top 3 Today",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Your daily focus starts here!",
            fontSize = 15.sp,
            color = colorScheme.onBackground.copy(alpha = 0.65f)
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "Today's Tasks",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(15.dp))

        if (todayTasks.isEmpty()) {
            Text(
                "No tasks for today!",
                color = colorScheme.onBackground.copy(alpha = 0.65f),
                fontSize = 15.sp
            )
        } else {
            todayTasks.forEach { task ->
                TaskCard(
                    title = task.title,
                    note = task.note,
                    date = task.date,
                    isDone = task.isDone,
                    onCheckedChange = { checked ->
                        onTaskCheckedChange(task.id, checked)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = onAddTask,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.primary
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "+ Add a Task",
                fontSize = 17.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onHistory,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("History", color = colorScheme.onBackground)
        }

        OutlinedButton(
            onClick = onStatistics,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Statistics", color = colorScheme.onBackground)
        }

        OutlinedButton(
            onClick = onSettings,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Settings", color = colorScheme.onBackground)
        }
    }
}