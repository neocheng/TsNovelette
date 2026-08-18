package tw.com.ts.tsnovelette.data

import org.jsoup.Jsoup
import org.jsoup.safety.Safelist
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecurityFilter @Inject constructor() {
    
    private val blacklistedDomains = listOf(
        "malware-novel.com",
        "virus-book.net",
        "ads-reader.cn",
        "trojan-novel.info"
    )

    fun isSafe(url: String): Boolean {
        val lowerUrl = url.lowercase()
        val domainSafe = blacklistedDomains.none { lowerUrl.contains(it) }
        val extUnsafe = listOf(".js", ".exe", ".apk", ".sh", ".bat").any { lowerUrl.endsWith(it) }
        return domainSafe && !extUnsafe
    }

    /**
     * 去除 HTML 中的危險標籤與腳本，只保留純淨的小說內容
     */
    fun cleanHtml(html: String): String {
        // 使用 Jsoup 的 Safelist 移除所有 JavaScript 與危險標籤
        // 只允許基礎的排版標籤 (如 p, br)
        return Jsoup.clean(html, Safelist.none())
    }
}
