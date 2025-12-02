package com.expertapps.iostest.presentation.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expertapps.iostest.data.repository.TaskRepository
import com.expertapps.iostest.domain.model.Priority
import com.expertapps.iostest.domain.model.Task
import com.expertapps.iostest.domain.usecase.GetAllTasksUseCase
import com.expertapps.iostest.domain.usecase.ToggleTaskCompletionUseCase
import com.expertapps.iostest.util.randomUUID
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TasksViewModel(
    getAllTasksUseCase: GetAllTasksUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase,
    private val taskRepository: TaskRepository
) : ViewModel() {

    val tasks: StateFlow<List<Task>> = getAllTasksUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            toggleTaskCompletionUseCase(task)
        }
    }

    fun addTask(title: String, description: String, priority: Priority) {
        viewModelScope.launch {
            val newTask = Task(
                id = randomUUID(),
                title = title,
                description = description,
                priority = priority
            )
            taskRepository.addTask(newTask)
        }
    }

    fun deleteTask(id: String) {
        viewModelScope.launch {
            taskRepository.deleteTask(id)
        }
    }
}

