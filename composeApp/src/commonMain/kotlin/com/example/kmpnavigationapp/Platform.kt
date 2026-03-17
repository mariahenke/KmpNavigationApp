package com.example.kmpnavigationapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform