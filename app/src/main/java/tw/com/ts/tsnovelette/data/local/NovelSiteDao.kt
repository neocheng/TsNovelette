package tw.com.ts.tsnovelette.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NovelSiteDao {
    @Query("SELECT * FROM novel_sites ORDER BY name ASC")
    fun getAllSites(): Flow<List<NovelSiteEntity>>

    @Query("SELECT * FROM novel_sites WHERE isEnabled = 1")
    suspend fun getEnabledSites(): List<NovelSiteEntity>

    @Query("UPDATE novel_sites SET isEnabled = :enabled WHERE id = :id")
    suspend fun updateSiteStatus(id: Int, enabled: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSites(sites: List<NovelSiteEntity>)
    
    @Query("SELECT COUNT(*) FROM novel_sites")
    suspend fun getCount(): Int

    // 搜尋歷史相關
    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 10")
    fun getSearchHistory(): Flow<List<SearchHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSearchHistory(history: SearchHistoryEntity)

    @Query("DELETE FROM search_history")
    suspend fun clearHistory()
}
