package com.expertapps.iostest.domain.model

import com.expertapps.iostest.util.currentTimeMillis

data class Note(
    val id: String,
    val title: String,
    val content: String,
    val createdAt: Long = currentTimeMillis(),
    val updatedAt: Long = currentTimeMillis()
)

