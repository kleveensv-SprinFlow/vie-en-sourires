package com.vieensourires.tv.server

import android.content.res.AssetManager
import android.graphics.Bitmap
import android.graphics.Color
import android.util.Base64
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.vieensourires.tv.game.Bluff
import com.vieensourires.tv.game.Game
import com.vieensourires.tv.game.Room
import fi.iki.elonen.NanoHTTPD
import fi.iki.elonen.NanoWSD
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.IOException

/** Serveur local embarqué : pages web + WebSocket. Messages {e, d, id}, réponses {a, d}. */
class GameServer(private val assets: AssetManager, port: Int) : NanoWSD(port) {
    private val games = HashMap<String, Room>()
    private val clients = HashSet<Client>()
    private val lock = Any()
    private val ART = Regex("/art/[a-z0-9-]+\\.webp")

    override fun serveHttp(session: NanoHTTPD.IHTTPSession): NanoHTTPD.Response {
        val (file, mime) = if (ART.matches(session.uri)) session.uri.drop(1) to "image/webp" else when (session.uri) {
            "/", "/home" -> "home.html" to "text/html; charset=utf-8"
            "/tv" -> "tv-app.html" to "text/html; charset=utf-8"
            "/bluff" -> "bluff-tv.html" to "text/html; charset=utf-8"
            "/tv.css" -> "tv.css" to "text/css; charset=utf-8"
            "/fx.js" -> "fx.js" to "application/javascript; charset=utf-8"
            "/cards-art.js" -> "cards-art.js" to "application/javascript; charset=utf-8"
            "/cards.css" -> "cards.css" to "text/css; charset=utf-8"
            "/play" -> playPage(session.parameters["code"]?.firstOrNull()) to "text/html; charset=utf-8"
            "/style.css" -> "app.css" to "text/css; charset=utf-8"
            "/socket.io/socket.io.js" -> "socket-shim.js" to "application/javascript; charset=utf-8"
            else -> return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Introuvable")
        }
        val bytes = runCatching { assets.open(file).use { it.readBytes() } }.getOrNull()
            ?: return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Introuvable")
        return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, mime, bytes.inputStream(), bytes.size.toLong())
            .apply { if (mime == "image/webp") addHeader("Cache-Control", "max-age=86400") }
    }

    /** Le même QR code /play mène à la manette du jeu choisi sur la TV. */
    private fun playPage(code: String?): String =
        synchronized(lock) { if (games[code] is Bluff) "bluff-play.html" else "play-app.html" }

    override fun openWebSocket(handshake: NanoHTTPD.IHTTPSession): NanoWSD.WebSocket = Client(handshake)

    private inner class Client(handshake: NanoHTTPD.IHTTPSession) : NanoWSD.WebSocket(handshake) {
        private val host = handshake.headers["host"] ?: "localhost:$listeningPort"
        var code: String? = null
        var playerId: String? = null
        var isTv = false

        override fun onOpen() { synchronized(lock) { clients.add(this) } }

        override fun onMessage(message: NanoWSD.WebSocketFrame) {
            val msg = try { JSONObject(message.textPayload) } catch (e: Exception) { return }
            val event = msg.optString("e")
            if (event == "ping") return
            synchronized(lock) {
                val reply = handle(event, msg.optJSONObject("d") ?: JSONObject())
                if (msg.has("id")) push(JSONObject().put("a", msg.getInt("id")).put("d", JSONObject(reply)))
                code?.let { games[it] }?.let(::broadcast)
            }
        }

        private fun handle(event: String, data: JSONObject): Map<String, Any?> {
            fun error(message: String) = mapOf<String, Any?>("error" to message)
            when (event) {
                "tv:create" -> {
                    var newCode: String
                    do { newCode = (1000..9999).random().toString() } while (newCode in games)
                    games[newCode] = if (data.optString("game") == "bluff") Bluff(newCode) else Game(newCode)
                    code = newCode; isTv = true
                    val url = "http://$host/play?code=$newCode"
                    return mapOf("code" to newCode, "playUrl" to url, "qr" to qrDataUrl(url))
                }
                "tv:join" -> {
                    val game = games[data.optString("code")] ?: return error("Partie introuvable.")
                    code = game.code; isTv = true
                    return mapOf("ok" to true)
                }
                "player:join" -> {
                    val game = games[data.optString("code")]
                        ?: return error("Code de partie introuvable. Vérifie le code affiché sur la TV.")
                    val (player, problem) = game.addPlayer(data.optString("name"), data.optInt("color", -1), data.optInt("avatar", 0))
                    if (player == null) return error(problem!!)
                    code = game.code; playerId = player.id
                    return mapOf("playerId" to player.id, "code" to game.code, "token" to player.token)
                }
                "player:rejoin" -> {
                    val game = games[data.optString("code")]
                    // Le jeton évite qu’un joueur ouvre la main d’un autre avec son identifiant public.
                    val player = game?.players?.find {
                        it.id == data.optString("playerId") && it.token == data.optString("token")
                    } ?: return error("Session introuvable, rejoins la partie.")
                    player.connected = true
                    code = game.code; playerId = player.id
                    return mapOf("ok" to true)
                }
            }
            val game = code?.let { games[it] } ?: return error("Partie introuvable.")
            return when {
                event == "game:start" -> game.start()
                game is Game -> handleCards(game, event, data)
                game is Bluff -> handleBluff(game, event, data)
                else -> error("Action inconnue.")
            }
        }

        private fun handleCards(game: Game, event: String, data: JSONObject): Map<String, Any?> =
            when (event) {
                "game:draw" -> game.draw(playerId, data.optString("from") == "discard")
                "game:config" -> if (isTv) {
                    val list = data.optJSONArray("exts")
                    game.configure(
                        if (data.has("mode")) data.optString("mode") else null,
                        list?.let { (0 until it.length()).map { i -> it.optString(i) }.toSet() },
                        data.optBoolean("adults"),
                    )
                } else mapOf("error" to "Action réservée à la TV.")
                "game:play" -> game.play(playerId, data.optString("uid"), data.optString("targetId"))
                    .also { if ("error" !in it) game.finishIfDone(playerId) }
                "game:discard" -> game.discard(playerId, data.optString("uid"))
                    .also { if ("error" !in it) game.finishIfDone(playerId) }
                "game:endTurn" -> game.endTurn(playerId)
                else -> mapOf("error" to "Action inconnue.")
            }

        private fun handleBluff(bluff: Bluff, event: String, data: JSONObject): Map<String, Any?> =
            when {
                event == "bluff:config" && isTv -> {
                    val list = data.optJSONArray("categories")
                    val wanted = (0 until (list?.length() ?: 0)).map { list!!.optString(it) }.toSet()
                    bluff.configure(data.optInt("intrus"), data.optInt("bluffers"), wanted, data.optBoolean("adults"))
                }
                event == "bluff:next" -> bluff.next(playerId, isTv)
                event == "bluff:vote" -> bluff.vote(playerId, data.optString("targetId"))
                event == "bluff:guess" -> bluff.guess(playerId, data.optString("word"))
                event == "bluff:close" && isTv -> bluff.closeVote()
                event == "bluff:skip" && isTv -> bluff.skipGuess()
                else -> mapOf("error" to "Action inconnue.")
            }

        fun push(json: JSONObject) {
            try { send(json.toString()) } catch (e: IOException) { /* client parti : onClose suit */ }
        }

        private fun gone() {
            synchronized(lock) {
                if (!clients.remove(this)) return
                val game = code?.let { games[it] } ?: return
                val id = playerId ?: return
                if (clients.none { it.playerId == id }) {
                    game.players.find { it.id == id }?.connected = false
                    broadcast(game)
                }
            }
        }

        override fun onClose(c: NanoWSD.WebSocketFrame.CloseCode?, reason: String?, remote: Boolean) = gone()
        override fun onException(exception: IOException?) = gone()
        override fun onPong(pong: NanoWSD.WebSocketFrame?) {}
    }

    private fun broadcast(game: Room) {
        for (client in clients.toList()) {
            if (client.code != game.code) continue
            val state = if (client.isTv) game.publicState() else game.privateState(client.playerId ?: continue)
            client.push(JSONObject().put("e", "state").put("d", JSONObject(state)))
        }
    }

    private fun qrDataUrl(text: String): String {
        val size = 420
        val matrix = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size, mapOf(EncodeHintType.MARGIN to 1))
        val pixels = IntArray(size * size) { if (matrix.get(it % size, it / size)) Color.BLACK else Color.WHITE }
        val out = ByteArrayOutputStream()
        Bitmap.createBitmap(pixels, size, size, Bitmap.Config.ARGB_8888).compress(Bitmap.CompressFormat.PNG, 100, out)
        return "data:image/png;base64," + Base64.encodeToString(out.toByteArray(), Base64.NO_WRAP)
    }
}
