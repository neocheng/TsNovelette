package tw.com.ts.tsnovelette.domain

import kotlinx.coroutines.flow.Flow

interface NovelRepository {
    fun searchNovels(query: String): Flow<tw.com.ts.tsnovelette.data.RemoteDataSource.SearchUpdate>
    suspend fun searchByAuthor(authorName: String): List<Novel>
    suspend fun getNovelDetails(url: String): Novel
    suspend fun getChapters(novelUrl: String): List<Chapter>
    suspend fun getChapterContent(chapterUrl: String): Chapter
    
    fun getFavoriteNovels(): Flow<List<Novel>>
    fun getHistoryNovels(): Flow<List<Novel>>
    suspend fun toggleFavorite(novel: Novel)
    suspend fun updateReadingProgress(novel: Novel, chapterUrl: String, position: Int)
    
    fun getFavoriteAuthors(): Flow<List<Author>>
    suspend fun addFavoriteAuthor(author: Author)
    suspend fun removeFavoriteAuthor(author: Author)
}
