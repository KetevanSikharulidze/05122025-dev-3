package com.example.a05122025_dev_3.models

data class JokeState(
    val jokeText: String? = null,
    val isLoading : Boolean = false,
    val error: String? = null
)