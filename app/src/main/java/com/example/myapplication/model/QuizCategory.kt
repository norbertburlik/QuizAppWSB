package com.example.myapplication.model

data class QuizCategory(
    val id: Int,
    val title: String,
    val subtitle: String,
    val icon: String,
    val questions: List<Question>
)
