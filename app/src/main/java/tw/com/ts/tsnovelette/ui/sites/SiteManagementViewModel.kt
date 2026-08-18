package tw.com.ts.tsnovelette.ui.sites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.domain.NovelSite
import tw.com.ts.tsnovelette.domain.NovelSiteRepository
import javax.inject.Inject

@HiltViewModel
class SiteManagementViewModel @Inject constructor(
    private val repository: NovelSiteRepository,
    private val userPrefs: tw.com.ts.tsnovelette.domain.UserPreferencesRepository
) : ViewModel() {

    val allSites: StateFlow<List<NovelSite>> = repository.getAllSites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val showDebugInfo = userPrefs.showDebugInfo
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun toggleSite(site: NovelSite) {
        viewModelScope.launch {
            repository.updateSiteStatus(site.id, !site.isEnabled)
        }
    }

    fun setShowDebugInfo(show: Boolean) {
        viewModelScope.launch {
            userPrefs.setShowDebugInfo(show)
        }
    }
}
