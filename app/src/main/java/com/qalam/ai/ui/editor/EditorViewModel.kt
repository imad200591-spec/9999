package com.qalam.ai.ui.editor

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.qalam.ai.data.repository.ChapterRepository
import javax.inject.Inject

@HiltViewModel
class EditorViewModel @Inject constructor(
    private val chapterRepo: ChapterRepository
) : ViewModel() {
    private val _saving = MutableStateFlow(false)
    val saving = _saving.asStateFlow()

    fun saveDraft(novelId: String, text: String) {
        viewModelScope.launch {
            _saving.value = true
            chapterRepo.saveChapter(novelId, "Chapter", text)
            _saving.value = false
        }
    }
}
