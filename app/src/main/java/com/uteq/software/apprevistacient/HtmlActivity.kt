package com.uteq.software.apprevistacient
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.uteq.software.apprevistacient.utils.Enlace

class HtmlActivity : AppCompatActivity() {
    private lateinit var web: WebView
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val url = intent.getStringExtra("url").orEmpty()
        if (!Enlace.seguro(url)) { finish(); return }
        setContentView(R.layout.activity_html)
        web = findViewById(R.id.web)
        findViewById<android.widget.TextView>(R.id.volver).setOnClickListener { finish() }

        // Atrás: retrocede dentro de la página; si no hay historial, cierra la pantalla.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (web.canGoBack()) web.goBack() else finish()
            }
        })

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
