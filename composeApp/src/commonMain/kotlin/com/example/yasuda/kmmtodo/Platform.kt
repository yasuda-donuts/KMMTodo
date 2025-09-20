package com.example.yasuda.kmmtodo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform