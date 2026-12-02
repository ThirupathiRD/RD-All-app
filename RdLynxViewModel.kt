package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.SampleCatalog
import com.example.model.GamingPerformanceMode
import com.example.model.MediaCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RdLynxUiState(
    val selectedVoicePresetId: String = SampleCatalog.voicePresets.first().id,
    val isVoicePreviewActive: Boolean = false,
    val gamingMode: GamingPerformanceMode = GamingPerformanceMode.TURBO,
    val selectedMediaCategory: MediaCategory = MediaCategory.ALL,
    val selectedSnippetId: String = SampleCatalog.devSnippets.first().id,
)

class RdLynxViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RdLynxUiState())
    val uiState: StateFlow<RdLynxUiState> = _uiState.asStateFlow()

    fun selectVoicePreset(presetId: String) {
        _uiState.update { it.copy(selectedVoicePresetId = presetId) }
    }

    fun toggleVoicePreview() {
        _uiState.update { it.copy(isVoicePreviewActive = !it.isVoicePreviewActive) }
    }

    fun selectGamingMode(mode: GamingPerformanceMode) {
        _uiState.update { it.copy(gamingMode = mode) }
    }

    fun selectMediaCategory(category: MediaCategory) {
        _uiState.update { it.copy(selectedMediaCategory = category) }
    }

    fun selectDevSnippet(snippetId: String) {
        _uiState.update { it.copy(selectedSnippetId = snippetId) }
    }
}
