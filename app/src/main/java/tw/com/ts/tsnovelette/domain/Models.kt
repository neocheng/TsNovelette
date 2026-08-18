package tw.com.ts.tsnovelette.domain

data class Novel(
    val url: String,
    val title: String,
    val author: String,
    val coverUrl: String,
    val source: String,
    val description: String = "",
    val latestChapter: String = "",
    val lastReadChapterUrl: String = "",
    val lastReadPosition: Int = 0,
    val lastReadTime: Long = 0,
    val isFavorite: Boolean = false
)

data class Author(
    val name: String,
    val source: String,
    val novels: List<Novel> = emptyList()
)

data class Chapter(
    val url: String,
    val title: String,
    val content: String = "",
    val nextChapterUrl: String? = null,
    val prevChapterUrl: String? = null
)

data class NovelSite(
    val id: Int = 0,
    val name: String,
    val description: String,
    val url: String = "",
    val isEnabled: Boolean = true,
    val searchUrl: String = "",
    val encoding: String = "UTF-8"
)

data class SearchHistory(
    val keyword: String,
    val timestamp: Long
)
