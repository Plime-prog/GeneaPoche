#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Genere Test.ged : un FAUX arbre de 5 000 personnes (GEDCOM 5.5.1, UTF-8),
au format lu par Heredis, pour mesurer la memoire et le temps de GenePoche.

Toutes les personnes sont FICTIVES (noms et dates tires au hasard, graine fixe :
le fichier est identique a chaque execution). Seuls les noms de communes et leurs
codes INSEE sont reels. Aucune donnee personnelle.

Usage : python3 outils/generer_test_ged.py [sortie.ged] [nombre]
"""
import datetime as dt
import random
import sys

SORTIE = sys.argv[1] if len(sys.argv) > 1 else "Test.ged"
CIBLE = int(sys.argv[2]) if len(sys.argv) > 2 else 5000
R = random.Random(5000)

NOMS = ["Martin", "Bernard", "Dubois", "Thomas", "Robert", "Richard", "Petit", "Durand", "Leroy", "Moreau",
        "Simon", "Laurent", "Lefebvre", "Michel", "Garcia", "David", "Bertrand", "Roux", "Vincent", "Fournier",
        "Morel", "Girard", "Andre", "Mercier", "Dupont", "Lambert", "Bonnet", "Francois", "Martinez", "Legrand",
        "Garnier", "Faure", "Rousseau", "Blanc", "Guerin", "Muller", "Henry", "Roussel", "Nicolas", "Perrin"]
H = ["Jean", "Pierre", "Louis", "Jacques", "Francois", "Antoine", "Joseph", "Charles", "Henri", "Paul",
     "Andre", "Marcel", "Georges", "Emile", "Eugene", "Alfred", "Auguste", "Victor", "Michel", "Rene"]
F = ["Marie", "Jeanne", "Anne", "Marguerite", "Catherine", "Louise", "Madeleine", "Francoise", "Elisabeth", "Suzanne",
     "Berthe", "Julie", "Claire", "Eugenie", "Alice", "Germaine", "Simone", "Odette", "Henriette", "Pauline"]
ACCENTS = {"Andre": "André", "Francois": "François", "Rene": "René", "Emile": "Émile", "Eugene": "Eugène",
           "Francoise": "Françoise", "Eugenie": "Eugénie", "Madeleine": "Madeleine", "Elisabeth": "Élisabeth",
           "Fournier": "Fournier", "Garcia": "Garcia"}
METIERS = ["laboureur", "tisserand", "meunier", "forgeron", "instituteur", "couturière", "journalier",
           "cultivateur", "boulanger", "sabotier", "marin", "charpentier", "menuisier", "tailleur", "aubergiste"]
# Communes REELLES avec leur code INSEE et leur departement.
COMMUNES = [("Arvert", "17010", "Charente-Maritime"), ("Roubaix", "59512", "Nord"), ("Bourges", "18033", "Cher"),
            ("Nancy", "54395", "Meurthe-et-Moselle"), ("Toul", "54528", "Meurthe-et-Moselle"),
            ("Nantes", "44109", "Loire-Atlantique"), ("Rennes", "35238", "Ille-et-Vilaine"),
            ("Lyon", "69123", "Rhône"), ("Marseille", "13055", "Bouches-du-Rhône"),
            ("Bordeaux", "33063", "Gironde"), ("Lille", "59350", "Nord"), ("Strasbourg", "67482", "Bas-Rhin"),
            ("Toulouse", "31555", "Haute-Garonne"), ("Tours", "37261", "Indre-et-Loire"),
            ("Dijon", "21231", "Côte-d'Or"), ("Limoges", "87085", "Haute-Vienne"),
            ("Poitiers", "86194", "Vienne"), ("Rouen", "76540", "Seine-Maritime"),
            ("Amiens", "80021", "Somme"), ("Le Mans", "72181", "Sarthe")]
MOIS = ["JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"]
CODES_REPUB = ["VEND", "BRUM", "FRIM", "NIVO", "PLUV", "VENT", "GERM", "FLOR", "PRAI", "MESS", "THER", "FRUC", "COMP"]
# 1er vendemiaire de chaque an I..XIV (equinoxe d'automne a Paris).
DEBUT_AN = [dt.date(1792, 9, 22), dt.date(1793, 9, 22), dt.date(1794, 9, 22), dt.date(1795, 9, 23),
            dt.date(1796, 9, 22), dt.date(1797, 9, 22), dt.date(1798, 9, 22), dt.date(1799, 9, 23),
            dt.date(1800, 9, 23), dt.date(1801, 9, 23), dt.date(1802, 9, 23), dt.date(1803, 9, 24),
            dt.date(1804, 9, 23), dt.date(1805, 9, 23)]
REPUB_DEBUT = dt.date(1793, 11, 24)   # adoption par la Convention (Herodote.net)
REPUB_FIN = dt.date(1805, 12, 31)


def nom_prenom(sexe):
    p = R.choice(H if sexe == "M" else F)
    return ACCENTS.get(p, p), R.choice(NOMS)


def date_ged(d, precision="J"):
    """Date GEDCOM d'un jour gregorien ; republicaine avec echappement dans l'usage officiel."""
    if precision == "A":
        return str(d.year)
    if REPUB_DEBUT <= d <= REPUB_FIN and R.random() < 0.8:
        an = max(i for i in range(14) if DEBUT_AN[i] <= d)
        off = (d - DEBUT_AN[an]).days
        if off >= 360:
            return "@#DFRENCH R@ %d COMP %d" % (off - 360 + 1, an + 1)
        return "@#DFRENCH R@ %d %s %d" % (off % 30 + 1, CODES_REPUB[off // 30], an + 1)
    return "%d %s %d" % (d.day, MOIS[d.month - 1], d.year)


def jour_aleatoire(annee):
    return dt.date(annee, 1, 1) + dt.timedelta(days=R.randrange(365))


def lieu_ged(c):
    return "%s, %s, %s, France" % (c[0], c[1], c[2])


personnes = []   # dicts
familles = []


def nouvelle(sexe, naissance, commune, sosa=None):
    if len(personnes) >= CIBLE:
        return None
    pr, nom = nom_prenom(sexe)
    p = {"id": len(personnes) + 1, "prenom": pr, "nom": nom, "sexe": sexe, "naiss": naissance,
         "commune": commune, "famc": None, "fams": [], "sosa": sosa, "deces": None}
    personnes.append(p)
    return p


def fin_de_vie(p, borne=None):
    age = int(R.gauss(62, 20))
    age = max(0, min(age, 98))
    if R.random() < 0.08:
        age = R.randrange(0, 5)
    d = p["naiss"] + dt.timedelta(days=age * 365 + R.randrange(365))
    # un parent ne meurt pas avant la naissance de son dernier enfant (la mere : + 1 jour)
    if borne is not None and d < borne:
        d = borne + dt.timedelta(days=R.randrange(30, 4000))
    if d.year > 2020 or (p["naiss"].year > 1935):
        p["deces"] = None
    else:
        p["deces"] = d
    return p["deces"]


def famille(mari, femme, annee_mariage, commune):
    if mari is None or femme is None:
        return None
    f = {"id": len(familles) + 1, "mari": mari, "femme": femme, "enfants": [], "annee": annee_mariage,
         "commune": commune, "div": None}
    familles.append(f)
    mari["fams"].append(f)
    femme["fams"].append(f)
    if annee_mariage >= 1885 and R.random() < 0.04:
        f["div"] = jour_aleatoire(min(annee_mariage + R.randrange(3, 25), 2020))
    return f


def enfants(f, n):
    """Cree n enfants (naissances espacees) dans la famille f ; renvoie la liste creee."""
    res = []
    an = f["annee"] + R.randrange(0, 3)
    for _ in range(n):
        an += R.randrange(1, 4)
        if an > 2015:
            break
        sexe = R.choice("MF")
        e = nouvelle(sexe, jour_aleatoire(an), f["commune"])
        if e is None:
            break
        if sexe == "M":
            pass
        e["famc"] = f
        f["enfants"].append(e)
        res.append(e)
    return res


def conjoint_de(p, ecart=0):
    sexe = "F" if p["sexe"] == "M" else "M"
    an = p["naiss"].year + R.randrange(-5, 6) + ecart
    return nouvelle(sexe, jour_aleatoire(an), R.choice(COMMUNES))


# ---- 1. ascendance : arbre binaire complet de 10 generations (Sosa 1 a 1023)
def construire_sosa():
    GEN_MAX = 9
    base_annee = 1975
    sosa = {}
    sosa[1] = nouvelle("M", jour_aleatoire(base_annee), R.choice(COMMUNES), 1)
    for n in range(2, 2 ** (GEN_MAX + 1)):
        g = n.bit_length() - 1
        sexe = "M" if n % 2 == 0 else "F"
        annee = base_annee - 29 * g + R.randrange(-4, 5)
        sosa[n] = nouvelle(sexe, jour_aleatoire(annee), R.choice(COMMUNES), n)
    for n in range(1, 2 ** GEN_MAX):
        pere, mere = sosa[2 * n], sosa[2 * n + 1]
        enfant = sosa[n]
        an_enfant = enfant["naiss"].year
        f = famille(pere, mere, an_enfant - R.randrange(0, 3), pere["commune"])
        enfant["famc"] = f
        f["enfants"].append(enfant)
    return sosa


sosa = construire_sosa()
couples_sosa = [f for f in familles]


# ---- 2. collateraux : freres et soeurs des ancetres, leurs conjoints et descendants
def descendre(p, profondeur):
    """p (cree) se marie et a des enfants ; recursion limitee."""
    if len(personnes) >= CIBLE or profondeur <= 0:
        return
    age_mariage = p["naiss"].year + R.randrange(20, 32)
    if age_mariage > 2012:
        return
    c = conjoint_de(p)
    if c is None:
        return
    if p["sexe"] == "M":
        f = famille(p, c, age_mariage, p["commune"])
    else:
        f = famille(c, p, age_mariage, p["commune"])
    kids = enfants(f, R.choice([0, 1, 2, 2, 3, 4]))
    # remariage apres veuvage (rare)
    if R.random() < 0.05 and kids and len(personnes) < CIBLE:
        veuf = p
        c2 = conjoint_de(p, 6)
        if c2 is not None:
            an2 = age_mariage + R.randrange(8, 20)
            f2 = famille(veuf, c2, an2, p["commune"]) if p["sexe"] == "M" else famille(c2, veuf, an2, p["commune"])
            if f2:
                f["_veuvage"] = True
                enfants(f2, R.choice([1, 2]))
    for k in kids:
        if R.random() < 0.8:
            descendre(k, profondeur - 1)


ordre = list(couples_sosa)
R.shuffle(ordre)
tour = 0
while len(personnes) < CIBLE and tour < 60:
    tour += 1
    for f in ordre:
        if len(personnes) >= CIBLE:
            break
        # un frere ou une soeur supplementaire de l'enfant de ce couple
        sexe = R.choice("MF")
        an = f["annee"] + R.randrange(1, 12)
        if an > 2000:
            continue
        fr = nouvelle(sexe, jour_aleatoire(an), f["commune"])
        if fr is None:
            break
        fr["famc"] = f
        f["enfants"].append(fr)
        descendre(fr, 4)

# ---- 3. quelques personnes nees en Russie : date JULIENNE (calendrier en usage jusqu'en 1918)
russes = [p for p in personnes if 1885 <= p["naiss"].year <= 1915 and p["sosa"] is None]
R.shuffle(russes)
for p in russes[:40]:
    p["russe"] = True

# ---- 4. ecriture
lignes = []
L = lignes.append
L("0 HEAD")
L("1 SOUR TESTGED")
L("2 NAME Test.ged - arbre fictif de %d personnes" % len(personnes))
L("2 VERS 1.0")
L("1 DEST ANSTFILE")
L("1 DATE 29 NOV 2026")
L("1 SUBM @SUB1@")
L("1 FILE Test.ged")
L("1 GEDC")
L("2 VERS 5.5.1")
L("2 FORM LINEAGE-LINKED")
L("1 CHAR UTF-8")
L("1 LANG French")
L("0 @SUB1@ SUBM")
L("1 NAME Generateur de test")
L("0 @S1@ SOUR")
L("1 TITL Registres paroissiaux et etat civil (fictifs)")
L("1 AUTH Archives de test")
L("0 @S2@ SOUR")
L("1 TITL Tables decennales (fictives)")


def evt(tag, d, c, extra=None, precision="J", russe=False):
    L("1 " + tag)
    if d is not None:
        if russe:
            L("2 DATE @#DJULIAN@ %d %s %d" % (d.day, MOIS[d.month - 1], d.year))
        else:
            L("2 DATE " + date_ged(d, precision))
    if c is not None:
        L("2 PLAC " + (("Saint-Pétersbourg, Russie") if russe else lieu_ged(c)))
    if extra:
        for e in extra:
            L(e)


dernier = {}
for f in familles:
    for e in f["enfants"]:
        for parent in (f["mari"], f["femme"]):
            if e["naiss"] > dernier.get(parent["id"], dt.date(1, 1, 1)):
                dernier[parent["id"]] = e["naiss"]

for p in personnes:
    L("0 @I%d@ INDI" % p["id"])
    L("1 NAME %s /%s/" % (p["prenom"], p["nom"]))
    L("2 GIVN " + p["prenom"])
    L("2 SURN " + p["nom"])
    L("1 SEX " + p["sexe"])
    russe = p.get("russe", False)
    prec = "A" if R.random() < 0.06 else "J"
    cit = ["2 SOUR @S1@", "3 PAGE vue %d" % R.randrange(1, 400)] if R.random() < 0.15 else None
    if prec == "A" and R.random() < 0.5:
        L("1 BIRT")
        L("2 DATE ABT %d" % p["naiss"].year)
        L("2 PLAC " + lieu_ged(p["commune"]))
    else:
        evt("BIRT", p["naiss"], p["commune"], cit, prec, russe)
    if p["naiss"].year < 1792 and R.random() < 0.7:
        evt("CHR", p["naiss"] + dt.timedelta(days=R.randrange(0, 4)), p["commune"])
    d = fin_de_vie(p, dernier.get(p["id"]))
    if d is not None:
        dep = p["commune"] if R.random() < 0.7 else R.choice(COMMUNES)
        evt("DEAT", d, dep, ["2 SOUR @S2@"] if R.random() < 0.1 else None)
        if R.random() < 0.3:
            evt("BURI", d + dt.timedelta(days=R.randrange(1, 4)), dep)
    if R.random() < 0.35:
        L("1 OCCU " + R.choice(METIERS))
    if p["sosa"] is not None and p["sosa"] == 1:
        L("1 RFN Sosa 1")
    if R.random() < 0.04:
        L("1 NOTE Personne fictive n°%d. Note de test avec un @@ arobase doublé." % p["id"])
        L("2 CONT Deuxième ligne de la note (CONT).")
    if p["id"] % 997 == 0:
        L("1 NOTE " + ("Longue note de test coupée en CONC. " * 12)[:220])
        L("2 CONC " + ("suite de la longue note. " * 4)[:100])
    if p["famc"] is not None:
        L("1 FAMC @F%d@" % p["famc"]["id"])
    for f in p["fams"]:
        L("1 FAMS @F%d@" % f["id"])

for f in familles:
    L("0 @F%d@ FAM" % f["id"])
    L("1 HUSB @I%d@" % f["mari"]["id"])
    L("1 WIFE @I%d@" % f["femme"]["id"])
    an = f["annee"]
    if R.random() < 0.9:
        d = jour_aleatoire(an)
        # le mariage doit suivre les 15 ans des epoux
        evt("MARR", d, f["commune"], ["2 SOUR @S1@"] if R.random() < 0.1 else None)
    if f["div"]:
        evt("DIV", f["div"], None)
    for e in f["enfants"]:
        L("1 CHIL @I%d@" % e["id"])

L("0 TRLR")

with open(SORTIE, "w", encoding="utf-8", newline="\n") as fh:
    fh.write("\n".join(lignes) + "\n")

print("%s : %d personnes, %d familles, %d lignes" % (SORTIE, len(personnes), len(familles), len(lignes)))
