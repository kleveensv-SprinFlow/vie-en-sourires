package com.vieensourires.tv

import com.vieensourires.tv.game.*
import kotlin.random.Random
import org.junit.Assert.*
import org.junit.Test

private fun card(id: String, n: Int = 0) = Card("$id-t$n", CATALOGUE.first { it.id == id })

private fun table(): Triple<Game, Player, Player> {
    val game = Game("1234", Random(7))
    val a = game.addPlayer("A").first!!
    val b = game.addPlayer("B").first!!
    assertNull(game.start()["error"])
    game.turnIndex = 0
    return Triple(game, a, b)
}

/** Fait jouer des robots jusqu’à la fin et vérifie les invariants. */
private fun finish(game: Game) {
    var turns = 0
    while (game.phase == "playing" && turns++ < 2000) {
        val p = game.players[game.turnIndex]
        game.draw(p.id)
        var tries = 0
        while (!game.acted && tries++ < 4) {
            if (game.mustDiscard > 0) break
            val choice = p.hand.firstOrNull { game.canPlay(p, it) }
            if (choice != null) {
                val result = game.play(p.id, choice.uid, null)
                assertNull("tour $turns ${choice.def.id}: ${result["error"]}", result["error"])
            } else {
                val first = p.hand.firstOrNull() ?: break
                assertNull(game.discard(p.id, first.uid)["error"])
            }
        }
        while (game.mustDiscard > 0 && p.hand.isNotEmpty()) assertNull(game.discard(p.id, p.hand.first().uid)["error"])
        while (p.hand.size > 5) assertNull(game.discard(p.id, p.hand.first().uid)["error"])
        if (!game.acted && p.hand.isNotEmpty()) assertNull(game.discard(p.id, p.hand.first().uid)["error"])
        assertNull("fin du tour $turns", game.endTurn(p.id)["error"])
        game.players.forEach { assertTrue(it.smiles >= 0) }
    }
    assertEquals("finished", game.phase)
}

class GameTest {
    @Test fun leCatalogueCorrespondAuDocument() {
        assertEquals(201, CATALOGUE.size)
        assertEquals(445, CATALOGUE.sumOf { it.copies })
        assertEquals(81, CATALOGUE.count { it.ext == "base" })
        assertEquals(190, CATALOGUE.filter { it.ext == "base" }.sumOf { it.copies })
    }

    @Test fun desPartiesCompletesDansTousLesModes() {
        val random = Random(1)
        repeat(300) { n ->
            val game = Game("$n", random)
            repeat(2 + n % 5) { game.addPlayer("J$it") }
            game.configure(MODES[n % MODES.size], EXTENSIONS.shuffled(random).take(n % 4).toSet(), adultsAgree = true)
            game.start()
            finish(game)
        }
    }

    @Test fun laChaineEtudesMetierRevenu() {
        val (game, a, _) = table()
        assertNotNull(game.blocked(a, card("metier-artisan")))
        a.board.add(card("etude-formation-express"))
        assertNull(game.blocked(a, card("metier-artisan")))
        assertNotNull(game.blocked(a, card("maison-studio")))
        a.board.add(card("metier-artisan"))
        a.board.add(card("revenu-regulier"))
        assertNull(game.blocked(a, card("maison-studio")))
        assertNotNull(game.blocked(a, card("maison-appartement")))
    }

    @Test fun uneProtectionSertUneFois() {
        val (game, a, b) = table()
        b.smiles = 5
        b.board.add(card("speciale-protection"))
        a.hand.add(card("malus-panne"))
        game.draw(a.id)
        assertNull(game.play(a.id, "malus-panne-t0", b.id)["error"])
        assertEquals(5, b.smiles)
        assertTrue(b.board.first().used)
    }

    @Test fun leModeAdulteExigeUnAccord() {
        val game = Game("1")
        assertNotNull(game.configure("adulte", null)["error"])
        assertTrue(cardsFor("classique", EXTENSIONS.toSet()).none { it.ext == "adulte" })
        assertTrue(cardsFor("douce", emptySet()).none { it.id == "transition-divorce" })
        assertNotNull(game.configure("classique", EXTENSIONS.take(4).toSet())["error"])
    }

    @Test fun refuseUnSeulJoueur() {
        val game = Game("9999")
        game.addPlayer("Solo")
        assertTrue((game.start()["error"] as String).contains("2 joueurs"))
    }

    @Test fun laTvNeVoitJamaisLesMains() {
        val game = Game("1111")
        val a = game.addPlayer("<b>Ana</b>").first!!
        game.addPlayer("Bo")
        game.start()
        val players = game.publicState()["players"] as List<*>
        assertFalse((players[0] as Map<*, *>).containsKey("hand"))
        assertFalse(a.name.contains('<'))
        assertFalse(game.publicState().toString().contains(a.token))
    }
}

class QuizTest {
    @Test fun uneManche() {
        val quiz = com.vieensourires.tv.game.Quiz("2222", rounds = 2)
        val a = quiz.addPlayer("A").first!!
        val b = quiz.addPlayer("B").first!!
        quiz.start()
        assertNull(quiz.publicState()["answer"]) // jamais avant la révélation
        quiz.answer(a.id, 0)
        assertEquals("question", quiz.phase)
        quiz.answer(b.id, 1)
        assertEquals("reveal", quiz.phase)
        quiz.next(); quiz.next(); quiz.next()
        assertEquals("finished", quiz.phase)
    }
}

