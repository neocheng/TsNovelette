package tw.com.ts.tsnovelette.ui.reader

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.github.houbb.opencc4j.util.ZhConverterUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import tw.com.ts.tsnovelette.domain.Novel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    novel: Novel,
    initialChapterUrl: String,
    initialPosition: Int = 0,
    onBack: () -> Unit,
    viewModel: ReaderViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val isTraditional by viewModel.isTraditional.collectAsState()
    val fontSize by viewModel.fontSize.collectAsState()
    val chapterList by viewModel.chapterList.collectAsState()
    val themeName by viewModel.themeName.collectAsState()
    val fontFamilyName by viewModel.fontFamilyName.collectAsState()
    
    var showTOC by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()

    // 初始化與捲動位置還原
    LaunchedEffect(novel, initialChapterUrl) {
        viewModel.init(novel, initialChapterUrl, initialPosition)
        if (initialPosition > 0) {
            delay(500) 
            scrollState.animateScrollTo(initialPosition)
        }
    }

    // 即時位置監控
    LaunchedEffect(scrollState) {
        snapshotFlow { scrollState.value }
            .debounce(1500)
            .collectLatest { position ->
                val currentUrl = (uiState as? ReaderUiState.Success)?.chapters?.lastOrNull()?.url
                if (currentUrl != null && position > 0) {
                    viewModel.saveProgress(currentUrl, position)
                }
            }
    }

    val currentTheme = ReaderTheme.entries.find { it.name == themeName } ?: ReaderTheme.Paper
    val currentFontFamily = when(fontFamilyName) {
        "Serif" -> FontFamily.Serif
        "SansSerif" -> FontFamily.SansSerif
        "Monospace" -> FontFamily.Monospace
        else -> FontFamily.Serif
    }

    val themeColors = if (isDarkMode) ReaderTheme.Dark.colors else currentTheme.colors

    // 取得寬度類別以調整邊距
    // 這裡我們暫時從 LocalConfiguration 取得，因為 ReaderScreen 目前沒傳入 windowSizeClass
    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
    val horizontalPadding = if (configuration.screenWidthDp > 600) 120.dp else 24.dp

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text(novel.title, style = MaterialTheme.typography.titleMedium, color = themeColors.text)
                        val displayAuthor = if (isTraditional) {
                            try { ZhConverterUtil.toTraditional(novel.author) } catch (e: Exception) { novel.author }
                        } else {
                            try { ZhConverterUtil.toSimple(novel.author) } catch (e: Exception) { novel.author }
                        }
                        Text("作者: $displayAuthor", style = MaterialTheme.typography.bodySmall, color = themeColors.text.copy(alpha = 0.7f))
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "返回", tint = themeColors.text)
                    }
                },
                actions = {
                    IconButton(onClick = { showSettings = !showSettings }) {
                        Icon(Icons.Default.TextFields, "字體設定", tint = themeColors.text)
                    }
                    TextButton(onClick = { viewModel.toggleTraditional() }) {
                        Text(if (isTraditional) "繁" else "簡", color = themeColors.text, style = MaterialTheme.typography.titleMedium)
                    }
                    IconButton(onClick = { showTOC = true }) {
                        Icon(Icons.AutoMirrored.Filled.List, "目錄", tint = themeColors.text)
                    }
                    IconButton(onClick = { viewModel.toggleDarkMode() }) {
                        Icon(if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode, "夜間", tint = themeColors.text)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = themeColors.background)
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = themeColors.background
            ) {
                when (val state = uiState) {
                    is ReaderUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = themeColors.text)
                    }
                    is ReaderUiState.Success -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState)
                                .padding(horizontal = horizontalPadding, vertical = 20.dp)
                        ) {
                            state.chapters.forEach { chapter ->
                                Text(
                                    text = chapter.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = themeColors.text,
                                    modifier = Modifier.padding(bottom = 24.dp),
                                    fontFamily = currentFontFamily
                                )
                                Text(
                                    text = chapter.content,
                                    fontSize = fontSize.sp,
                                    lineHeight = (fontSize * 1.7).sp,
                                    color = themeColors.text,
                                    fontFamily = currentFontFamily,
                                    textAlign = TextAlign.Justify
                                )
                                
                                Spacer(Modifier.height(64.dp))
                                
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    val currentUrl = chapter.url
                                    val currentIdx = chapterList.indexOfFirst { 
                                        normalizeForMatch(it.url) == normalizeForMatch(currentUrl) 
                                    }
                                    
                                    val titleLower = chapter.title.lowercase()
                                    val isFirstChapter = currentIdx == 0 || titleLower.contains("第一章") || titleLower.contains("第1章")
                                    val isLastChapter = (currentIdx != -1 && currentIdx == chapterList.size - 1) || 
                                                       titleLower.contains("大結局") || titleLower.contains("完結")

                                    Button(
                                        onClick = { 
                                            if (!isFirstChapter) {
                                                viewModel.loadPrevChapter()
                                                scope.launch { scrollState.scrollTo(0) }
                                            } else {
                                                onBack() 
                                            }
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = themeColors.text.copy(alpha = 0.15f),
                                            contentColor = themeColors.text
                                        )
                                    ) {
                                        Text(if (isFirstChapter) "返回目錄" else "上一章")
                                    }

                                    Button(
                                        onClick = { 
                                            if (!isLastChapter) {
                                                viewModel.loadNextChapter()
                                                scope.launch { scrollState.scrollTo(0) }
                                            }
                                        },
                                        enabled = !isLastChapter,
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = themeColors.text.copy(alpha = 0.2f),
                                            contentColor = themeColors.text,
                                            disabledContainerColor = themeColors.text.copy(alpha = 0.05f),
                                            disabledContentColor = themeColors.text.copy(alpha = 0.3f)
                                        )
                                    ) {
                                        Text(if (isLastChapter) "已是末章" else "下一章")
                                    }
                                }
                                HorizontalDivider(color = themeColors.text.copy(alpha = 0.1f))
                            }
                        }
                    }
                    is ReaderUiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("錯誤: ${state.message}", color = MaterialTheme.colorScheme.error)
                    }
                }
            }

            if (showSettings) {
                Card(
                    modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = themeColors.background.copy(alpha = 0.95f))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("字體大小", style = MaterialTheme.typography.labelLarge, color = themeColors.text)
                            Spacer(Modifier.width(16.dp))
                            IconButton(onClick = { viewModel.setFontSize(fontSize - 2) }) { Icon(Icons.Default.Remove, null, tint = themeColors.text) }
                            Text(fontSize.toString(), color = themeColors.text, style = MaterialTheme.typography.titleMedium)
                            IconButton(onClick = { viewModel.setFontSize(fontSize + 2) }) { Icon(Icons.Default.Add, null, tint = themeColors.text) }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("字體類型", style = MaterialTheme.typography.labelLarge, color = themeColors.text)
                            Spacer(Modifier.width(16.dp))
                            listOf("襯線" to "Serif", "無襯線" to "SansSerif", "等寬" to "Monospace").forEach { (label, name) ->
                                FilterChip(selected = fontFamilyName == name, onClick = { viewModel.setFontFamily(name) }, label = { Text(label) }, modifier = Modifier.padding(end = 8.dp))
                            }
                        }
                    }
                }
            }
        }

        if (showTOC) {
            ModalBottomSheet(onDismissRequest = { showTOC = false }, containerColor = themeColors.background) {
                LazyColumn(Modifier.fillMaxWidth().padding(16.dp)) {
                    item { Text("章節目錄 (共 ${chapterList.size} 章)", style = MaterialTheme.typography.titleLarge, color = themeColors.text, modifier = Modifier.padding(bottom = 16.dp)) }
                    items(chapterList) { chapter ->
                        val isSelected = normalizeForMatch(chapter.url) == normalizeForMatch(stateChaptersUrl(uiState))
                        TextButton(onClick = { showTOC = false; viewModel.init(novel, chapter.url) }, modifier = Modifier.fillMaxWidth()) {
                            Text(chapter.title, color = if (isSelected) MaterialTheme.colorScheme.primary else themeColors.text, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start)
                        }
                    }
                }
            }
        }
    }
}

private fun normalizeForMatch(url: String?): String {
    if (url == null) return ""
    return url.replace("https://", "").replace("http://", "").replace("www.", "").replace("ptwxz.com", "SITE").replace("piaotia.com", "SITE").removeSuffix("/")
}

private fun stateChaptersUrl(state: ReaderUiState): String? = (state as? ReaderUiState.Success)?.chapters?.lastOrNull()?.url

data class ThemeColors(val background: Color, val text: Color)
enum class ReaderTheme(val colors: ThemeColors) {
    Paper(ThemeColors(Color(0xFFFDF6E3), Color(0xFF586E75))),
    EyeCare(ThemeColors(Color(0xFFE3F2FD), Color(0xFF2C3E50))),
    Mint(ThemeColors(Color(0xFFF1F8E9), Color(0xFF33691E))),
    Dark(ThemeColors(Color(0xFF121212), Color(0xFFB0B0B0)))
}
