# Audit GEDCOM --- défauts de fusion et du parseur (v0.253)

**Périmètre :** `ImportBase.kt`, `FusionSources.kt`, `Export.kt` et
`SourcesGedcom.kt`\
**Référence :** tag GitHub `v0.253`\
**Nature de l'audit :** revue statique du code. Les comportements n'ont
pas tous été exécutés sur un corpus GEDCOM réel.

------------------------------------------------------------------------

## 1. Défauts de `ImportBase.kt`

Fichier : [ImportBase.kt ---
v0.253](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/ImportBase.kt)

### IB-01 --- Fusion incomplète des champs d'une personne déjà reconnue

**Gravité : majeure --- risque de perte d'informations**

Lorsqu'une personne importée est rapprochée d'une personne existante, la
fusion ne traite que les champs listés dans `CHAMPS_FUSION`. Cette liste
couvre une partie des informations standard (sexe, dates, heures, lieux
et départements de naissance, baptême, mariage, décès et sépulture,
ainsi que la profession), mais pas l'ensemble des champs du modèle
`Personne`.

Exemples de champs présents dans le modèle mais absents de cette passe
de fusion :

-   `situation`, `domicile` ;
-   `naissanceCalculee`, `naissanceCalculeeSource` ;
-   `creeDepuis` ;
-   `mentionMDate`, `mentionMLieu`, `mentionDDate`, `mentionDLieu` ;
-   `declNDate`, `declNHeure`, `bLegitime` ;
-   `contratMariage`, `dispenses` ;
-   `declDDate`, `declDHeure` ;
-   `declarantNom`, `declarantProfession`, `declarantDomicile`,
    `declarantAge`, `declarantRelation` ;
-   `ceremonieSDate`, `cimetiere`, `concession`, `ministreCulte` ;
-   les états `etatIdentite`, `etatNaissance`, `etatBapteme`,
    `etatMariage`, `etatDeces`, `etatSepulture` ;
-   les indicateurs `enregistreN`, `enregistreB`, `enregistreM`,
    `enregistreS`, `enregistreD` ;
-   `conjointEnVieDeces`.

**Conséquence :** une personne nouvellement ajoutée peut recevoir la
totalité de ses champs, alors qu'une personne reconnue et fusionnée peut
perdre les données importées qui ne figurent pas dans `CHAMPS_FUSION`.

**Correction attendue :** dresser l'inventaire exhaustif des champs de
`Personne` et définir une règle explicite pour chacun : compléter les
champs vides, conserver les valeurs existantes, signaler les conflits et
fusionner les listes sans doublons. Les références vers d'autres
personnes doivent être remappées avant affectation.

