package com.expertapps.iostest.data.repository

import com.expertapps.iostest.data.network.ApiService
import com.expertapps.iostest.domain.model.Comment
import com.expertapps.iostest.domain.model.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface PostRepository {
    fun getAllPosts(): Flow<Result<List<Post>>>
    fun getPost(id: Int): Flow<Result<Post>>
    fun getComments(postId: Int): Flow<Result<List<Comment>>>
    suspend fun createPost(post: Post): Result<Post>
    suspend fun deletePost(id: Int): Result<Unit>
}

class PostRepositoryImpl(
    private val apiService: ApiService
) : PostRepository {
    
    override fun getAllPosts(): Flow<Result<List<Post>>> = flow {
        try {
            val posts = apiService.getPosts()
            emit(Result.success(posts))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    override fun getPost(id: Int): Flow<Result<Post>> = flow {
        try {
            val post = apiService.getPost(id)
            emit(Result.success(post))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    override fun getComments(postId: Int): Flow<Result<List<Comment>>> = flow {
        try {
            val comments = apiService.getComments(postId)
            emit(Result.success(comments))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    override suspend fun createPost(post: Post): Result<Post> {
        return try {
            val createdPost = apiService.createPost(post)
            Result.success(createdPost)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deletePost(id: Int): Result<Unit> {
        return try {
            apiService.deletePost(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}



