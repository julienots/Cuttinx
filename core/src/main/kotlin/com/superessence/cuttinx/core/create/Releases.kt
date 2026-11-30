package com.superessence.cuttinx.core.create

/** What each version brings, shown in « Quoi de neuf » (newest first). */
object Releases {
    class Entry(val version: String, val title: String, val items: List<Pair<String, String>>)

    val all = listOf(
        Entry("4.6", "Montage ultra fluide", listOf(
            "Filtres comme dans les applis que tu connais" to "Un seul filtre par plan : en choisir un autre le remplace au lieu de s'empiler. Tes effets et ajustements faits à la main restent en place",
            "Intensité du filtre" to "Un curseur règle la force du filtre de 0 à 100 %, en direct sur l'aperçu, et la tuile « Aucun » le retire",
            "Filtre actif en surbrillance" to "Tu vois tout de suite quel filtre est posé sur le plan sélectionné",
            "Lecture plus fluide" to "Pendant la lecture, seuls la tête de lecture, le minutage et la timeline se mettent à jour : l'éditeur ne se redessine plus en entier 30 fois par seconde",
            "Diviser comme un pro" to "Sans sélection, « Diviser » coupe le plan de la piste principale sous la tête de lecture ; une piste trop près d'un bord n'annule plus toute la coupe",
            "Corrections" to "Les looks des actions rapides et du montage auto ne s'empilent plus ; toucher l'aperçu pendant la lecture sélectionne bien le calque",
        )),
        Entry("4.5", "La voix du Studio Script", listOf(
            "Voix off automatique" to "Ton texte est lu à voix haute par la synthèse vocale du téléphone (ou de Windows sur PC) : chaque écran dure le temps de la voix et la musique baisse toute seule pendant qu'elle parle",
            "4 voix" to "Naturelle, narrateur grave, énergique, douce",
            "Mot à mot" to "Les mots apparaissent un par un, au rythme de la voix ou de la lecture",
            "3 nouveaux styles" to "Mystère (brouillard, pluie), Tuto en étapes (numérotation automatique), Actu flash (plateau d'info)",
            "6 nouveaux fonds animés" to "Brouillard, pluie sur la vitre, cahier, plateau d'info, pluie de confettis, pluie de code",
        )),
        Entry("4.0", "Studio Script", listOf(
            "Studio Script : écris, CUTTINX filme" to "Colle un texte, une idée ou des paroles : chaque phrase devient un écran animé, au bon rythme de lecture, avec fond animé ou tes photos, transitions, musique et carte de fin. Une vraie vidéo modifiable, faite sur le téléphone",
            "7 styles de vidéo" to "Motivation, Le savais-tu ?, Storytime, Pub / promo, Tech / futur, Citation douce, et Paroles (chaque ligne tombe sur la mesure de la musique)",
            "Nouvelle famille : fonds animés" to "Dégradé vivant, vagues fluides, lampe à lave, grille rétro, rayons, champ de bokeh, ciel étoilé, rayures, ciel d'aurore, métal liquide, pop art, tunnel de lumière",
            "8 styles de texte" to "Holographique, glitch, bulle, générique de film, Y2K, or massif, terminal, magazine",
            "8 modèles de montage" to "Voyage cosmique, Futur / tech, Lo-fi chill, Storytime, Edit voiture, Documentaire nature, Concert / festival, Rétrospective",
        )),
        Entry("3.5", "Hyper réalité", listOf(
            "2 nouvelles familles d'effets" to "Cosmos & énergie (aura, éclairs, nébuleuse, aurores boréales, trou noir, supernova, vitesse lumière, plasma) et Art génératif (vitrail, peinture fluide, carte topo, mur de LED, mandala, éclats de verre, gravure, céramique)",
            "Des nouveautés dans toutes les familles" to "Verre liquide, aura floue, carte de dégradé, pellicule portrait, flou rotatif, encrage BD, soleil synthwave, nuit américaine, caustiques, heure dorée, loupe, lucioles, braises, pétales, caméscope REC, paillettes, scan facial, style peinture IA, cube holographique…",
            "6 transitions spectaculaires" to "Supernova, éclair, bris de verre, morphing liquide, cellules, trou noir",
            "24 filtres Hyper réalité" to "Super-pouvoir, Tempête, Galaxie, Grand Nord, Vitesse lumière, Aura portrait, Soleil couchant, Synthwave 1986, Case de BD, Cathédrale, Concert géant… aussi dans le Studio Photo",
            "Audio nouvelle génération" to "Son 8D qui tourne autour de la tête, basses boostées, lo-fi, chorus, phaser, trémolo, vinyle, soirée d'à côté, mastering express ; voix chorale, présentateur et ASMR",
            "7 gestes de montage" to "Mode Hyper, zoom alterné, transitions Hyper, flash sur les coupes, son 8D, son pro express, soleil couchant",
            "Accueil animé" to "Aurore lumineuse en mouvement, particules et compteurs de tout ce que contient CUTTINX",
        )),
        Entry("3.4", "Ultra technologies et capture d'écran", listOf(
            "4 nouvelles familles d'effets" to "Ultra technologies, Interface HUD, Vision IA, 3D & dimensions : rayons volumétriques, mise au point IA, HDR ultra, scan LiDAR, vision thermique, trou de ver, effet Droste…",
            "4 transitions et 12 filtres Ultra tech" to "Téléportation, faille holographique, portail dimensionnel, saut hyperespace ; Capteur 8K, Blockbuster IMAX, Cockpit, Opération nocturne…",
            "Filmer son écran" to "Jeux, applis, tutos jusqu'en 1440p 60 i/s, avec le son du téléphone et / ou ta voix, pause et arrêt depuis la notification",
            "Caméra encore plus pro" to "60 i/s, HDR, niveau, zones sûres TikTok / Reels / Shorts, anneau lumineux, verrouillage AE/AF, durée max, zoom ×10",
        )),
        Entry("3.3", "Des nouveautés partout", listOf(
            "11 outils de montage en un geste" to "Rythme rapide, vélocité, ralenti final, saccade d'accroche, mode ciné, 3·2·1, carte de fin, coupes glitch, zoom lent, diaporama, moins d'1 minute",
            "16 effets vidéo" to "Reflet balayant, lumières de club, pop art, gouttes sur la vitre, confettis, poussière d'or, bulles, rayons X, mise au point centrale, filtre étoile…",
            "16 transitions" to "Encre, brûlure, spirale, hexagones, pois, fondu lumineux, coupe RVB, aspiration, glissement élastique, coup de poing, chute pivot…",
            "16 filtres et une famille Tendances" to "Soirée club, carte premium, jour de pluie, fête, paillettes, souvenir instantané, terminal… aussi dans le Studio Photo",
            "7 styles de texte, 8 modèles de montage" to "Chrome, autocollant, gamer néon, affiche, signature, feutre, rétro diner ; unboxing, fitness, motivation, mème, mode, fête, immobilier, ASMR",
            "Studios" to "3 dispositions de collage, 3 formats photo (3:4, 2:1, 21:9), 3 tons de légende (storytime, promo, astuce), 14 bruitages, 6 thèmes Twitch",
        )),
        Entry("3.2", "Le réalisateur autonome", listOf(
            "Réalisateur autonome (Plus)" to "CUTTINX regarde toutes tes prises, écoute ta musique et monte le film entier : accroche, montée, climax sur le drop, final, coupes sur les temps",
            "4 styles" to "Viral, Cinéma, Hype ou Récit, de 15 s à 3 min, avec le compte rendu de chaque décision",
            "Stabilisation IA (Plus)" to "Le tremblement de la caméra est mesuré image par image et compensé, les panoramiques voulus sont gardés",
            "Raccords mouvement (Plus)" to "Flou de vitesse et panoramique filé dans le sens exact du mouvement de la caméra à chaque coupe",
        )),
        Entry("3.1", "Prépare, publie, fais le buzz", listOf(
            "Studio GIF" to "Une vidéo devient un GIF animé : boomerang, inversé, ralenti ou accéléré, légende façon mème, partage direct",
            "Planning de publication" to "Ta semaine sur TikTok, Instagram, YouTube… les meilleurs moments pour publier et un rappel à l'heure",
            "Légendes et hashtags" to "Trois légendes au choix selon le ton, hashtags adaptés, vérification des limites de chaque réseau",
            "Suivi" to "Publications à venir, en retard, série de semaines publiées",
        )),
        Entry("3.0", "Bien plus que la vidéo", listOf(
            "Studio Photo" to "Filtres en direct, réglages pro, recadrage aux formats des réseaux, amélioration automatique (Plus)",
            "Collage et carrousel" to "Grilles, mosaïques, une grande photo, bandes ; carrousel Instagram sans raccord visible",
            "Studio Audio" to "Couper, fondus, volume aux normes (-14 LUFS), voix radio, débruitage studio (Plus)",
            "Nouvel accueil" to "Version mise en avant, barre de navigation, accès direct à tous les studios",
        )),
        Entry("2.7", "Filme, monte, publie", listOf(
            "Caméra CUTTINX" to "4K stabilisé, prompteur, prises directement dans le montage, coupe des blancs (Plus)",
            "Publication directe" to "TikTok, Instagram, YouTube, Snapchat, WhatsApp… en un geste",
        )),
        Entry("2.6", "Des outils en un geste", listOf(
            "Barre d'outils" to "Zoom sur les coupes, transitions, fondus, accroche, boucle… sans menu",
            "6 outils Plus" to "Montage sur la musique, coupe des blancs, best-of, égalisation des plans, vertical intelligent, son studio",
        )),
        Entry("2.5", "Filtres en image", listOf(
            "Aperçus" to "Chaque filtre et chaque effet montré sur ton plan",
            "Nouveautés" to "22 filtres, 12 effets, 8 modèles de montage",
        )),
    )
    val current get() = all.first()
}
