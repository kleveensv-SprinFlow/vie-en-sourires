package com.vieensourires.tv.game

import java.util.UUID
import kotlin.random.Random

// Moteur pur : les règles de CARTES-ET-REGLES.md, sans Android ni réseau.
class Player(val id: String, val name: String) {
    /** Secret connu du seul téléphone du joueur : il permet de reprendre sa place. */
    val token: String = UUID.randomUUID().toString()
    val hand = mutableListOf<Card>()
    val board = mutableListOf<Card>()
    var smiles = 0
    var connected = true
    var color = 0
    var avatar = 0
    /** Malus subis et non annulés, avec les sourires perdus. */
    val wounds = mutableListOf<Pair<CardType, Int>>()
    var streak = 0
    var freshWound = false
    /** Vrai si un coup dur lui fait sauter son prochain tour. */
    var skip = false
}

/** Salon commun à tous les jeux du catalogue : code, joueurs, états publics et privés. */
abstract class Room(val code: String) {
    var phase = "lobby"
    val players = mutableListOf<Player>()

    /** Nombre de places à la table ; les couleurs se répètent au-delà de six. */
    open val maxPlayers = 6

    protected val ok = mapOf<String, Any?>("ok" to true)
    protected fun error(message: String) = mapOf<String, Any?>("error" to message)

    fun addPlayer(name: String?, color: Int = -1, avatar: Int = 0): Pair<Player?, String?> {
        if (phase != "lobby") return null to "La partie a déjà commencé."
        if (players.size >= maxPlayers) return null to "Partie complète ($maxPlayers joueurs maximum)."
        // Les pages insèrent le prénom en HTML : on retire les caractères de balisage.
        val clean = name.orEmpty().filterNot { it in "<>&\"'`" }.trim().take(20)
            .ifEmpty { "Joueur ${players.size + 1}" }
        val player = Player("p" + UUID.randomUUID().toString().take(8), clean)
        val wanted = if (color in 0..5) color else players.size % 6
        player.color = if (players.none { it.color == wanted }) wanted else (0..5).firstOrNull { c -> players.none { it.color == c } } ?: wanted
        player.avatar = avatar.coerceIn(0, 5)
        players.add(player)
        return player to null
    }

    abstract fun start(): Map<String, Any?>
    abstract fun publicState(): Map<String, Any?>
    abstract fun privateState(playerId: String): Map<String, Any?>
}

class Game(code: String, private val random: Random = Random.Default) : Room(code) {
    var deck = mutableListOf<Card>()
    val discardPile = mutableListOf<Card>()
    var turnIndex = 0
    val log = mutableListOf<String>()
    var winner: Player? = null
    var mode = "classique"
    var exts = emptySet<String>()
    var goal = 0
    private var starter = 0
    var drawn = false
        private set
    var acted = false
        private set
    /** Nombre de cartes que le joueur actif doit encore défausser. */
    var mustDiscard = 0
        private set
    private var extraCreative = false
    private var lastPosed: CardType? = null
    private val moments = mutableListOf<String>()
    private var last: Map<String, Any?>? = null
    private var seq = 0
    /** Dernière carte posée, envoyée ou défaussée : la TV la garde affichée. */
    private var played: Map<String, Any?>? = null

    private fun event(kind: String, by: Player, card: Card? = null, target: Player? = null) {
        last = mapOf(
            "seq" to ++seq, "kind" to kind, "by" to by.name, "byId" to by.id, "card" to card?.toMap(),
            "target" to target?.name, "targetId" to target?.id,
        )
        if (card != null) played = last
    }

    private fun note(text: String) { log.add(text) }

    fun configure(newMode: String?, chosen: Set<String>?, adultsAgree: Boolean = false): Map<String, Any?> {
        if (phase == "playing") return error("La partie a déjà commencé.")
        val wanted = newMode ?: mode
        if (wanted !in MODES) return error("Mode inconnu.")
        if (wanted == "adulte" && mode != "adulte" && !adultsAgree) return error("Mode 18+ : il faut l’accord de tous les joueurs.")
        val list = (chosen ?: exts).intersect(EXTENSIONS.toSet())
        if (list.size > 3) return error("3 extensions maximum : retire-en une d’abord.")
        mode = wanted
        exts = list
        return ok
    }

