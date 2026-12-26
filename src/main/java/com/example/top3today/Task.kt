package com.example.top3today

data class Task(
    val id: Int,
    val title: String,
    val note: String,
    val date: String,
    var isDone: Boolean = false
)