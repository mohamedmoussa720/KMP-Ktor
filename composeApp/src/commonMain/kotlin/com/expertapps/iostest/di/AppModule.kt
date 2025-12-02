package com.expertapps.iostest.di

import com.expertapps.iostest.data.repository.NoteRepository
import com.expertapps.iostest.data.repository.NoteRepositoryImpl
import com.expertapps.iostest.data.repository.TaskRepository
import com.expertapps.iostest.data.repository.TaskRepositoryImpl
import com.expertapps.iostest.data.repository.UserRepository
import com.expertapps.iostest.data.repository.UserRepositoryImpl
import com.expertapps.iostest.domain.usecase.GetAllNotesUseCase
import com.expertapps.iostest.domain.usecase.GetAllTasksUseCase
import com.expertapps.iostest.domain.usecase.GetCurrentUserUseCase
import com.expertapps.iostest.domain.usecase.ToggleTaskCompletionUseCase
import com.expertapps.iostest.presentation.home.HomeViewModel
import com.expertapps.iostest.presentation.notes.NotesViewModel
import com.expertapps.iostest.presentation.profile.ProfileViewModel
import com.expertapps.iostest.presentation.tasks.TasksViewModel
import com.expertapps.iostest.data.network.ApiService
import com.expertapps.iostest.data.network.HttpClientFactory
import com.expertapps.iostest.data.repository.AlbumRepository
import com.expertapps.iostest.data.repository.AlbumRepositoryImpl
import com.expertapps.iostest.data.repository.PostRepository
import com.expertapps.iostest.data.repository.PostRepositoryImpl
import com.expertapps.iostest.domain.usecase.GetAlbumsUseCase
import com.expertapps.iostest.domain.usecase.GetPostsUseCase
import com.expertapps.iostest.presentation.albums.AlbumsViewModel
import com.expertapps.iostest.presentation.posts.PostsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    // Network
    single { HttpClientFactory.create() }
    singleOf(::ApiService)

    // Repositories
    singleOf(::UserRepositoryImpl) bind UserRepository::class
    singleOf(::TaskRepositoryImpl) bind TaskRepository::class
    singleOf(::NoteRepositoryImpl) bind NoteRepository::class
    singleOf(::PostRepositoryImpl) bind PostRepository::class
    singleOf(::AlbumRepositoryImpl) bind AlbumRepository::class

    // Use Cases
    singleOf(::GetCurrentUserUseCase)
    singleOf(::GetAllTasksUseCase)
    singleOf(::GetAllNotesUseCase)
    singleOf(::ToggleTaskCompletionUseCase)
    singleOf(::GetPostsUseCase)
    singleOf(::GetAlbumsUseCase)

    // ViewModels (as singletons to avoid Android-specific SavedStateHandle on iOS)
    singleOf(::HomeViewModel)
    singleOf(::TasksViewModel)
    singleOf(::NotesViewModel)
    singleOf(::ProfileViewModel)
    singleOf(::PostsViewModel)
    singleOf(::AlbumsViewModel)
}

