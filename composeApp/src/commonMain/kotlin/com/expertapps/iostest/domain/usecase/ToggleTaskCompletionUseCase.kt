package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.TaskRepository
import com.expertapps.iostest.domain.model.Task

class ToggleTaskCompletionUseCase(private val taskRepository: TaskRepository) {
    suspend operator fun invoke(task: Task) {
        taskRepository.updateTask(task.copy(isCompleted = !task.isCompleted))
    }
}



