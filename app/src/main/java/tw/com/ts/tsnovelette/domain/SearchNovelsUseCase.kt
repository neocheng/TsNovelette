package tw.com.ts.tsnovelette.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import tw.com.ts.tsnovelette.data.RemoteDataSource
import javax.inject.Inject

class SearchNovelsUseCase @Inject constructor(
    private val repository: NovelRepository
) {
    operator fun invoke(query: String): Flow<RemoteDataSource.SearchUpdate> {
        if (query.isBlank()) return flowOf()
        return repository.searchNovels(query)
    }
}
