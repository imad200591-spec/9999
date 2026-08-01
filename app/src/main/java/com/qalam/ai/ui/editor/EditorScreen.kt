package com.qalam.ai.ui.editor

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.TextView
import io.noties.markwon.Markwon
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun EditorScreen(novelId: String, vm: EditorViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val markwon = remember { Markwon.create(context) }

    var text by remember { mutableStateOf(TextFieldValue("Write your chapter here...")) }
    Scaffold(topBar = { TopAppBar(title = { Text("Editor") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { vm.saveDraft(novelId, text.text) }) { Text("Save") }
        }) { inner ->
        Column(modifier = Modifier.padding(inner).padding(12.dp)) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                label = { Text("Markdown Editor") }
            )
            Spacer(Modifier.height(8.dp))
            Text("Preview:", style = MaterialTheme.typography.titleSmall)
            Surface(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                AndroidView(factory = { ctx ->
                    TextView(ctx).apply {
                        setTextIsSelectable(true)
                        markwon.setMarkdown(this, text.text)
                    }
                }, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
