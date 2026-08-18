package tw.com.ts.tsnovelette.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import tw.com.ts.tsnovelette.data.local.NovelDao
import tw.com.ts.tsnovelette.data.local.NovelDatabase
import tw.com.ts.tsnovelette.data.local.NovelSiteDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NovelDatabase {
        return Room.databaseBuilder(
            context,
            NovelDatabase::class.java,
            "novel_db"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideNovelDao(database: NovelDatabase): NovelDao {
        return database.novelDao()
    }

    @Provides
    fun provideNovelSiteDao(database: NovelDatabase): NovelSiteDao {
        return database.novelSiteDao()
    }
}
