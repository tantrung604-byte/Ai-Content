package com.example.aicontentassistant.core.graph

import com.example.aicontentassistant.core.model.ContentState
import com.example.aicontentassistant.core.model.Step
import com.example.aicontentassistant.core.nodes.BaseNode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Orchestrates the execution of AI nodes.
 */
class GraphOrchestrator(
    private val researchNode: BaseNode,
    private val personaNode: BaseNode,
    private val storyNode: BaseNode,
    private val platformNode: BaseNode
) {
    private val _state = MutableStateFlow(ContentState())
    val state = _state.asStateFlow()

    fun reset() {
        _state.value = ContentState()
    }

    suspend fun start(topic: String, platforms: List<com.example.aicontentassistant.core.model.Platform>) {
        _state.value = ContentState(topic = topic, platforms = platforms, currentStep = Step.RESEARCHING)

        try {
            // 1. Research
            val afterResearch = researchNode.process(_state.value)
            _state.value = afterResearch.copy(currentStep = Step.CREATING_PERSONA)

            // 2. Persona
            val afterPersona = personaNode.process(_state.value)
            _state.value = afterPersona.copy(currentStep = Step.STORYTELLING)

            // 3. Storytelling
            val afterStory = storyNode.process(_state.value)
            _state.value = afterStory.copy(currentStep = Step.GENERATING_PLATFORM_CONTENT)

            // 4. Platform Content
            val finalState = platformNode.process(_state.value)
            _state.value = finalState.copy(currentStep = Step.COMPLETED)

        } catch (e: Exception) {
            _state.update { it.copy(currentStep = Step.ERROR, error = e.message ?: "Unknown error") }
        }
    }
}
