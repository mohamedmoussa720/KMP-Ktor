package com.expertapps.iostest.presentation.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expertapps.iostest.domain.model.Post
import com.expertapps.iostest.domain.usecase.GetPostsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PostsUiState {
    data object Loading : PostsUiState()
    data class Success(val posts: List<Post>) : PostsUiState()
    data class Error(val message: String) : PostsUiState()
}

class PostsViewModel(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<PostsUiState>(PostsUiState.Loading)
    val uiState: StateFlow<PostsUiState> = _uiState.asStateFlow()
    
    init {
        loadPosts()
    }
    
    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = PostsUiState.Loading
            getPostsUseCase().collect { result ->
                _uiState.value = result.fold(
                    onSuccess = { posts -> PostsUiState.Success(posts) },
                    onFailure = { error -> PostsUiState.Error(error.message ?: "Unknown error") }
                )
            }
        }
    }
    
    fun refresh() {
        loadPosts()
    }
}



