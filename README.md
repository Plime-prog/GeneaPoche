# GénéaPoche

Application Android de généalogie de poche : recherches généalogiques en France (actes N/B/M/D/S), sans rien oublier.

## Présentation

Un outil léger, complet et **autonome** pour :
- **saisir vite** : au fil de l'eau (père, mère, époux/épouse, **tous** les enfants) ou par acte d'état civil, en mode **saisie rapide** puis « Compléter » pour les détails ;
- **savoir quoi chercher ensuite** : journal de recherches intelligent (5 du jour, En cours, Toutes, Négatives, Statistiques), où chaque recherche est une tâche avec statut, priorité et note ;
- **conserver les preuves** : captures d'écran et photos d'actes dans chaque bloc d'événement (chiffrées sur l'appareil), carnet de sources citées acte par acte ;
- **suivre ce qui est sûr** : pastilles vertes (vérifié) ou rouge doux (à vérifier) ;
- **échanger** : export/import **GEDCOM 5.5.1 compatible Heredis**, sans perte des champs propres à GénéaPoche.

Périmètre : France uniquement, actes N/B/M/D/S.

## Fonctions principales

- **Fiche / Biographie / Recherches** (v0.103) : trois onglets par personne ; synthèse et cadres repliés sur la Fiche, événements touchables et repères historiques dans la Biographie, recherches repliées dans leur onglet.
- **Fiches par événements** : N/B/M/D/S regroupés dans l'ordre généalogique NBMDS, éditable par appui long via la saisie d'acte pré-remplie depuis la fiche.
- **Saisie d'acte** : témoins, coche « Signe » derrière chaque personne citée, prêtre, officier d'état civil, transcription, conjoint survivant ou décédé persisté sur les actes D/S, enfant déclarant sur un décès ; actes enrichis (déclaration, légitimité, contrat de mariage, cérémonie, cimetière…).
- **Numérotation automatique** : Sosa-Stradonitz et d'Aboville, rien ne se saisit.
- **v0.227** : esthétique : échelle d'espacement et de taille d'icônes uniforme, couleurs d'avertissement et d'accent nommées.
- **v0.226** : implexe et consanguinité (coefficient de Wright) dans l'écran Complétude de l'arbre.
- **v0.225** : opération nettoyage (aperçu, puis correction des espaces superflus ; doublons, dates, communes et fiches isolées signalés).
- **v0.224** : comparateur GEDCOM avant import (nouvelles personnes, déjà présentes, complétées, en conflit), import plus rapide.
- **v0.223** : « 5 du jour » Geneanet beaucoup plus rapides (index inverse, mémos), menu du thème supprimé (l'application suit le système).
- **v0.222** : correction de la lenteur des calculs (export et import GEDCOM environ 5 fois plus rapides, listes de l'écran Personnes mémorisées, diagnostic de démarrage hors du fil principal).
- **v0.221** : suite de l'uniformité visuelle (titres, boutons texte, fonds et contours aux couleurs du thème, lisibles en mode sombre).
- **v0.220** : tendances de décembre 2026 (texte plus lisible, tuiles et fil d'Ariane aux couleurs du thème, mode sombre).
- **v0.219** : première étape de l'uniformité visuelle (coins 8 / 12 dp, tailles de texte, gris nommés, test de charte).
- **v0.218** : lieux au format Heredis (« Paris 10e » en ville + subdivision), Geneanet †1869 / °1854 / ~1873, textes de l'application à l'infinitif.
- **v0.217** : code INSEE jamais affiché (conservé en mémoire), fiche à droite des lignes Sosa, noms approchants Geneanet (finales ER/ERT/ERRE, AN/AND/ANT/EN/ENT, particules, noms composés).
- **v0.216** : menus Journal et Arbre à icônes avec fil d'Ariane, Sosa avec recherches ouvertes, noms de famille approchants et année de naissance entre parenthèses (Geneanet), anciennes communes de A à Z, frise « En même temps » plus haute avec repères d'années et de mois, appui long sur un recensement de la chronologie.
- **v0.215** : lieux exportés « précision, commune, département », retour à l'écran d'avant le verrouillage, Recherches fusionnées dans la Synthèse, « En même temps » zoomable au pincement, Boîte à outils regroupée avec fil d'Ariane.
- **v0.214** : « 5 du jour » toujours complets (1+1+3), Personnes simplifié, chronologie par jour et recensements avec citation, Communes groupées, « En même temps » refondu (repères, histoire, remplissage).
- **v0.213** : « 5 du jour » 1 Geneanet + 1 changement de branche + 3 autres, textes dépliables, Personnes (date, générations repliables), corrections diverses.
- **v0.212** : Outils > « En même temps » : population en vie pendant une période, reliée entre elle (barre du temps).
- **v0.211** : cercle des Sosa 1 à 15 (changement de branche et 5 du jour), actualisation corrigée, acte de naissance rattaché.
- **v0.210** : fiche « Recherches » avec provenance (prouvé / à prouver / manquant), identifiant unique, Sosa par génération, 5 du jour complété.
- **v0.209** : menu Journal « En cours » (blocs libres, personnes cliquables), statut « Suspendue », 5 du jour par générations, priorités selon le rang.
- **v0.208** : correctif de diagnostic de l'arrêt au démarrage de la v0.207 (suivi d'activité suspendu, trace d'arrêt affichée au lancement suivant).
- **v0.207** : fiche > onglet Manques (tout ce qui manque, par rubrique) ; Journal > Synthèse : bloc « changer de branche » (peu consultée, incomplète, abandonnée) et une recherche de ces branches dans « 5 du jour ».
- **v0.206** : lieux à l'étranger et conversion des anciennes communes (Outils > Communes, sources obligatoires) ; Sosa ; « + Note liée » rattache une note existante ; synthèse repliable (recensements, B, S) ; diagnostic du Journal accéléré, observations Geneanet en total ; « 5 du jour » en premier, filtre par épingles, plus d'onglet Tâches.
- **v0.205** : fiche > Recherches réduite à la « Synthèse » (coche pour toute saisie, croix = recherche négative, lien des enfants = acte de naissance, + Mariage / + Enfant sur la ligne du titre) ; Outils > Archives (grille des départements, liens en texte) ; menus Outils et Arbre sur deux lignes ; Notes déplacées dans Sources.
- **v0.204** : « Les 5 du jour » = 1 observation Geneanet (convertible en recherche) + 4 recherches de même présentation, plus de recherche d'actes non enregistrés ; identité du tableau synchronisée avec la coche de la fiche (un acte enregistré = identité trouvée) ; tableau de synthèse compact (un symbole par cellule, épingles de couleur pour St. et Pr., intitulés abrégés, lien de l'acte de naissance des enfants) ; source choisie = Registre, Du, Au et Lien remplis ; formulaire harmonisé.
- **v0.203** : Journal : menu « Tableau » supprimé (le tableau est dans la fiche) ; « 5 du jour » sans commentaire, sans recherche d'actes, avec 5 observations Geneanet du jour.
- **v0.202** : tableau de la fiche : ligne « Militaire » (hommes majeurs), colonne « Acte » à la place des lignes d'actes, « Résultat » en première colonne et premier champ, gris / vert / rouge, lien limité à ce que l'on recherche ; père / mère : seulement des personnes plus âgées ; observations Geneanet (fiche et Journal > Synthèse) : seulement ce qui manque dans la base.
- **v0.201** : déverrouillage (« Saisir une phrase secrète » sous le pavé, empreinte seule tout en bas) ; fiche : « + Geneanet », « + Source » et « + Note liée » sur une ligne (blocs affichés seulement s'ils contiennent quelque chose, notes liées listées), veuvages dans la chronologie, père = hommes seulement et mère = femmes seulement, date de naissance en tête des lignes « Ajouter un lien », onglet Recherches : tableau de bord « Synthèse » (titres figés, lignes compactes, couleurs noir/vert/rouge), observations Geneanet masquées quand la fiche a son lien et reprises dans Journal > Synthèse.
- **v0.200** : **Journal > Recherches > Tableau** (tableau de bord à double entrée : une personne, ses recherches en lignes — identité, naissance, actes, baptême, mariages, enfants, décès, sépulture, recensements — et en colonnes — comment, commune, registre, période, lien, consultation, résultat, statut, priorité, notes ; tout est prérempli et synchronisé avec le journal et la fiche) ; doublons et citations Geneanet identifiés par nom + prénoms + naissance ; indicateurs dans l'arbre d'Aboville (dépliage conservé) ; biographie : divorces, veuvages, remariages ; chronologie ordonnée dans l'année ; bloc vert figé ; « + Source » ; empreinte réduite en bas de l'écran de déverrouillage.
- **v0.199** : **registre des recherches négatives** (Journal > Recherches > Négatives : commune, période, type d'acte, registre consulté ; le journal ne repropose plus une recherche entièrement couverte ; bouton « Rien trouvé » sur chaque recherche ; inclus dans les sauvegardes .gpbak) ; « Sans postérité » déplacé dans le bloc Enfant(s) ; grand bouton d'empreinte de pouce au déverrouillage.
- **v0.198** : revue de la v0.197 (« sans alliance » / « sans postérité ») : les recherches encore ouvertes **disparaissent aussitôt** (y compris le mariage dans la recherche groupée des actes non enregistrés), un état devenu faux (conjoint ou enfant ajouté ensuite) est ignoré puis effacé, l'import d'un .ged reprend les états ; 25 nouveaux tests.
- **v0.197** : états établis **Sans alliance** et **Sans postérité** sur la fiche (balises privées `_GPSANS` / `_GPPOST` dans le .ged).
- **v0.196** : **les blocs Geneanet sont conservés dans le fichier .ged** (balise privée `_GPGN`, une ligne par entrée : auteur, lien, texte recopié, horodatage) et relus à l'import, y compris lors d'une fusion dans une base existante. Un .ged exporté AVANT cette version ne les contient pas : utiliser la sauvegarde .gpbak. **Non essayée sur le téléphone.**
- **v0.195** : **alerte rouge** par-dessus tout en cas d'erreur (écran figé plus de 4 s, arrêt brutal à la dernière utilisation, erreur signalée) avec bouton « Copier le rapport » ; **correction du figeage** causé par l'analyse des textes Geneanet (expressions régulières recompilées des centaines de milliers de fois sur une grosse base). **Non essayée sur le téléphone.**
- **v0.194** : correction : les frères et sœurs (et parents, enfants, conjoints) **déjà liés dans la base** ne sont plus déclarés « absents de la base » quand Geneanet écrit un autre prénom ou une année estimée (« ?1679 ») ; l'écart d'année est signalé à part. **Non essayée sur le téléphone.**
- **v0.193** : comparaison de l'**en-tête** Geneanet (Né/Baptisé/Décédé/Inhumé le…, Marié le… avec…) avec la fiche (date absente, plus précise ou différente ; lieu absent ou différent) ; une même information donnée par plusieurs blocs Geneanet n'apparaît qu'**une fois** (« Geneanet (Arbre A, Arbre B) … ») ; Sources > Nouvelle : description, notes et extrait dans le même cadre que « Commune ». **Non essayée sur le téléphone.**
- **v0.192** : lecture du format **réel** des textes recopiés de Geneanet (« Homme sosa Pierre BRUNO ?1727-1774 », « Gall (Le) », rubriques « Union(s) et enfant(s) », « Mariée le … avec … dont ») : noms reconnus par mots et départagés par les années (père et fils homonymes), parents lus dans l'ordre père/mère, la personne elle-même ignorée dans la fratrie. **Non essayée sur le téléphone.**
- **v0.191** : le texte Geneanet recopié est maintenant lu pour ses **relations** (rubriques Parents, Grands-parents, Frères et sœurs, Enfants, Marié/Avec ; phrases « fils de X et de Y », « marié avec X ») : pour chaque personne citée, les Observations disent si le lien est déjà dans la base, absent ou différent, et listent les personnes citées absentes de la base. Aucun accès à Internet. **Non essayée sur le téléphone ; le format exact de vos textes recopiés reste à confirmer.**
- **v0.190** : les informations recopiées dans le bloc Geneanet alimentent les **Observations** des personnes citées (phrase reprise telle quelle, lien vers la fiche où elle a été recopiée, années citées absentes de la fiche signalées « à vérifier »). Toujours aucun accès à Internet. **Non essayée sur le téléphone.**
- **v0.189** : fiche : « Conjoint(s) » et « Unions » fondus en un seul cadre (toucher un conjoint ouvre sa fiche, résumé de l'union dessous, éditeur replié) ; bloc Geneanet sans cadre, entrées repliées, appui long sur le nom pour le modifier ; de cujus choisi avec un champ de recherche ; cadres des recherches avancées et de Sources > Nouvelle harmonisés sur « Commune » ; Journal > Toutes > Enfants : « G-1 – Génération des enfants du de cujus ». **Non essayée sur le téléphone.**
- **v0.188** : arbres (enfants dans l'ordre des naissances, Sosa en pastille verte à cadre épais), « Toutes » : Enfants et Conjoints regroupés par génération comme les Sosa, plus de « ? » dans Autres ; sources : « Description du registre » (affichée dans le carnet avec les notes) et types « Registre des naissances / baptêmes / mariages / décès / sépultures » ; bloc Geneanet : champs compacts et texte conservé au redéploiement. **Non essayée sur le téléphone.**
- **v0.187** : retours sur la v0.186 — **carnets et notes libres enfin conservés d'un lancement à l'autre** (ils étaient lus avant la saisie du PIN), empreinte (et non visage) avec cause affichée si indisponible, bloc Geneanet corrigé (titre = auteur, champ lien compact, recopie horodatée, texte conservé au redéploiement), arbre descendant borné (plus de zone blanche), recherche avancée qui filtre aussi la liste des recherches, recherches des conjoints. **Non essayée sur le téléphone.**
- **v0.186** : **biométrie** (empreinte ou visage proposés après un déverrouillage par PIN, PIN toujours possible), **bloc Geneanet** sur la fiche (auteur, lien en simple texte, informations recopiées ; aucun accès à Internet), **arbre descendant** (bascule ⇅ dans l'onglet Arbre), sous-menus de « Toutes » : Sosa / Enfants / Conjoints / Autres, étiquettes qui gardent leurs majuscules, transcription d'une source enregistrée automatiquement. **Non essayée sur le téléphone.**
- **v0.185** : **menu Notes** (Journal > Notes, avant « Stat. ») : carnets, étiquettes, recherche, notes épinglées, liens vers fiches, recherches, actes et sources, « Notes liées » sur les fiches et les recherches ; notes de fiche, de recherche et notes libres du Journal visibles et modifiables au même endroit ; tout s'enregistre automatiquement et fait partie de la sauvegarde `.gpbak`. **Non essayée sur le téléphone (compilée et testée par la CI seulement ; l'aspect n'a pas été vu).**
- **v0.184** : **notes et recherches** : la note d'une fiche et la note d'une recherche s'**enregistrent toutes seules** (plus de bouton), avec un champ de saisie plus robuste (mot recopié après « Entrée »), « Toutes » en quatre sous-menus (Sosa, Aboville hors Sosa, Latéraux, Autres) à générations repliées, statut et priorité mis à jour immédiatement dans « 5 du jour » ; bloc de notes et « Actualiser » retirés de « Toutes ». **Non essayée sur le téléphone.**
- **v0.183** (stabilisée, confirmée sur téléphone) : **mise à jour des dépendances** (AGP 9.5.3, Kotlin et compilateur Compose 2.5.0, BOM Compose 2026.11.01, compileSdk 37.1) ; aucune fonction nouvelle ; **non essayée sur le téléphone**.
- **Version de référence : v0.183**, stabilisée (comme les v0.181 et v0.182) et confirmée sur le téléphone le 11 décembre 2026.
- **v0.182** : **changement du code PIN sans figer l'écran (confirmé sur téléphone)** : le calcul de la clé (trois fois 600 000 itérations) se fait en arrière-plan, le bouton affiche « Calcul en cours… ».
- **v0.181** (version stabilisée, confirmée sur téléphone) : **harmonisation du Journal** : « Priorités » devient **5 du jour** (menu par défaut du Journal, sans les recherches « Rechercher son père / sa mère » ni personne sans numéro) ; recherches et tâches partagent la même ligne colorée et le même menu (statut, priorité, note) dans Toutes, 5 du jour et Tâches, regroupés par génération comme Manques ; « Que faire en dix minutes ce soir ? », durée estimée et échéance supprimées ; filtre de priorité ; un acte non enregistré est une recherche ; priorité haute par défaut pour les actes non enregistrés et les Sosas ; commune contrôlée dans la recherche avancée.
- **v0.180** (confirmé sur téléphone) : saisie rapide d'un mariage avec **conjoint(e)** : choix de la fiche (recherche nom ou prénom), marié et mariée déduits des sexes, remariage reconnu, contrôle des doublons, annulation des liens d'union.
- **v0.179** : la recherche de la liste des personnes porte sur toutes les fiches, quel que soit l'onglet (Aboville, Autres, lettre).
- **v0.178** (confirmé sur téléphone) : la saisie rapide (naissance, mariage, décès, sépulture, baptême) écrit dans la fiche comme un acte complet : biographie, « Sa vie », chronologie, formulaire d'acte ; bouton Annuler.
- **v0.177** : acte rapide (recherche sur nom ou prénom, personne existante obligatoire, commune contrôlée, contrôle des doublons, champs pré-remplis) ; notes de fiche sans triplons après export/import ; Observations à jour ; recherche dans les choix de père, mère, enfant.
- **v0.176** : le banc émulateur vérifie de bout en bout l'acte rapide (puis son annulation), un acte de naissance complet et la création d'une source ; application inchangée.
- **v0.175** : révision complète du français affiché (accents, orthographe) ; garde-fou orthographique en test ; acte rapide, bouton Annuler, rappel de sauvegarde.
- **v0.174** : banc étendu (recherches, suppression, tâches minutées) ; démarrage après le PIN allégé.
- **v0.173** : banc d'essai sur émulateur (téléphone et tablette, 5 000 personnes).
- **v0.172** : enregistrement hors du fil principal pour les grandes bases (plus de 1 000 personnes).
- **v0.171** : documentation mise à jour (récapitulatif « reste à faire », nombre de tests vérifié par un test).
- **v0.170** : enregistrement complet après déverrouillage / suppression hors du fil principal.
- **v0.169** : remariage dans la chronologie ; suppression d'une personne plus rapide.
- **v0.168** : saisie d'un second mariage (remariage) depuis « Ajouter un événement ».
- **v0.167** : le diagnostic du Journal se calcule en arrière-plan.
- **v0.166** : le Journal mémorise ses calculs (diagnostic, tri des recherches) au lieu de les refaire à chaque affichage.
- **v0.165** : la liste des Tâches s'affiche par paquets de 30.
- **v0.164** : correctif du gel pendant le tri par numéro.
- **v0.163** : l'enregistrement après un import ne fige plus l'écran (travail en arrière-plan, fenêtre modale).
- **v0.162** : correctif du gel à l'import d'un gros fichier (expressions régulières compilées une seule fois).
- **v0.161** : correctif du gel (mémorisation de l'analyse des dates et des accents).
- **v0.160** : correctif du gel de l'écran principal (lecture des dates).
- **v0.159** : Journal › Recherches › Priorités et Tâches (statut, priorité, échéance, « que faire en 10 minutes ce soir ? » : échéance, durée et ce menu supprimés en v0.181), dates républicaines et juliennes conservées à l'export GEDCOM (`@#DFRENCH R@`, `@#DJULIAN@`), test sur un faux arbre de 5 000 personnes (`Test.ged`).
- **v0.158** : Personnes › Aboville (arbre qui se déplie sur place), unions multiples (remariages, divorces) et veuvage revus, sortie PDF hors réseau (fiche, arbre, petit livre).
- **v0.157** : menu Personnes revu (Sosa avec navigation latéraux/descendants, A–Z, Autres ; Aboville et Branches supprimés), Recherches › Toutes en trois menus (Sosa, latéraux, autres).
- **v0.156** : Recherches regroupe « 5 du jour » et « Manques », numérotation recalculée à l'ouverture, conjoints hors d'Aboville et Branches, repères et durées vérifiés sur sources, pastilles de fiabilité (acte vu / déduit / à vérifier).
- **v0.155** : suivi des manques par génération (Outils), contrôle de cohérence étendu (témoins, déclarant, âge au décès), conjoints numérotés par lettre (6.2.4b) et sans recherche, branches sans conjoints, durée du service militaire. Voir `docs/NUMEROTATION.md`.
- **v0.154** : repères généalogiques (datés et calculés), âge du parent remplacé par « (décédé) » après son décès, recherches horodatées, Personnes → fiche choisie. Voir `docs/REPERES-GENEALOGIQUES.md`.
- **v0.153** : dates approximatives de proche en proche (enfants, petits-enfants), âge à l'acte proposé automatiquement, correctif du figement (expressions régulières compilées une seule fois).
- **v0.152** : dates approximatives de naissance et de décès déduites des autres fiches (signalées dans Observations), Journal à l'ouverture, retour au dernier écran après le PIN.
- **v0.151** : toujours le Journal à l'ouverture, témoin dans la chronologie (plus dans la biographie), âge du témoin conservé, bloc « Observations » de la fiche.
- **v0.150** : avertissement sur les homonymes, témoins/officier (personne existante, âge, résidence, biographie), Journal à la première ouverture du jour.
- **v0.149** : image 2048 px (mémoire), Stat. Géographie : départements utilisés seuls, Biographie : enfants chronologiques.
- **v0.148** : diagnostic des blocages, déclarant d'un décès = personne existante (biographie, âge), Saisie personne/source en demi-écran avec image, sources : commune contrôlée.
- **v0.147** : fiche (conjoints/enfants en ordre chronologique), Descendance alignée, menu Ligne de vie supprimé. L'application reste strictement **locale** : aucune permission Internet, aucune connexion.
- **v0.146** : menu Arbre : **Descendance** (liste dépliable) et **Complétude** (jauges d'ancêtres connus par génération, parents à rechercher).
- **v0.145** : menu Arbre enrichi : **Sablier**, **Parenté** (chemin entre deux personnes), **Frise historique** (régimes et événements sur la ligne de vie).
- **v0.144** : acte de mariage depuis une femme via « Ajouter un événement › Mariage » enfin correct (marié = mari et ses parents, mariée = elle et ses parents).
- **v0.143** : retour arrière corrigé partout (sous-écrans Stat./Géographie, Journal, Boîte à outils, Arbre mémorisés), conjoint et enfants dans l'Éventail, acte de mariage depuis une femme (conjoint retrouvé même si le lien est à sens unique).
- **v0.142** : **Éventail** (menu Arbre) des ascendants sur 3 générations, comme l'arbre ; acte de mariage depuis une femme corrigé ; bouton « Autres recherches ».
- **v0.141** : retour arrière (flèche) partout, rouverture à l'écran quitté, recherches qui ouvrent directement la bonne saisie, « Autres recherches » du jour, acte de mariage corrigé pour une femme, onglet « Stat. » (voir CHANGELOG).
- **Fiche** (v0.140) : blocs distincts **Conjoint(s)** et **Enfant(s)**, chacun avec une croix pour retirer le lien (confirmation, la fiche n'est jamais supprimée) ; père et mère existants choisis parmi les hommes / les femmes seulement ; chronologie unique où les actes sans date prennent leur place naturelle N, B, M, D, S.
- **Onglet Recherches** (v0.138) : bloc **Notes** libre (chiffré), recherche avancée compacte, **toutes** les recherches en liste repliée, et onglet **5 du jour** (cinq recherches variées qui changent chaque jour). *(Depuis la v0.181, c'est l'inverse : un acte non enregistré devient une recherche, de priorité haute.)*
- **Journal de recherches** : recherches à mener, anomalies à vérifier (enfant né après le décès de son père, mère trop jeune, fratrie trop rapprochée…), doublons avec fusion guidée « Garder A / Garder B » sans aucune perte.
- **Cohérence partout** : un enfant né avant son parent est refusé sur toutes les voies d'ajout (saisie, choix de fiche, nouveau parent, acte, import fusionné) ; homonymes proposés avec leurs dates.
- **Boîte à outils** (100 % locale) : calendrier républicain ↔ grégorien (julien, fêtes, décades), calculateur de dates (âges, écarts, durées), calculateur de parenté (« Marie est la cousine germaine de Pierre »). Depuis la v0.101 : **repères historiques** (rapprochement avec les dates des ancêtres), **arbre du chemin de parenté**, **« Que s'est-il passé cette année ? »** et **chronologie d'une famille** (plusieurs personnes juxtaposées, incohérences en rouge). La **Saisie** est le 6e onglet (Personnes / Journal / Arbre / Outils / Sources / Saisie) ; le menu **Autres** liste les personnes sans numéro.
- **Carnet de sources** : une source décrite une seule fois, citée autant de fois que nécessaire (n° d'acte, vue n°/total, fiabilité 0-3), exportée en GEDCOM (SOUR, QUAY, PAGE).
- **GEDCOM sans perte** : les champs propres à GénéaPoche (balises `_GP*`) survivent à l'export puis au réimport, plus une NOTE de synthèse lisible dans Heredis.
- **Arbre 4 générations** avec les enfants du couple central, zoom tactile ; **recherche** par nom et lieu ; **statistiques et géographie** (répartition par département, voyage chronologique) ; mode sombre ; mise en page adaptative tablette/paysage.

Historique détaillé version par version : [CHANGELOG.md](CHANGELOG.md). Architecture et bilan technique : [docs/](docs/) (bilans datés : [docs/BILAN-2026-11-17.md](docs/BILAN-2026-11-17.md), [docs/AUDIT-2026-11-15.md](docs/AUDIT-2026-11-15.md) ; état actuel : [docs/RESTE-A-FAIRE.md](docs/RESTE-A-FAIRE.md)).

## Modèle de sécurité — exact, avec ses limites

- **Application 100 % locale : aucune connexion Internet, nulle part** (vérifié automatiquement à chaque build).
- **Aucune permission Internet** dans le manifeste (seule permission : `USE_BIOMETRIC`, pour l'empreinte ou le visage, sans lien avec le réseau) : l'application elle-même ne transmet rien.
- ✅ **Zéro Internet** : plus aucun lien ni recherche vers les archives départementales (supprimés en v0.33) ; le seul échange externe reste le fichier GEDCOM.
- Stockage local **chiffré AES-256/GCM** avec une **clé maître aléatoire de 256 bits liée au code PIN** (double enveloppe PBKDF2 + AndroidKeyStore) : sans le PIN, aucune donnée ne se déchiffre.
- **Code PIN** : PBKDF2-HmacSHA256 (600 000 itérations), codes triviaux refusés, phrase secrète possible, blocage progressif après 5 erreurs (30 s / 2 min / 10 min / 1 h) insensible au changement de l'heure.
- **FLAG_SECURE** : captures d'écran et aperçu dans les applications récentes interdits.
- **Reverrouillage** automatique (délai réglable, immédiat par défaut) et à l'extinction de l'écran ; purge de la mémoire au verrouillage.
- **Sauvegarde .gpbak chiffrée** exportable/importable avec phrase secrète (PBKDF2 600 000 itérations depuis la v0.108) ; écritures atomiques et durables.

**Limites, en toute honnêteté :**
- ⚠️ Les exports GEDCOM et images sont en clair, à manipuler avec prudence.
- ⚠️ Sans le code PIN, la base est indéchiffrable : **aucune récupération possible**.

Détails dans [SECURITY.md](SECURITY.md) et [PRIVACY.md](PRIVACY.md) (politique de confidentialité en français).

## Installation

**Téléchargement direct de la dernière version (v0.227)** : page [Releases](https://github.com/Plime-prog/GeneaPoche/releases/latest) — APK `GeneaPoche-v0.227-release.apk` (signé) ou `GeneaPoche-v0.227-debug.apk`. **Mise à jour depuis une version antérieure à la v0.140 : désinstaller une fois l'ancienne version après avoir exporté une sauvegarde `.gpbak` — voir `docs/SIGNATURE.md`.**

Sinon, depuis les sources :

1. Onglet **Actions** → dernier run vert → artefact **geneapoche-vX.Y-release** (APK signé) ou **geneapoche-vX.Y-debug** ; les versions taguées v* publient aussi l'APK release signé.
2. Décompresser le ZIP, installer l'APK sur le téléphone (autoriser les sources inconnues).

**Mise à jour : « Package non installé » (conflit de signature)** : depuis la **v0.140**, tous les APK (debug et release) sont signés par une **clé stable** embarquée dans le dépôt (vérifiée par la CI, voir `docs/SIGNATURE.md`) : les mises à jour s'installent par-dessus l'ancienne, sans désinstallation ni perte. La procédure ci-dessous ne concerne plus **que les mises à jour depuis une version antérieure à la v0.140** (certificats différents) : (1) exporter une sauvegarde **.gpbak** avec phrase secrète et vérifier qu'elle n'est pas vide (par précaution, aussi un export GEDCOM) ; (2) désinstaller ; (3) installer le nouvel APK **release** ; (4) créer le PIN puis **importer la .gpbak** (personnes, sources, actes, images et journal sont restaurés).

3. Premier lancement : créer un code PIN (6 chiffres minimum ou phrase secrète). Ne l'oubliez pas.

## Développement

- Android Kotlin + Jetpack Compose, Material 3 (palette verte ; clair ou sombre selon le réglage du système).
- AGP 9.5.3, Kotlin 2.5.0, compileSdk 37.1, targetSdk 36, JDK 17, BOM Compose 2026.11.01.
- CI GitHub Actions : lint, tests unitaires JVM (718), APK debug et release signé à chaque push.
- Banc d'essai émulateur : [docs/BANC-EMULATEUR.md](docs/BANC-EMULATEUR.md).
- Reste à faire et limites connues : [docs/RESTE-A-FAIRE.md](docs/RESTE-A-FAIRE.md).
- Contribuer : voir [CONTRIBUTING.md](CONTRIBUTING.md). Historique détaillé des versions : [CHANGELOG.md](CHANGELOG.md).
- Licence : MIT (voir [LICENSE](LICENSE)).
