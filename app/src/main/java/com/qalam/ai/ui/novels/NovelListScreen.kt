package com.qalam.ai.ui.novels

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.qalam.ai.domain.models.Novel

@Composable
fun NovelListScreen(onOpen: (String) -> Unit, vm: NovelListViewModel = hiltViewModel()) {
    val novels by vm.novels.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { vm.createSampleNovel() }) { Text("+") }
        }
    ) { inner ->
        LazyColumn(modifier = Modifier.padding(inner).fillMaxSize()) {
            items(novels) { n ->
                NovelRow(n, onClick = { onOpen(n.id) })
            }
        }
    }
}

@Composable
private fun NovelRow(novel: Novel, onClick: () -> Unit) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .clickable { onClick() }
        .padding(16.dp)) {
        Text(novel.title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(4.dp))
        Text("${novel.chapterCount} chapters", style = MaterialTheme.typography.bodySmall)
    }
}
