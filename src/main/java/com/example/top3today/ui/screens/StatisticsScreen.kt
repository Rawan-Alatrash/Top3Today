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
import com.example.top3today.ui.components.BackButton
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun StatisticsScreen(
    tasks: List<Task>,
    onBack: () -> Unit
) {

    val colorScheme = MaterialTheme.colorScheme

    val dateFormat = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    )

    val lastSevenDays = (6 downTo 0).map { daysAgo ->
        Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, -daysAgo)
        }
    }

    val weeklyTasks = tasks.filter { task ->
        runCatching {
            val taskDate = dateFormat.parse(task.date)
            taskDate != null && lastSevenDays.any { day ->
                dateFormat.format(day.time) == dateFormat.format(taskDate)
            }
        }.getOrDefault(false)
    }

    val weeklyCompleted = weeklyTasks.count { it.isDone }
    val weeklyTotal = weeklyTasks.size

    val completionRate = if (weeklyTotal > 0) {
        (weeklyCompleted * 100) / weeklyTotal
    } else {
        0
    }

    val dailyCompleted = lastSevenDays.map { day ->
        weeklyTasks.count { task ->
            task.isDone &&
                    task.date == dateFormat.format(day.time)
        }
    }

    val maxCompleted = (dailyCompleted.maxOrNull() ?: 0).coerceAtLeast(1)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(20.dp)
    ) {

        BackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Statistics",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Weekly Progress",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(15.dp))

        StatCard("Completed Tasks", weeklyCompleted.toString())

        StatCard("Total Tasks", weeklyTotal.toString())

        StatCard("Completion Rate", "$completionRate%")

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Daily Completed Tasks",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(15.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                dailyCompleted.forEachIndexed { index, count ->

                    val dayName = SimpleDateFormat(
                        "EEE",
                        Locale.getDefault()
                    ).format(lastSevenDays[index].time)

                    val barWidth = count.toFloat() / maxCompleted

                    Text(
                        text = "$dayName  -  $count tasks",
                        color = colorScheme.onSurface,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .background(
                                colorScheme.onSurface.copy(alpha = 0.12f),
                                RoundedCornerShape(10.dp)
                            )
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(barWidth)
                                .fillMaxHeight()
                                .background(
                                    colorScheme.primary,
                                    RoundedCornerShape(10.dp)
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Keep going! Every completed task is a step forward.",
            fontSize = 15.sp,
            color = colorScheme.primary
        )
    }
}

@Composable
fun StatCard(
    title: String,
    value: String
) {

    val colorScheme = MaterialTheme.colorScheme

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surface
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = title,
                fontSize = 16.sp,
                color = colorScheme.onSurface
            )

            Text(
                text = value,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.primary
            )
        }
    }
}