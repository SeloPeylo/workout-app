package com.example.workouttracker.data.network

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface LlmApiService {

    @POST("v1/completions")
    suspend fun getWorkoutAdvice(
        @Header("Authorization") apiKey: String,
        @Body request: LlmRequest
    ): LlmResponse

    companion object {
        const val BASE_URL = "https://api.openai.com/"
    }
}
