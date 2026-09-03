package tw.com.ts.tsnovelette

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.domain.NovelSiteRepository
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val novelSiteRepository: NovelSiteRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        viewModelScope.launch {
            novelSiteRepository.initializeSitesIfEmpty()
            novelSiteRepository.updateSiteUrls()
            _isLoading.value = false
        }
    }
}
