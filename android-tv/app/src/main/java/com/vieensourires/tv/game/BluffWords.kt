package com.vieensourires.tv.game

/**
 * Mots du Bluff, rangés par familles de mots proches : civils et intrus reçoivent toujours
 * deux mots de la même famille. Une famille par ligne, mots séparés par des barres.
 */
class BluffCategory(val id: String, val label: String, val adult: Boolean, text: String) {
    val families: List<List<String>> = text.trim().lines().map { line -> line.split('|').map { it.trim() } }
}

val BLUFF_CATEGORIES = listOf(
    BluffCategory("animaux", "Animaux", false, """
        Lion|Tigre|Panthère|Guépard|Lynx
        Loup|Renard|Chacal|Coyote
        Chat|Chien|Lapin|Hamster|Cochon d'Inde
        Cheval|Âne|Zèbre|Poney
        Vache|Chèvre|Mouton|Cochon
        Dauphin|Requin|Baleine|Orque
        Abeille|Guêpe|Frelon|Bourdon
        Mouche|Moustique|Moucheron
        Aigle|Faucon|Vautour|Hibou
        Canard|Oie|Cygne|Pélican
        Poule|Dinde|Pintade|Paon
        Serpent|Lézard|Crocodile|Iguane
        Grenouille|Crapaud|Salamandre
        Singe|Gorille|Chimpanzé|Orang-outan
        Éléphant|Rhinocéros|Hippopotame
        Ours|Panda|Koala
        Girafe|Chameau|Dromadaire|Autruche
        Pieuvre|Méduse|Calamar
        Crabe|Homard|Crevette|Langouste
        Souris|Rat|Écureuil|Castor
        Papillon|Libellule|Coccinelle
        Perroquet|Toucan|Flamant rose
        Pingouin|Phoque|Morse|Otarie
    """),
    BluffCategory("pays", "Pays et villes", false, """
        France|Belgique|Suisse|Luxembourg
        Espagne|Portugal|Italie|Grèce
        Angleterre|Irlande|Écosse
        Allemagne|Autriche|Pays-Bas
        Suède|Norvège|Finlande|Danemark|Islande
        États-Unis|Canada|Australie
        Brésil|Argentine|Colombie|Pérou
        Mexique|Cuba|Jamaïque
        Maroc|Algérie|Tunisie|Égypte
        Sénégal|Côte d'Ivoire|Cameroun|Mali
        Haïti|Martinique|Guadeloupe
        Chine|Japon|Corée du Sud
        Thaïlande|Vietnam|Indonésie
        Inde|Pakistan|Népal
        Russie|Pologne|Ukraine
        Paris|Londres|New York|Tokyo
        Marseille|Lyon|Bordeaux|Toulouse
        Rome|Venise|Florence|Naples
        Dubaï|Las Vegas|Miami|Monaco
    """),
    BluffCategory("objets", "Objets", false, """
        Stylo|Crayon|Feutre|Craie
        Canapé|Fauteuil|Chaise|Tabouret
        Lampe|Bougie|Lampadaire|Lampe torche
        Couteau|Ciseaux|Rasoir|Hache
        Fourchette|Cuillère|Louche|Baguettes
        Verre|Tasse|Bol|Gourde
        Casserole|Poêle|Marmite
        Valise|Sac à dos|Sac à main|Cartable
        Montre|Réveil|Sablier|Horloge
        Parapluie|Parasol|Ombrelle
        Clé|Cadenas|Serrure|Badge
        Téléphone|Tablette|Ordinateur
        Télévision|Projecteur|Console de jeux
        Marteau|Tournevis|Perceuse|Scie
        Balai|Aspirateur|Serpillière|Éponge
        Oreiller|Couette|Matelas|Plaid
        Lunettes|Jumelles|Loupe|Télescope
        Brosse à dents|Peigne|Brosse à cheveux
        Frigo|Congélateur|Four|Micro-ondes
        Bague|Bracelet|Collier|Boucles d'oreilles
        Casquette|Bonnet|Chapeau|Casque
        Baskets|Tongs|Bottes|Talons
    """),
    BluffCategory("metiers", "Métiers", false, """
        Médecin|Infirmier|Chirurgien|Pharmacien
        Dentiste|Orthodontiste|Opticien
        Pompier|Policier|Gendarme|Militaire
        Boulanger|Pâtissier|Boucher|Poissonnier
        Cuisinier|Serveur|Barman
        Professeur|Directeur d'école|Surveillant
        Avocat|Juge|Notaire|Huissier
        Pilote|Hôtesse de l'air|Astronaute
        Chauffeur de taxi|Chauffeur de bus|Conducteur de train|Livreur
        Coiffeur|Esthéticienne|Tatoueur|Maquilleur
        Chanteur|Acteur|Danseur|Humoriste
        Peintre|Sculpteur|Photographe|Dessinateur
        Maçon|Plombier|Électricien|Menuisier
        Agriculteur|Jardinier|Fleuriste|Vigneron
        Journaliste|Écrivain|Présentateur télé
        Vigile|Détective|Agent secret
        Influenceur|Youtubeur|Streameur
    """),
    BluffCategory("corps", "Corps", false, """
        Main|Pied|Bras|Jambe
        Doigt|Orteil|Pouce|Ongle
        Coude|Genou|Poignet|Cheville
        Œil|Oreille|Nez|Bouche
        Langue|Dent|Lèvre|Gencive
        Cheveux|Barbe|Moustache|Sourcil|Cil
        Cœur|Poumon|Foie|Estomac
        Cerveau|Muscle|Os|Peau
        Épaule|Cou|Nuque|Dos
        Front|Joue|Menton
        Ventre|Nombril|Hanche|Taille
    """),
    BluffCategory("nourriture", "Nourriture", false, """
        Pomme|Poire|Pêche|Abricot
        Fraise|Cerise|Framboise|Mûre
        Banane|Mangue|Ananas|Noix de coco
        Orange|Citron|Pamplemousse|Clémentine
        Carotte|Navet|Radis|Betterave
        Courgette|Aubergine|Concombre|Poivron
        Pizza|Quiche|Tarte flambée
        Raclette|Fondue|Tartiflette
        Crêpe|Gaufre|Pancake|Beignet
        Croissant|Pain au chocolat|Brioche|Chausson aux pommes
        Glace|Sorbet|Yaourt glacé
        Chocolat|Caramel|Nougat|Praliné
        Café|Thé|Chocolat chaud|Tisane
        Jus d'orange|Limonade|Soda|Sirop
        Burger|Kebab|Tacos|Hot-dog
        Spaghettis|Lasagnes|Raviolis|Gnocchis
        Sushi|Maki|Nems|Samoussa
        Miel|Confiture|Pâte à tartiner
        Ketchup|Mayonnaise|Moutarde|Harissa
    """),
    BluffCategory("lieux", "Lieux", false, """
        Plage|Piscine|Lac|Rivière
        Montagne|Colline|Falaise|Volcan
        Forêt|Jungle|Savane|Désert
        Cinéma|Théâtre|Opéra|Cirque
        École|Collège|Université
        Hôpital|Clinique|Pharmacie
        Hôtel|Auberge|Camping|Gîte
        Château|Palais|Manoir
        Église|Mosquée|Temple|Cathédrale
        Supermarché|Marché|Épicerie|Centre commercial
        Restaurant|Cantine|Fast-food|Café-bar
        Gare|Aéroport|Port|Station de métro
        Bibliothèque|Librairie|Musée
        Zoo|Aquarium|Ferme
        Parc d'attractions|Fête foraine|Parc aquatique
        Prison|Commissariat|Tribunal
    """),
    BluffCategory("loisirs", "Sport et loisirs", false, """
        Football|Rugby|Handball|Basket
        Tennis|Ping-pong|Badminton|Squash
        Boxe|Judo|Karaté|Catch
        Ski|Snowboard|Luge|Patinage
        Natation|Plongée|Surf|Canoë
        Vélo|Trottinette|Roller|Skateboard
        Guitare|Violon|Banjo|Ukulélé
        Piano|Accordéon|Orgue|Synthé
        Batterie|Djembé|Tambour
        Poker|Belote|Tarot|Uno
        Échecs|Dames|Dominos
        Randonnée|Escalade|Chasse|Pêche à la ligne
        Karaoké|Bowling|Billard|Fléchettes
        Mariage|Anniversaire|Baptême|Réveillon
        Yoga|Musculation|Footing|Danse
    """),
    BluffCategory("coquin", "Coquin 18+", true, """
        Bisou|Roulage de pelle|Suçon|Câlin
        String|Culotte|Caleçon|Boxer
        Soutien-gorge|Corset|Porte-jarretelles|Nuisette
        Strip-tease|Pole dance|Lap dance
        Préservatif|Pilule|Stérilet
        Sex-toy|Menottes|Fouet|Bandeau sur les yeux
        Fesses|Seins|Cuisses|Tétons
        Plan d'un soir|Sexfriend|Relation libre
        Ex|Amant|Crush|Sugar daddy
        Tinder|Speed dating|Rendez-vous arrangé
        Orgasme|Frisson|Fantasme
        Sexto|Nude|Message bourré
        Love hotel|Sauna|Club libertin|Jacuzzi
        Massage|Fessée|Chatouilles|Morsure
        Kamasutra|Missionnaire|Levrette
    """),
)
