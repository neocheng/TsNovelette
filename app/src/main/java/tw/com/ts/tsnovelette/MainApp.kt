package tw.com.ts.tsnovelette

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.activity.compose.BackHandler
import tw.com.ts.tsnovelette.domain.Novel
import tw.com.ts.tsnovelette.ui.chapters.ChapterListScreen
import tw.com.ts.tsnovelette.ui.library.LibraryScreen
import tw.com.ts.tsnovelette.ui.reader.ReaderScreen
import tw.com.ts.tsnovelette.ui.search.SearchScreen
import tw.com.ts.tsnovelette.ui.sites.SiteManagementScreen

@Composable
fun TsNoveletteApp(windowSizeClass: WindowSizeClass) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.SEARCH) }
    
    // 導覽狀態
    var viewingChaptersFor by remember { mutableStateOf<Novel?>(null) }
    var readingChapterPair by remember { mutableStateOf<Pair<Novel, String>?>(null) }

    // 處理系統返回鍵
    BackHandler(enabled = readingChapterPair != null || viewingChaptersFor != null) {
        if (readingChapterPair != null) {
            readingChapterPair = null
        } else {
            viewingChaptersFor = null
        }
    }

    when {
        readingChapterPair != null -> {
            val (novel, chapterUrl) = readingChapterPair!!
            ReaderScreen(
                novel = novel,
                initialChapterUrl = chapterUrl,
                initialPosition = if (chapterUrl == novel.lastReadChapterUrl) novel.lastReadPosition else 0,
                onBack = { readingChapterPair = null }
            )
        }
        viewingChaptersFor != null -> {
            ChapterListScreen(
                novel = viewingChaptersFor!!,
                onChapterClick = { chapter ->
                    readingChapterPair = Pair(viewingChaptersFor!!, chapter.url)
                },
                onBack = { viewingChaptersFor = null }
            )
        }
        else -> {
            NavigationSuiteScaffold(
                navigationSuiteItems = {
                    AppDestinations.entries.forEach {
                        item(
                            icon = { Icon(painterResource(it.icon), contentDescription = it.label) },
                            label = { Text(it.label) },
                            selected = it == currentDestination,
                            onClick = { currentDestination = it }
                        )
                    }
                }
            ) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentDestination) {
                            AppDestinations.SEARCH -> SearchScreen(
                                windowSizeClass = windowSizeClass,
                                onNovelClick = { viewingChaptersFor = it }
                            )
                            AppDestinations.LIBRARY -> LibraryScreen(
                                windowSizeClass = windowSizeClass,
                                onNovelClick = { viewingChaptersFor = it }
                            )
                            AppDestinations.PROFILE -> SiteManagementScreen()
                        }
                    }
                }
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    SEARCH("搜尋", R.drawable.ic_home),
    LIBRARY("收藏", R.drawable.ic_favorite),
    PROFILE("設定", R.drawable.ic_account_box),
}
