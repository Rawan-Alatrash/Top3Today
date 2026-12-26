package com.example.top3today.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddTaskScreen(
    onSave: (String, String, String) -> Boolean = { _, _, _ -> true },
    onBack: () -> Unit = {}
) {

    var title by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf(false) }
    var showLimitError by remember { mutableStateOf(false) }

    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(20.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("← Back", color = colorScheme.primary)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "Add New Task",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text("Task Title", color = colorScheme.onBackground)

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
                showError = false
                showLimitError = false
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter task title")
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        if (showError) {
            Text(
                "Task title and date cannot be empty!",
                color = Color.Red,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text("Note (Optional)", color = colorScheme.onBackground)

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Add a note...")
            },
            minLines = 3,
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text("Date", color = colorScheme.onBackground)

        OutlinedTextField(
            value = date,
            onValueChange = {
                date = it
                showError = false
                showLimitError = false
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter date (e.g. 25/12/2026)")
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        if (showLimitError) {
            Text(
                "You can only add 3 tasks per day!",
                color = Color.Red,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                if (title.isBlank() || date.isBlank()) {

                    showError = true
                    showLimitError = false

                } else {

                    showError = false

                    val saved = onSave(
                        title.trim(),
                        note,
                        date
                    )

                    showLimitError = !saved
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.primary
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "Save Task",
                fontSize = 17.sp,
                color = Color.White
            )
        }
    }
}