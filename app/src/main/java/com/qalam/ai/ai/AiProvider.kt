package com.qalam.ai.ai

import kotlinx.coroutines.flow.Flow

/**
 * Unified AI provider interface.
 * Implementations must be pluggable and not modify DB directly.
 */
interface AiProvider {
    val id: String
    val displayName: String

    /**
     * Send a text prompt and receive a streaming or single response.
     * Return Flow of partial responses or a single-element flow.
     */
    fun generate(prompt: String, config: Map<String, Any> = emptyMap()): Flow<String>
}
