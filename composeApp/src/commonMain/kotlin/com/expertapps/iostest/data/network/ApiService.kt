package com.expertapps.iostest.data.network

import com.expertapps.iostest.domain.model.Album
import com.expertapps.iostest.domain.model.Comment
import com.expertapps.iostest.domain.model.Photo
import com.expertapps.iostest.domain.model.Post
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class ApiService(private val client: HttpClient) {
    
    // Posts
    suspend fun getPosts(): List<Post> {
        return client.get("posts").body()
    }
    
    suspend fun getPost(id: Int): Post {
        return client.get("posts/$id").body()
    }
    
    suspend fun createPost(post: Post): Post {
        return client.post("posts") {
            setBody(post)
        }.body()
    }
    
    suspend fun updatePost(id: Int, post: Post): Post {
        return client.put("posts/$id") {
            setBody(post)
        }.body()
    }
    
    suspend fun deletePost(id: Int) {
        client.delete("posts/$id")
    }
    
    // Comments
    suspend fun getComments(postId: Int): List<Comment> {
        return client.get("posts/$postId/comments").body()
    }
    
    // Albums
    suspend fun getAlbums(): List<Album> {
        return client.get("albums").body()
    }
    
    suspend fun getAlbum(id: Int): Album {
        return client.get("albums/$id").body()
    }
    
    // Photos
    suspend fun getPhotos(albumId: Int): List<Photo> {
        return client.get("albums/$albumId/photos").body()
    }
}



