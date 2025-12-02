package com.expertapps.iostest.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Home : Screen()
    
    @Serializable
    data object Tasks : Screen()
    
    @Serializable
    data object Notes : Screen()
    
    @Serializable
    data object Profile : Screen()
    
    @Serializable
    data object Posts : Screen()
    
    @Serializable
    data object Albums : Screen()
}

