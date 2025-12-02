package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.AlbumRepository
import com.expertapps.iostest.domain.model.Album
import kotlinx.coroutines.flow.Flow

class GetAlbumsUseCase(private val repository: AlbumRepository) {
    operator fun invoke(): Flow<Result<List<Album>>> = repository.getAllAlbums()
}



