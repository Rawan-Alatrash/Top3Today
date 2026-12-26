package com.example.top3today.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun BackButton(
    onClick: () -> Unit
) {
    TextButton(onClick = onClick) {
        Text(
            text = "← Back",
            color = MaterialTheme.colorScheme.primary
        )
    }
}