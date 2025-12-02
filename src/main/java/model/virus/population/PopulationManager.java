package model.virus.population;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class PopulationManager {

  private VirusBoard board;

  // Stratégies de mouvement et de collision
  private final PopulationMovementStrategy movementStrategy;
  private final CollisionStrategy collisionStrategy;

  // Constructeur pour initialiser les stratégies de mouvement et de collision
  public PopulationManager(
    PopulationMovementStrategy movementStrategy,
    CollisionStrategy collisionStrategy
  ) {
    this.movementStrategy = movementStrategy;
    this.collisionStrategy = collisionStrategy;
  }

  // Associe le tableau du virus au gestionnaire de population
  public void bindBoard(VirusBoard board) {
    this.board = board;
  }

  // Met à jour l'état de la population sur le tableau
  public void update() {
    int rows = board.rowCount();
    int cols = board.columnCount();

    // 1) Crée une copie de l'état actuel
    VirusElement[][] oldGrid = new VirusElement[rows][cols];
    int[][] oldInf = new int[rows][cols];
    int[][] oldDead = new int[rows][cols];

    // Sauvegarde des états et durées d'infection et de mort des cellules
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        Position pos = new Position(r, c);
        oldGrid[r][c] = board.getState(pos);
        oldInf[r][c] = board.getInfectionDuration(r, c);
        oldDead[r][c] = board.getDeadDuration(r, c);
      }
    }

    // 2) Initialisation du nouvel état comme une copie de l'ancien état (aucun mouvement par défaut)
    VirusElement[][] newGrid = new VirusElement[rows][cols];
    int[][] newInf = new int[rows][cols];
    int[][] newDead = new int[rows][cols];

    // Copie des valeurs de l'état ancien dans le nouvel état
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        newGrid[r][c] = oldGrid[r][c];
        newInf[r][c] = oldInf[r][c];
        newDead[r][c] = oldDead[r][c];
      }
    }

    // 3) Essayer de déplacer chaque PERSONNE / INFECTÉ
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        VirusElement elem = oldGrid[r][c];

        // Ne déplacer que les éléments PERSONNE ou INFECTÉ
        if (elem != VirusElement.PERSON && elem != VirusElement.INFECTED) {
          continue; // On ne déplace pas les éléments qui ne font pas partie de la population vivante
        }

        Position from = new Position(r, c);
        Position to = movementStrategy.computeNextPosition(from, rows, cols);

        int tr = to.row();
        int tc = to.column();

        // Sécurité : Si la stratégie de mouvement sort du tableau, rester sur place
        if (tr < 0 || tr >= rows || tc < 0 || tc >= cols) {
          continue;
        }

        // Déplacer uniquement si la cellule cible était VIDE dans l'ancien état
        // et est encore VIDE dans le nouvel état (personne d'autre n'a bougé dedans)
        if (oldGrid[tr][tc] == VirusElement.EMPTY &&
          newGrid[tr][tc] == VirusElement.EMPTY) {

          // Déplacer l'élément et sa durée d'infection
          newGrid[tr][tc] = elem;
          newInf[tr][tc] = oldInf[r][c];

          // Vider la position d'origine
          newGrid[r][c] = VirusElement.EMPTY;
          newInf[r][c] = 0;
        }
      }
    }

    // 4) Appliquer le nouvel état au tableau
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board.setState(newGrid[r][c], new Position(r, c));
        board.setInfectionDuration(r, c, newInf[r][c]);
        board.setDeadDuration(r, c, newDead[r][c]);
      }
    }
  }
}
