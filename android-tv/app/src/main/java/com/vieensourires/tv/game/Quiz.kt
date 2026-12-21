package com.vieensourires.tv.game

data class Question(val text: String, val choices: List<String>, val answer: Int)

val QUESTIONS = listOf(
    Question("Quelle est la capitale de l’Australie ?", listOf("Sydney", "Canberra", "Melbourne", "Perth"), 1),
    Question("Combien de côtés a un hexagone ?", listOf("5", "6", "7", "8"), 1),
    Question("Quelle planète est la plus proche du Soleil ?", listOf("Vénus", "Mars", "Mercure", "Terre"), 2),
    Question("Qui a peint la Joconde ?", listOf("Léonard de Vinci", "Michel-Ange", "Raphaël", "Monet"), 0),
    Question("Quel est le plus grand océan ?", listOf("Atlantique", "Indien", "Arctique", "Pacifique"), 3),
    Question("En quelle année l’Homme a-t-il marché sur la Lune ?", listOf("1959", "1969", "1979", "1989"), 1),
    Question("Quel gaz les plantes absorbent-elles pour grandir ?", listOf("Oxygène", "Azote", "Dioxyde de carbone", "Hélium"), 2),
    Question("Combien de joueurs par équipe au football ?", listOf("9", "10", "11", "12"), 2),
    Question("Quel est le plus grand animal du monde ?", listOf("Éléphant d’Afrique", "Baleine bleue", "Girafe", "Requin-baleine"), 1),
    Question("Quelle est la monnaie du Japon ?", listOf("Yuan", "Won", "Yen", "Baht"), 2),
    Question("Quel pays a la forme d’une botte ?", listOf("Grèce", "Italie", "Portugal", "Croatie"), 1),
    Question("Combien font 7 × 8 ?", listOf("54", "56", "58", "64"), 1),
    Question("Quel est le symbole chimique de l’or ?", listOf("Ag", "Or", "Au", "Fe"), 2),
    Question("Qui a écrit « Les Misérables » ?", listOf("Victor Hugo", "Émile Zola", "Balzac", "Dumas"), 0),
    Question("Quel est le plus long fleuve de France ?", listOf("La Seine", "La Loire", "La Garonne", "La Marne"), 1),
    Question("Combien de minutes y a-t-il dans une journée ?", listOf("1 240", "1 440", "1 640", "2 400"), 1),
)

/** Quiz : la question sur la TV, les réponses en secret sur les téléphones. */
class Quiz(code: String, private val rounds: Int = 8) : Room(code) {
    private var questions = emptyList<Question>()
    private var index = 0
    private val answers = LinkedHashMap<String, Int>() // dans l’ordre d’arrivée

    override fun start(): Map<String, Any?> {
        if (players.size < 2) return error("Il faut au moins 2 joueurs.")
        questions = QUESTIONS.shuffled().take(rounds)
        index = 0
        answers.clear()
        players.forEach { it.smiles = 0 }
        phase = "question"
        return ok
    }

    fun answer(playerId: String?, choice: Int): Map<String, Any?> {
        if (phase != "question") return error("Ce n’est pas le moment de répondre.")
        if (playerId == null || players.none { it.id == playerId }) return error("Joueur inconnu.")
        if (choice !in 0..3) return error("Réponse invalide.")
        if (playerId in answers) return error("Tu as déjà répondu.")
        answers[playerId] = choice
        if (players.filter { it.connected }.all { it.id in answers }) reveal()
        return ok
    }

    /** Bouton OK de la TV : montrer la réponse, puis passer à la suite. */
    fun next(): Map<String, Any?> {
        when (phase) {
            "question" -> reveal()
            "reveal" -> if (index + 1 >= questions.size) phase = "finished" else {
                index++
                answers.clear()
                phase = "question"
            }
            else -> return error("Rien à faire.")
        }
        return ok
    }

    // Un point par bonne réponse, un de plus pour la plus rapide.
    private fun reveal() {
        val right = answers.filterValues { it == questions[index].answer }.keys
        right.forEachIndexed { rank, id -> players.find { it.id == id }?.let { it.smiles += if (rank == 0) 2 else 1 } }
        phase = "reveal"
    }

    override fun publicState(): Map<String, Any?> {
        val question = questions.getOrNull(index)
        val shown = phase == "reveal" || phase == "finished"
        return mapOf(
            "code" to code, "phase" to phase, "number" to index + 1, "total" to questions.size,
            "question" to question?.text, "choices" to question?.choices,
            "answer" to if (shown) question?.answer else null,
            "players" to players.map {
                mapOf(
                    "id" to it.id, "name" to it.name, "score" to it.smiles, "connected" to it.connected,
                    "answered" to (it.id in answers),
                    "choice" to if (shown) answers[it.id] else null,
                )
            },
        )
    }

    override fun privateState(playerId: String): Map<String, Any?> =
        publicState() + ("you" to mapOf("id" to playerId, "choice" to answers[playerId]))
}
