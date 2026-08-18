package tw.com.ts.tsnovelette.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [NovelEntity::class, AuthorEntity::class, NovelSiteEntity::class, SearchHistoryEntity::class], 
    version = 5, 
    exportSchema = false
)
abstract class NovelDatabase : RoomDatabase() {
    abstract fun novelDao(): NovelDao
    abstract fun novelSiteDao(): NovelSiteDao
}
