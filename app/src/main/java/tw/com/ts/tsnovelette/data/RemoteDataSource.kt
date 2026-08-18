package tw.com.ts.tsnovelette.data

import com.github.houbb.opencc4j.util.ZhConverterUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import tw.com.ts.tsnovelette.data.local.NovelSiteDao
import tw.com.ts.tsnovelette.domain.Chapter
import tw.com.ts.tsnovelette.domain.Novel
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteDataSource @Inject constructor(
    private val securityFilter: SecurityFilter,
    private val novelSiteDao: NovelSiteDao,
    private val cloudflareSolver: CloudflareSolver
) {
    private val USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
    private val siteCookies = ConcurrentHashMap<String, String>()
    private val chapterCache = ConcurrentHashMap<String, Chapter>()

    init {
        kotlinx.coroutines.GlobalScope.launch(Dispatchers.IO) {
            cloudflareSolver.verificationResult.collect { (site, cookies) ->
                siteCookies[site] = cookies
            }
        }
    }

    private fun normalizeUrl(url: String): String {
        return if (url.contains("piaotia.com")) url.replace("piaotia.com", "ptwxz.com") else url
    }

    private fun toTrad(text: String): String {
        return try { ZhConverterUtil.toTraditional(text) } catch (e: Exception) { text }
    }

    private fun sanitizeContent(html: String): String {
        val document = Jsoup.parse(html)
        document.select("br").append("\\n")
        document.select("p").prepend("\\n\\n")
        val text = document.text().replace("\\n", "\n")
        val adPhrases = listOf("請收藏本站", "最新最快更新", "手機使用者請瀏覽", "推薦這本書", "點擊進入", "廣告", "內容正在手打中", "章節錯誤點此舉報", "本章未完", "請點擊下一頁", "網網", "。m.", "www.", ".com", "read8", "hjwzw")
        var cleanText = text
        adPhrases.forEach { cleanText = cleanText.replace(it, "", ignoreCase = true) }
        val result = cleanText.split("\n").map { it.trim() }.filter { it.isNotEmpty() }.joinToString("\n\n")
        val finalContent = if (result.length < 100 && text.length > result.length) text else result
        return toTrad(finalContent).replace("　　", "\n\n").trim()
    }

    private fun cleanAuthor(raw: String, bookTitle: String = ""): String {
        var text = raw.trim()
        if (text.contains("作者")) text = text.substringAfter("作者").trim()
        else if (text.contains("作    者")) text = text.substringAfter("作    者").trim()
        val noise = listOf("：", ":", "相關作品", "作品集", "状态", "更新", "者", "nbsp", "写作", "内容")
        text = text.replace(Regex("\\[.*?\\]"), "").replace(Regex("\\(.*?\\)"), "").replace(Regex("（.*?）"), "")
        noise.forEach { text = text.replace(it, "") }
        val parts = text.split(" ", "|", "/", "　", ",", "，", "\t", "—")
        var finalAuthor = ""
        val bTitle = try { ZhConverterUtil.toSimple(bookTitle) } catch(e:Exception) { bookTitle }
        for (part in parts) {
            val p = part.trim().replace(Regex("[\\p{P}\\p{S}]"), "")
            if (p.isNotEmpty() && p.length >= 2 && p != bookTitle && p != bTitle && !p.contains("作品")) {
                finalAuthor = p; break
            }
        }
        return if (finalAuthor.isNotEmpty()) toTrad(finalAuthor) else "未知作者"
    }

    fun searchStream(query: String, isAuthorSearch: Boolean = false): Flow<SearchUpdate> = channelFlow {
        val simplifiedQuery = try { ZhConverterUtil.toSimple(query) } catch (e: Exception) { query }
        val traditionalQuery = try { ZhConverterUtil.toTraditional(query) } catch (e: Exception) { query }
        val enabledSites = novelSiteDao.getEnabledSites()
        enabledSites.forEach { siteEntity ->
            launch(Dispatchers.IO) {
                val start = System.currentTimeMillis()

                try {
                    var sUrl = siteEntity.searchUrl
                    if (isAuthorSearch) sUrl = sUrl.replace("articlename", "author").replace("keyword", "author")
                    val q = if (siteEntity.encoding == "GBK") simplifiedQuery else traditionalQuery
                    val finalUrl = if (siteEntity.name == "黃金屋中文") "$sUrl${URLEncoder.encode(q, "UTF-8")}" 
                                   else "$sUrl${URLEncoder.encode(q, siteEntity.encoding)}"
                    val list = fetchNovelsFromUrl(siteEntity.name, finalUrl, q)
                    val dur = System.currentTimeMillis() - start
                    if (list.isNotEmpty()) send(SearchUpdate.Results(siteEntity.name, list, dur))
                    else send(SearchUpdate.Error(siteEntity.name, "未找到結果", dur))
                } catch (e: Exception) {
                    send(SearchUpdate.Error(siteEntity.name, "連線失敗", System.currentTimeMillis() - start))
                }
            }
        }
    }

    private fun fetchNovelsFromUrl(siteName: String, fullUrl: String, query: String): List<Novel> {
        val conn = Jsoup.connect(fullUrl).userAgent(USER_AGENT).timeout(10000).followRedirects(true).ignoreHttpErrors(true)
        siteCookies[siteName]?.let { conn.header("Cookie", it) }
        val doc = conn.execute().parse()
        if (doc.html().contains("Just a moment") || doc.title().contains("cloudflare")) throw Exception("被 Cloudflare 阻擋")
        if (isBookPage(doc, query)) {
            val novel = parseBookPage(doc, siteName)
            if (novel != null) return listOf(novel)
        }
        return when (siteName) {
            "黃金屋中文" -> parseHjwzwList(doc)
            "飄天文學" -> parsePiaotiaList(doc)
            "69書吧" -> parse69ShuList(doc)
            "頂點小說" -> parse23qbList(doc)
            else -> parseGenericList(doc, siteName)
        }
    }

    private fun isBookPage(doc: Document, query: String): Boolean {
        val title = doc.title()
        val simpleQ = try { ZhConverterUtil.toSimple(query) } catch(e:Exception) { query }
        return (title.contains(query) || title.contains(simpleQ)) && doc.select("a:contains(阅读), a:contains(目錄), a:contains(开始)").isNotEmpty()
    }

    private fun parseBookPage(doc: Document, source: String): Novel? {
        val title = doc.select("h1").first()?.text()?.substringBefore(",")?.trim() ?: doc.title().substringBefore(",").trim()
        if (title.isEmpty()) return null
        val authorElement = doc.select("td:matches(作.*者), .author, span:contains(作者), p:contains(作者), meta[property$=author]").firstOrNull()
        authorElement?.select("a")?.remove()
        return Novel(url = doc.location(), title = toTrad(title), author = cleanAuthor(authorElement?.text() ?: "", title), source = source, coverUrl = doc.select("img[src*=cover], .imgbox img").attr("abs:src"))
    }

    private fun parseHjwzwList(doc: Document): List<Novel> {
        val list = mutableListOf<Novel>()
        doc.select("table[width='100%'][height='128px']").forEach { table ->
            val link = table.select(".wd10 a").first() ?: return@forEach
            val title = link.text().trim(); val author = table.select(".wd7 a").text().trim()
            list.add(Novel(url = link.absUrl("href"), title = toTrad(title), author = cleanAuthor(author, title), source = "黃金屋中文", coverUrl = table.select("img").attr("abs:src")))
        }
        if (list.isEmpty()) {
            doc.select("table tr").drop(1).forEach { element ->
                val link = element.select("td:nth-child(2) a").first() ?: return@forEach
                list.add(Novel(url = link.absUrl("href"), title = toTrad(link.text()), author = cleanAuthor(element.select("td:nth-child(4)").text(), link.text()), source = "黃金屋中文", coverUrl = ""))
            }
        }
        return list
    }

    private fun parsePiaotiaList(doc: Document): List<Novel> {
        return doc.select(".s_item, tr:has(td.s2)").mapNotNull { element ->
            val title = element.select("dt a, td.s2 a").text().trim()
            if (title.isEmpty()) return@mapNotNull null
            val authorRaw = element.select("dd, td:matches(作.*者), td.s4").firstOrNull()?.text() ?: ""
            Novel(url = element.select("a").first()?.attr("abs:href") ?: "", title = toTrad(title), author = cleanAuthor(authorRaw, title), coverUrl = element.select("img").attr("abs:src"), source = "飄天文學")
        }
    }

    private fun parse69ShuList(doc: Document): List<Novel> {
        return doc.select(".bookbox").mapNotNull { element ->
            val title = element.select(".articlename a").text().trim()
            if (title.isEmpty()) return@mapNotNull null
            val url = element.select(".articlename a").attr("abs:href")
            val authorRaw = element.select(".author").text()
            Novel(url = url, title = toTrad(title), author = cleanAuthor(authorRaw, title), coverUrl = element.select("img").attr("abs:src"), source = "69書吧")
        }
    }

    private fun parse23qbList(doc: Document): List<Novel> {
        return doc.select(".block-item, .item, tr:has(td.s2)").mapNotNull { element ->
            val title = element.select(".book-name, h4, .s2 a").text().trim()
            if (title.isEmpty()) return@mapNotNull null
            val url = element.select("a").first()?.attr("abs:href") ?: ""
            val authorRaw = element.select(".author, span:contains(作者), .s4").text()
            Novel(url = url, title = toTrad(title), author = cleanAuthor(authorRaw, title), coverUrl = element.select("img").attr("abs:src"), source = "頂點小說")
        }
    }

    private fun parseGenericList(doc: Document, sourceName: String): List<Novel> {
        return doc.select(".result-item, .item, tr:has(td.s2)").mapNotNull { element ->
            val title = element.select("h4, .result-item-title a, .s2 a, .title").text().trim()
            if (title.isEmpty()) return@mapNotNull null
            val url = element.select("a").first()?.attr("abs:href") ?: ""
            val authorRaw = element.select(".author, .result-game-item-info-tag, .s4, span:contains(作者)").text()
            Novel(url = url, title = toTrad(title), author = cleanAuthor(authorRaw, title), coverUrl = element.select("img").attr("abs:src"), source = sourceName)
        }
    }

    suspend fun fetchChapterList(novelUrl: String): List<Chapter> = withContext(Dispatchers.IO) {
        val chapters = mutableListOf<Chapter>()
        try {
            val normalizedUrl = normalizeUrl(novelUrl)
            val finalTOCUrl = if (normalizedUrl.contains("hjwzw.com/Book/")) {
                if (!normalizedUrl.contains("/Chapter/")) normalizedUrl.replace("/Book/", "/Book/Chapter/") else normalizedUrl
            } else normalizedUrl
            val doc = fetchWithCookies(finalTOCUrl) ?: return@withContext emptyList()
            val redirectTOC = doc.select("a:contains(阅读), a:contains(目錄), a:contains(章节), a:contains(Chapter)").firstOrNull()?.absUrl("href")
            var currentDoc: Document? = if (!redirectTOC.isNullOrEmpty() && redirectTOC != finalTOCUrl && !redirectTOC.contains("/Read/")) fetchWithCookies(redirectTOC) else doc
            var pageCount = 0
            while (currentDoc != null && pageCount < 50) {
                val foundInPage = extractChaptersFromDoc(currentDoc)
                chapters.addAll(foundInPage)
                val next = currentDoc.select("a:contains(下一页), a:contains(下一頁)").firstOrNull { it.text().contains("目錄") || it.text().contains("目录") }?.absUrl("href")
                if (next != null && !next.contains(currentDoc.location())) { currentDoc = fetchWithCookies(next); pageCount++ }
                else currentDoc = null
            }
            
            // --- 黃金屋專屬目錄淨化邏輯 ---
            var finalChapters = chapters.distinctBy { it.url }.map { it.copy(title = toTrad(it.title)) }
            
            // 1. 起始定位：切除第一章之前的所有內容 (移除目錄、閱讀等雜訊)
            val firstChapterIdx = finalChapters.indexOfFirst { 
                it.title.contains("第一章") || it.title.contains("第1章") || it.title.contains("序章") || it.title.contains("楔子")
            }
            if (firstChapterIdx != -1) {
                finalChapters = finalChapters.drop(firstChapterIdx)
            }
            
            // 2. 尾部過濾：移除 A B C D ... 導航字母、Mail 及其他網站雜訊
            val emailPattern = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
            finalChapters = finalChapters.filter { 
                val t = it.title.trim().lowercase()
                val isAlphabet = t.length == 1 && t[0] in 'a'..'z'
                
                t.length > 1 && !isAlphabet && 
                !t.contains("目錄") && !t.contains("列表") && !t.contains("索引") &&
                !t.contains("mail") && !t.contains("郵箱") && !t.contains("邮箱") &&
                !t.contains("聯繫") && !t.contains("联系") && !t.contains("報錯") && !t.contains("报错") &&
                !t.contains("@") && !emailPattern.containsMatchIn(t)
            }
            
            finalChapters
        } catch (e: Exception) { emptyList() }
    }

    private fun extractChaptersFromDoc(doc: Document): List<Chapter> {
        val selectors = listOf("#list dd a", ".book-mulu a", ".catalog-list a", ".grid tr td a", ".listmain a", ".centent a", "#list a", "table td a", "#tbchapterlist a", ".chapter-list a", ".section-list a")
        return doc.select(selectors.joinToString(",")).map { Chapter(url = it.absUrl("href"), title = it.text()) }.filter { it.title.isNotEmpty() && !it.title.contains("最新章節") }
    }

    private fun fetchWithCookies(url: String): Document? {
        return try {
            val conn = Jsoup.connect(url).userAgent(USER_AGENT).timeout(10000).followRedirects(true)
            siteCookies.forEach { (site, cookies) -> if (url.contains(site)) conn.header("Cookie", cookies) }
            conn.get()
        } catch (e: Exception) { null }
    }

    suspend fun fetchChapterContent(url: String): Chapter = withContext(Dispatchers.IO) {
        chapterCache[url]?.let { return@withContext it }
        val doc = fetchWithCookies(normalizeUrl(url)) ?: return@withContext Chapter(url, "加載失敗", "請檢查連線")
        val contentElement = doc.select("div.content, #content, .article, #htmlContent, .showtxt, .read-content, .post-content, #htmlcontent").firstOrNull()
        contentElement?.select("script, style, a, .ads")?.remove()
        val rawHtml = contentElement?.html() ?: doc.body().html()
        val cleanContent = sanitizeContent(rawHtml)
        val chapter = Chapter(url = url, title = toTrad(doc.title().substringBefore("_").substringBefore("-")), content = cleanContent, nextChapterUrl = doc.select("a:contains(下一章), a:contains(下一页)").firstOrNull()?.absUrl("href"), prevChapterUrl = doc.select("a:contains(上一章), a:contains(上一页)").firstOrNull()?.absUrl("href"))
        return@withContext chapter
    }

    suspend fun prefetchChapter(url: String) = withContext(Dispatchers.IO) {
        if (url.isEmpty() || chapterCache.containsKey(url)) return@withContext
        try {
            val chapter = fetchChapterContent(url)
            chapterCache[url] = chapter
            if (chapterCache.size > 5) chapterCache.keys.firstOrNull()?.let { chapterCache.remove(it) }
        } catch (e: Exception) { }
    }

    suspend fun searchByAuthor(authorName: String): List<Novel> = withContext(Dispatchers.IO) { emptyList() }

    sealed class SearchUpdate {
        data class Results(val site: String, val novels: List<Novel>, val duration: Long) : SearchUpdate()
        data class Error(val site: String, val message: String, val duration: Long) : SearchUpdate()
    }
}
