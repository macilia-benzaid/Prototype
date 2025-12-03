**_Projet : Firefighter Cellular Automaton Simulator_**

**_Introduction_**  
  Le but de ce projet est de développer un proto-simulateur d'automate cellulaire.
Le simulateur fonctionne sur une grille où les éléments sont : Les feux, les pompiers, les
pompiers motorisés, les nuages, les montagnes, les rocailles et notamment les routes.  

Chaque tour de simulation met à jour la propagation du feu, déplacement des pompiers et
les autres élements qui sont ajoutés dans la deuxième tâche.

_**L'objectif de ce projet :**_

* Utilisation des patrons de conception.
* Éviter la violation des principes solides.
* Produire une interface graphique interactive.
* Séparer proprement les responsabilités.
* Les principes des feux, pompiers et autres sont respectés.

**_Fonctionnalités :_**  
**_Délégation des responsabilités (Tâche 1) :_**  
* Les fonctionnalités liées aux pompiers et aux feux ont été déléguées à leurs propres classes (`FireFighter`, `Fire`).
* `FireFighterBoard` ne gère plus directement la logique des acteurs, mais utilise des Managers (`FireManager`, `FireFighterManager`).
* Le code est restructuré pour respecter les principes SOLID.

**_Extension du modèle (Tâche 2) :_**  

* **Nuages :** se déplacent aléatoirement et éteignent les feux sur leur passage.  
* **Pompiers motorisés :** peuvent se déplacer de deux cases par tour.  
* **Montagne :** infranchissables par les feux et les pompiers.  
* **Routes :** franchissable uniquement par les pompiers.  
* **Rocailles :** le feu met quatre tours à se propager sur ces cases.
* Possibilité d'utiliser un terrain différent d'une grille (Non faite).

**_Implémentation d'autre modeles (Tâche 3) :_**  
**_Virus-population-médecin :_**  
**_Dynamique de la simulation :_**
Propagation du virus :  
Les individus infectés essaient de transmettre le virus aux personnes voisines avec une probabilité
de 30 %. Le virus continue de se propager tant qu’il reste des personnes non infectées autour des
cellules infectées.  

Rôle du médecin :  
Les médecins se déplacent vers les individus infectés les plus proches pour les soigner. Si un
médecin se retrouve entouré d’individus infectés (2), il sera infecté et reprendra le cycle de
l’infection. S’il survit et soigne les autres, il contribue à contrôler la propagation du virus.  

Durée de l’infection :  
Si une personne n’est pas soignée par un médecin, elle meurt après 7 tours d’infection. (elle reste
immobile pour 2 tours aprés, elle est supprimée sur la grid).  

Réapparition des médecins :  
Les médecins réapparaissent tous les 2 tours, tant que le nombre de médecins reste inférieur au
maximum spécifié.  

**_Pierre-feuille-ciseau :_**  
**_Les règles :_**  
1/ Feuille élimine pierre  
2/ Pierre élimine ciseau.  
3/ Ciseau élimine feuille.  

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
│   │   ├── firefighter
│   │   │   ├── Actor.java
│   │   │   ├── BoardInitializer.java
│   │   │   ├── Board.java
│   │   │   ├── Cloud.java
│   │   │   ├── ElementFactory.java
│   │   │   ├── FirefighterBoard.java
│   │   │   ├── FireFighter.java
│   │   │   ├── FireFighterManager.java
│   │   │   ├── firefighter_UML.puml
│   │   │   ├── Fire.java
│   │   │   ├── FireManager.java
│   │   │   ├── ManagerFF.java
│   │   │   ├── Manager.java
│   │   │   ├── ModelElement.java
│   │   │   ├── MotorizedFireFighter.java
│   │   │   ├── SimulationEngine.java
│   │   │   ├── TerrainManager.java
│   │   │   └── TerrainType.java
│   │   ├── PFC
│   │   │   ├── Paper.java
│   │   │   ├── PFCActor.java
│   │   │   ├── PFCBoard.java
│   │   │   ├── PFCElement.java
│   │   │   ├── PFCManager.java
│   │   │   ├── PFCRule.java
│   │   │   ├── pfc_UML.puml
│   │   │   ├── Rock.java
│   │   │   ├── Rule.java
│   │   │   └── Scissors.java
│   │   └── virus
│   │       ├── doctor
│   │       │   ├── DoctorHealingRule.java
│   │       │   ├── DoctorInfectionRule.java
│   │       │   ├── Doctor.java
│   │       │   ├── DoctorManager.java
│   │       │   ├── DoctorRespawnRule.java
│   │       │   ├── Healing.java
│   │       │   ├── MovementStrategy.java
│   │       │   ├── NearestInfected.java
│   │       │   ├── Respawn.java
│   │       │   ├── StepStrategy.java
│   │       │   ├── SurroundInfection.java
│   │       │   └── TargetingStrategy.java
│   │       ├── infection
│   │       │   ├── DeadCleanup.java
│   │       │   ├── DeadCleanupRule.java
│   │       │   ├── InfectionManager.java
│   │       │   ├── InfectionProgression.java
│   │       │   ├── InfectionProgressionRule.java
│   │       │   ├── InfectionSpread.java
│   │       │   └── InfectionSpreadRule.java
│   │       ├── population
│   │       │   ├── CollisionStrategy.java
│   │       │   ├── PopulationCollisionStrategy.java
│   │       │   ├── PopulationManager.java
│   │       │   ├── PopulationMovementStrategy.java
│   │       │   └── RandomMovementStrategy.java
│   │       ├── VirusBoard.java
│   │       ├── VirusElement.java
│   │       └── virus_UML.puml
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

**_Principes SOLID appliqués :_**  
**_SRP – Single Responsibility Principle :_** Chaque classe a une seule responsabilité par
exemple : FireManager gére uniquement la propagation de feu.  
**_OCP – Open/Closed Principle :_** Les classes sont ouvertes à l’extension, mais fermées à la
modification.  
**_LSP – Liskov Substitution Principle :_** Les sous-classes peuvent remplacer leurs
superclasses sans modifier le comportement attendu. Par exemple, la classe
MotorizedFireFighter peut remplacer FireFighter.  
**_ISP – Interface Segregation Principle :_** Les interfaces sont spécifiques à un usage
particulier. Par exemple DoctorHealingRule juste pour les responsabilités de guérison.  
**_DIP – Dependency Inversion Principle :_** Les classes dépendent d’abstractions (interfaces
ou classes abstraites) plutôt que de classes concrètes.

**_Les membres du groupe :_**  
1/ Macilia BENZAID  
2/ Manal CHABANE