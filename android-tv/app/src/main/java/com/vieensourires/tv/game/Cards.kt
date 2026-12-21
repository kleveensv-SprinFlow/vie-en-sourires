package com.vieensourires.tv.game

import kotlin.random.Random

// Cartes 100 % originales, portées de src/cards.js. Ne pas copier un jeu existant.
data class CardType(
    val id: String, val type: String, val title: String, val smiles: Int, val text: String,
    val copies: Int, val requires: String? = null, val bonusDraw: Boolean = false,
    val pack: String = "base",
)

data class Card(val uid: String, val def: CardType) {
    fun toMap(): Map<String, Any?> = mapOf(
        "id" to def.id, "uid" to uid, "type" to def.type, "title" to def.title,
        "smiles" to def.smiles, "text" to def.text,
    )
}

val DECK_TEMPLATE = listOf(
    CardType("etude-courte", "etudes", "Formation express", 1, "Une première étape, simple et solide.", 6),
    CardType("etude-longue", "etudes", "Long parcours", 2, "Tu prends le temps de bien te former.", 4),
    CardType("metier-artisan", "metier", "Artisan du quartier", 2, "Un métier concret, apprécié près de chez toi.", 3, "etudes"),
    CardType("metier-soignant", "metier", "Soignant", 3, "Tu aides les autres chaque jour.", 3, "etudes"),
    CardType("metier-createur", "metier", "Créateur indépendant", 2, "Tu construis ton activité à ton rythme.", 3, "etudes"),
    CardType("revenu-regulier", "revenu", "Revenu régulier", 2, "Le travail commence à porter ses fruits.", 6, "metier"),
    CardType("prime", "revenu", "Belle prime", 3, "Un effort reconnu au bon moment.", 3, "metier"),
    CardType("rencontre", "rencontre", "Belle rencontre", 1, "Un café, un sourire, et tout commence.", 6),
    CardType("union", "union", "Union", 3, "Vous choisissez d’avancer ensemble.", 4, "rencontre"),
    CardType("enfant", "enfant", "Un enfant arrive", 3, "La famille grandit, la maison aussi.", 5, "union"),
    CardType("appartement", "maison", "Premier appartement", 2, "Un chez-toi à décorer à ton goût.", 4, "revenu"),
    CardType("maison-jardin", "maison", "Maison avec jardin", 4, "De la place pour respirer et recevoir.", 2, "revenu"),
    CardType("animal", "animal", "Compagnon à quatre pattes", 2, "Il t’attend toujours avec joie.", 5),
    CardType("voyage", "voyage", "Grand voyage", 3, "Des souvenirs pour longtemps.", 4, "revenu"),
    CardType("moment-famille", "moment", "Moment en famille", 2, "Un repas simple, beaucoup de rires.", 5),
    CardType("amitie", "moment", "Amitié fidèle", 2, "Les bons amis traversent les années.", 4),
    CardType("panne", "malus", "Panne imprévue", -1, "Un souci qui coûte du temps et un sourire.", 3),
    CardType("fatigue", "malus", "Grosse fatigue", -1, "Il va falloir lever le pied.", 3),
    CardType("coup-de-pouce", "speciale", "Coup de pouce", 2, "Un proche te donne un vrai coup de main.", 3),
    CardType("nouveau-depart", "speciale", "Nouveau départ", 1, "Tu repars sur de bonnes bases. Pioche une carte bonus.", 2, bonusDraw = true),
    // Extensions originales de Vie en Sourires.
    CardType("sac-a-dos", "voyage", "Sac à dos", 2, "Un billet, un sac, et on verra bien.", 4, pack = "large"),
    CardType("tour-du-monde", "voyage", "Tour du monde", 4, "Tu reviens avec mille histoires.", 2, "revenu", pack = "large"),
    CardType("camping", "moment", "Nuit à la belle étoile", 2, "La tente penche, mais le ciel est parfait.", 3, pack = "large"),
    CardType("cabane", "maison", "Cabane au bord du lac", 3, "Ton refuge quand la ville fatigue.", 3, "revenu", pack = "large"),
    CardType("mal-de-mer", "malus", "Mal de mer", -1, "La traversée semble très longue.", 3, pack = "large"),
    CardType("concert", "moment", "Premier concert", 2, "Douze personnes, et une ovation.", 4, pack = "scene"),
    CardType("video-virale", "speciale", "Vidéo virale", 2, "Tout le monde en parle. Pioche une carte bonus.", 3, bonusDraw = true, pack = "scene"),
    CardType("tournee", "revenu", "Grande tournée", 4, "Ton nom en grand sur les affiches.", 2, "metier", pack = "scene"),
    CardType("trou-de-memoire", "malus", "Trou de mémoire", -1, "En plein discours, évidemment.", 3, pack = "scene"),
    CardType("parapluie", "bouclier", "Parapluie magique", 1, "Il arrête le prochain coup dur.", 4, pack = "rebond"),
    CardType("paperasse", "malus", "Avalanche de paperasse", -2, "Il manque toujours un formulaire.", 2, pack = "rebond"),
    CardType("trefle", "speciale", "Trèfle à quatre feuilles", 3, "La chance te sourit.", 2, pack = "rebond"),
)

val PACKS = setOf("large", "scene", "rebond")

fun buildDeck(packs: Set<String> = emptySet(), random: Random = Random.Default): MutableList<Card> =
    DECK_TEMPLATE.filter { it.pack == "base" || it.pack in packs }.flatMap { def -> (0 until def.copies).map { Card("${def.id}-$it", def) } }
        .shuffled(random).toMutableList()
