package com.vieensourires.tv.game

/*
 * Explications affichées sur les cartes. Elles sont tirées des mêmes champs que le moteur
 * (Game.kt), pour qu’une carte ne promette jamais autre chose que ce qu’elle fait.
 */

private val FAMILY = mapOf(
    "moment" to "carte Moment", "maison" to "maison", "creatif" to "carte créative", "sport" to "carte Sport",
    "voyage" to "voyage", "animal" to "animal", "etudes" to "carte Études", "revenu" to "revenu",
    "metier3" to "métier de niveau 3", "adulte" to "carte 18+",
)

private val TROUBLE = mapOf(
    "revenu" to "argent", "fatigue" to "fatigue", "stress" to "stress", "moral" to "moral", "burnout" to "burn-out",
    "famille" to "famille", "animal" to "animaux", "sante" to "santé", "dispute" to "dispute", "couple" to "couple",
    "jalousie" to "jalousie",
)

private fun smiles(n: Int) = "$n sourire" + if (n > 1) "s" else ""

private fun troubles(list: String) = list.split(' ').joinToString(" ou ") { TROUBLE[it] ?: it }

/** Ce qui arrive quand on pose la carte. */
private fun action(def: CardType): List<String> = def.effects.mapNotNull { effect ->
    val tag = effect.substringAfter(':')
    when {
        effect == "draw1" -> "Tu pioches 1 carte."
        effect == "draw2" -> "Tu pioches 2 cartes."
        effect == "discard1" -> "Puis tu défausses 1 carte."
        effect.startsWith("mod:") -> "Ensuite, chaque ${FAMILY[tag] ?: tag} que tu poses rapporte 1 sourire de plus."
        effect.startsWith("if:") -> "1 sourire de plus si tu as déjà : ${FAMILY[tag] ?: tag}."
        effect.startsWith("end:") ->
            "À la fin de la partie, 1 sourire de plus si tu as : ${if (tag == "langues") "Langues du monde" else "une maison"}."
        effect == "chat" -> "Tu pioches 1 carte si tu as une maison."
        effect == "perChild" -> "1 sourire de plus par enfant posé (2 maximum)."
        effect == "perAnimal" -> "1 sourire de plus par animal posé (2 maximum)."
        effect == "mirror" -> "Rapporte autant de sourires que la dernière carte posée (3 maximum)."
        effect == "takeDiscard" -> "Tu récupères la dernière carte jouable de la défausse et tu la poses."
        effect == "swapDiscard" -> "Tu prends la carte du dessus de la défausse, puis tu en défausses une."
        effect == "loseJob" -> "Tu quittes ton métier : il part avec tes revenus et leurs sourires."
        effect == "replaceJob" -> "Tu remplaces ton métier par un métier de ta main."
        effect == "loseUnion" -> "Tu quittes ton union et ses sourires."
        effect == "loseRevenue" -> "Tu perds aussi ton dernier revenu."
        effect == "loseStartup" -> "Tes cartes Startup sont vendues (leurs sourires restent)."
        effect == "swapVie" -> "Échange une de tes cartes posées avec celle d’un adversaire."
        effect == "tourbillon" -> "Tout le monde perd une carte au hasard et repioche."
        effect == "extra" -> "Tu peux poser une deuxième carte ce tour-ci."
        effect == "extraCrea" -> "Puis tu peux poser une carte créative en plus."
        else -> null
    }
}

