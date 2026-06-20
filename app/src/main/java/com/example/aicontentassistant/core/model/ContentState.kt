package com.example.aicontentassistant.core.model

/**
 * State object representing the content generation lifecycle.
 * Mimics the LangGraph state dict.
 */
data class ContentState(
    val topic: String = "",
    val platforms: List<Platform> = emptyList(),
    val researchResult: String? = null,
    val personaProfile: String? = null,
    val storyboard: String? = null,
    val facebookContent: String? = null,
    val zaloContent: String? = null,
    val videoScript: String? = null,
    val currentStep: Step = Step.IDLE,
    val error: String? = null
)

enum class Platform {
    FACEBOOK, ZALO, VIDEO
}

enum class Step {
    IDLE, RESEARCHING, CREATING_PERSONA, STORYTELLING, GENERATING_PLATFORM_CONTENT, COMPLETED, ERROR
}
