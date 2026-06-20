package com.example.aicontentassistant.core.api

import com.example.aicontentassistant.core.model.OpenAIRequest
import com.example.aicontentassistant.core.model.OpenAIResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface OpenAIApi {
    @POST("v1/chat/completions")
    suspend fun generateContent(
        @Header("Authorization") token: String,
        @Body request: OpenAIRequest
    ): OpenAIResponse
}
