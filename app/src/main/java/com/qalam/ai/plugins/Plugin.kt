package com.qalam.ai.plugins

/**
 * Basic plugin contract.
 * A plugin can register pages, commands, or AI agents.
 */
interface Plugin {
    val id: String
    val name: String
    fun onLoad()
    fun onUnload()
}
