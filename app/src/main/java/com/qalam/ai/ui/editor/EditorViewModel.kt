package com.qalam.ai.ui.editor

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import javax.inject.Inject

@HiltViewModel
class EditorViewModel @Inject constructor() : ViewModel() {
    private val _saving = MutableStateFlow(false)
    val saving = _saving.asStateFlow()

    fun saveDraft(novelId: String, text: String) {
        viewModelScope.launch {
            _saving.value = true
            // TODO: save to Room as Chapter entity. For now simulate save.
            delay(300)
            _saving.value = false
        }
    }
}
