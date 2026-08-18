package tw.com.ts.tsnovelette.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import tw.com.ts.tsnovelette.data.NovelRepositoryImpl
import tw.com.ts.tsnovelette.data.NovelSiteRepositoryImpl
import tw.com.ts.tsnovelette.data.UserPreferencesRepositoryImpl
import tw.com.ts.tsnovelette.domain.NovelRepository
import tw.com.ts.tsnovelette.domain.NovelSiteRepository
import tw.com.ts.tsnovelette.domain.UserPreferencesRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindNovelRepository(
        novelRepositoryImpl: NovelRepositoryImpl
    ): NovelRepository

    @Binds
    @Singleton
    abstract fun bindNovelSiteRepository(
        novelSiteRepositoryImpl: NovelSiteRepositoryImpl
    ): NovelSiteRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(
        userPreferencesRepositoryImpl: UserPreferencesRepositoryImpl
    ): UserPreferencesRepository
}
