package tw.com.ts.tsnovelette.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import tw.com.ts.tsnovelette.domain.UserPreferencesRepository
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

@Singleton
class UserPreferencesRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : UserPreferencesRepository {

    private val KEY_FONT_SIZE = intPreferencesKey("font_size")
    private val KEY_IS_TRADITIONAL = booleanPreferencesKey("is_traditional")
    private val KEY_FONT_FAMILY = stringPreferencesKey("font_family")
    private val KEY_IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
    private val KEY_THEME_NAME = stringPreferencesKey("theme_name")
    private val KEY_SHOW_DEBUG_INFO = booleanPreferencesKey("show_debug_info")

    override val fontSize: Flow<Int> = context.dataStore.data.map { it[KEY_FONT_SIZE] ?: 20 }
    override val isTraditional: Flow<Boolean> = context.dataStore.data.map { it[KEY_IS_TRADITIONAL] ?: true }
    override val fontFamily: Flow<String> = context.dataStore.data.map { it[KEY_FONT_FAMILY] ?: "Serif" }
    override val isDarkMode: Flow<Boolean> = context.dataStore.data.map { it[KEY_IS_DARK_MODE] ?: false }
    override val themeName: Flow<String> = context.dataStore.data.map { it[KEY_THEME_NAME] ?: "Paper" }
    override val showDebugInfo: Flow<Boolean> = context.dataStore.data.map { it[KEY_SHOW_DEBUG_INFO] ?: false }

    override suspend fun setFontSize(size: Int) {
        context.dataStore.edit { it[KEY_FONT_SIZE] = size }
    }

    override suspend fun setIsTraditional(isTraditional: Boolean) {
        context.dataStore.edit { it[KEY_IS_TRADITIONAL] = isTraditional }
    }

    override suspend fun setFontFamily(family: String) {
        context.dataStore.edit { it[KEY_FONT_FAMILY] = family }
    }

    override suspend fun setIsDarkMode(isDarkMode: Boolean) {
        context.dataStore.edit { it[KEY_IS_DARK_MODE] = isDarkMode }
    }

    override suspend fun setThemeName(name: String) {
        context.dataStore.edit { it[KEY_THEME_NAME] = name }
    }

    override suspend fun setShowDebugInfo(show: Boolean) {
        context.dataStore.edit { it[KEY_SHOW_DEBUG_INFO] = show }
    }
}
