package com.expertapps.iostest.data.repository

import com.expertapps.iostest.data.network.ApiService
import com.expertapps.iostest.domain.model.Album
import com.expertapps.iostest.domain.model.Photo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface AlbumRepository {
    fun getAllAlbums(): Flow<Result<List<Album>>>
    fun getAlbum(id: Int): Flow<Result<Album>>
    fun getPhotos(albumId: Int): Flow<Result<List<Photo>>>
}

class AlbumRepositoryImpl(
    private val apiService: ApiService
) : AlbumRepository {
    
    override fun getAllAlbums(): Flow<Result<List<Album>>> = flow {
        try {
            val albums = apiService.getAlbums()
            emit(Result.success(albums))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    override fun getAlbum(id: Int): Flow<Result<Album>> = flow {
        try {
            val album = apiService.getAlbum(id)
            emit(Result.success(album))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    override fun getPhotos(albumId: Int): Flow<Result<List<Photo>>> = flow {
        try {
            val photos = apiService.getPhotos(albumId)
            emit(Result.success(photos))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}



