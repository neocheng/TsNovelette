package tw.com.ts.tsnovelette.ui.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import tw.com.ts.tsnovelette.domain.Novel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    onNovelClick: (Novel) -> Unit,
    windowSizeClass: WindowSizeClass,
    viewModel: SearchViewModel = hiltViewModel()
) {
    var query by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    val history by viewModel.searchHistory.collectAsState()
    val showDebugInfo by viewModel.showDebugInfo.collectAsState()

    val columns = when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> 1
        WindowWidthSizeClass.Medium -> 2
        WindowWidthSizeClass.Expanded -> 3
        else -> 1
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        TextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("搜尋小說名或作者") },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Close, "清除")
                    }
                }
            }
        )
        
        if (query.isEmpty() && history.isNotEmpty()) {
            Text("最近搜尋", style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp), color = MaterialTheme.colorScheme.primary)
            FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                history.forEach { item ->
                    SuggestionChip(
                        onClick = { query = item.keyword; viewModel.search(item.keyword) },
                        label = { Text(item.keyword) }
                    )
                }
            }
        }

        Button(
            onClick = { viewModel.search(query) },
            modifier = Modifier.padding(top = 8.dp).fillMaxWidth()
        ) { Text("立即搜尋") }

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {
            is SearchUiState.Loading -> Box(Modifier.fillMaxWidth(), contentAlignment = androidx.compose.ui.Alignment.Center) { CircularProgressIndicator() }
            is SearchUiState.Success -> {
                // 根據使用者設定決定是否顯示調試資訊
                if (showDebugInfo && state.errors.isNotEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                        modifier = Modifier.padding(bottom = 16.dp).fillMaxWidth()
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text("站點連線狀態 (調試模式)：", style = MaterialTheme.typography.titleSmall)
                            state.errors.forEach { (site, msg) ->
                                Text("• $site: $msg", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(columns),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = state.novels,
                        key = { novel -> novel.url }
                    ) { novel ->
                        NovelItem(
                            novel = novel,
                            onClick = { onNovelClick(novel) },
                            onAuthorClick = { viewModel.searchByAuthor(it) },
                            onFavoriteClick = { viewModel.toggleFavorite(novel) }
                        )
                    }
                }
            }
            is SearchUiState.Error -> Text(text = "錯誤: ${state.message}", color = MaterialTheme.colorScheme.error)
            else -> Text("請輸入關鍵字進行搜尋")
        }
    }
}
