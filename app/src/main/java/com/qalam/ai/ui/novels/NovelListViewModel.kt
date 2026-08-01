package com.qalam.ai.ui.novels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qalam.ai.data.repository.NovelRepository
import com.qalam.ai.domain.models.Novel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NovelListViewModel @Inject constructor(
    private val repo: NovelRepository
) : ViewModel() {

    val novels: StateFlow<List<Novel>> = repo.getAll()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun createSampleNovel() {
        viewModelScope.launch {
            repo.create("Untitled Novel")
        }
    }
}
