package com.example.myapplication.api

import com.example.myapplication.model.QuizCategory
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface QuizApiService {

    @GET("api/categories")
    suspend fun getAllCategories(): Response<List<QuizCategory>>

    @GET("api/categories/{id}")
    suspend fun getCategoryById(@Path("id") id: Int): Response<QuizCategory>
}
