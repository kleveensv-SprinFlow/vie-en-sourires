package com.vieensourires.tv

import com.vieensourires.tv.game.Game
import org.junit.Assert.*
import org.junit.Test

class GameTest {
    @Test fun partieComplete() {
        val game = Game("1234")
        val a = game.addPlayer("Kleveens").first!!
        val b = game.addPlayer("Sabrina").first!!
        assertNull(game.start()["error"])
        assertEquals(5, a.hand.size)
        var turns = 0
        while (game.phase == "playing" && turns++ < 500) {
            val p = game.players[game.turnIndex]
            game.draw(p.id)
            if (game.phase != "playing") break
            val card = p.hand.firstOrNull { game.canPlay(p, it) }
            if (card != null) game.play(p.id, card.uid, if (p == a) b.id else a.id)
            else game.discard(p.id, p.hand.first().uid)
            game.endTurn(p.id)
        }
        assertEquals("finished", game.phase)
        assertNotNull(game.winner)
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

class ExtensionTest {
    @Test fun unePiocheEtUneCarteParTour() {
        val game = Game("3333")
        val a = game.addPlayer("A").first!!
        game.addPlayer("B")
        game.start()
        game.draw(a.id)
        game.discard(a.id, a.hand.first().uid)
        assertNotNull(game.draw(a.id)["error"])
        assertNotNull(game.discard(a.id, a.hand.first().uid)["error"])
    }

    @Test fun leParapluieBloqueUnMalus() {
        val game = Game("4444")
        val a = game.addPlayer("A").first!!
        val b = game.addPlayer("B").first!!
        game.start()
        fun card(id: String) = com.vieensourires.tv.game.Card("$id-t",
            com.vieensourires.tv.game.DECK_TEMPLATE.first { it.id == id })
        b.board.add(card("parapluie"))
        a.hand.add(card("panne"))
        game.play(a.id, "panne-t", b.id)
        assertEquals(0, b.smiles)
        assertTrue(b.board.isEmpty())
    }
}
