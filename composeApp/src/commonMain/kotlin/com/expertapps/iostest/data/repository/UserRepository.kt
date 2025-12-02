package com.expertapps.iostest.data.repository

import com.expertapps.iostest.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface UserRepository {
    fun getCurrentUser(): Flow<User?>
    suspend fun updateUser(user: User)
    suspend fun logout()
}

class UserRepositoryImpl : UserRepository {
    private val currentUser = MutableStateFlow<User?>(
        User(
            id = "1",
            name = "John Doe",
            email = "john.doe@example.com",
            avatar = "👤"
        )
    )

    override fun getCurrentUser(): Flow<User?> = currentUser.asStateFlow()

    override suspend fun updateUser(user: User) {
        currentUser.value = user
    }

    override suspend fun logout() {
        currentUser.value = null
    }
}



