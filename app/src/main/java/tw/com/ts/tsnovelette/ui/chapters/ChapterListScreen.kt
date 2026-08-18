package tw.com.ts.tsnovelette.ui.chapters

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.delay
import tw.com.ts.tsnovelette.domain.Chapter
import tw.com.ts.tsnovelette.domain.Novel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterListScreen(
    novel: Novel,
    onChapterClick: (Chapter) -> Unit,
    onBack: () -> Unit,
    viewModel: ChapterListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(novel.url) {
        viewModel.loadChapters(novel)
    }

    // 智慧定位：如果載入完成且有歷史紀錄，自動捲動到該章節
    LaunchedEffect(uiState) {
        if (uiState is ChapterListUiState.Success) {
            val chapters = (uiState as ChapterListUiState.Success).chapters
            val lastReadUrl = novel.lastReadChapterUrl
            if (!lastReadUrl.isNullOrEmpty()) {
                val index = chapters.indexOfFirst { normalize(it.url) == normalize(lastReadUrl) }
                if (index != -1) {
                    delay(300)
                    listState.animateScrollToItem(index)
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(novel.title, style = MaterialTheme.typography.titleMedium) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "返回")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding).fillMaxSize()) {
            
            // 頂部「繼續閱讀」區塊
            if (!novel.lastReadChapterUrl.isNullOrEmpty()) {
                Card(
                    modifier = Modifier.padding(16.dp).fillMaxWidth().clickable {
                        onChapterClick(Chapter(url = novel.lastReadChapterUrl!!, title = "繼續閱讀"))
                    },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.PlayArrow, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("繼續閱讀上一次的位置", style = MaterialTheme.typography.labelMedium)
                            Text("點擊即刻回到書頁", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            when (val state = uiState) {
                is ChapterListUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                is ChapterListUiState.Success -> {
                    LazyColumn(state = listState, modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                        itemsIndexed(state.chapters) { index, chapter ->
                            val isLastRead = normalize(chapter.url) == normalize(novel.lastReadChapterUrl)
                            
                            ListItem(
                                headlineContent = { 
                                    Text(
                                        text = chapter.title,
                                        fontWeight = if (isLastRead) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isLastRead) MaterialTheme.colorScheme.primary else Color.Unspecified
                                    ) 
                                },
                                leadingContent = { Text("${index + 1}", style = MaterialTheme.typography.bodySmall, color = Color.Gray) },
                                modifier = Modifier.clickable { onChapterClick(chapter) },
                                colors = ListItemDefaults.colors(
                                    containerColor = if (isLastRead) MaterialTheme.colorScheme.primary.copy(alpha = 0.05f) else Color.Transparent
                                )
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                        }
                    }
                }
                is ChapterListUiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("加載失敗: ${state.message}", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

private fun normalize(url: String?): String = url?.replace("https://", "")?.replace("http://", "")?.replace("www.", "")?.removeSuffix("/") ?: ""
