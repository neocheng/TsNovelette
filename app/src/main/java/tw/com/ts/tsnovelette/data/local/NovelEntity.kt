package tw.com.ts.tsnovelette.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fav_novels")
data class NovelEntity(
    @PrimaryKey val url: String,
    val title: String,
    val author: String,
    val coverUrl: String,
    val source: String,
    val lastChapter: String,
    val lastReadChapterUrl: String,
    val lastReadPosition: Int,
    val lastReadTime: Long,
    val isFavorite: Boolean = false
)

@Entity(tableName = "fav_authors")
data class AuthorEntity(
    @PrimaryKey val name: String,
    val source: String,
    val latestNovelTitle: String,
    val latestChapter: String,
    val updateTime: Long
)
