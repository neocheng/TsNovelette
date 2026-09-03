package tw.com.ts.tsnovelette.ui.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.ui.search.NovelItem

@Composable
fun LibraryScreen(
    onNovelClick: (Novel) -> Unit,
    windowSizeClass: WindowSizeClass,
    viewModel: LibraryViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("我的最愛", "歷史記錄")

    val favorites by viewModel.favoriteNovels.collectAsState()
    val history by viewModel.historyNovels.collectAsState()

    val columns = when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> 1
        WindowWidthSizeClass.Medium -> 2
        WindowWidthSizeClass.Expanded -> 3
        else -> 1
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        val displayList = if (selectedTab == 0) favorites else history

        if (displayList.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(
                    text = if (selectedTab == 0) "尚無收藏的小說" else "尚無閱讀記錄",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(
                    items = displayList,
                    key = { novel -> novel.url }
                ) { novel ->
                    NovelItem(
                        novel = novel,
                        onClick = { onNovelClick(novel) },
                        onAuthorClick = { /* 可在此增加作者搜尋邏輯 */ },
                        onFavoriteClick = { viewModel.toggleFavorite(novel) }
                    )
                }
            }
        }
    }
}
