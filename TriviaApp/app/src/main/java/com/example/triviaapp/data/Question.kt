package com.example.triviaapp.data

data class Question(
    val text: String,
    val option: List<String>,
    val answer: String
)