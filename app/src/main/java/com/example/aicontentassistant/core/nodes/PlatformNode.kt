package com.example.aicontentassistant.core.nodes

import com.example.aicontentassistant.core.api.OpenAIApi
import com.example.aicontentassistant.core.model.ContentState
import com.example.aicontentassistant.core.model.Message
import com.example.aicontentassistant.core.model.OpenAIRequest
import com.example.aicontentassistant.core.model.Platform

class PlatformNode(private val api: OpenAIApi, private val apiKey: String) : BaseNode {
    override suspend fun process(state: ContentState): ContentState {
        var currentState = state
        
        for (platform in state.platforms) {
            val prompt = when (platform) {
                Platform.FACEBOOK -> "Write a professional and engaging Facebook post based on this storyboard: ${state.storyboard}. Include emojis and hashtags."
                Platform.ZALO -> "Write a concise and friendly Zalo message based on this storyboard: ${state.storyboard}."
                Platform.VIDEO -> "Create a short video script (30-60 seconds) based on this storyboard: ${state.storyboard}. Include visual cues."
            }
            
            val request = OpenAIRequest(
                messages = listOf(
                    Message("system", "You are a social media expert."),
                    Message("user", prompt)
                )
            )
            
            val response = api.generateContent("Bearer $apiKey", request)
            val content = response.choices.firstOrNull()?.message?.content
            
            currentState = when (platform) {
                Platform.FACEBOOK -> currentState.copy(facebookContent = content)
                Platform.ZALO -> currentState.copy(zaloContent = content)
                Platform.VIDEO -> currentState.copy(videoScript = content)
            }
        }
        
        return currentState
    }
}
