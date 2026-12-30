package com.plime.geneapoche

// v0.241 : FUSION DES SOURCES d'un GEDCOM importe (avant : seules les personnes etaient fusionnees ; les sources et
// citations n'etaient apportees que par un REMPLACEMENT de la base). Fonction pure, testee sur JVM.
//
// - Une source importee est RECONNUE si une source de la base a meme titre, meme cote et meme commune (sans accents
//   ni casse) : elle n'est alors pas dupliquee.
// - Une citation est ajoutee si la personne cible existe apres la fusion (idPersonne : id du fichier -> id de la
//   base) et si la base ne porte pas deja la meme citation (meme source, personne, cible, page et numero d'acte).
// - Aucune donnee de la base n'est modifiee ni supprimee.
class ResultatFusionSources(
    val sourcesAjoutees: Int,
    val sourcesReconnues: Int,
    val citationsAjoutees: Int,
    val citationsIgnorees: Int
)

private fun cleSource(s: Source): String =
    sansAccents(s.titre).lowercase().trim() + "|" + sansAccents(s.cote).lowercase().trim() + "|" +
        sansAccents(s.commune).lowercase().trim()

fun fusionnerSources(
    sources: MutableList<Source>,
    citations: MutableList<Citation>,
    sourcesImportees: List<Source>,
    citationsImportees: List<Citation>,
    idPersonne: Map<Long, Long>,
    nouvelId: () -> Long
): ResultatFusionSources {
    val parCle = HashMap<String, Long>()
    sources.forEach { parCle.putIfAbsent(cleSource(it), it.id) }
    val idSource = HashMap<Long, Long>()
    var ajoutees = 0
    var reconnues = 0
    sourcesImportees.forEach { imp ->
        val existant = parCle[cleSource(imp)]
        if (existant != null) {
            idSource[imp.id] = existant
            reconnues++
        } else {
            val neuve = imp.copie()
            val c = Source(
                nouvelId(), neuve.titre, neuve.type, neuve.commune, neuve.dept, neuve.periode, neuve.depot,
                neuve.cote, neuve.url, neuve.transcription, neuve.notes, neuve.fiabilite
            )
            sources.add(c)
            parCle[cleSource(c)] = c.id
            idSource[imp.id] = c.id
            ajoutees++
        }
    }
    fun cleCitation(sourceId: Long, personneId: Long, cible: String, page: String, numero: String) =
        sourceId.toString() + "|" + personneId + "|" + cible + "|" + page.trim().lowercase() + "|" + numero.trim().lowercase()
    val presentes = HashSet<String>()
    citations.forEach { presentes.add(cleCitation(it.sourceId, it.personneId, it.cible, it.page, it.numeroActe)) }
    var citAjoutees = 0
    var citIgnorees = 0
    citationsImportees.forEach { imp ->
        val s = idSource[imp.sourceId] ?: 0L
        val p = idPersonne[imp.personneId] ?: 0L
        if (s == 0L || p == 0L) { citIgnorees++; return@forEach }
        val cle = cleCitation(s, p, imp.cible, imp.page, imp.numeroActe)
        if (!presentes.add(cle)) { citIgnorees++; return@forEach }
        citations.add(
            Citation(
                nouvelId(), s, p, imp.cible, imp.page, imp.numeroActe, imp.vue, imp.vueTotal, imp.extrait, imp.notes,
                imp.fiabilite
            )
        )
        citAjoutees++
    }
    return ResultatFusionSources(ajoutees, reconnues, citAjoutees, citIgnorees)
}