    override fun start(): Map<String, Any?> {
        if (players.size < 2) return error("Il faut au moins 2 joueurs.")
        deck = buildDeck(mode, exts, random)
        discardPile.clear(); log.clear(); moments.clear()
        drawn = false; acted = false; mustDiscard = 0; extraCreative = false; lastPosed = null; last = null; played = null
        winner = null; phase = "playing"
        goal = if (mode == "coop") 22 * players.size else 0
        for (p in players) {
            p.hand.clear(); p.board.clear(); p.wounds.clear(); p.smiles = 0; p.streak = 0; p.freshWound = false; p.skip = false
            repeat(5) { p.hand.add(deck.removeAt(deck.lastIndex)) }
        }
        // Celui qui a le moins de sourires en main commence ; la TV tranche les égalités.
        val lowest = players.minOf { p -> p.hand.sumOf { it.def.smiles } }
        starter = players.indices.filter { i -> players[i].hand.sumOf { it.def.smiles } == lowest }.random(random)
        turnIndex = starter
        note("La partie commence. ${players[turnIndex].name} ouvre le bal.")
        event("turn", players[turnIndex])
        return ok
    }

    private val current: Player? get() = players.getOrNull(turnIndex)

    private fun turnOf(playerId: String?): Player? =
        current?.takeIf { phase == "playing" && it.id == playerId }

    // ---- Conditions ----

    private fun count(p: Player, tag: String) =
        p.board.sumOf { if (!it.def.has(tag)) 0 else if (tag == "enfant" && it.def.id == "enfant-jumeaux") 2 else 1 as Int }
    private fun any(p: Player, tag: String) = p.board.any { it.def.has(tag) }

    private fun studyLevel(p: Player) = when {
        any(p, "niv3") -> 3
        any(p, "niv2") -> 2
        any(p, "niv1") -> 1
        else -> 0
    }

    fun revenues(p: Player): Int = p.board.sumOf { c ->
        c.def.effects.firstOrNull { it.length == 2 && it[0] == 'u' && it[1].isDigit() }?.let { it[1] - '0' } ?: 0
    }

    private fun meets(p: Player, token: String, card: CardType?): Boolean {
        val discount = when {
            card?.type == "maison" && any(p, "pacs") -> 1
            (card?.type == "voyage" || card?.type == "aventure") && any(p, "langues") -> 1
            else -> 0
        }
        return when (token) {
            "" -> true
            "etude1" -> studyLevel(p) >= 1
            "etude2" -> studyLevel(p) >= 2
            "etude3" -> studyLevel(p) >= 3
            "nEtude2" -> count(p, "etudes") >= 2
            "job" -> any(p, "metier")
            "rev1", "rev2", "rev3", "rev4" -> revenues(p) >= maxOf(1, (token.last() - '0') - discount)
            "union", "unionOld" -> any(p, "union")
            "rencontreOuUnion" -> any(p, "rencontre") || any(p, "union")
            "voyage" -> any(p, "voyage") || any(p, "aventure")
            "famille" -> any(p, "famille") || any(p, "doux")
            "sport2" -> count(p, "sport") >= 2
            "crea3" -> count(p, "creatif") >= 3
            "dispute" -> p.wounds.any { "dispute" in it.first.kind }
            "malusRecu" -> p.freshWound
            else -> any(p, token)
        }
    }

    private fun meetsAll(p: Player, req: String, card: CardType?) =
        req.split(' ').all { meets(p, it, card) }

    /** « a b|c » : une des branches doit être entièrement remplie. */
    private fun meetsReq(p: Player, def: CardType) = def.req.split('|').any { meetsAll(p, it, def) }

    /** Raison lisible qui empêche de poser la carte, ou null si elle est jouable. */
    fun blocked(p: Player, card: Card): String? {
        val def = card.def
        if (def.type == "malus") {
            return if (mode == "coop" || targetsFor(p, def).isNotEmpty()) null else "Aucun adversaire ne peut la recevoir."
        }
        if (!meetsReq(p, def)) return "Il faut d’abord : ${def.condition}."
        if (def.type == "union" && any(p, "union") && def.id != "union-renouvellement") return "Tu as déjà une union."
        if (def.type == "metier" && any(p, "metier")) return "Tu as déjà un métier."
        if ("replaceJob" in def.effects && jobFor(p) == null) return "Il te faut un autre métier en main."
        if ("takeDiscard" in def.effects && fromDiscard(p) == null) return "Rien de jouable dans la défausse."
        if ("swapVie" in def.effects && players.none { it != p && swappable(it) != null }) return "Personne n’a de carte à échanger."
        return null
    }

    fun canPlay(p: Player, card: Card) = blocked(p, card) == null

    fun targetsFor(p: Player, def: CardType): List<Player> =
        players.filter { it != p && it.streak < 2 && meetsReq(it, def) }

    private fun jobFor(p: Player): Card? = p.hand
        .filter { it.def.type == "metier" && meetsReq(p, it.def) }
        .maxByOrNull { it.def.smiles }

    private fun fromDiscard(p: Player): Card? = discardPile.lastOrNull {
        it.def.type != "malus" && "takeDiscard" !in it.def.effects && blocked(p, it) == null
    }

    private fun swappable(p: Player): Card? = p.board.lastOrNull { it.def.type in setOf("moment", "animal", "voyage", "achat") }

    // ---- Actions ----

    fun draw(playerId: String?, takeDiscard: Boolean = false): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (drawn) return error("Tu as déjà pioché ce tour-ci.")
        if (takeDiscard) {
            val top = discardPile.lastOrNull() ?: return error("La défausse est vide.")
            if (top.def.type == "malus" || !canPlay(p, top)) return error("Cette carte n’est pas jouable tout de suite.")
            discardPile.removeAt(discardPile.lastIndex)
            p.hand.add(top)
        } else {
            if (deck.isEmpty()) return error("La pioche est vide : joue ou défausse.")
            give(p, 1)
        }
        drawn = true
        event("draw", p)
        return ok
    }

    private fun give(p: Player, n: Int) = repeat(n) { if (deck.isNotEmpty()) p.hand.add(deck.removeAt(deck.lastIndex)) }

    fun play(playerId: String?, uid: String?, targetId: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (mustDiscard > 0) return error("Défausse d’abord $mustDiscard carte(s).")
        if (acted && !extraCreative) return error("Une seule carte par tour : termine ton tour.")
        if (!drawn && deck.isNotEmpty()) return error("Commence par piocher.")
        val card = p.hand.find { it.uid == uid } ?: return error("Carte introuvable.")
        if (acted && !card.def.has("creatif")) return error("La pose bonus est réservée à une carte créative.")
        blocked(p, card)?.let { return error(it) }
        val def = card.def
        val target = if (def.type == "malus" && mode != "coop" && "all" !in def.effects) {
            targetsFor(p, def).let { list -> list.find { it.id == targetId } ?: list.firstOrNull() }
                ?: return error("Aucun adversaire ne peut la recevoir.")
        } else null
        p.hand.remove(card)
        acted = true
        extraCreative = false
        if (def.type == "malus") attack(p, card, target) else pose(p, card)
        return ok
    }

    private fun bonus(p: Player, def: CardType): Int {
        var total = p.board.count { b -> b.def.effects.any { it.startsWith("mod:") && def.has(it.removePrefix("mod:")) } }
        for (e in def.effects) if (e.startsWith("if:") && meets(p, e.removePrefix("if:"), def)) total++
        if (def.type == "revenu" && any(p, "entrepreneur") && random.nextBoolean()) total++
        return total
    }

    private fun pose(p: Player, card: Card) {
        val def = card.def
        val previous = lastPosed
        // Une nouvelle maison remplace l’ancienne, dont les sourires restent acquis.
        if (def.has("maison")) p.board.filter { it.def.has("maison") }.forEach { p.board.remove(it); discardPile.add(it) }
        card.used = false
        card.earned = def.smiles + bonus(p, def)
        var extraSmiles = 0
        for (effect in def.effects) when (effect) {
            "draw1" -> give(p, 1)
            "draw2" -> give(p, 2)
            "discard1" -> mustDiscard = 1
            "extra" -> acted = false
            "extraCrea" -> extraCreative = true
            "chat" -> if (any(p, "maison")) give(p, 1)
            "perChild" -> extraSmiles += minOf(2, count(p, "enfant"))
            "perAnimal" -> extraSmiles += minOf(2, count(p, "animal"))
            "mirror" -> extraSmiles += minOf(3, maxOf(0, previous?.smiles ?: 0))
            "loseJob" -> remove(p) { it.def.type == "metier" || it.def.type == "revenu" }
            "loseUnion" -> remove(p) { it.def.type == "union" }
            "loseRevenue" -> p.board.lastOrNull { it.def.type == "revenu" }?.let { gone -> remove(p) { it === gone } }
            "loseStartup" -> p.board.filter { it.def.has("startup") }.forEach { p.board.remove(it); discardPile.add(it) }
            "replaceJob" -> jobFor(p)?.let { job ->
                remove(p) { it.def.type == "metier" }
                p.hand.remove(job)
                pose(p, job)
            }
            "takeDiscard" -> fromDiscard(p)?.let { found -> discardPile.remove(found); pose(p, found) }
            "swapDiscard" -> if (discardPile.isNotEmpty()) {
                p.hand.add(discardPile.removeAt(discardPile.lastIndex))
                mustDiscard = 1
            }
            "tourbillon" -> players.forEach { other ->
                if (other.hand.isNotEmpty()) discardPile.add(other.hand.removeAt(random.nextInt(other.hand.size)))
                give(other, 1)
            }
            "swapVie" -> swap(p)
        }
        // « Promotion » : le métier rapporte 1 sourire de plus, qui part avec lui.
        if (def.id == "revenu-promotion") p.board.firstOrNull { it.def.type == "metier" }?.let { it.earned++; p.smiles++ }
        // Grands-parents : les enfants posés ensuite comptent aussi, 2 sourires de bonus au total.
        if (def.type == "enfant") p.board.firstOrNull { it.def.id == "fam-grands-parents" }?.let {
            if (it.earned - it.def.smiles < 2) { it.earned++; p.smiles++ }
        }
        // « Pioche 1 quand un enfant est posé. »
        if (def.type == "enfant" && any(p, "enseignant")) give(p, 1)
        card.earned += extraSmiles
        p.board.add(card)
        p.smiles = maxOf(0, p.smiles + card.earned)
        lastPosed = def
        cure(p, def)
        note("${p.name} pose « ${def.title} » (${signed(card.earned)}).")
        val milestone = def.type in setOf("union", "enfant", "maison") || def.id == "revenu-heritage"
        if (milestone || card.earned >= 4) moments.add("${p.name} : ${def.title}")
        event(when {
            milestone || card.earned >= 5 -> "grand"
            def.guard.isNotEmpty() -> "guard"
            else -> "play"
        }, p, card)
    }

    private fun remove(p: Player, which: (Card) -> Boolean) {
        p.board.filter(which).forEach {
            p.board.remove(it)
            discardPile.add(it)
            p.smiles = maxOf(0, p.smiles - it.earned)
        }
    }

    private fun swap(p: Player) {
        val other = players.filter { it != p && swappable(it) != null }.maxByOrNull { swappable(it)!!.earned } ?: return
        val theirs = swappable(other)!!
        val mine = swappable(p)
        other.board.remove(theirs); p.board.add(theirs)
        p.smiles += theirs.earned
        other.smiles = maxOf(0, other.smiles - theirs.earned)
        if (mine != null) {
            p.board.remove(mine); other.board.add(mine)
            other.smiles += mine.earned
            p.smiles = maxOf(0, p.smiles - mine.earned)
        }
    }

    /** Annule un malus déjà subi et rend les sourires. */
    private fun cure(p: Player, def: CardType) {
        if (def.cure.isEmpty()) return
        val index = p.wounds.indexOfLast { w ->
            def.cure == "any" || w.first.kind.split(' ').any { it in def.cure.split(' ') }
        }
        if (index < 0) return
        val (malus, lost) = p.wounds.removeAt(index)
        p.smiles += lost
        note("${p.name} efface « ${malus.title} » (+$lost).")
    }

    private fun protection(p: Player, malus: CardType): Card? = p.board.firstOrNull { c ->
        !c.used && c.def.guard.isNotEmpty() &&
            (c.def.guard == "any" || malus.kind.split(' ').any { it in c.def.guard.split(' ') })
    }

    private fun attack(by: Player, card: Card, chosen: Player?) {
        val def = card.def
        discardPile.add(card)
        val targets = when {
            mode == "coop" -> listOf(by)
            "all" in def.effects -> players.filter { it != by }.take(3)
            else -> listOfNotNull(chosen)
        }
        for (target in targets) hit(by, card, target)
    }

    private fun hit(by: Player, card: Card, target: Player) {
        val def = card.def
        val shield = protection(target, def)
        if (shield != null) {
            shield.used = true
            note("${target.name} se protège de « ${def.title} » grâce à « ${shield.def.title} ».")
            event("shield", by, card, target)
            return
        }
        var loss = -def.smiles
        if (def.id == "malus-blessure" && any(target, "sportif")) loss = 2
        if (mode == "douce") loss = minOf(1, loss)
        loss = minOf(loss, target.smiles)
        target.smiles -= loss
        target.wounds.add(def to loss)
        target.streak++
        target.freshWound = true
        lose(target, def)
        if ("randHand" in def.effects && target.hand.isNotEmpty()) {
            discardPile.add(target.hand.removeAt(random.nextInt(target.hand.size)))
        }
        if ("steal" in def.effects && by != target && target.hand.isNotEmpty() && by.hand.isNotEmpty()) {
            val taken = target.hand.removeAt(random.nextInt(target.hand.size))
            val given = by.hand.removeAt(random.nextInt(by.hand.size))
            by.hand.add(taken)
            target.hand.add(given)
        }
        note(
            if (mode == "coop") "Épreuve pour l’équipe : « ${def.title} » (${signed(-loss)})."
            else "${by.name} envoie « ${def.title} » à ${target.name} (${signed(-loss)}).",
        )
        if (loss >= 2) moments.add("${target.name} : ${def.title}")
        event("malus", by, card, target)
    }

    /** Ce qu’un coup dur fait perdre en plus des sourires. Les cartes perdues vont à la défausse. */
    private fun lose(target: Player, def: CardType) {
        fun take(which: (Card) -> Boolean) {
            val gone = target.board.lastOrNull(which) ?: return
            remove(target) { it === gone }
            note("${target.name} perd « ${gone.def.title} ».")
        }
        for (effect in def.effects) when (effect) {
            "loseJob" -> take { it.def.type == "metier" }
            "loseChild" -> take { it.def.has("enfant") }
            "loseUnion" -> take { it.def.type == "union" }
            "loseRevenue" -> take { c -> c.def.effects.any { it.length == 2 && it[0] == 'u' && it[1].isDigit() } }
            "skip" -> target.skip = true
        }
    }

    private fun signed(n: Int) = (if (n > 0) "+$n" else "$n") + " sourire" + (if (n > 1 || n < -1) "s" else "")

    fun discard(playerId: String?, uid: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        val forced = mustDiscard > 0 || (acted && p.hand.size > 5)
        if (!forced) {
            if (acted) return error("Une seule carte par tour : termine ton tour.")
            if (!drawn && deck.isNotEmpty()) return error("Commence par piocher.")
        }
        val card = p.hand.find { it.uid == uid } ?: return error("Carte introuvable.")
        p.hand.remove(card)
        discardPile.add(card)
        if (mustDiscard > 0) mustDiscard-- else if (!acted) acted = true
        note("${p.name} défausse « ${card.def.title} ».")
        event("discard", p, card)
        return ok
    }

    fun endTurn(playerId: String?): Map<String, Any?> {
        val p = turnOf(playerId) ?: return error(NOT_YOUR_TURN)
        if (mustDiscard > 0 && p.hand.isNotEmpty()) return error("Défausse d’abord $mustDiscard carte(s).")
        if (!acted && p.hand.isNotEmpty()) return error("Pose ou défausse une carte avant de finir.")
        if (p.hand.size > 5) return error("Défausse jusqu’à 5 cartes.")
        if (!p.freshWound) p.streak = 0
        p.freshWound = false
        var next = turnIndex
        while (true) {
            next = (next + 1) % players.size
            // Pioche vide : on finit le tour de table (sauf en partie courte).
            if (deck.isEmpty() && (mode == "courte" || next == starter)) return end()
            val following = players[next]
            if (!following.skip) break
            following.skip = false
            following.freshWound = false
            note("${following.name} passe son tour.")
        }
        turnIndex = next
        drawn = false; acted = false; mustDiscard = 0; extraCreative = false
        current?.let { event("turn", it) }
        return ok
    }

    /** Après une pose ou une défausse : passe la main s’il ne reste rien à décider. */
    fun finishIfDone(playerId: String?) {
        val p = turnOf(playerId) ?: return
        if (acted && !extraCreative && mustDiscard == 0 && p.hand.size <= 5) endTurn(p.id)
    }

    private fun finalBonus(p: Player) =
        p.board.sumOf { c -> c.def.effects.count { it.startsWith("end:") && meets(p, it.removePrefix("end:"), c.def) } }

    fun ranking(): List<Player> = players.sortedWith(
        compareByDescending<Player> { it.smiles }.thenByDescending { it.board.size }.thenBy { it.wounds.size },
    )

    private fun end(): Map<String, Any?> {
        phase = "finished"
        players.forEach { it.smiles += finalBonus(it) }
        val order = ranking()
        val first = order.first()
        val shared = order.size > 1 && order[1].let {
            it.smiles == first.smiles && it.board.size == first.board.size && it.wounds.size == first.wounds.size
        }
        winner = first.takeUnless { shared || mode == "coop" }
        note(
            when {
                mode == "coop" -> "Score commun : ${players.sumOf { it.smiles }} pour un objectif de $goal."
                shared -> "Victoire partagée !"
                else -> "${first.name} termine avec ${first.smiles} sourires."
            },
        )
        event("win", first)
        return mapOf("ok" to true, "finished" to true)
    }

    /** Vue TV : jamais les mains. */
    override fun publicState(): Map<String, Any?> = mapOf(
        "code" to code, "phase" to phase, "deckCount" to deck.size, "mode" to mode, "exts" to exts.toList(),
        "discardTop" to discardPile.lastOrNull()?.toMap(), "goal" to goal, "total" to players.sumOf { it.smiles },
        "turnPlayerId" to if (phase == "playing") current?.id else null,
        "winner" to winner?.let { mapOf("id" to it.id, "name" to it.name, "smiles" to it.smiles) },
        "ranking" to if (phase == "finished") ranking().map { it.id } else null,
        "moments" to moments.takeLast(5), "log" to log.takeLast(6), "last" to last, "played" to played,
        "drawn" to drawn, "acted" to acted, "mustDiscard" to mustDiscard,
        "players" to players.map { p ->
            mapOf(
                "id" to p.id, "name" to p.name, "smiles" to p.smiles, "connected" to p.connected,
                "color" to p.color, "avatar" to p.avatar, "revenus" to revenues(p),
                "handCount" to p.hand.size, "skip" to p.skip, "board" to p.board.map { it.toMap() },
                "malus" to p.wounds.map { it.first.title },
            )
        },
    )

    override fun privateState(playerId: String): Map<String, Any?> {
        val p = players.find { it.id == playerId }
        return publicState() + (
            "you" to p?.let {
                mapOf(
                    "id" to p.id, "name" to p.name, "smiles" to p.smiles, "extra" to extraCreative,
                    "hand" to p.hand.map { c ->
                        val why = blocked(p, c)
                        val needsTarget = c.def.type == "malus" && mode != "coop" && "all" !in c.def.effects
                        c.toMap() + mapOf(
                            "playable" to (why == null), "why" to why,
                            "targets" to if (needsTarget) targetsFor(p, c.def).map { it.id } else null,
                        )
                    },
                )
            }
            )
    }

    private companion object { const val NOT_YOUR_TURN = "Ce n’est pas ton tour." }
}
