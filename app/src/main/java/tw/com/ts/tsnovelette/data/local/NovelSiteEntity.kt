package tw.com.ts.tsnovelette.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "novel_sites")
data class NovelSiteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val url: String = "",
    val isEnabled: Boolean = true, // 控制搜尋時是否包含此站點
    val searchUrl: String = "",    // 站點搜尋 API 
    val encoding: String = "UTF-8"
)

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val keyword: String,
    val timestamp: Long
)
