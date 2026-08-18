package tw.com.ts.tsnovelette.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import tw.com.ts.tsnovelette.data.local.NovelSiteDao
import tw.com.ts.tsnovelette.data.local.NovelSiteEntity
import tw.com.ts.tsnovelette.data.local.SearchHistoryEntity
import tw.com.ts.tsnovelette.domain.NovelSite
import tw.com.ts.tsnovelette.domain.NovelSiteRepository
import tw.com.ts.tsnovelette.domain.SearchHistory
import javax.inject.Inject

class NovelSiteRepositoryImpl @Inject constructor(
    private val novelSiteDao: NovelSiteDao
) : NovelSiteRepository {

    override fun getAllSites(): Flow<List<NovelSite>> {
        return novelSiteDao.getAllSites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun updateSiteStatus(id: Int, enabled: Boolean) {
        novelSiteDao.updateSiteStatus(id, enabled)
    }

    override fun getSearchHistory(): Flow<List<SearchHistory>> {
        return novelSiteDao.getSearchHistory().map { entities ->
            entities.map { SearchHistory(it.keyword, it.timestamp) }
        }
    }

    override suspend fun addSearchHistory(keyword: String) {
        novelSiteDao.insertSearchHistory(SearchHistoryEntity(keyword, System.currentTimeMillis()))
    }

    override suspend fun clearSearchHistory() {
        novelSiteDao.clearHistory()
    }

    override suspend fun updateSiteUrls() {
        val currentSites = novelSiteDao.getAllSites().first()
        
        val newSites = listOf(
            NovelSiteEntity(name = "黃金屋中文", description = "台灣繁體首選，極速體驗", url = "https://tw.hjwzw.com", searchUrl = "https://tw.hjwzw.com/List/", encoding = "UTF-8", isEnabled = true),
            NovelSiteEntity(name = "飄天文學", description = "解析最穩定，推薦使用", url = "https://www.ptwxz.com", searchUrl = "https://www.ptwxz.com/modules/article/search.php?searchtype=articlename&searchkey=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "天天書吧", description = "內容頻繁更新，連線穩定", url = "http://www.daybook.cc", searchUrl = "http://www.daybook.cc/search.php?keyword=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "書海閣", description = "介面純淨，書源豐富", url = "https://www.shuhage.net", searchUrl = "https://www.shuhage.net/search.php?keyword=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "筆速閣", description = "搜尋反應快，經典書源", url = "https://www.bisuge.com", searchUrl = "https://www.bisuge.com/search.php?keyword=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "天涯書庫", description = "老牌經典，適合長青小說", url = "https://www.tianyashuku.com", searchUrl = "https://www.tianyashuku.com/search.php?keyword=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "筆趣閣小說", description = "資料最全的老牌書庫", url = "https://www.bqg99.com", searchUrl = "https://www.bqg99.com/s?q=", encoding = "UTF-8", isEnabled = true),
            NovelSiteEntity(name = "69書吧", description = "人氣站點，內容優質", url = "https://www.69shuba.cx", searchUrl = "https://www.69shuba.cx/modules/article/search.php?searchkey=", encoding = "GBK", isEnabled = true),
            NovelSiteEntity(name = "頂點小說", description = "搜尋極速，內容完整", url = "https://www.ddyueshu.com", searchUrl = "https://www.ddyueshu.com/search.php?q=", encoding = "UTF-8", isEnabled = true)
        )

        val sitesToInsert = newSites.map { newSite ->
            val existing = currentSites.find { it.name == newSite.name }
            if (existing != null) {
                newSite.copy(id = existing.id) 
            } else {
                newSite
            }
        }
        novelSiteDao.insertSites(sitesToInsert)
    }

    override suspend fun initializeSitesIfEmpty() {
        updateSiteUrls()
    }

    private fun NovelSiteEntity.toDomain() = NovelSite(
        id = id, name = name, description = description, url = url,
        isEnabled = isEnabled, searchUrl = searchUrl, encoding = encoding
    )
}
