package com.example.aicontentassistant.core.nodes

import com.example.aicontentassistant.core.api.OpenAIApi
import com.example.aicontentassistant.core.model.ContentState
import com.example.aicontentassistant.core.model.Message
import com.example.aicontentassistant.core.model.OpenAIRequest

class PersonaNode(private val api: OpenAIApi, private val apiKey: String) : BaseNode {
    override suspend fun process(state: ContentState): ContentState {
        val prompt = "Based on this research: ${state.researchResult}, define a target audience persona and a tone of voice for the content."
        val request = OpenAIRequest(
            messages = listOf(
                Message("system", "You are an expert marketing strategist."),
                Message("user", prompt)
            )
        )
        val response = api.generateContent("Bearer $apiKey", request)
        return state.copy(personaProfile = response.choices.firstOrNull()?.message?.content)
    }
}
