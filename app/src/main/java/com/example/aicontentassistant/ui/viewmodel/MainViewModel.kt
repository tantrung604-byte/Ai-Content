package com.example.aicontentassistant.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aicontentassistant.core.api.OpenAIApi
import com.example.aicontentassistant.core.graph.GraphOrchestrator
import com.example.aicontentassistant.core.model.Platform
import com.example.aicontentassistant.core.nodes.*
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    
    // In a real app, use Hilt for DI and secure the API Key
    private val apiKey = "YOUR_API_KEY" 
    
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.openai.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        
    private val api = retrofit.create(OpenAIApi::class.java)
    
    private val orchestrator = GraphOrchestrator(
        researchNode = ResearchNode(api, apiKey),
        personaNode = PersonaNode(api, apiKey),
        storyNode = StorytellingNode(api, apiKey),
        platformNode = PlatformNode(api, apiKey)
    )
    
    val uiState: StateFlow<com.example.aicontentassistant.core.model.ContentState> = orchestrator.state

    fun generateContent(topic: String, selectedPlatforms: List<Platform>) {
        viewModelScope.launch {
            orchestrator.start(topic, selectedPlatforms)
        }
    }

    fun reset() {
        orchestrator.reset()
    }
}
