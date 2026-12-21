package com.vieensourires.tv.game

import kotlin.random.Random

/** Une carte du catalogue (voir Catalogue.kt, généré depuis CARTES-ET-REGLES.md). */
data class CardType(
    val id: String, val title: String, val type: String, val smiles: Int, val copies: Int,
    val condition: String, val effect: String, val text: String, val ext: String,
    val req: String, val fx: String, val tags: String, val guard: String, val cure: String, val kind: String,
) {
    private val tagSet = tags.split(' ').toSet() + type
    fun has(tag: String) = tag in tagSet
    val effects = fx.split(' ').filter { it.isNotEmpty() }
}

class Card(val uid: String, val def: CardType) {
    /** Sourires réellement obtenus en posant la carte (bonus compris). */
    var earned = 0
    /** Une protection ne sert qu’une fois. */
    var used = false

    fun toMap(): Map<String, Any?> = mapOf(
        "id" to def.id, "uid" to uid, "type" to def.type, "title" to def.title, "smiles" to def.smiles,
        "text" to def.text, "effect" to def.effect, "condition" to def.condition, "ext" to def.ext,
        "earned" to earned, "used" to used, "req" to def.req, "help" to explain(def),
        "revenue" to (def.effects.firstOrNull { it.length == 2 && it[0] == 'u' && it[1].isDigit() }?.let { it[1] - '0' } ?: 0),
    )
}

val EXTENSIONS = listOf("famille", "business", "aventure", "nature", "luxe", "chaos", "sport", "creatif", "douce")

/** Modes de jeu : classique, courte, douce (famille), grande (3 extensions), adulte (18+), coop. */
val MODES = listOf("classique", "courte", "douce", "grande", "adulte", "coop")

private val HARD_CARDS = setOf("transition-divorce", "biz-burnout", "sport-blessure", "chaos-vol-carte", "chaos-echange-vies",
    "malus-poste", "malus-envol", "malus-dispute", "malus-facture", "malus-fatigue", "luxe-dette")

fun cardsFor(mode: String, exts: Set<String>): List<CardType> {
    val active = when (mode) {
        "douce" -> setOf("base", "douce", "nature")
        "adulte" -> exts + "base" + "adulte"
        else -> exts + "base"
    }
    return CATALOGUE.filter { it.ext in active }.filterNot {
        (mode == "douce" && it.id in HARD_CARDS) ||
            (mode == "courte" && it.smiles >= 4 && it.type !in setOf("union", "enfant", "maison"))
    }
}

fun buildDeck(mode: String, exts: Set<String>, random: Random = Random.Default): MutableList<Card> =
    cardsFor(mode, exts).flatMap { def ->
        // Une partie courte garde un peu plus de la moitié des exemplaires.
        val copies = if (mode == "courte") (def.copies + 1) / 2 else def.copies
        (0 until copies).map { Card("${def.id}-$it", def) }
    }.shuffled(random).toMutableList()
