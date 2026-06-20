package com.example.aicontentassistant.core.nodes

import com.example.aicontentassistant.core.api.OpenAIApi
import com.example.aicontentassistant.core.model.ContentState
import com.example.aicontentassistant.core.model.Message
import com.example.aicontentassistant.core.model.OpenAIRequest

class ResearchNode(private val api: OpenAIApi, private val apiKey: String) : BaseNode {
    override suspend fun process(state: ContentState): ContentState {
        val prompt = "Research and provide key points about the topic: ${state.topic}. Focus on trending aspects and useful facts."
        val request = OpenAIRequest(
            messages = listOf(
                Message("system", "You are a helpful research assistant."),
                Message("user", prompt)
            )
        )
        val response = api.generateContent("Bearer $apiKey", request)
        return state.copy(researchResult = response.choices.firstOrNull()?.message?.content)
    }
}
