package tw.com.ts.tsnovelette.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import tw.com.ts.tsnovelette.data.CloudflareSolver
import tw.com.ts.tsnovelette.data.RemoteDataSource
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.domain.NovelRepository
import tw.com.ts.tsnovelette.domain.NovelSiteRepository
import tw.com.ts.tsnovelette.domain.UserPreferencesRepository
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val novelSiteRepository: NovelSiteRepository,
    private val repository: NovelRepository,
    private val cloudflareSolver: CloudflareSolver,
    private val userPrefs: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState

    val searchHistory = novelSiteRepository.getSearchHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val showDebugInfo = userPrefs.showDebugInfo
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    // 關鍵優化：監聽本地資料庫的所有追蹤小說，確保搜尋結果中的「進度標籤」與收藏狀態即時更新
    private val trackedNovels = repository.getFavoriteNovels()
        .combine(repository.getHistoryNovels()) { fav, hist -> fav + hist }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private var searchJob: kotlinx.coroutines.Job? = null
    private val siteResultsMap = mutableMapOf<String, Pair<List<Novel>, Long>>()
    private val siteErrors = mutableMapOf<String, String>()
    private var lastQuery: String = ""
    private var lastSearchTime: Long = 0

    init {
        cloudflareSolver.verificationResult
            .debounce(2500) 
            .onEach { (site, _) ->
                if (lastQuery.isNotEmpty()) search(lastQuery, isAutoRetry = true)
            }
            .launchIn(viewModelScope)

        // 監聽本地資料變動，自動刷新搜尋結果的狀態
        viewModelScope.launch {
            trackedNovels.collect {
                updateUiWithSortedResults()
            }
        }
    }

    fun search(query: String, isAutoRetry: Boolean = false, isAuthorSearch: Boolean = false) {
        if (query.isBlank()) return
        val now = System.currentTimeMillis()
        if (isAutoRetry && now - lastSearchTime < 3000) return
        lastSearchTime = now; lastQuery = query
        searchJob?.cancel()
        if (!isAutoRetry) {
            siteResultsMap.clear(); siteErrors.clear()
            _uiState.value = SearchUiState.Loading
            viewModelScope.launch { novelSiteRepository.addSearchHistory(query) }
        }
        searchJob = viewModelScope.launch {
            remoteDataSource.searchStream(query, isAuthorSearch).collect { update ->
                when (update) {
                    is RemoteDataSource.SearchUpdate.Results -> {
                        siteResultsMap[update.site] = Pair(update.novels, update.duration)
                        updateUiWithSortedResults()
                    }
                    is RemoteDataSource.SearchUpdate.Error -> {
                        siteErrors[update.site] = update.message
                        updateUiWithSortedResults()
                    }
                }
            }
            if (siteResultsMap.isEmpty()) _uiState.value = SearchUiState.Error("未找到內容")
            else updateUiWithSortedResults()
            printResultsAsJson(query)
        }
    }

    private fun updateUiWithSortedResults() {
        val rawList = siteResultsMap.entries.sortedBy { it.value.second }.flatMap { it.value.first }
        
        // 將搜尋到的結果與本地資料庫比對，同步收藏與閱讀進度
        val syncedList = rawList.distinctBy { it.url }.map { novel ->
            trackedNovels.value.find { it.url == novel.url || normalize(it.url) == normalize(novel.url) } ?: novel
        }
        
        _uiState.value = SearchUiState.Success(syncedList, siteErrors.toMap())
    }

    private fun normalize(url: String): String = url.replace("https://", "").replace("http://", "").replace("www.", "").removeSuffix("/")

    private fun printResultsAsJson(query: String) {
        try {
            val root = JSONObject(); root.put("query", query)
            val arr = JSONArray()
            siteResultsMap.forEach { (s, d) ->
                val o = JSONObject(); o.put("site", s); o.put("dur", d.second)
                val ns = JSONArray(); d.first.forEach { n -> ns.put(n.title) }; o.put("novels", ns)
                arr.put(o)
            }
            root.put("performance", arr)
            android.util.Log.i("SEARCH_PERFORMANCE", root.toString(2))
        } catch (e: Exception) {}
    }

    fun searchByAuthor(authorName: String) = search(authorName, isAuthorSearch = true)

    fun toggleFavorite(novel: Novel) {
        viewModelScope.launch {
            repository.toggleFavorite(novel)
        }
    }
}

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    data class Success(val novels: List<Novel>, val errors: Map<String, String>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}
