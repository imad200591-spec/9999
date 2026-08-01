package com.qalam.ai.ui.editor

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import io.noties.markwon.Markwon
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue

@Composable
fun EditorScreen(novelId: String, vm: EditorViewModel = viewModel()) {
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
                // Simple markdown render into a Compose Text via Markwon's node-to-html or to Spannable.
                // For brevity here we simply show raw markdown. Integration: use AndroidView with TextView + Markwon.setMarkdown(textView, text)
                Text(text = text.text)
            }
        }
    }
}
