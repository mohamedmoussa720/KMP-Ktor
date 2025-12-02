package com.expertapps.iostest

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.expertapps.iostest.presentation.albums.AlbumsScreen
import com.expertapps.iostest.presentation.home.HomeScreen
import com.expertapps.iostest.presentation.notes.NotesScreen
import com.expertapps.iostest.presentation.posts.PostsScreen
import com.expertapps.iostest.presentation.profile.ProfileScreen
import com.expertapps.iostest.presentation.tasks.TasksScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

enum class AppScreen {
    HOME, TASKS, NOTES, PROFILE, POSTS, ALBUMS
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var currentScreen by remember { mutableStateOf(AppScreen.HOME) }

        when (currentScreen) {
            AppScreen.HOME -> {
                HomeScreen(
                    onNavigateToTasks = { currentScreen = AppScreen.TASKS },
                    onNavigateToNotes = { currentScreen = AppScreen.NOTES },
                    onNavigateToProfile = { currentScreen = AppScreen.PROFILE },
                    onNavigateToPosts = { currentScreen = AppScreen.POSTS },
                    onNavigateToAlbums = { currentScreen = AppScreen.ALBUMS }
                )
            }
            AppScreen.TASKS -> {
                TasksScreen(onNavigateBack = { currentScreen = AppScreen.HOME })
            }
            AppScreen.NOTES -> {
                NotesScreen(onNavigateBack = { currentScreen = AppScreen.HOME })
            }
            AppScreen.PROFILE -> {
                ProfileScreen(onNavigateBack = { currentScreen = AppScreen.HOME })
            }
            AppScreen.POSTS -> {
                PostsScreen(onNavigateBack = { currentScreen = AppScreen.HOME })
            }
            AppScreen.ALBUMS -> {
                AlbumsScreen(onNavigateBack = { currentScreen = AppScreen.HOME })
            }
        }
    }
}