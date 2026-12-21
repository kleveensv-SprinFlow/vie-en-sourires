package com.vieensourires.tv

import android.app.Activity
import android.os.Bundle
import android.view.WindowManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import com.vieensourires.tv.server.GameServer
import com.vieensourires.tv.server.localIpv4

/** Écran TV : affiche la page servie par le serveur embarqué, pilotée à la télécommande. */
class MainActivity : Activity() {
    private var server: GameServer? = null
    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.mediaPlaybackRequiresUserGesture = false // sons du jeu
        web.webChromeClient = WebChromeClient() // nécessaire pour les alert()
        web.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                view.requestFocus()
            }
        }
        setContentView(web)

        val started = startServer()
        if (started == null) {
            web.loadData("Impossible de démarrer le serveur local.", "text/plain; charset=utf-8", null)
            return
        }
        server = started
        // Le QR code reprend l’adresse ouverte ici : il faut l’IP locale, pas localhost.
        val ip = localIpv4() ?: "127.0.0.1"
        web.loadUrl("http://$ip:${started.listeningPort}/home")
    }

    // Retour à la télécommande : revient au catalogue, puis quitte.
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val url = web.url
        if (url != null && url.startsWith("http") && !url.endsWith("/home")) {
            web.loadUrl(url.substringBeforeLast('/') + "/home")
        } else {
            @Suppress("DEPRECATION") super.onBackPressed()
        }
    }

    private fun startServer(): GameServer? {
        for (port in 3000..3010) {
            try {
                return GameServer(assets, port).also { it.start(15_000) }
            } catch (e: java.io.IOException) {
                // Port occupé : on essaie le suivant.
            }
        }
        return null
    }

    override fun onDestroy() {
        server?.stop()
        web.destroy()
        super.onDestroy()
    }
}
