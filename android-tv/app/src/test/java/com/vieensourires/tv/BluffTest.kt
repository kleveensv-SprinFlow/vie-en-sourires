package com.vieensourires.tv

import com.vieensourires.tv.game.BLUFF_CATEGORIES
import com.vieensourires.tv.game.Bluff
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class BluffTest {
    private fun table(n: Int, seed: Int): Bluff {
        val game = Bluff("3333", Random(seed))
        repeat(n) { game.addPlayer("J$it") }
        return game
    }

    @Suppress("UNCHECKED_CAST")
    private fun you(game: Bluff, id: String) = game.privateState(id)["you"] as Map<String, Any?>

    @Suppress("UNCHECKED_CAST")
    private fun seats(game: Bluff) = game.publicState()["players"] as List<Map<String, Any?>>

    private val everything = BLUFF_CATEGORIES.map { it.id }.toSet()

    @Test
    fun wordFamiliesAreWellFormed() {
        val words = BLUFF_CATEGORIES.flatMap { it.families }.onEach { assertTrue(it.toString(), it.size >= 3) }.flatten()
        assertEquals(emptyList<String>(), words.groupingBy { it }.eachCount().filterValues { it > 1 }.keys.toList())
        assertTrue(words.all { it.isNotBlank() })
    }

    @Test
    fun adultWordsStayOutWithoutConsent() {
        val adult = BLUFF_CATEGORIES.filter { it.adult }.flatMap { it.families }.flatten().toSet()
        val game = table(3, 3)
        assertNotNull(game.configure(1, 0, setOf("coquin"), false)["error"])
        assertNull(game.configure(1, 0, everything, false)["error"])
        repeat(200) {
            assertNull(game.start()["error"])
            assertTrue(game.players.none { p -> you(game, p.id)["word"] in adult })
            game.phase = "finished"
        }
    }

    @Test
    fun onlyBluffersNoIntrus() {
        val game = table(7, 4)
        assertNull(game.configure(0, 3, everything, false)["error"])
        assertNull(game.start()["error"])
        val words = game.players.map { you(game, it.id)["word"] as String? }
        assertEquals(3, words.count { it == null })
        assertEquals(1, words.filterNotNull().distinct().size)
    }

    @Test
    fun impossibleSettingsAreRefused() {
        val game = table(3, 5)
        game.configure(0, 1, everything, false)
        assertNotNull(game.start()["error"])
        game.configure(2, 0, everything, false)
        assertNotNull(game.start()["error"])
        game.configure(0, 0, everything, false)
        assertNotNull(game.start()["error"])
    }

    @Test
    fun twelvePlayersCanSit() {
        val game = table(12, 6)
        assertEquals(12, game.players.size)
        assertNotNull(game.addPlayer("Trop").second)
    }

    @Test
    fun needsThreePlayers() {
        assertNotNull(table(2, 1).start()["error"])
        assertNull(table(3, 1).start()["error"])
    }

    @Test
    fun tvNeverSeesWordsOrRolesDuringPlay() {
        val game = table(5, 2)
        game.configure(1, 1, everything, false)
        game.start()
        val tv = game.publicState()
        assertNull(tv["civilWord"])
        assertTrue(seats(game).all { it["role"] == null })
        val words = game.players.map { you(game, it.id)["word"] as String? }
        assertEquals(1, words.count { it == null })
        assertEquals(2, words.filterNotNull().distinct().size)
        val pair = words.filterNotNull().distinct().toSet()
        assertTrue(BLUFF_CATEGORIES.flatMap { it.families }.any { it.containsAll(pair) })
    }

    @Test
    fun randomGamesAlwaysEnd() {
        repeat(1200) { seed ->
            val random = Random(seed)
            val n = 3 + seed % 10
            val game = table(n, seed)
            val total = 1 + random.nextInt((n - 1) / 2)
            val bluffers = if (n < 4) 0 else random.nextInt(total + 1)
            assertNull(game.configure(total - bluffers, bluffers, everything, true)["error"])
            assertNull(game.start()["error"])
            var steps = 0
            while (game.phase != "finished") {
                check(++steps < 300) { "partie bloquée : ${game.phase}" }
                val living = seats(game).filter { it["out"] == false }.map { it["id"] as String }
                when (game.phase) {
                    "clues", "result" -> assertNull(game.next(null, true)["error"])
                    "vote" -> living.forEach { voter ->
                        if (game.phase == "vote") game.vote(voter, (living - voter).random(random))
                    }
                    "guess" -> game.skipGuess()
                }
            }
            assertNotNull(game.publicState()["winners"])
            assertNotNull(game.publicState()["civilWord"])
            assertNull(game.start()["error"])
        }
    }

    @Test
    fun blufferWinsByGuessingTheCivilWord() {
        val game = table(5, 7)
        game.configure(1, 1, everything, false)
        game.start()
        val bluffer = game.players.first { you(game, it.id)["bluffer"] == true }.id
        val words = game.players.mapNotNull { you(game, it.id)["word"] as String? }
        val civil = words.groupingBy { it }.eachCount().maxByOrNull { it.value }!!.key
        while (game.phase == "clues") game.next(null, true)
        game.players.forEach { if (it.id != bluffer) game.vote(it.id, bluffer) }
        game.vote(bluffer, game.players.first { it.id != bluffer }.id)
        assertEquals("guess", game.phase)
        assertNull(game.guess(bluffer, " ${civil.uppercase()} ")["error"])
        assertEquals("finished", game.phase)
        assertEquals("Bluffeur", game.publicState()["winners"])
    }
}
