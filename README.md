# FSM – Modélisation et Transformation de Machines à États Finis avec EMF et Henshin

<p align="center">
  <strong>Projet de modélisation et d'ingénierie dirigée par les modèles (IDM)</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Eclipse-orange?logo=java" />
  <img src="https://img.shields.io/badge/Eclipse-EMF-purple?logo=eclipseide" />
  <img src="https://img.shields.io/badge/Model%20Transformation-Henshin-blue" />
  <img src="https://img.shields.io/badge/Project-Academic-green" />
</p>

## 1. Présentation du projet

Ce projet consiste à développer un environnement de modélisation et de transformation de **machines à états finis (Finite State Machines – FSM)** en utilisant l'écosystème Eclipse Modeling.

Il s'appuie principalement sur deux technologies :

- **Eclipse Modeling Framework (EMF)** : pour définir le métamodèle des machines à états finis, générer les classes Java correspondantes et fournir les mécanismes de manipulation des modèles.
- **Henshin** : pour définir et exécuter des transformations de modèles de manière déclarative, à partir de règles de transformation graphiques ou structurées.

L'objectif est de disposer d'une architecture organisée permettant de définir les éléments d'une machine à états finis, de créer et modifier des modèles, puis de travailler sur leur transformation à l'aide de Henshin.

## 2. Objectifs

- Définir un métamodèle Ecore représentant une machine à états finis.
- Générer les classes Java et les composants EMF associés.
- Mettre en place un environnement d'édition des modèles.
- Organiser les composants sous forme de plugins Eclipse.
- Définir des règles de transformation avec Henshin.
- Étudier la transformation et la minimisation des machines à états finis.

## 3. Architecture du projet

Le dépôt est organisé en trois projets Eclipse indépendants, qui constituent les différentes couches de l'application.

```text
FSM-Henshin-Model-Transformation/
│
├── fsm/
│   ├── META-INF/
│   ├── models/
│   │   ├── FiniteStateMachine.ecore
│   │   └── FiniteStateMachine.genmodel
│   ├── src/
│   ├── minimize.henshin
│   └── minimize.henshin_diagram
│
├── fsm.edit/
│   ├── META-INF/
│   ├── icons/
│   └── src/
│       └── fsm/provider/
│
└── fsm.editor/
    ├── META-INF/
    ├── icons/
    └── src/
        └── fsm/presentation/
```

### 3.1. Plugin `fsm` – Modèle et métamodèle

Ce plugin constitue la couche centrale du projet.

Il contient notamment :

- Le fichier `FiniteStateMachine.ecore`, qui définit le métamodèle de la machine à états finis.
- Le fichier `FiniteStateMachine.genmodel`, utilisé pour configurer la génération de code EMF.
- Les classes Java générées correspondant aux éléments du modèle.
- Le fichier `minimize.henshin`, qui contient la définition d'une transformation Henshin liée à la minimisation des machines à états finis.
- Le fichier `minimize.henshin_diagram`, associé à la représentation graphique de la transformation.

### 3.2. Plugin `fsm.edit` – Couche d'édition

Ce plugin fournit les fonctionnalités d'édition et de présentation des éléments du modèle EMF.

Il comprend notamment :

- Les classes `ItemProvider`.
- Les adaptateurs permettant de représenter les éléments du modèle.
- La fabrique `FsmItemProviderAdapterFactory`.
- Les icônes associées aux éléments de la machine à états finis.

Il facilite l'interaction avec les objets du modèle dans l'environnement Eclipse.

### 3.3. Plugin `fsm.editor` – Éditeur de modèles

Ce plugin fournit l'environnement permettant de créer, visualiser et modifier les modèles de machines à états finis.

Il contient notamment :

- `FsmEditor.java` : l'éditeur du modèle.
- `FsmModelWizard.java` : l'assistant de création de nouveaux modèles.
- `FsmActionBarContributor.java` : la contribution aux actions et à la barre d'outils de l'éditeur.
- Les composants nécessaires à l'intégration de l'éditeur dans Eclipse.

## 4. Technologies et outils

| Technologie | Rôle dans le projet |
|---|---|
| Java | Langage de programmation |
| Eclipse IDE | Environnement de développement |
| EMF | Définition et manipulation des modèles |
| Ecore | Définition du métamodèle |
| GenModel | Configuration de génération du code EMF |
| Henshin | Définition des transformations de modèles |
| Eclipse PDE | Développement des plugins Eclipse |
| Git & GitHub | Gestion de versions et hébergement du projet |

## 5. Henshin et la transformation de modèles

### Qu'est-ce que Henshin ?

**Henshin** est un framework de transformation de modèles intégré à l'écosystème Eclipse Modeling.

Il permet de transformer des modèles EMF en définissant des règles de transformation.

Une règle Henshin décrit comment modifier un modèle à partir de conditions et de structures graphiques :

- Les éléments à reconnaître dans le modèle.
- Les éléments à conserver.
- Les éléments à supprimer.
- Les éléments à créer ou à modifier.

Les transformations peuvent être organisées en unités et exécutées sur des modèles EMF.

### Application au projet FSM

Dans ce projet, Henshin est utilisé pour travailler sur la transformation des modèles de machines à états finis.

Le fichier :

`minimize.henshin`

contient la définition de la transformation associée à la minimisation d'une machine à états finis.

La minimisation d'une FSM est une opération qui vise à obtenir une machine équivalente comportant moins d'états, tout en préservant son comportement reconnu.

Cette partie permet d'étudier l'application des règles de transformation sur les modèles définis avec EMF.

## 6. Installation et exécution

### Prérequis

- Eclipse IDE.
- Java Development Kit (JDK).
- Eclipse Modeling Framework (EMF).
- Henshin.
- Eclipse Plug-in Development Environment (PDE).

### Importer le projet dans Eclipse

1. Cloner le dépôt :

```bash
git clone https://github.com/Siamsell/FSM-Henshin-Model-Transformation.git
```

2. Ouvrir Eclipse IDE.

3. Accéder à :

`File → Import → Existing Projects into Workspace`

4. Sélectionner le dossier du dépôt cloné.

5. Importer les trois plugins :
   - `fsm`
   - `fsm.edit`
   - `fsm.editor`

6. Vérifier les dépendances des plugins dans leurs fichiers `MANIFEST.MF`.

7. Configurer l'environnement Eclipse avec les composants EMF et Henshin nécessaires.

## 7. Concepts abordés

Ce projet met en pratique plusieurs concepts de l'ingénierie logicielle et de l'ingénierie dirigée par les modèles :

- Modélisation avec Ecore.
- Métamodélisation et génération de code.
- Architecture modulaire avec les plugins Eclipse.
- Édition de modèles EMF.
- Transformation de graphes et de modèles.
- Règles de transformation avec Henshin.
- Machines à états finis et minimisation.

## 8. Structure de l'architecture

```text
             MACHINE À ÉTATS FINIS
                      │
                      ▼
               Plugin fsm
           Métamodèle Ecore
             Classes Java
                      │
          ┌───────────┴───────────┐
          ▼                       ▼
      fsm.edit                fsm.editor
   Couche d'édition          Couche éditeur
          │                       │
          └───────────┬───────────┘
                      │
                      ▼
               Modèles EMF
                      │
                      ▼
                 HENSHIN
           Règles de transformation
                      │
                      ▼
             Transformation FSM
             (Minimisation)
```

