package tw.com.ts.tsnovelette.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NovelDao {
    @Query("SELECT * FROM fav_novels WHERE isFavorite = 1")
    fun getFavorites(): Flow<List<NovelEntity>>

    @Query("SELECT * FROM fav_novels WHERE lastReadChapterUrl != '' ORDER BY lastReadTime DESC")
    fun getReadingHistory(): Flow<List<NovelEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNovel(novel: NovelEntity)

    @Update
    suspend fun updateNovel(novel: NovelEntity)

    @Query("SELECT * FROM fav_novels WHERE url = :url LIMIT 1")
    suspend fun getNovelByUrl(url: String): NovelEntity?

    @Query("UPDATE fav_novels SET lastReadChapterUrl = :chapterUrl, lastReadPosition = :position, lastReadTime = :timestamp WHERE url = :novelUrl")
    suspend fun updateReadingProgress(novelUrl: String, chapterUrl: String, position: Int, timestamp: Long)

    @Query("UPDATE fav_novels SET isFavorite = :isFavorite WHERE url = :url")
    suspend fun updateFavoriteStatus(url: String, isFavorite: Boolean)

    @Query("SELECT * FROM fav_novels")
    fun getAllTrackedNovels(): Flow<List<NovelEntity>>
}
