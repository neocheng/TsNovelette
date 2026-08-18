package tw.com.ts.tsnovelette.domain

import kotlinx.coroutines.flow.Flow

interface NovelSiteRepository {
    fun getAllSites(): Flow<List<NovelSite>>
    suspend fun updateSiteStatus(id: Int, enabled: Boolean)
    suspend fun initializeSitesIfEmpty()
    
    fun getSearchHistory(): Flow<List<SearchHistory>>
    suspend fun addSearchHistory(keyword: String)
    suspend fun clearSearchHistory()
    suspend fun updateSiteUrls()
}
