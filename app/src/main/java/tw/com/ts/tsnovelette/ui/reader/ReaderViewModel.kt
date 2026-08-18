package tw.com.ts.tsnovelette.ui.reader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.houbb.opencc4j.util.ZhConverterUtil
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.data.RemoteDataSource
import tw.com.ts.tsnovelette.domain.Chapter
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.domain.NovelRepository
import tw.com.ts.tsnovelette.domain.UserPreferencesRepository
import javax.inject.Inject

@HiltViewModel
class ReaderViewModel @Inject constructor(
    private val repository: NovelRepository,
    private val userPrefs: UserPreferencesRepository,
    private val remoteDataSource: RemoteDataSource
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReaderUiState>(ReaderUiState.Loading)
    val uiState: StateFlow<ReaderUiState> = _uiState

    val isTraditional = userPrefs.isTraditional
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val isDarkMode = userPrefs.isDarkMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val fontSize = userPrefs.fontSize
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 20)
        
    val themeName = userPrefs.themeName
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Paper")

    val fontFamilyName = userPrefs.fontFamily
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Serif")

    private val _chapterList = MutableStateFlow<List<Chapter>>(emptyList())
    val chapterList: StateFlow<List<Chapter>> = _chapterList

    private val _currentNovel = MutableStateFlow<Novel?>(null)
    val currentNovel: StateFlow<Novel?> = _currentNovel

    private val loadedChapters = mutableListOf<Chapter>()
    private var lastSavedUrl: String = ""

    init {
        isTraditional.onEach {
            if (loadedChapters.isNotEmpty()) updateDisplayState()
        }.launchIn(viewModelScope)
    }

    fun init(novel: Novel, chapterUrl: String, initialPosition: Int = 0) {
        _currentNovel.value = novel
        loadChapter(chapterUrl, clearExisting = true, initialPosition = initialPosition)
        loadFullTOC(novel.url)
    }

    private fun loadFullTOC(novelUrl: String) {
        viewModelScope.launch {
            val chapters = repository.getChapters(novelUrl)
            val sorted = if (isReversed(chapters)) chapters.reversed() else chapters
            _chapterList.value = sorted
        }
    }

    private fun isReversed(chapters: List<Chapter>): Boolean {
        if (chapters.size < 2) return false
        val firstNum = extractNum(chapters.first().title)
        val lastNum = extractNum(chapters.last().title)
        return firstNum > lastNum && lastNum != -1
    }

    private fun extractNum(text: String): Int = "\\d+".toRegex().find(text)?.value?.toIntOrNull() ?: -1

    private fun loadChapter(url: String, clearExisting: Boolean = false, initialPosition: Int = 0) {
        if (url.isEmpty()) return
        viewModelScope.launch {
            if (clearExisting) {
                _uiState.value = ReaderUiState.Loading
                loadedChapters.clear()
            }
            try {
                val chapter = repository.getChapterContent(url)
                loadedChapters.add(chapter)
                updateDisplayState()
                
                if (clearExisting) {
                    saveProgress(url, initialPosition)
                }
                
                // 成功後啟動智慧預載：預抓下一章
                triggerPrefetch(url)
            } catch (e: Exception) {
                _uiState.value = ReaderUiState.Error(e.message ?: "無法載入章節")
            }
        }
    }
    
    private fun triggerPrefetch(currentUrl: String) {
        viewModelScope.launch {
            val index = _chapterList.value.indexOfFirst { normalize(it.url) == normalize(currentUrl) }
            if (index != -1 && index < _chapterList.value.size - 1) {
                val nextUrl = _chapterList.value[index + 1].url
                remoteDataSource.prefetchChapter(nextUrl)
            }
        }
    }

    fun loadNextChapter() {
        val lastLoaded = loadedChapters.lastOrNull() ?: return
        val currentUrl = lastLoaded.url
        val index = _chapterList.value.indexOfFirst { normalize(it.url) == normalize(currentUrl) }
        if (index != -1 && index < _chapterList.value.size - 1) {
            loadChapter(_chapterList.value[index + 1].url, clearExisting = true)
        } else if (!lastLoaded.nextChapterUrl.isNullOrEmpty()) {
            loadChapter(lastLoaded.nextChapterUrl, clearExisting = true)
        }
    }

    fun loadPrevChapter() {
        val firstLoaded = loadedChapters.firstOrNull() ?: return
        val currentUrl = firstLoaded.url
        val index = _chapterList.value.indexOfFirst { normalize(it.url) == normalize(currentUrl) }
        if (index > 0) {
            loadChapter(_chapterList.value[index - 1].url, clearExisting = true)
        } else if (!firstLoaded.prevChapterUrl.isNullOrEmpty()) {
            loadChapter(firstLoaded.prevChapterUrl!!, clearExisting = true)
        }
    }

    private fun normalize(url: String?): String = url?.replace("https://", "")?.replace("http://", "")?.replace("www.", "")?.removeSuffix("/") ?: ""

    fun setFontSize(size: Int) {
        viewModelScope.launch { userPrefs.setFontSize(size.coerceIn(12, 36)) }
    }

    fun toggleTraditional() {
        viewModelScope.launch { userPrefs.setIsTraditional(!isTraditional.value) }
    }

    fun toggleDarkMode() {
        viewModelScope.launch { userPrefs.setIsDarkMode(!isDarkMode.value) }
    }
    
    fun setTheme(name: String) {
        viewModelScope.launch { userPrefs.setThemeName(name) }
    }
    
    fun setFontFamily(name: String) {
        viewModelScope.launch { userPrefs.setFontFamily(name) }
    }

    private fun updateDisplayState() {
        val processedChapters = loadedChapters.map { chapter ->
            val title = if (isTraditional.value) try { ZhConverterUtil.toTraditional(chapter.title) } catch(e:Exception) { chapter.title } else try { ZhConverterUtil.toSimple(chapter.title) } catch(e:Exception) { chapter.title }
            val content = if (isTraditional.value) try { ZhConverterUtil.toTraditional(chapter.content) } catch(e:Exception) { chapter.content } else try { ZhConverterUtil.toSimple(chapter.content) } catch(e:Exception) { chapter.content }
            chapter.copy(title = title, content = content)
        }
        _uiState.value = ReaderUiState.Success(processedChapters)
    }

    fun saveProgress(chapterUrl: String, position: Int) {
        if (lastSavedUrl == chapterUrl && position == 0) return 
        viewModelScope.launch {
            _currentNovel.value?.let { novel ->
                repository.updateReadingProgress(novel, chapterUrl, position)
                lastSavedUrl = chapterUrl
            }
        }
    }
}

sealed class ReaderUiState {
    object Loading : ReaderUiState()
    data class Success(val chapters: List<Chapter>) : ReaderUiState()
    data class Error(val message: String) : ReaderUiState()
}
