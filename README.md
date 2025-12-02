**_Projet : Firefighter Cellular Automaton Simulator_**

**_Introduction_**  
Le but de ce projet est de développer un proto-simulateur d'automate cellulaire.  
Le simulateur fonctionne sur une grille où les éléments sont : Les feux, les pompiers, les nuages ...  

Chaque tour de simulation met à jour la propagation du feu, déplacement des pompiers et les autres élements qui sont ajoutés dans la deuxieme tache  

**_L'objectif du ce projet : _**  

* Utilisation des patrons de conception.
* Éviter la violation des principes solides.
* Produire une interface graphique interactive.
* Les principes des feux, pompiers et autres sont respectés.

**_Fonctionanalités :_**  
**_Délégation des responsabilités (Tâche 1) :_**  
* Les fonctionnalités liées aux pompiers et aux feux ont été déléguées à leurs propres classes (`FireFighter`, `Fire`).
* `FireFighterBoard` ne gère plus directement la logique des acteurs mais utilise des Managers (`FireManager`, `FireFighterManager`).
* Le code est restructuré pour respecter les principes SOLID.
* Utilisation de pattern Strategy:   
  1/ Création d'une interface Actor pour factorer les élements.  
  2/ Création d'une interface Manager pour gérer la propagation des feux 
  3/ Création d'une interface MangerFF pour gérer le mouvement des pompiers.
  
**_Extension du modèle (Tâche 2) :_**  

* **Nuages :** se déplacent aléatoirement et éteignent les feux sur leur passage.  
* **Pompiers motorisés :** puvent se déplacer de deux cases par tour.  
* **Montagne :** infranchissables par les feux et les pompiers.  
* **Routes :** franchissable uniquement par les pompiers.  
* **Rocailles :** le feu met quatre tours à se propager sur ces cases.
* Possibilité d'utiliser un terrain différent d'une grille (Non faite).

**_Structure du projet :_**  (a modifier)  
.
```
├── java
│   ├── app
│   │   ├── SimulatorApplication.java
│   │   └── SimulatorMain.java
│   ├── controller
│   │   ├── Controller.java
│   │   ├── MenuController.java
│   │   ├── PersistentToggleGroup.java
│   │   ├── PFCController.java
│   │   └── VirusController.java
│   ├── model
│   │   ├── Actor.java
│   │   ├── Board.java
│   │   ├── Cloud.java
│   │   ├── ElementFactory.java
│   │   ├── FirefighterBoard.java
│   │   ├── FireFighter.java
│   │   ├── FireFighterManager.java
│   │   ├── Fire.java
│   │   ├── FireManager.java
│   │   ├── ManagerFF.java
│   │   ├── Manager.java
│   │   ├── ModelElement.java
│   │   ├── MotorizedFireFighter.java
│   │   ├── PFC
│   │   │   ├── Paper.java
│   │   │   ├── PFCActor.java
│   │   │   ├── PFCBoard.java
│   │   │   ├── PFCElement.java
│   │   │   ├── PFCManager.java
│   │   │   ├── Rock.java
│   │   │   └── Scissors.java
│   │   ├── SimulationEngine.java
│   │   ├── TerrainManager.java
│   │   ├── TerrainType.java
│   │   └── virus
│   │       ├── Doctor.java
│   │       ├── DoctorManager.java
│   │       ├── PopulationManager.java
│   │       ├── VirusBoard.java
│   │       ├── VirusElement.java
│   │       ├── Virus.java
│   │       └── VirusManager.java
│   ├── module-info.java
│   ├── util
│   │   ├── Position.class
│   │   ├── Position.java
│   │   └── TargetStrategy.java
│   └── view
│       ├── FirefighterGrid.java
│       ├── Grid.java
│       ├── PFCGrid.java
│       ├── ViewElement.java
│       └── VirusGrid.java
└── resources
    └── view
        ├── DarkTheme.css
        ├── menu.fxml
        ├── pfc_view.fxml
        ├── view.fxml
        └── virus_view.fxml
```

**_UML du projet :_** (a faire)  

_Les membres du groupe :_  
1/ Macilia BENZAID  
2/ Manal CHABANE