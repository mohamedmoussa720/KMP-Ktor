package com.expertapps.iostest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform