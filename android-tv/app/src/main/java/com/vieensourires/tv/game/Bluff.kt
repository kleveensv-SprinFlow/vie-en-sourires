package com.vieensourires.tv.game

import java.text.Normalizer
import kotlin.random.Random

private const val MAX_PLAYERS = 12

/**
 * Le Bluff : chacun a un mot secret et donne un indice à voix haute, puis on vote contre les imposteurs :
 * intrus (mot voisin, sans le savoir) et bluffeurs (aucun mot). Leur nombre se règle sur la TV.
 * Phases : lobby, clues, vote, guess (le bluffeur sans mot tente de deviner), result, finished.
 */
class Bluff(code: String, private val random: Random = Random.Default) : Room(code) {
    enum class Role(val label: String) { CIVIL("Civil"), INTRUS("Intrus"), BLUFFEUR("Bluffeur") }

    private val roles = HashMap<String, Role>()
    private val out = LinkedHashSet<String>()
    private val scores = HashMap<String, Int>()
    private val votes = HashMap<String, String>()
    private var civilWord = ""
    private var intrusWord = ""
    private var order = listOf<String>()
    private var speaker = 0
    private var round = 0
    private var news = ""
    private var eliminated: String? = null
    private var winners: String? = null
    private val usedWords = HashSet<String>()
    private var lastFamily: List<String>? = null
    private var intrusCount = 1
    private var bluffCount = 0
    private var categories = BLUFF_CATEGORIES.filter { !it.adult }.map { it.id }.toSet()
    private var event = 0

    override val maxPlayers = MAX_PLAYERS

    /** Les imposteurs restent toujours moins nombreux que les civils au départ. */
    private fun maxImpostors(n: Int) = ((n - 1) / 2).coerceAtLeast(1)

    private fun name(id: String?) = players.find { it.id == id }?.name.orEmpty()
    private fun alive() = players.filter { it.id !in out }

    /** Réglages choisis à la télécommande, avant ou entre deux parties. */
    fun configure(intrus: Int, bluffers: Int, wanted: Set<String>, adults: Boolean): Map<String, Any?> {
        if (phase != "lobby" && phase != "finished") return error("La partie est déjà lancée.")
        val allowed = BLUFF_CATEGORIES.filter { it.id in wanted && (!it.adult || adults) }.map { it.id }.toSet()
        if (allowed.isEmpty()) return error("Garde au moins une catégorie.")
        if (intrus !in 0..5 || bluffers !in 0..5) return error("Réglage impossible.")
        intrusCount = intrus
        bluffCount = bluffers
        categories = allowed
        event++
        return ok
    }

    override fun start(): Map<String, Any?> {
        if (phase != "lobby" && phase != "finished") return error("La partie est déjà lancée.")
        val n = players.size
        if (n < 3) return error("Il faut au moins 3 joueurs.")
        val impostors = intrusCount + bluffCount
        if (impostors == 0) return error("Ajoute au moins un intrus ou un bluffeur.")
        if (bluffCount > 0 && n < 4) return error("Le bluffeur se joue à partir de 4 joueurs.")
        if (impostors > maxImpostors(n)) return error("À $n joueurs : ${maxImpostors(n)} imposteur(s) maximum.")
        drawWords()

        roles.clear(); out.clear(); votes.clear(); winners = null; eliminated = null; round = 0
        val shuffled = players.shuffled(random)
        shuffled.forEachIndexed { i, player ->
            roles[player.id] = when {
                i < intrusCount -> Role.INTRUS
                i < impostors -> Role.BLUFFEUR
                else -> Role.CIVIL
            }
        }
        newRound("Regardez votre mot en secret. Chacun son tour, un seul indice.")
        return ok
    }

    /** Une famille au hasard puis deux mots dedans, sans revoir un mot tant qu'il en reste de neufs. */
    private fun drawWords() {
        val families = BLUFF_CATEGORIES.filter { it.id in categories }.flatMap { it.families }
        fun fresh() = families.filter { f -> f != lastFamily && f.count { it !in usedWords } >= 2 }
        if (fresh().isEmpty()) usedWords.clear()
        val family = fresh().random(random)
        val (a, b) = family.filter { it !in usedWords }.shuffled(random)
        usedWords.add(a); usedWords.add(b)
        lastFamily = family
        civilWord = a
        intrusWord = b
    }

    private fun newRound(message: String) {
        round++
        votes.clear()
        phase = "clues"
        val ids = alive().map { it.id }.shuffled(random)
        // Sans mot, parler en premier serait perdu d'avance : le bluffeur ne commence pas.
        val first = ids.indexOfFirst { roles[it] != Role.BLUFFEUR }.coerceAtLeast(0)
        order = ids.drop(first) + ids.take(first)
        speaker = 0
        news = message
        event++
    }

    /** « J'ai donné mon indice » (le joueur qui parle) ou « Suivant » (la télécommande). */
    fun next(playerId: String?, fromTv: Boolean): Map<String, Any?> {
        if (phase == "result") {
            if (!fromTv) return error("Action réservée à la TV.")
            newRound("Nouveau tour d'indices.")
            return ok
        }
        if (phase != "clues") return error("Ce n'est pas le moment.")
        if (!fromTv && playerId != order.getOrNull(speaker)) return error("Ce n'est pas à toi de parler.")
        speaker++
        event++
        if (speaker >= order.size) {
            phase = "vote"
            news = (if (intrusCount > 0) "Qui est l'intrus ?" else "Qui bluffe ?") + " Votez sur vos téléphones."
        }
        return ok
    }

    fun vote(playerId: String?, targetId: String): Map<String, Any?> {
        if (phase != "vote") return error("Le vote n'est pas ouvert.")
        if (playerId == null || playerId !in roles || playerId in out) return error("Tu ne votes plus.")
        if (targetId == playerId) return error("Vote pour quelqu'un d'autre.")
        if (alive().none { it.id == targetId }) return error("Ce joueur n'est plus en jeu.")
        votes[playerId] = targetId
        if (alive().all { it.id in votes }) count()
        return ok
    }

    /** La TV peut clore le vote si un téléphone ne répond plus. */
    fun closeVote(): Map<String, Any?> {
        if (phase != "vote") return error("Le vote n'est pas ouvert.")
        if (votes.isEmpty()) return error("Personne n'a encore voté.")
        count()
        return ok
    }

    private fun count() {
        val tally = votes.values.groupingBy { it }.eachCount()
        val best = tally.values.maxOrNull() ?: 0
        val top = tally.filterValues { it == best }.keys
        event++
        if (top.size != 1) {
            eliminated = null
            phase = "result"
            news = "Égalité : personne ne sort."
            return
        }
        val id = top.first()
        eliminated = id
        out.add(id)
        news = "${name(id)} sort de la partie. C'était : ${roles.getValue(id).label}."
        if (roles[id] == Role.BLUFFEUR) phase = "guess" else settle()
    }

    fun guess(playerId: String?, word: String): Map<String, Any?> {
        if (phase != "guess") return error("Ce n'est pas le moment.")
        if (playerId != eliminated) return error("Seul le bluffeur peut deviner.")
        if (plain(word).isEmpty()) return error("Écris un mot.")
        event++
        if (plain(word) == plain(civilWord)) {
            news = "${name(playerId)} a deviné « $civilWord » !"
            finish(Role.BLUFFEUR.label, players.filter { it.id == playerId })
        } else {
            news = "Raté ! ${name(playerId)} n'a pas trouvé."
            settle()
        }
        return ok
    }

    /** La TV passe la devinette si le bluffeur ne répond pas. */
    fun skipGuess(): Map<String, Any?> {
        if (phase != "guess") return error("Ce n'est pas le moment.")
        news = "Pas de réponse du bluffeur."
        settle()
        return ok
    }

    /** Les civils gagnent quand il ne reste aucun imposteur ; les imposteurs dès qu'ils les égalent. */
    private fun settle() {
        val left = alive()
        val impostors = left.filter { roles[it.id] != Role.CIVIL }
        when {
            impostors.isEmpty() -> finish(Role.CIVIL.label, players.filter { roles[it.id] == Role.CIVIL })
            left.size <= 2 || impostors.size >= left.size - impostors.size -> {
                val kinds = impostors.map { roles.getValue(it.id) }.toSet()
                finish(kinds.singleOrNull()?.label ?: "Imposteurs", impostors)
            }
            else -> phase = "result"
        }
    }

    private fun finish(side: String, won: List<Player>) {
        winners = side
        phase = "finished"
        for (player in won) {
            val role = roles[player.id] ?: continue
            scores.merge(player.id, if (role == Role.CIVIL) 1 else 3, Int::plus)
        }
    }

    private fun plain(word: String) = Normalizer.normalize(word.lowercase(), Normalizer.Form.NFD)
        .filter { it.isLetterOrDigit() }

    override fun publicState(): Map<String, Any?> {
        val over = phase == "finished"
        return mapOf(
            "game" to "bluff", "code" to code, "phase" to phase, "round" to round, "news" to news, "seq" to event,
            "speakerId" to if (phase == "clues") order.getOrNull(speaker) else null,
            "order" to if (phase == "clues") order else emptyList<String>(),
            "eliminatedId" to eliminated,
            "players" to players.map { p ->
                mapOf(
                    "id" to p.id, "name" to p.name, "color" to p.color, "avatar" to p.avatar,
                    "connected" to p.connected, "score" to (scores[p.id] ?: 0), "out" to (p.id in out),
                    "voted" to (p.id in votes),
                    // Un rôle ne se révèle qu'à l'élimination, ou à la fin.
                    "role" to if (over || p.id in out) roles[p.id]?.label else null,
                    "votes" to if (phase == "result" || phase == "guess" || over) votes.values.count { it == p.id } else 0,
                )
            },
            "winners" to winners,
            "intrus" to intrusCount, "bluffers" to bluffCount, "max" to maxPlayers,
            "maxImpostors" to maxImpostors(players.size),
            "categories" to BLUFF_CATEGORIES.map {
                mapOf("id" to it.id, "label" to it.label, "adult" to it.adult, "on" to (it.id in categories))
            },
            "civilWord" to if (over) civilWord else null,
            "intrusWord" to if (over && intrusCount > 0) intrusWord else null,
        )
    }

    override fun privateState(playerId: String): Map<String, Any?> {
        val player = players.find { it.id == playerId } ?: return publicState()
        // L'intrus ignore qu'il l'est : il voit seulement son mot. Le bluffeur, lui, sait qu'il n'en a pas.
        val role = roles[playerId]
        val word = when (role) { Role.CIVIL -> civilWord; Role.INTRUS -> intrusWord; else -> null }
        return publicState() + mapOf(
            "you" to mapOf(
                "id" to player.id, "name" to player.name, "word" to word,
                "bluffer" to (role == Role.BLUFFEUR), "out" to (playerId in out), "vote" to votes[playerId],
            ),
        )
    }
}
