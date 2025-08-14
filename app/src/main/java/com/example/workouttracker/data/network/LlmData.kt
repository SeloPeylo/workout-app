package com.example.workouttracker.data.network

data class LlmRequest(
    val prompt: String,
    val maxTokens: Int = 150
)

data class LlmResponse(
    val choices: List<Choice>
)

data class Choice(
    val text: String
)
