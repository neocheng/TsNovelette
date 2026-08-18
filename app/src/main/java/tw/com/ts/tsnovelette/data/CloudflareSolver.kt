package tw.com.ts.tsnovelette.data

import android.content.Context
import android.webkit.CookieManager
import android.webkit.WebView
import android.webkit.WebViewClient
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CloudflareSolver @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val solverScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _verificationResult = MutableSharedFlow<Pair<String, String>>()
    val verificationResult = _verificationResult.asSharedFlow()

    private var backgroundWebView: WebView? = null
    private val solvingSites = ConcurrentHashMap<String, Long>()
    private val lastCapturedCookies = ConcurrentHashMap<String, String>()

    fun solve(siteName: String, url: String) {
        if (url.isEmpty()) return
        
        // 冷卻機制：同一個站點 30 秒內不重複自動解鎖
        val now = System.currentTimeMillis()
        val lastSolve = solvingSites[siteName] ?: 0
        if (now - lastSolve < 30000) return
        
        solvingSites[siteName] = now
        android.util.Log.d("CloudflareSolver", ">>> [AUTO-SOLVE] Launching background worker for $siteName at $url")
        
        val mainHandler = android.os.Handler(context.mainLooper)
        mainHandler.post {
            if (backgroundWebView == null) {
                backgroundWebView = WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.userAgentString = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
                    
                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, urlString: String?) {
                            val cookies = CookieManager.getInstance().getCookie(urlString)
                            
                            if (!cookies.isNullOrEmpty() && cookies != lastCapturedCookies[siteName]) {
                                if (cookies.contains("cf_clearance") || cookies.contains("jieqi")) {
                                    android.util.Log.i("CloudflareSolver", ">>> [SUCCESS] Captured new session for $siteName")
                                    lastCapturedCookies[siteName] = cookies
                                    solverScope.launch {
                                        _verificationResult.emit(siteName to cookies)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            backgroundWebView?.loadUrl(url)
        }
    }
}
