package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.TaskRepository
import com.expertapps.iostest.domain.model.Task
import kotlinx.coroutines.flow.Flow

class GetAllTasksUseCase(private val taskRepository: TaskRepository) {
    operator fun invoke(): Flow<List<Task>> = taskRepository.getAllTasks()
}



