package com.vieensourires.tv.game

import java.util.UUID

// Moteur pur, porté de src/game.js : mêmes règles, sans Android ni réseau.
class Player(val id: String, val name: String) {
    /** Secret connu du seul téléphone du joueur : il permet de reprendre sa place. */
    val token: String = UUID.randomUUID().toString()
    val hand = mutableListOf<Card>()
    val board = mutableListOf<Card>()
    var smiles = 0
    var connected = true
}

/** Salon commun à tous les jeux du catalogue : code, joueurs, états publics et privés. */
abstract class Room(val code: String) {
    var phase = "lobby"
    val players = mutableListOf<Player>()

    protected val ok = mapOf<String, Any?>("ok" to true)
    protected fun error(message: String) = mapOf<String, Any?>("error" to message)

    fun addPlayer(name: String?): Pair<Player?, String?> {
        if (phase != "lobby") return null to "La partie a déjà commencé."
        if (players.size >= 6) return null to "Partie complète (6 joueurs maximum)."
        // Les pages insèrent le prénom en HTML : on retire les caractères de balisage.
        val clean = name.orEmpty().filterNot { it in "<>&\"'`" }.trim().take(20)
            .ifEmpty { "Joueur ${players.size + 1}" }
        val player = Player("p" + UUID.randomUUID().toString().take(8), clean)
        players.add(player)
        return player to null
    }

    abstract fun start(): Map<String, Any?>
    abstract fun publicState(): Map<String, Any?>
    abstract fun privateState(playerId: String): Map<String, Any?>
}

class Game(code: String) : Room(code) {
    var deck = mutableListOf<Card>()
    val discardPile = mutableListOf<Card>()
    var turnIndex = 0
    val log = mutableListOf<String>()
    var winner: Player? = null
    var packs = emptySet<String>()
    private var drawn = false
    private var acted = false
    /** Dernier évènement, pour les animations et les sons. */
    private var last: Map<String, Any?>? = null
    private var seq = 0

    private fun event(kind: String, by: Player, card: Card? = null, target: Player? = null) {
        last = mapOf("seq" to ++seq, "kind" to kind, "by" to by.name, "card" to card?.toMap(), "target" to target?.name)
    }

    fun choosePacks(chosen: Set<String>): Map<String, Any?> {
        if (phase == "playing") return error("La partie a déjà commencé.")
        packs = chosen.intersect(PACKS)
        return ok
    }

    override fun start(): Map<String, Any?> {
        if (players.size < 2) return error("Il faut au moins 2 joueurs.")
        deck = buildDeck(packs)
        drawn = false; acted = false; last = null; log.clear()
        discardPile.clear()
        phase = "playing"; turnIndex = 0; winner = null
        for (p in players) {
            p.hand.clear(); p.board.clear(); p.smiles = 0
            repeat(5) { p.hand.add(deck.removeAt(0)) }
        }
        log.add("La partie commence. Bon parcours de vie à tous !")
        return ok
    }

    private val current: Player? get() = players.getOrNull(turnIndex)

    private fun turnOf(playerId: String?): Player? =
        current?.takeIf { phase == "playing" && it.id == playerId }

    fun canPlay(player: Player, card: Card): Boolean {
        fun has(type: String) = player.board.any { it.def.type == type }
        val required = card.def.requires
        if (required != null && !has(required)) return false
        if (card.def.type == "union" && has("union")) return false
        if (card.def.type == "metier" && has("metier")) return false
        return true
    }

    fun draw(playerId: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (drawn) return error("Tu as déjà pioché ce tour-ci.")
        if (deck.isEmpty()) return end()
        p.hand.add(deck.removeAt(deck.lastIndex))
        drawn = true
        event("draw", p)
        return ok
    }

    fun play(playerId: String?, uid: String?, targetId: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (acted) return error("Une seule carte par tour : termine ton tour.")
        val card = p.hand.find { it.uid == uid } ?: return error("Carte introuvable.")
        if (!canPlay(p, card)) return error("Condition non remplie pour cette carte.")
        p.hand.remove(card)
        acted = true
        if (card.def.type == "malus") {
            val target = players.find { it.id == targetId && it.id != p.id } ?: players.find { it.id != p.id }
            val shield = target?.board?.find { it.def.type == "bouclier" }
            if (target != null && shield != null) {
                target.board.remove(shield)
                discardPile.add(shield)
                discardPile.add(card)
                log.add("Le parapluie de ${target.name} arrête « ${card.def.title} » !")
                event("shield", p, card, target)
            } else if (target != null) {
                event("malus", p, card, target)
                target.smiles += card.def.smiles
                discardPile.add(card)
                log.add("${p.name} joue « ${card.def.title} » sur ${target.name} (${card.def.smiles} sourire).")
            }
        } else {
            event("play", p, card)
            p.board.add(card)
            p.smiles += card.def.smiles
            log.add("${p.name} pose « ${card.def.title} » (+${card.def.smiles} sourires).")
            if (card.def.bonusDraw && deck.isNotEmpty()) p.hand.add(deck.removeAt(deck.lastIndex))
        }
        return ok
    }

    fun discard(playerId: String?, uid: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (acted) return error("Une seule carte par tour : termine ton tour.")
        val card = p.hand.find { it.uid == uid } ?: return error("Carte introuvable.")
        p.hand.remove(card)
        acted = true
        event("discard", p)
        discardPile.add(card)
        log.add("${p.name} défausse une carte.")
        return ok
    }

    fun endTurn(playerId: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        while (p.hand.size > 5) discardPile.add(p.hand.removeAt(p.hand.lastIndex))
        if (deck.isEmpty()) return end()
        turnIndex = (turnIndex + 1) % players.size
        drawn = false; acted = false
        current?.let { event("turn", it) }
        return ok
    }

    private fun end(): Map<String, Any?> {
        phase = "finished"
        winner = players.maxByOrNull { it.smiles }
        winner?.let { event("win", it) }
        log.add("Fin de partie. " + winner?.let { "${it.name} termine avec ${it.smiles} sourires." }.orEmpty())
        return mapOf("ok" to true, "finished" to true)
    }

    /** Vue TV : jamais les mains. */
    override fun publicState(): Map<String, Any?> = mapOf(
        "code" to code, "phase" to phase, "deckCount" to deck.size,
        "discardTop" to discardPile.lastOrNull()?.toMap(),
        "turnPlayerId" to if (phase == "playing") current?.id else null,
        "winner" to winner?.let { mapOf("id" to it.id, "name" to it.name, "smiles" to it.smiles) },
        "log" to log.takeLast(6), "last" to last, "packs" to packs.toList(), "drawn" to drawn, "acted" to acted,
        "players" to players.map { p ->
            mapOf(
                "id" to p.id, "name" to p.name, "smiles" to p.smiles, "connected" to p.connected,
                "handCount" to p.hand.size, "board" to p.board.map { it.toMap() },
            )
        },
    )

    override fun privateState(playerId: String): Map<String, Any?> {
        val p = players.find { it.id == playerId }
        return publicState() + ("you" to p?.let {
            mapOf(
                "id" to p.id, "name" to p.name, "smiles" to p.smiles,
                "hand" to p.hand.map { c -> c.toMap() + ("playable" to canPlay(p, c)) },
            )
        })
    }

    private companion object { const val NOT_YOUR_TURN = "Ce n’est pas ton tour." }
}
