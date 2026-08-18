package tw.com.ts.tsnovelette.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import tw.com.ts.tsnovelette.data.local.AuthorEntity
import tw.com.ts.tsnovelette.data.local.NovelDao
import tw.com.ts.tsnovelette.data.local.NovelEntity
import tw.com.ts.tsnovelette.domain.Author
import tw.com.ts.tsnovelette.domain.Chapter
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.domain.NovelRepository
import javax.inject.Inject

class NovelRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val novelDao: NovelDao
) : NovelRepository {

    override fun searchNovels(query: String): Flow<RemoteDataSource.SearchUpdate> {
        return remoteDataSource.searchStream(query)
    }

    override suspend fun searchByAuthor(authorName: String): List<Novel> {
        return remoteDataSource.searchByAuthor(authorName)
    }

    override suspend fun getNovelDetails(url: String): Novel {
        val local = novelDao.getNovelByUrl(url)
        return local?.toDomain() ?: Novel(url, "Detail", "Author", "", "Source")
    }

    override suspend fun getChapters(novelUrl: String): List<Chapter> {
        return remoteDataSource.fetchChapterList(novelUrl)
    }

    override suspend fun getChapterContent(chapterUrl: String): Chapter {
        return remoteDataSource.fetchChapterContent(chapterUrl)
    }

    override fun getFavoriteNovels(): Flow<List<Novel>> {
        return novelDao.getFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getHistoryNovels(): Flow<List<Novel>> {
        return novelDao.getReadingHistory().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun toggleFavorite(novel: Novel) {
        val local = novelDao.getNovelByUrl(novel.url)
        if (local == null) {
            novelDao.insertNovel(novel.copy(isFavorite = true).toEntity())
        } else {
            novelDao.updateFavoriteStatus(novel.url, !local.isFavorite)
        }
    }

    override suspend fun updateReadingProgress(novel: Novel, chapterUrl: String, position: Int) {
        val local = novelDao.getNovelByUrl(novel.url)
        val time = System.currentTimeMillis()
        if (local == null) {
            // 如果本地沒資料（例如搜尋進來的），插入新資料並包含基本資訊，避免被空值覆蓋
            novelDao.insertNovel(novel.copy(
                lastReadChapterUrl = chapterUrl,
                lastReadPosition = position,
                lastReadTime = time
            ).toEntity())
        } else {
            // 關鍵：使用精準更新，只動進度相關欄位
            novelDao.updateReadingProgress(novel.url, chapterUrl, position, time)
        }
    }

    override fun getFavoriteAuthors(): Flow<List<Author>> {
        return novelDao.getFavorites().map { emptyList() } // 暫不實作
    }

    override suspend fun addFavoriteAuthor(author: Author) {}
    override suspend fun removeFavoriteAuthor(author: Author) {}

    private fun NovelEntity.toDomain() = Novel(
        url = url, title = title, author = author, coverUrl = coverUrl, source = source,
        latestChapter = lastChapter, lastReadChapterUrl = lastReadChapterUrl,
        lastReadPosition = lastReadPosition, lastReadTime = lastReadTime, isFavorite = isFavorite
    )

    private fun Novel.toEntity() = NovelEntity(
        url = url, title = title, author = author, coverUrl = coverUrl, source = source,
        lastChapter = latestChapter, lastReadChapterUrl = lastReadChapterUrl,
        lastReadPosition = lastReadPosition, lastReadTime = lastReadTime, isFavorite = isFavorite
    )
}