/** À quoi la carte sert pour la suite. */
private fun use(def: CardType): String? {
    val money = def.effects.firstOrNull { it.length == 2 && it[0] == 'u' && it[1].isDigit() }?.let { it[1] - '0' }
    val level = (3 downTo 1).firstOrNull { def.has("niv$it") }
    return when {
        money != null -> "Argent : vaut $money billet${if (money > 1) "s" else ""} pour les maisons, voyages et achats."
        level != null -> "Permet de poser un métier de niveau $level" + if (def.has("ecoleart")) ", dont Artiste." else "."
        def.type == "metier" -> "Permet de poser des revenus. Un seul métier à la fois."
        def.has("rencontre") || def.type == "rencontre" -> "Permet ensuite de poser une union."
        def.type == "union" -> "Permet ensuite d’avoir des enfants."
        def.type == "enfant" || def.has("enfant") -> "Ouvre les cartes qui demandent un enfant."
        def.has("maison") -> "Ouvre les cartes Maison. Une nouvelle maison remplace l’ancienne."
        def.type == "voyage" -> "Ouvre les souvenirs de voyage."
        def.type == "animal" || def.has("animal") -> "Ouvre les cartes qui demandent un animal."
        def.has("course") -> "Ouvre les cartes Marathon, Victoire et Record."
        def.has("startup") -> "Ouvre les cartes Investisseur et Équipe."
        else -> null
    }
}

/** Pouvoirs permanents liés à une carte précise (voir Game.kt). */
private fun power(def: CardType): String? = when {
    def.has("enseignant") -> "Tu pioches 1 carte à chaque enfant posé."
    def.has("entrepreneur") -> "Chaque revenu a une chance sur deux de rapporter 1 sourire de plus."
    def.has("pacs") -> "Tes maisons coûtent 1 billet de moins."
    def.has("langues") -> "Tes voyages coûtent 1 billet de moins."
    def.id == "fam-grands-parents" -> "Les enfants posés ensuite comptent aussi (toujours 2 maximum)."
    def.id == "revenu-promotion" -> "Ton métier rapporte 1 sourire de plus."
    def.id == "enfant-jumeaux" -> "Compte comme 2 enfants."
    def.has("sportif") -> "Attention : une blessure te coûte 2 sourires."
    else -> null
}

private fun attack(def: CardType): List<String> = buildList {
    val loss = -def.smiles
    val extra = def.effects.mapNotNull {
        when (it) {
            "loseJob" -> "perd son métier"
            "loseChild" -> "perd un enfant"
            "loseUnion" -> "perd son couple"
            "loseRevenue" -> "perd son dernier revenu"
            "skip" -> "passe un tour"
            else -> null
        }
    }
    add(if ("all" in def.effects) "Chaque adversaire perd ${smiles(loss)} (3 joueurs maximum)."
        else "Pose-la sur un adversaire : il " + extra.joinToString("") { "$it et " } + "perd ${smiles(loss)}.")
    if ("randHand" in def.effects) add("Il perd aussi une carte de sa main, au hasard.")
    if ("steal" in def.effects) add("Tu échanges au hasard une carte de ta main avec la sienne.")
    val who = def.condition.removePrefix("Cible ")
    if (def.req.isNotEmpty()) add("Seulement contre un joueur $who.")
    val shields = CATALOGUE.filter { card ->
        card.guard.isNotEmpty() && card.guard != "any" && card.guard.split(' ').any { it in def.kind.split(' ') }
    }
    add("Se bloque avec : " + (shields.take(2).map { it.title } + "une protection totale").joinToString(", ") + ".")
}

/** Phrases complètes, de la plus importante à la moins importante. */
fun explain(def: CardType): List<String> {
    if (def.type == "malus") return attack(def)
    val lines = buildList {
        addAll(action(def))
        if (def.guard.isNotEmpty()) add(
            if (def.guard == "any") "Te protège une fois contre n’importe quel coup dur."
            else "Te protège une fois contre un coup dur : ${troubles(def.guard)}.",
        )
        if (def.cure.isNotEmpty()) add(
            "Efface un coup dur déjà reçu" + (if (def.cure == "any") "" else " (${troubles(def.cure)})") + " et rend les sourires.",
        )
        power(def)?.let(::add)
        use(def)?.let(::add)
    }
    return lines.ifEmpty { listOf("Rapporte simplement ${smiles(def.smiles)}.") }
}
