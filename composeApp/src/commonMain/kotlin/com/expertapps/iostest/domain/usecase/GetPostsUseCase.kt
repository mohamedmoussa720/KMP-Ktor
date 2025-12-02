package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.PostRepository
import com.expertapps.iostest.domain.model.Post
import kotlinx.coroutines.flow.Flow

class GetPostsUseCase(private val repository: PostRepository) {
    operator fun invoke(): Flow<Result<List<Post>>> = repository.getAllPosts()
}



