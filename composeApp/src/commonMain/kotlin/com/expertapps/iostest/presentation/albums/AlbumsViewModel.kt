package com.expertapps.iostest.presentation.albums

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expertapps.iostest.domain.model.Album
import com.expertapps.iostest.domain.usecase.GetAlbumsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AlbumsUiState {
    data object Loading : AlbumsUiState()
    data class Success(val albums: List<Album>) : AlbumsUiState()
    data class Error(val message: String) : AlbumsUiState()
}

class AlbumsViewModel(
    private val getAlbumsUseCase: GetAlbumsUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<AlbumsUiState>(AlbumsUiState.Loading)
    val uiState: StateFlow<AlbumsUiState> = _uiState.asStateFlow()
    
    init {
        loadAlbums()
    }
    
    fun loadAlbums() {
        viewModelScope.launch {
            _uiState.value = AlbumsUiState.Loading
            getAlbumsUseCase().collect { result ->
                _uiState.value = result.fold(
                    onSuccess = { albums -> AlbumsUiState.Success(albums) },
                    onFailure = { error -> AlbumsUiState.Error(error.message ?: "Unknown error") }
                )
            }
        }
    }
    
    fun refresh() {
        loadAlbums()
    }
}



