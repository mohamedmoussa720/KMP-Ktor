package com.expertapps.iostest.domain.model

import com.expertapps.iostest.util.currentTimeMillis

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
    val createdAt: Long = currentTimeMillis()
)

enum class Priority {
    LOW, MEDIUM, HIGH
}

