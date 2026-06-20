package com.example.aicontentassistant.core.nodes

import com.example.aicontentassistant.core.model.ContentState

/**
 * Interface for an AI processing node.
 * Each node takes a state and returns a new state.
 */
interface BaseNode {
    suspend fun process(state: ContentState): ContentState
}
