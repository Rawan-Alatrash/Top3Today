package com.example.top3today.ui.screens

import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.top3today.ui.components.BackButton

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onResetTasks: () -> Unit,
    isDarkTheme: Boolean = false,
    onThemeChange: (Boolean) -> Unit = {},
    reminderTime: String = "09:00",
    onReminderTimeChange: (String) -> Unit = {}
) {

    var showDialog by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current
    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(20.dp)
    ) {

        BackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Settings",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Daily Reminder",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Reminder Time",
                    fontSize = 16.sp,
                    color = colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {

                        val parts = reminderTime.split(":")
                        val hour = parts.getOrNull(0)?.toIntOrNull() ?: 9
                        val minute = parts.getOrNull(1)?.toIntOrNull() ?: 0

                        TimePickerDialog(
                            context,
                            { _, selectedHour, selectedMinute ->

                                val newTime = String.format(
                                    "%02d:%02d",
                                    selectedHour,
                                    selectedMinute
                                )

                                onReminderTimeChange(newTime)
                            },
                            hour,
                            minute,
                            true
                        ).show()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorScheme.primary
                    )
                ) {
                    Text(
                        text = "Choose Time: $reminderTime",
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Appearance",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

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
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "Dark Mode",
                    fontSize = 16.sp,
                    color = colorScheme.onSurface
                )

                Switch(
                    checked = isDarkTheme,
                    onCheckedChange = onThemeChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = colorScheme.primary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "App Information",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Top 3 Today",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "A simple productivity app that helps you focus on your three most important daily tasks.",
                    fontSize = 15.sp,
                    color = colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Version 1.0",
                    fontSize = 13.sp,
                    color = colorScheme.onSurface.copy(alpha = 0.65f)
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Manage Tasks",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                showDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.primary
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Reset Tasks",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }

    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Reset Tasks?")
            },

            text = {
                Text(
                    "Are you sure you want to reset all tasks to the default list?"
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        onResetTasks()
                        showDialog = false
                    }
                ) {
                    Text("Reset", color = colorScheme.primary)
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Cancel", color = colorScheme.onSurface)
                }
            }
        )
    }
}