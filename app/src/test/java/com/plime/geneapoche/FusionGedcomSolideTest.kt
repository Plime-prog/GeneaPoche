package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.atomic.AtomicLong

// v0.253 : scenarios de non-regression de la fusion GEDCOM (donnees entierement fictives). On verifie le COMPORTEMENT :
// aucune perte, aucun doublon injustifie, aucun lien familial errone, liens reciproques.
class FusionGedcomSolideTest {
    private val compteur = AtomicLong(999L)
    private val nouvelId: () -> Long = { compteur.incrementAndGet() }

    private fun pers(id: Long, nom: String, prenoms: String, naiss: String = "", lieu: String = "", sexe: String = "") =
        Personne(id = id, nom = nom, prenoms = prenoms, dateNaissance = naiss, lieuNaissance = lieu, sexe = sexe)

    private fun fusion(base: MutableList<Personne>, fichier: List<Personne>) = fusionnerImportees(base, fichier, nouvelId)

    private fun incoherences(l: List<Personne>): List<String> {
        val par = l.associateBy { it.id }
        val pb = mutableListOf<String>()
        for (p in l) {
            if (p.id in listOf(p.pere, p.mere, p.conjoint) || p.id in p.enfants) pb.add("auto-reference " + p.id)
            listOf(p.pere, p.mere).filter { it != 0L }.forEach { x ->
                val pa = par[x]
                if (pa == null) pb.add("parent absent " + x) else if (!pa.enfants.contains(p.id)) pb.add("parent " + x + " ne liste pas " + p.id)
            }
            p.enfants.forEach { e ->
                val en = par[e]
                if (en == null) pb.add("enfant absent " + e) else if (en.pere != p.id && en.mere != p.id) pb.add("enfant " + e + " ne pointe pas vers " + p.id)
            }
            p.tousConjoints().forEach { c ->
                val pc = par[c]
                if (pc == null) pb.add("conjoint absent " + c) else if (!pc.tousConjoints().contains(p.id)) pb.add("conjoint " + c + " non reciproque avec " + p.id)
            }
        }
        return pb
    }

