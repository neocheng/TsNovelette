package tw.com.ts.tsnovelette

import org.jsoup.Jsoup
import org.junit.Test
import java.net.URLEncoder

class SearchLogicTest {

    @Test
    fun testSearchDafeng() {
        val query = "大奉打更人"
        val encodedQuery = URLEncoder.encode(query, "GBK")
        val url = "https://www.ptwxz.com/modules/article/search.php?searchkey=$encodedQuery&searchtype=articlename"
        
        println("Testing URL: $url")
        
        try {
            val doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .timeout(10000)
                .get()
            
            // 嘗試解析搜尋結果表格
            val rows = doc.select("table.grid tr").drop(1)
            println("Found ${rows.size} results from ptwxz")
            
            rows.forEach { row ->
                val title = row.select("td").first()?.text() ?: "Unknown"
                val author = row.select("td").getOrNull(2)?.text() ?: "Unknown"
                println("Result: Title=$title, Author=$author")
            }
            
            assert(rows.isNotEmpty()) { "Should find results for 大奉打更人" }
        } catch (e: Exception) {
            println("Search failed: ${e.message}")
        }
    }
}