Références : -
[ImportBase.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/ImportBase.kt#L35-L110) -
[Modeles.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Modeles.kt#L220-L345)

### IB-02 --- Références internes vers des fiches non remappées

**Gravité : majeure --- risque de référence erronée ou orpheline**

Les identifiants des personnes du GEDCOM importé sont indépendants des
identifiants de la base. La fusion construit donc une table de
correspondance via `cible()`.

Pour les personnes nouvellement ajoutées, plusieurs liens sont remappés
: père, mère, conjoint(s), unions, enfants, témoins et signataires. En
revanche, trois champs de `Personne` qui contiennent également des
identifiants de fiches ne sont pas repris dans le `copy(...)` :

-   `naissanceCalculeeFiche` ;
-   `creeDepuisFiche` ;
-   `decesCalculeFiche`.

Le parseur restaure pourtant ces références depuis les balises
GénéaPoche du GEDCOM.

**Conséquence :** ces références peuvent être perdues lors de la copie
ou, si elles sont conservées sans remappage dans un autre chemin,
désigner un mauvais identifiant dans la base fusionnée.

**Correction attendue :** remapper ces trois champs avec `cible()` pour
les personnes ajoutées. Pour les personnes déjà reconnues, appliquer une
règle de fusion avec contrôle de l'existence de la fiche cible et
signalement des conflits.

`declarantId` doit également faire l'objet d'une vérification de bout en
bout : c'est un identifiant de personne dans le modèle, mais il ne faut
pas présumer qu'il est exporté et relu sans vérifier précisément le
chemin GEDCOM.

Références : -
[ImportBase.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/ImportBase.kt#L120-L155) -
[Export.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Export.kt#L1000-L1035)

------------------------------------------------------------------------

## 2. Défauts de `FusionSources.kt`

Fichier : [FusionSources.kt ---
v0.253](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/FusionSources.kt)

### FS-01 --- Quatre champs de citation ne sont pas recopiés

**Gravité : majeure --- perte d'informations**

Lorsqu'une citation importée est ajoutée à la base, `fusionnerSources`
construit une nouvelle `Citation` avec la source, la personne, la cible,
la page, le numéro d'acte, la vue, le total de vues, l'extrait, les
notes et la fiabilité.

Le modèle `Citation` contient également quatre champs qui ne sont pas
passés au constructeur :

-   `age` ;
-   `profession` ;
-   `situation` ;
-   `adresse`.

Ils prennent donc leur valeur par défaut au lieu de reprendre les
valeurs importées.

**Conséquence :** les informations relevées dans l'acte peuvent être
perdues à la fusion, même si elles existaient dans la citation importée.

**Correction attendue :** transmettre ces quatre champs lors de la
construction de la citation fusionnée et ajouter un test d'aller-retour
GEDCOM.

Références : -
[FusionSources.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/FusionSources.kt#L35-L75) -
[Sources.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Sources.kt#L115-L180)

### FS-02 --- Une citation reconnue comme doublon est ignorée sans enrichissement

**Gravité : modérée à majeure --- perte d'informations complémentaires**

La clé de dédoublonnage utilise
`sourceId + personneId + cible + page + numeroActe`. Si cette clé existe
déjà, la citation importée est ignorée. Les autres champs ne sont pas
comparés ni fusionnés : extrait, notes, fiabilité, âge, profession,
situation et adresse.

**Exemple :** la base contient une citation sans extrait ; le GEDCOM
contient la même citation avec un extrait et une adresse. La clé étant
identique, la citation importée est ignorée et les informations
complémentaires ne sont pas récupérées.

**Correction attendue :** lorsqu'une citation est reconnue, compléter
les champs vides, ne pas écraser les champs déjà renseignés, signaler
les valeurs contradictoires et éviter les doublons dans les notes et
extraits.

Référence :
[FusionSources.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/FusionSources.kt#L48-L75)

### FS-03 --- Une source reconnue n'est pas enrichie avec les métadonnées importées

**Gravité : modérée --- perte de métadonnées**

La clé de reconnaissance d'une source utilise seulement
`titre + cote + commune`. Les autres informations ne participent pas au
rapprochement : type, département, période, dépôt, URL, transcription,
notes et fiabilité.

Lorsqu'une source correspond à une source existante, son identifiant est
réutilisé, mais ses métadonnées ne sont pas enrichies.

**Conséquence :** une source importée peut contenir des renseignements
complémentaires absents de la source existante ; ces renseignements sont
alors abandonnés.

**Correction attendue :** distinguer l'identité documentaire de la
source de ses métadonnées descriptives. Enrichir les champs vides et
signaler les contradictions. Ne pas élargir naïvement la clé à tous les
champs, car deux descriptions différentes peuvent désigner le même
document.

Référence :
[FusionSources.kt](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/FusionSources.kt#L18-L48)

------------------------------------------------------------------------

## 3. Défauts du parseur GEDCOM dans `Export.kt`

Fichier : [Export.kt ---
v0.253](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Export.kt)

Le parseur principal lit les enregistrements individuels et familiaux,
puis reconstruit les objets `Personne`. Le traitement des sources et
citations est délégué à `SourcesGedcom.kt` (section 4).

### P-01 --- Un XREF FAM répété écrase la famille précédente

**Gravité : majeure --- perte de données**

Lorsqu'un enregistrement FAM est lu, le parseur affecte directement la
famille à `famsMap[xref]`. Contrairement au traitement des individus, il
ne protège pas contre un XREF déjà rencontré.

**Conséquence :** si deux enregistrements FAM portent le même XREF, le
second remplace le premier dans la map. La première famille et ses
informations ne sont plus disponibles pour la reconstruction.

**Correction attendue :** détecter les XREF FAM répétés et ne jamais
écraser silencieusement le premier enregistrement. Les liens qui
pointent vers un XREF dupliqué doivent être signalés comme ambigus : le
parseur ne peut pas deviner à quelle occurrence ils se rapportent.

Référence : [Export.kt --- enregistrements
FAM](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Export.kt#L748-L775)

### P-02 --- Les liens FAMC sont lus mais ne servent pas à reconstruire les filiations

**Gravité : majeure --- liens familiaux non conservés**

Dans `Ind`, `famc` est une chaîne unique. À chaque occurrence FAMC,
cette valeur est remplacée. En outre, ce champ n'est pas utilisé lors de
la reconstruction finale des liens familiaux, qui repose sur les
familles et leurs listes `CHIL`.

**Conséquence :** les informations de filiation portées par FAMC ne sont
pas exploitées directement. Cela peut affecter les rattachements
familiaux alternatifs et les situations dans lesquelles le lien FAMC ne
correspond pas simplement à la filiation reconstruite à partir de
HUSB/WIFE/CHIL.

**Correction attendue :** - conserver toutes les occurrences FAMC ; -
conserver les types de lien associés, notamment les indications
d'adoption ou de filiation ; - comparer les liens FAMC avec les familles
FAM ; - signaler les contradictions plutôt que choisir silencieusement
une filiation.

Référence : [Export.kt --- structure Ind et lecture des
liens](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Export.kt#L710-L810)

### P-03 --- Un enfant présent dans plusieurs familles produit des liens asymétriques

**Gravité : majeure --- incohérence généalogique**

Lors du traitement de CHIL, le parseur renseigne le père et la mère de
l'enfant seulement si les champs correspondants sont vides. En revanche,
il ajoute l'enfant à la liste `enfants` de chaque parent rencontré.

**Exemple :** un enfant apparaît dans deux familles, A (parents A et B)
et C (parents C et D). Le premier couple renseigne les champs `pere` et
`mere`. Le second couple ne les remplace pas, mais les parents C et D
reçoivent malgré tout l'enfant dans leur liste `enfants`.

**Conséquence :** l'enfant ne désigne que les parents A et B, tandis que
C et D déclarent également cet enfant. Les relations ne sont plus
réciproques.

**Correction attendue :** distinguer filiation biologique, adoption et
autres rattachements familiaux. Si le modèle ne sait pas représenter
plusieurs filiations, conserver le lien autrement ou signaler
explicitement celui qui n'est pas représentable.

Référence : [Export.kt --- reconstruction des
familles](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/Export.kt#L1050-L1100)

### P-04 --- Plusieurs occurrences d'un événement standard peuvent s'écraser

**Gravité : modérée à majeure --- perte d'événements**

Les événements standards sont stockés dans des variables uniques par
catégorie (par exemple les champs de date, heure et lieu pour BIRT,
BAPM, MARR, DEAT et BURI). Le parseur ne dispose pas d'une collection
générale permettant de conserver plusieurs occurrences d'une même
catégorie.

**Conséquence :** si un GEDCOM contient plusieurs événements de même
catégorie pour une personne, les valeurs successives peuvent se
remplacer. Les événements libres sont, eux, traités séparément dans une
liste `evLibres`.

**Correction attendue :** stocker les occurrences dans une structure
événementielle, ou conserver les occurrences supplémentaires dans la
chronologie libre avec leur type et leur provenance. Ce point doit être
confirmé par des tests ciblés sur plusieurs occurrences.

### P-05 --- Le contexte des événements familiaux n'est pas conservé explicitement

**Gravité : modérée --- perte de contexte**

Les événements d'un enregistrement FAM sont stockés dans `fam.evts`.
Lors de la reconstruction, certains événements (divorce, annulation)
alimentent les informations d'union des conjoints ; les autres sont
ajoutés aux événements libres des deux personnes.

**Conséquence :** l'événement familial est transformé en événements
individuels. Le lien explicite avec l'enregistrement FAM d'origine peut
être perdu, ce qui rend plus difficile la distinction entre événement
individuel et événement du couple.

**Correction attendue :** conserver une provenance ou un identifiant
d'union commun aux deux occurrences. À défaut, conserver suffisamment
d'informations pour retrouver sans ambiguïté le contexte familial.

### P-06 --- Les sous-structures de niveau 3 et supérieur ne sont pas généralement prises en charge

**Gravité : modérée --- données potentiellement ignorées**

Le parseur principal traite explicitement les niveaux 0, 1 et 2.
Certaines structures de niveau 3 sont traitées par le parseur spécialisé
des sources, mais il n'existe pas de prise en charge générale de toutes
les sous-structures GEDCOM dans le parseur principal.

**Conséquence :** des sous-structures complémentaires attachées à des
événements, personnes ou familles peuvent ne pas être récupérées.

**Correction attendue :** prévoir une lecture hiérarchique des niveaux
GEDCOM, prendre en charge les sous-structures connues et conserver ou
signaler les structures inconnues. Ne pas considérer toutes les lignes
de niveau 3 comme perdues : certaines sont prises en charge ailleurs.

### P-07 --- Les balises inconnues de niveau 2 ne sont pas systématiquement signalées

**Gravité : modérée --- perte silencieuse**

Le rapport d'import compte certaines balises inconnues au niveau 1, mais
les branches de traitement du niveau 2 n'ont pas de mécanisme général
équivalent.

**Conséquence :** des données non reconnues peuvent être ignorées sans
apparaître dans le rapport d'import.

**Correction attendue :** compter les balises inconnues par niveau et
par contexte, par exemple `INDI / BIRT / balise inconnue` ou
`FAM / MARR / balise inconnue`.

### P-08 --- Une référence NOTE partagée introuvable est remplacée par une chaîne vide

**Gravité : modérée --- perte de note**

Lorsqu'une note référence un enregistrement NOTE partagé absent du
fichier, la résolution retourne une chaîne vide.

**Conséquence :** la référence et son contenu ne sont pas conservés et
l'anomalie n'est pas nécessairement signalée.

**Correction attendue :** détecter les références NOTE introuvables, les
signaler dans le rapport et ne pas les faire disparaître
silencieusement.

### P-09 --- Les noms supplémentaires et alias ne sont pas conservés

**Gravité : modérée --- perte de données d'identité**

Le traitement de NAME ne conserve que le premier nom rencontré. Cette
règle évite qu'un nom secondaire remplace le nom principal, mais les
occurrences suivantes sont ignorées.

**Conséquence :** les noms d'épouse, alias, surnoms ou variantes
orthographiques peuvent être perdus.

**Correction attendue :** conserver le premier NAME comme nom principal
et enregistrer les autres dans une liste de noms secondaires ou dans une
note structurée.

### P-10 --- Les répétitions de certaines balises personnalisées écrasent les valeurs précédentes

**Gravité : modérée --- perte en cas de répétition**

Plusieurs balises `_GP...` sont stockées dans des variables simples. Une
occurrence ultérieure de la même balise remplace la précédente.

**Conséquence :** si le fichier comporte plusieurs occurrences d'une
balise personnalisée, seule la dernière valeur est conservée.

**Correction attendue :** définir pour chaque balise si elle est
singleton ou répétable. Signaler les répétitions inattendues des balises
singleton ; conserver toutes les occurrences des balises multivaluées.

------------------------------------------------------------------------

## 4. Défauts du parseur de sources et citations (`SourcesGedcom.kt`)

Fichier : [SourcesGedcom.kt ---
v0.253](https://github.com/Plime-prog/GeneaPoche/blob/v0.253/app/src/main/java/com/plime/geneapoche/SourcesGedcom.kt)

Ce fichier fait partie du parseur GEDCOM au sens fonctionnel :
`Export.kt` lui délègue la lecture des sources et citations.

### PS-01 --- Un XREF SOUR répété peut écraser la source précédente

**Gravité : modérée à majeure --- perte de source**

Les enregistrements SOUR sont stockés dans une `LinkedHashMap` par XREF.
Une nouvelle occurrence avec le même XREF remplace l'objet précédemment
stocké.

**Conséquence :** deux enregistrements SOUR portant le même XREF peuvent
entraîner la disparition du premier.

**Correction attendue :** détecter les XREF répétés, préserver les
données déjà lues et signaler l'ambiguïté au lieu d'écraser
silencieusement.

### PS-02 --- Les répétitions de certaines métadonnées de source sont écrasées

**Gravité : modérée --- perte de métadonnées**

Les champs de `SourceBrute` comme titre, abréviation, auteur,
publication, transcription, dépôt, cote, type, date et lieu sont des
valeurs uniques. Une nouvelle occurrence remplace la précédente. Les
notes disposent d'une liste, mais ce traitement n'est pas généralisé aux
autres champs.

**Conséquence :** des valeurs répétées peuvent être perdues.

**Correction attendue :** définir les champs répétables et non
répétables, conserver les occurrences pertinentes et signaler les
répétitions ambiguës.

### PS-03 --- Certaines sous-structures de source ne sont pas interprétées

**Gravité : modérée --- données potentiellement ignorées**

Le parseur spécialisé prend en charge les principales métadonnées de
source, REPO/CALN et DATA/EVEN/DATE/PLAC. Les autres sous-structures de
niveau 3 ou supérieur ne sont pas généralement conservées.

**Conséquence :** des informations GEDCOM supplémentaires attachées à
une source peuvent être perdues.

**Correction attendue :** ajouter une prise en charge des
sous-structures pertinentes et un rapport des balises non interprétées.

### PS-04 --- Une citation dont le pointeur SOUR n'est pas résolu peut disparaître

**Gravité : modérée --- perte de citation**

Lors de la construction des citations, si le pointeur de source n'est
pas retrouvé et qu'il ne s'agit pas d'une source en ligne exploitable,
la citation est ignorée.

**Conséquence :** la citation et ses informations associées peuvent
disparaître sans entrée explicite dans le rapport d'import.

**Correction attendue :** signaler le pointeur de source non résolu,
avec la personne et le contexte de citation concernés.

### PS-05 --- Une référence NOTE de citation introuvable est effacée

**Gravité : modérée --- perte de note**

La résolution des notes de citation renvoie une chaîne vide lorsque le
pointeur NOTE partagé n'existe pas dans `notesEnreg`.

**Conséquence :** la note n'est pas conservée et l'utilisateur peut ne
pas être averti.

**Correction attendue :** signaler les références NOTE non résolues dans
le rapport d'import.

------------------------------------------------------------------------

## 5. Tableau récapitulatif

  -------------------------------------------------------------------------
  ID                Fichier            Défaut             Gravité
  ----------------- ------------------ ------------------ -----------------
  IB-01             ImportBase.kt      Champs de personne Majeure
                                       non fusionnés      

  IB-02             ImportBase.kt      Références         Majeure
                                       internes non       
                                       remappées          

  FS-01             FusionSources.kt   Quatre champs de   Majeure
                                       citation non       
                                       recopiés           

  FS-02             FusionSources.kt   Citation doublon   Modérée à majeure
                                       ignorée sans       
                                       enrichissement     

  FS-03             FusionSources.kt   Source reconnue    Modérée
                                       non enrichie       

  P-01              Export.kt          XREF FAM répété    Majeure
                                       écrase une famille 

  P-02              Export.kt          FAMC lu mais non   Majeure
                                       exploité           

  P-03              Export.kt          Liens              Majeure
                                       enfant/parents     
                                       asymétriques en    
                                       cas de familles    
                                       multiples          

  P-04              Export.kt          Occurrences        Modérée à majeure
                                       multiples          
                                       d'événements       
                                       standard           
                                       susceptibles       
                                       d'être écrasées    

  P-05              Export.kt          Contexte des       Modérée
                                       événements         
                                       familiaux perdu    

  P-06              Export.kt          Sous-structures de Modérée
                                       niveau supérieur   
                                       non généralement   
                                       prises en charge   

  P-07              Export.kt          Balises inconnues  Modérée
                                       de niveau 2 non    
                                       systématiquement   
                                       signalées          

  P-08              Export.kt          Référence NOTE     Modérée
                                       partagée absente   
                                       effacée            

  P-09              Export.kt          Noms secondaires   Modérée
                                       ignorés            

  P-10              Export.kt          Répétitions de     Modérée
                                       balises `_GP`      
                                       écrasées           

  PS-01             SourcesGedcom.kt   XREF SOUR répété   Modérée à majeure
                                       écrase une source  

  PS-02             SourcesGedcom.kt   Répétitions de     Modérée
                                       métadonnées        
                                       écrasées           

  PS-03             SourcesGedcom.kt   Sous-structures de Modérée
                                       source non prises  
                                       en charge          

  PS-04             SourcesGedcom.kt   Citation avec      Modérée
                                       source non résolue 
                                       ignorée            

  PS-05             SourcesGedcom.kt   Référence NOTE de  Modérée
                                       citation absente   
                                       effacée            
  -------------------------------------------------------------------------

------------------------------------------------------------------------

## 6. Ordre de correction proposé

### Priorité 1 --- Intégrité des données

1.  IB-01 : définir et implémenter la fusion de tous les champs métier
    de `Personne`.
2.  IB-02 : remapper toutes les références internes.
3.  FS-01 : restaurer les quatre champs de citation.
4.  P-01 : empêcher l'écrasement des familles.
5.  P-02 et P-03 : corriger la gestion des filiations et des familles
    multiples.
6.  PS-01 : protéger les enregistrements SOUR contre les XREF répétés.

### Priorité 2 --- Conservation des données

7.  FS-02 et FS-03 : enrichir les citations et sources reconnues.
8.  P-04 : conserver les occurrences multiples d'événements.
9.  P-08 et PS-04/PS-05 : signaler les références non résolues.
10. P-09 : conserver les noms secondaires.

### Priorité 3 --- Robustesse et transparence du parseur

11. P-05 à P-07 : améliorer la prise en charge des structures et le
    rapport d'import.
12. P-10 et PS-02/PS-03 : gérer explicitement les répétitions et les
    balises non prises en charge.

------------------------------------------------------------------------

## 7. Tests de non-régression indispensables

Avant validation des corrections, ajouter au minimum les scénarios
suivants :

1.  Une personne reconnue avec situation, domicile, contrat de mariage
    et informations de déclarant : toutes les valeurs doivent être
    conservées.
2.  Une personne avec trois références internes vers d'autres fiches :
    les trois doivent pointer vers les bons identifiants après fusion.
3.  Une citation importée avec âge, profession, situation et adresse :
    les quatre valeurs doivent être conservées.
4.  Une citation existante sans extrait, complétée par un GEDCOM
    contenant un extrait : l'extrait doit être ajouté.
5.  Deux enregistrements FAM portant le même XREF : aucune famille ne
    doit être écrasée silencieusement.
6.  Un enfant appartenant à deux familles : aucune incohérence entre
    liens parents/enfants ne doit être créée silencieusement.
7.  Une personne avec plusieurs NAME : le nom principal doit rester
    principal, mais les autres noms doivent être conservés.
8.  Plusieurs événements de même catégorie : aucun événement ne doit
    disparaître.
9.  Une citation avec un pointeur SOUR absent : l'import doit signaler
    le problème.
10. Une note partagée introuvable : l'import doit signaler la référence
    manquante.

------------------------------------------------------------------------

## 8. Réserve méthodologique

Les constats de ce document proviennent de la lecture statique du code
de la version v0.253. L'application n'a pas été exécutée ici sur un
corpus GEDCOM réel.

Les défauts correspondant à une affectation qui remplace une valeur
précédente, à une clé de map réutilisée ou à des champs absents d'une
construction d'objet sont directement visibles dans le code. En
revanche, l'étendue des pertes sur des fichiers réels dépend des
structures effectivement rencontrées.

Ce document doit servir de base à des corrections ciblées et à des tests
de non-régression, pas à une réécriture globale du parseur. La priorité
est de préserver les comportements qui fonctionnent déjà et de ne jamais
supprimer une information auparavant correctement conservée.
