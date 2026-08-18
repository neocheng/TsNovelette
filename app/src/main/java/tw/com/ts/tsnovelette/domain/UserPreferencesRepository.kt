package tw.com.ts.tsnovelette.domain

import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val fontSize: Flow<Int>
    val isTraditional: Flow<Boolean>
    val fontFamily: Flow<String>
    val isDarkMode: Flow<Boolean>
    val themeName: Flow<String>
    val showDebugInfo: Flow<Boolean>

    suspend fun setFontSize(size: Int)
    suspend fun setIsTraditional(isTraditional: Boolean)
    suspend fun setFontFamily(family: String)
    suspend fun setIsDarkMode(isDarkMode: Boolean)
    suspend fun setThemeName(name: String)
    suspend fun setShowDebugInfo(show: Boolean)
}
