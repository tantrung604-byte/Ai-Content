package com.example.aicontentassistant.core.nodes

import com.example.aicontentassistant.core.api.OpenAIApi
import com.example.aicontentassistant.core.model.ContentState
import com.example.aicontentassistant.core.model.Message
import com.example.aicontentassistant.core.model.OpenAIRequest

class StorytellingNode(private val api: OpenAIApi, private val apiKey: String) : BaseNode {
    override suspend fun process(state: ContentState): ContentState {
        val prompt = "Create a compelling narrative structure or storyboard based on the following research and persona:\nResearch: ${state.researchResult}\nPersona: ${state.personaProfile}"
        val request = OpenAIRequest(
            messages = listOf(
                Message("system", "You are a master storyteller."),
                Message("user", prompt)
            )
        )
        val response = api.generateContent("Bearer $apiKey", request)
        return state.copy(storyboard = response.choices.firstOrNull()?.message?.content)
    }
}
