package tw.com.ts.tsnovelette.ui.chapters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.domain.Chapter
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.domain.NovelRepository
import javax.inject.Inject

@HiltViewModel
class ChapterListViewModel @Inject constructor(
    private val repository: NovelRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ChapterListUiState>(ChapterListUiState.Loading)
    val uiState: StateFlow<ChapterListUiState> = _uiState.asStateFlow()

    fun loadChapters(novel: Novel) {
        viewModelScope.launch {
            _uiState.value = ChapterListUiState.Loading
            try {
                val chapters = repository.getChapters(novel.url)
                if (chapters.isEmpty()) {
                    _uiState.value = ChapterListUiState.Error("找不到任何章節，請嘗試切換來源")
                } else {
                    _uiState.value = ChapterListUiState.Success(chapters)
                }
            } catch (e: Exception) {
                _uiState.value = ChapterListUiState.Error(e.message ?: "加載失敗")
            }
        }
    }
}

sealed class ChapterListUiState {
    object Loading : ChapterListUiState()
    data class Success(val chapters: List<Chapter>) : ChapterListUiState()
    data class Error(val message: String) : ChapterListUiState()
}
