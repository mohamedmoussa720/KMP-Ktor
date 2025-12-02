package com.expertapps.iostest

import androidx.compose.ui.window.ComposeUIViewController
import com.expertapps.iostest.di.initKoin

fun MainViewController() = ComposeUIViewController { 
    initKoin()
    App() 
}