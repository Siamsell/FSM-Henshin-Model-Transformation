# FSM – Modélisation et minimisation d'automates finis avec EMF et Henshin
 
<p align="center">
  <strong>Projet de modélisation et d'ingénierie dirigée par les modèles (IDM)</strong><br/>
  Master 2 Génie Logiciel – 
</p>
<p align="center">
  <img src="https://img.shields.io/badge/Java-Eclipse-orange?logo=java" />
  <img src="https://img.shields.io/badge/Eclipse-EMF-purple?logo=eclipseide" />
  <img src="https://img.shields.io/badge/Model%20Transformation-Henshin-blue" />
  <img src="https://img.shields.io/badge/Project-Academic-green" />
</p>
## 1. Présentation
 
Ce projet met en œuvre un environnement de modélisation et de transformation de **machines à états finis (FSM)** dans l'écosystème Eclipse Modeling.
 
- **EMF / Ecore** : définition du métamodèle des automates, génération du code Java, éditeur d'instances.
- **Henshin** : définition et exécution d'une **transformation endogène** (FSM vers FSM) qui **minimise** un automate fini déterministe.
La transformation de minimisation fusionne les états équivalents, c'est-à-dire les états qu'aucun mot ne permet de distinguer. Elle est fondée sur le **marquage des paires distinguables** (le même problème est aussi traité par l'algorithme de Hopcroft).
 
## 2. Objectifs
 
- Définir un métamodèle Ecore d'automate fini, avec des contraintes OCL.
- Étendre ce métamodèle pour la transformation (classe `Tag`, attribut `representer`).
- Écrire les règles et les unités de transformation Henshin.
- Valider la transformation sur des automates de test, avant et après minimisation.
## 3. Architecture du dépôt
 
### Vue d'ensemble
 
<p align="center">
  <img src="docs/architecture_fsm.png" alt="Architecture du projet : métamodèle, code généré, transformation Henshin en quatre phases" width="100%"/>
</p>
Le métamodèle `FiniteStateMachine.ecore` (M2) sert de base à tout le projet : EMF en génère le code Java (modèle, `fsm.edit`, `fsm.editor`), les automates `.fsm` (M1) lui sont conformes et `minimize.henshin` l'importe. La transformation `Minimize` exécute **dans l'ordre** quatre phases (marquage, équivalence, fusion, nettoyage) et modifie l'automate **en place**, car elle est endogène.
 
### Arborescence
 
```text
FSM-Henshin-Model-Transformation/
│
├── fsm/                          Plugin principal : métamodèle et transformation
│   ├── models/
│   │   ├── FiniteStateMachine.ecore     Métamodèle étendu (Tag, representer)
│   │   └── FiniteStateMachine.genmodel  Configuration de génération EMF
│   ├── src/                      Classes Java générées
│   ├── minimize.henshin          Règles et unités de la minimisation
│   └── minimize.henshin_diagram  Représentation graphique (à régénérer)
│
├── fsm.edit/                     Couche d'édition (ItemProviders, icônes)
├── fsm.editor/                   Éditeur d'instances (arborescent)
│
├── docs/
│   └── architecture_fsm.png      Schéma d'architecture (section 3)
│
├── test_tp5/                     Exemple de test du TP5
│   ├── exemple_tp5_entree.fsm    Automate de départ (4 états)
│   └── exemple_tp5_attendu.fsm   Résultat attendu (3 états)
│
└── rapport_tp_fsm/               Compte rendu du TP5 (LaTeX et PDF)
```
 
### Plugin `fsm`
 
- `FiniteStateMachine.ecore` : classes `Automaton`, `State`, `Transition`, `Tag` et leurs références. Les contraintes OCL (par exemple un état initial unique) sont portées par les annotations du métamodèle.
- `minimize.henshin` : module Henshin important le métamodèle `models/FiniteStateMachine.ecore`.
### Plugins `fsm.edit` et `fsm.editor`
 
Code généré par EMF à partir du fichier `.genmodel`. Il permet de créer, visualiser et modifier des instances d'automates dans Eclipse.
 
## 4. La transformation de minimisation
 
### Principe
 
1. **Marquage** : les paires (état final, état non final) sont distinguables. Puis une paire (p, q) est distinguable si, pour une même garde `a`, les états `δ(p, a)` et `δ(q, a)` forment une paire distinguable.
2. **Équivalence** : les paires restées sans marque sont équivalentes.
3. **Fusion** : dans chaque classe d'équivalence, un état est élu représentant ; les transitions sont redirigées vers lui, puis les états non représentants sont supprimés.
4. **Nettoyage** : les balises `Tag` et l'attribut `representer` sont retirés.
### Règles et unités
 
Le module contient **13 règles** :
 
| Étape | Règles |
|---|---|
| Marquage | `initMarking`, `propagateMarking`, `propagateMarkingRev` |
| Équivalence | `markEquivalentStates` |
| Fusion (`mergeStates`) | `electRepresenter`, `redirectIncoming`, `redirectInitial`, `deleteOutgoing`, `deleteTagsFirst`, `deleteTagsSecond`, `deleteState` |
| Nettoyage | `cleanup`, `resetRepresenter` |
 
Hiérarchie des unités, à partir de la racine `Minimize` :
 
```text
Minimize (séquentielle, racine)
├── MarkingPhase (séquentielle)
│   ├── LoopInitMarking → initMarking
│   └── LoopPropagation → PropagationChoice → propagateMarking | propagateMarkingRev
├── LoopMarkEquivalentStates → markEquivalentStates
├── mergeStates (séquentielle)
│   ├── LoopElectRepresenter → electRepresenter
│   ├── LoopRedirectIncoming → redirectIncoming
│   ├── LoopRedirectInitial → redirectInitial
│   ├── LoopDeleteOutgoing → deleteOutgoing
│   ├── LoopDeleteTags → DeleteTagsChoice → deleteTagsFirst | deleteTagsSecond
│   └── LoopDeleteState → deleteState
├── LoopCleanup → cleanup
└── LoopResetRepresenter → resetRepresenter
```
 
Les `LoopUnit` appliquent leur règle tant que c'est possible. Une règle Henshin ne s'applique qu'une fois sur sa première occurrence : c'est pourquoi l'exécution d'une règle seule ne suffit pas à obtenir un résultat complet.
 
## 5. Installation
 
### Prérequis
 
- Eclipse IDE (paquet *Eclipse Modeling Tools*, version 2026-09 testée par le TP).
- JDK 21 recommandé (le plugin `fsm.editor` déclare JavaSE-21 ; un avertissement de version peut apparaître).
- EMF, Henshin 1.8 et Eclipse PDE. Pour Henshin, utilisez le site de mise à jour `http://download.eclipse.org/modeling/emft/henshin/updates/1.8.0`.
### Import dans Eclipse
 
```bash
git clone https://github.com/Siamsell/FSM-Henshin-Model-Transformation.git
```
 
1. `File → Import → Existing Projects into Workspace`, puis sélectionnez le dossier cloné.
2. Importez `fsm`, `fsm.edit` et `fsm.editor`.
3. Vérifiez que le dossier `models/` existe bien dans le projet `fsm`. Le fichier `minimize.henshin` le référence par un chemin relatif.
4. Lancez un **Eclipse Application** (`Run As → Eclipse Application`) pour utiliser l'éditeur d'instances dans un espace de travail séparé.
## 6. Utilisation : minimiser un automate
 
1. Ouvrez `minimize.henshin` dans l'éditeur Henshin.
2. Vérifiez que la racine `Minimize` est cochée comme **Root Unit**.
3. Clic droit sur `minimize.henshin` → `Henshin → Apply Transformation...`.
4. Dans la boîte de dialogue : `Unit` = `Minimize`, `Input Model` = votre fichier `.fsm`, `Output Model` vide (transformation endogène).
5. Cliquez sur `Apply`, puis ouvrez le fichier pour vérifier le résultat.
### Test de référence
 
Lancez `Minimize` sur `test_tp5/exemple_tp5_entree.fsm`. Le résultat attendu est `test_tp5/exemple_tp5_attendu.fsm` :
- 3 états : S4 (initial, représentant), S2 et S3 (final) ;
- aucune balise `Tag` ;
- même langage que l'automate d'entrée.
Pour tester pas à pas, suivez le workflow de l'énoncé : `initMarking` seule (une seule balise est créée), puis `LoopInitMarking`, puis `MarkingPhase`, puis `mergeStates`, puis `Minimize` complet.
 
## 7. Limites connues
 
- **Découpage de `mergeStates`** : une seule règle ne peut pas à la fois rediriger les transitions et supprimer l'état, car Henshin refuse la suppression tant qu'une arête pointe encore vers lui. La fusion est donc répartie sur plusieurs règles.
- **Paramètre `a`** : il est de type `EBoolean` (et non `EString` comme le suggère l'énoncé), car la garde des transitions est booléenne dans ce métamodèle.
- **Diagramme** : `minimize.henshin_diagram` peut être obsolète après une modification du module. Il faut le recréer à partir de `minimize.henshin`.
- **Représentants** : le choix de l'état représentant est arbitraire. Le résultat peut donc contenir S2 au lieu de S1, par exemple. Les deux automates sont équivalents à un renommage près.
- **Validation** : les règles ont été vérifiées sur le plan de la structure et de la logique de l'algorithme. Leur exécution dans Eclipse doit être confirmée par le test de référence.
## 8. Technologies
 
| Technologie | Rôle |
|---|---|
| Java | Langage du code généré |
| Eclipse IDE | Environnement de développement |
| EMF | Définition et manipulation des modèles |
| Ecore | Définition du métamodèle |
| GenModel | Génération du code EMF |
| OCL (OCLinEcore) | Contraintes sur le métamodèle |
| Henshin 1.8 | Transformation de modèles par règles de graphes |
| Eclipse PDE | Développement des plugins |
| Git & GitHub | Gestion de versions |
 
