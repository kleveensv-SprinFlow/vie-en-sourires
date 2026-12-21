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
        assertEquals(203, CATALOGUE.size)
        assertEquals(450, CATALOGUE.sumOf { it.copies })
        assertEquals(83, CATALOGUE.count { it.ext == "base" })
        assertEquals(195, CATALOGUE.filter { it.ext == "base" }.sumOf { it.copies })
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

    @Test fun laPromotionAugmenteLeMetier() {
        val (game, a, _) = table()
        val job = card("metier-artisan")
        a.board.addAll(listOf(card("etude-formation-express"), job, card("revenu-regulier")))
        val promo = card("revenu-promotion")
        a.hand.add(promo)
        game.draw(a.id)
        assertNull(game.play(a.id, promo.uid, null)["error"])
        assertEquals(1, job.earned)
        assertEquals(promo.def.smiles + 1, a.smiles)
    }

    @Test fun lesGrandsParentsSontPlafonnesEtLesJumeauxComptentDouble() {
        val (game, a, _) = table()
        a.board.addAll(listOf(card("union-pacs"), card("enfant-jumeaux")))
        val grands = card("fam-grands-parents")
        a.hand.clear(); a.hand.add(grands)
        game.draw(a.id)
        assertNull(game.play(a.id, grands.uid, null)["error"])
        assertEquals(grands.def.smiles + 2, a.smiles)
        assertNull(game.endTurn(a.id)["error"])
        game.turnIndex = 0
        val child = card("enfant-arrivee")
        a.hand.clear(); a.hand.add(child)
        game.draw(a.id)
        a.hand.removeAll { it !== child }
        assertNull(game.play(a.id, child.uid, null)["error"])
        assertEquals(grands.def.smiles + 2 + child.def.smiles, a.smiles)
    }

    @Test fun lesCoupsDursFontVraimentPerdre() {
        val (game, a, b) = table()
        b.smiles = 20
        b.board.addAll(listOf(card("metier-artisan"), card("union-pacs"), card("enfant-arrivee")))
        for ((n, id) in listOf("malus-poste", "malus-envol").withIndex()) {
            val malus = card(id, n)
            a.hand.clear(); a.hand.add(malus)
            game.draw(a.id); a.hand.removeAll { it !== malus }
            assertNull(game.play(a.id, malus.uid, b.id)["error"])
            assertNull(game.endTurn(a.id)["error"])
            game.turnIndex = 1
            b.hand.clear()
            assertNull(game.endTurn(b.id)["error"])
        }
        assertEquals(listOf("union-pacs"), b.board.map { it.def.id })
    }

    @Test fun laFatigueFaitPasserUnTour() {
        val (game, a, b) = table()
        val malus = card("malus-fatigue")
        a.hand.clear(); a.hand.add(malus)
        game.draw(a.id); a.hand.removeAll { it !== malus }
        assertNull(game.play(a.id, malus.uid, b.id)["error"])
        assertNull(game.endTurn(a.id)["error"])
        assertEquals(a.id, game.players[game.turnIndex].id)
        assertFalse(b.skip)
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

    @Test fun leTourPasseSeulEtLaCarteResteAffichee() {
        val (game, a, b) = table()
        a.hand.clear(); a.hand.add(card("animal-chat"))
        assertNull(game.draw(a.id)["error"])
        assertNull(game.play(a.id, "animal-chat-t0", null)["error"])
        game.finishIfDone(a.id)
        assertEquals(b.id, game.publicState()["turnPlayerId"])
        // Le tour a changé, mais la TV sait toujours quelle carte vient d’être posée.
        assertEquals("play", (game.publicState()["played"] as Map<*, *>)["kind"])
        assertNull(game.draw(b.id)["error"])
        assertEquals("play", (game.publicState()["played"] as Map<*, *>)["kind"])
    }

    @Test fun chaqueCarteExpliqueCeQuElleFait() {
        CATALOGUE.forEach { def ->
            val lines = explain(def)
            assertTrue("${def.id} sans explication", lines.isNotEmpty())
            assertTrue("${def.id} trop long : $lines", lines.size <= 4)
        }
        assertEquals("Permet de poser un métier de niveau 2.", explain(CATALOGUE.first { it.id == "etude-licence" }).single())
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