    @Test fun identifiantsIdentiquesMaisPersonnesDifferentesNeSontPasMelanges() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "1850"), pers(2, "MARTIN", "Anne", "1855"))
        val fichier = listOf(pers(1, "LEROY", "Marc", "1700"), pers(2, "BERNARD", "Lea", "1705"))
        fichier[0].conjoint = 2; fichier[1].conjoint = 1
        val r = fusion(base, fichier)
        assertEquals(4, base.size)
        assertEquals(4, base.map { it.id }.toSet().size)
        assertEquals(2, r.ajoutees)
        assertEquals("DURAND", base.first { it.id == 1L }.nom)
        val marc = base.first { it.nom == "LEROY" }
        assertEquals("BERNARD", base.first { it.id == marc.conjoint }.nom)
        assertTrue(incoherences(base).isEmpty())
    }

    @Test fun homonymesSansDateNeSontJamaisFusionnesAutomatiquement() {
        val base = mutableListOf(pers(1, "DURAND", "Paul"))
        val r = fusion(base, listOf(pers(1, "DURAND", "Paul")))
        assertEquals(2, base.size)
        assertEquals(1, r.homonymesPossibles)
        assertTrue(r.aVerifier.any { it.contains("Homonyme possible") })
        assertTrue(base.any { it.notesLibres.contains("[Fusion GEDCOM]") })
    }

    @Test fun homonymesDeNaissancesDifferentesRestentDistincts() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "1850"))
        fusion(base, listOf(pers(1, "DURAND", "Paul", "1880")))
        assertEquals(2, base.size)
    }

    @Test fun memePersonneAvecAccentsEtCasseEstReconnue() {
        val base = mutableListOf(pers(1, "LEGER", "Jean-Pierre", "1850"))
        val r = fusion(base, listOf(pers(7, "L\u00E9ger", "jean pierre", "1850")))
        assertEquals(1, base.size)
        assertEquals(1, r.completees)
    }

    @Test fun laNaissanceSansLieuEtLaNaissanceSansDateSeCompletentSansPerte() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "12 mars 1850"))
        val f = pers(5, "DURAND", "Paul", "1850", "Bourges")
        fusion(base, listOf(f))
        assertEquals(1, base.size)
        assertEquals("12 mars 1850", base[0].dateNaissance)
        assertEquals("Bourges", base[0].lieuNaissance)
    }

    @Test fun valeurContradictoireEstConserveeEtEnregistreeSansEcrasement() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "1850", "Rouen"))
        val r = fusion(base, listOf(pers(5, "DURAND", "Paul", "1850", "Caen")))
        assertEquals("Rouen", base[0].lieuNaissance)
        assertEquals(1, r.conflits)
        assertTrue(base[0].notesLibres.contains("Caen"))
        assertTrue(r.aVerifier.any { it.contains("Caen") && it.contains("Rouen") })
    }

    @Test fun laFusionRepeteeNAjouteRienEtNeDuplIquePasLesNotes() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "1850", "Rouen"))
        fusion(base, listOf(pers(5, "DURAND", "Paul", "1850", "Caen")))
        val note = base[0].notesLibres
        val r2 = fusion(base, listOf(pers(5, "DURAND", "Paul", "1850", "Caen")))
        assertEquals(1, base.size)
        assertEquals(0, r2.ajoutees)
        assertEquals(note, base[0].notesLibres)
    }

    @Test fun sexeContradictoireEmpecheLeRapprochement() {
        val base = mutableListOf(pers(1, "DURAND", "Camille", "1850", sexe = "M"))
        fusion(base, listOf(pers(1, "DURAND", "Camille", "1850", sexe = "F")))
        assertEquals(2, base.size)
    }

    @Test fun secondMariageDuFichierEstConserveAvecReciprocite() {
        val paul = pers(1, "DURAND", "Paul", "1850", sexe = "M")
        val anne = pers(2, "MARTIN", "Anne", "1855", sexe = "F")
        paul.conjoint = 2; anne.conjoint = 1
        val base = mutableListOf(paul, anne)
        val fp = pers(1, "DURAND", "Paul", "1850", sexe = "M")
        val fa = pers(2, "MARTIN", "Anne", "1855", sexe = "F")
        val fl = pers(3, "LEROY", "Rose", "1860", sexe = "F")
        fp.conjoint = 2; fp.conjointsSupp.add(3)
        fp.unions.add(InfoUnion(3, date = "1890", lieu = "Bourges"))
        fa.conjoint = 1; fl.conjoint = 1
        fusion(base, listOf(fp, fa, fl))
        val p = base.first { it.id == 1L }
        val rose = base.first { it.nom == "LEROY" }
        assertTrue(p.tousConjoints().contains(rose.id))
        assertTrue(rose.tousConjoints().contains(1L))
        assertEquals("1890", p.infoUnion(rose.id)?.date)
        assertTrue(incoherences(base).isEmpty())
    }

    @Test fun enfantNEstJamaisSousDeuxFamillesIncompatibles() {
        val pere = pers(1, "DURAND", "Paul", "1850", sexe = "M")
        val enfant = pers(2, "DURAND", "Luc", "1880", sexe = "M")
        pere.enfants.add(2); enfant.pere = 1
        val base = mutableListOf(pere, enfant)
        val fautre = pers(1, "BERNARD", "Jules", "1851", sexe = "M")
        val fenf = pers(2, "DURAND", "Luc", "1880", sexe = "M")
        fautre.enfants.add(2); fenf.pere = 1
        val r = fusion(base, listOf(fautre, fenf))
        val luc = base.first { it.prenoms == "Luc" }
        assertEquals(1L, luc.pere)
        val jules = base.first { it.prenoms == "Jules" }
        assertFalse(jules.enfants.contains(luc.id))
        assertTrue(r.aVerifier.isNotEmpty())
        assertTrue(incoherences(base).isEmpty())
    }

    @Test fun pereEtFilsHomonymesSansDateNeCreentPasDAutoParente() {
        val base = mutableListOf(pers(1, "DURAND", "Jean"))
        val pere = pers(1, "DURAND", "Jean", sexe = "M")
        val fils = pers(2, "DURAND", "Jean", sexe = "M")
        pere.enfants.add(2); fils.pere = 1
        fusion(base, listOf(pere, fils))
        assertTrue(incoherences(base).isEmpty())
        assertTrue(base.none { it.pere == it.id })
        assertEquals(3, base.size)
    }

    @Test fun uneReferenceVersUnePersonneInconnueEstSupprimee() {
        val base = mutableListOf(pers(1, "DURAND", "Paul", "1850"))
        val f = pers(1, "DURAND", "Paul", "1850")
        f.enfants.add(42); f.conjoint = 77
        fusion(base, listOf(f))
        assertTrue(incoherences(base).isEmpty())
    }

    @Test fun fusionDansUneBaseVideReprendToutLeFichierSansPerte() {
        val base = mutableListOf<Personne>()
        val a = pers(1, "DURAND", "Paul", "1850", sexe = "M")
        val b = pers(2, "MARTIN", "Anne", "1855", sexe = "F")
        val c = pers(3, "DURAND", "Luc", "1880", sexe = "M")
        a.conjoint = 2; b.conjoint = 1; a.enfants.add(3); b.enfants.add(3); c.pere = 1; c.mere = 2
        val r = fusion(base, listOf(a, b, c))
        assertEquals(3, r.ajoutees)
        assertTrue(incoherences(base).isEmpty())
        assertNotEquals(0L, base.first { it.prenoms == "Luc" }.mere)
    }

    @Test fun lEnfantPlusAgeQueSonParentNEstPasRattache() {
        val base = mutableListOf<Personne>()
        val p = pers(1, "DURAND", "Paul", "1900", sexe = "M")
        val e = pers(2, "DURAND", "Luc", "1850", sexe = "M")
        p.enfants.add(2); e.pere = 1
        val r = fusion(base, listOf(p, e))
        assertTrue(r.aVerifier.isNotEmpty())
        assertTrue(incoherences(base).isEmpty())
        assertEquals(0L, base.first { it.prenoms == "Luc" }.pere)
    }

    @Test fun nomsInexploitablesNeSontJamaisRapproches() {
        val base = mutableListOf(pers(1, "?", "?"))
        fusion(base, listOf(pers(1, "?", "?")))
        assertEquals(2, base.size)
    }
}
