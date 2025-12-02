package com.expertapps.iostest.data.repository

import com.expertapps.iostest.domain.model.Priority
import com.expertapps.iostest.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    fun getTaskById(id: String): Flow<Task?>
    suspend fun addTask(task: Task)
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(id: String)
    fun getCompletedTasks(): Flow<List<Task>>
    fun getPendingTasks(): Flow<List<Task>>
}

class TaskRepositoryImpl : TaskRepository {
    private val tasks = MutableStateFlow<List<Task>>(
        listOf(
            Task(
                id = "1",
                title = "Setup Koin DI",
                description = "Integrate Koin dependency injection into the app",
                isCompleted = true,
                priority = Priority.HIGH
            ),
            Task(
                id = "2",
                title = "Create User Profile",
                description = "Implement user profile screen with edit functionality",
                isCompleted = false,
                priority = Priority.MEDIUM
            ),
            Task(
                id = "3",
                title = "Add Task Management",
                description = "Build task list with CRUD operations",
                isCompleted = false,
                priority = Priority.HIGH
            )
        )
    )

    override fun getAllTasks(): Flow<List<Task>> = tasks.asStateFlow()

    override fun getTaskById(id: String): Flow<Task?> = tasks.map { list ->
        list.find { it.id == id }
    }

    override suspend fun addTask(task: Task) {
        tasks.value = tasks.value + task
    }

    override suspend fun updateTask(task: Task) {
        tasks.value = tasks.value.map { if (it.id == task.id) task else it }
    }

    override suspend fun deleteTask(id: String) {
        tasks.value = tasks.value.filter { it.id != id }
    }

    override fun getCompletedTasks(): Flow<List<Task>> = tasks.map { list ->
        list.filter { it.isCompleted }
    }

    override fun getPendingTasks(): Flow<List<Task>> = tasks.map { list ->
        list.filter { !it.isCompleted }
    }
}



