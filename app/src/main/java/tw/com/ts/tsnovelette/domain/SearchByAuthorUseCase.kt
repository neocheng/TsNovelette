package tw.com.ts.tsnovelette.domain

import javax.inject.Inject

class SearchByAuthorUseCase @Inject constructor(
    private val repository: NovelRepository
) {
    suspend fun execute(authorName: String): List<Novel> {
        if (authorName.isBlank()) return emptyList()
        return repository.searchByAuthor(authorName)
    }
}
