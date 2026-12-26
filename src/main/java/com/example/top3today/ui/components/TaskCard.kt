package com.example.top3today.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TaskCard(
    title: String,
    isDone: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    note: String = "",
    date: String = ""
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
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isDone,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = colorScheme.primary
                )
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    color = colorScheme.onSurface
                )

                if (note.isNotBlank()) {
                    Text(
                        text = note,
                        fontSize = 13.sp,
                        color = colorScheme.onSurface.copy(alpha = 0.65f)
                    )
                }

                if (date.isNotBlank()) {
                    Text(
                        text = date,
                        fontSize = 12.sp,
                        color = colorScheme.primary
                    )
                }
            }
        }
    }
}