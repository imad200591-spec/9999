package com.qalam.ai.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.qalam.ai.ui.editor.EditorScreen
import com.qalam.ai.ui.novels.NovelListScreen

@Composable
fun QalamApp() {
    MaterialTheme {
        val nav = rememberNavController()
        NavHost(navController = nav, startDestination = "novels") {
            composable("novels") { NovelListScreen(onOpen = { id -> nav.navigate("editor/$id") }) }
            composable("editor/{novelId}") { backStack ->
                val id = backStack.arguments?.getString("novelId") ?: ""
                EditorScreen(novelId = id)
            }
        }
    }
}
