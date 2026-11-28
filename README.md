# FSM – Finite State Machine Model Transformation

An Eclipse-based project for modeling Finite State Machines (FSM) and performing model transformations using **Eclipse EMF** and **Henshin**.

## Overview

This project provides an environment for defining, editing, and transforming Finite State Machine models.

It is organized into three Eclipse plug-in projects:

- **fsm** – Defines the Finite State Machine metamodel and contains the model transformation definitions.
- **fsm.edit** – Provides EMF edit support, including item providers and model element representations.
- **fsm.editor** – Provides the graphical/model editor interface for creating and editing FSM models.

The project includes a Henshin transformation named `minimize.henshin`, related to FSM minimization.

## Project Structure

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

## Technologies

- Java
- Eclipse IDE
- Eclipse Modeling Framework (EMF)
- Henshin Model Transformation
- Eclipse Plug-in Development Environment (PDE)

## Main Components

### 1. FSM Metamodel

The `fsm` project defines the Finite State Machine metamodel using Ecore.

### 2. Edit Plugin

The `fsm.edit` project provides:
- Item providers for FSM model elements.
- Adapter factory support.
- Model element icons.
- Editing support for FSM objects.

### 3. Editor Plugin

The `fsm.editor` project provides:
- FSM model editor.
- Model creation wizard.
- Editor interface and action bar support.

### 4. Model Transformation

The project includes a Henshin transformation definition:

`minimize.henshin`

This transformation is related to the minimization of Finite State Machine models.

## Getting Started

1. Install Eclipse IDE with the required EMF and Henshin components.
2. Clone this repository:

```bash
git clone https://github.com/Siamsell/FSM-Henshin-Model-Transformation.git
```

3. Open Eclipse.
4. Import the three projects into the workspace using:

   `File → Import → Existing Projects into Workspace`

5. Select the repository directory.
6. Import `fsm`, `fsm.edit`, and `fsm.editor`.
7. Configure the required Eclipse plug-in dependencies.

## Repository

GitHub: [FSM-Henshin-Model-Transformation](https://github.com/Siamsell/FSM-Henshin-Model-Transformation)

