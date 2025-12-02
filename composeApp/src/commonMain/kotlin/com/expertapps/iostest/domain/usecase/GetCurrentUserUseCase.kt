package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.UserRepository
import com.expertapps.iostest.domain.model.User
import kotlinx.coroutines.flow.Flow

class GetCurrentUserUseCase(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<User?> = userRepository.getCurrentUser()
}



