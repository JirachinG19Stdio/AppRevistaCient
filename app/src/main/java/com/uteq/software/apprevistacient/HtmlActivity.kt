package com.uteq.software.apprevistacient
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.uteq.software.apprevistacient.utils.Enlace

class HtmlActivity : AppCompatActivity() {
    private lateinit var web: WebView
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val url = intent.getStringExtra("url").orEmpty()
        if (!Enlace.seguro(url)) { finish(); return }
        web = WebView(this)
        setContentView(web)
        web.settings.javaScriptEnabled = false
        web.settings.allowFileAccess = false
        web.settings.allowContentAccess = false
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView, request: WebResourceRequest
            ) = !Enlace.seguro(request.url.toString())
        }
        web.loadUrl(url)
    }
    override fun onDestroy() {
        if (::web.isInitialized) { web.stopLoading(); web.destroy() }
        super.onDestroy()
    }
}
