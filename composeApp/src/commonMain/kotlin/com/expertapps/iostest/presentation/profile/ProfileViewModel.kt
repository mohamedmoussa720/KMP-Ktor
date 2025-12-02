package com.expertapps.iostest.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expertapps.iostest.data.repository.UserRepository
import com.expertapps.iostest.domain.model.User
import com.expertapps.iostest.domain.usecase.GetCurrentUserUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(
    getCurrentUserUseCase: GetCurrentUserUseCase,
    private val userRepository: UserRepository
) : ViewModel() {

    val currentUser: StateFlow<User?> = getCurrentUserUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun updateUserProfile(name: String, email: String) {
        viewModelScope.launch {
            currentUser.value?.let { user ->
                userRepository.updateUser(
                    user.copy(
                        name = name,
                        email = email
                    )
                )
            }
        }
    }
}



