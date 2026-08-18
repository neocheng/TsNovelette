package tw.com.ts.tsnovelette.ui.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.domain.NovelRepository
import javax.inject.Inject

@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val repository: NovelRepository
) : ViewModel() {

    // 監聽 Repository 提供的真實 Flow，確保資料庫一更新，UI 立刻同步
    val favoriteNovels: StateFlow<List<Novel>> = repository.getFavoriteNovels()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val historyNovels: StateFlow<List<Novel>> = repository.getHistoryNovels()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleFavorite(novel: Novel) {
        viewModelScope.launch {
            repository.toggleFavorite(novel)
        }
    }
}
