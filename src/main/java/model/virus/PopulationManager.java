package model.virus;

import util.Position;

import java.util.Random;

public class PopulationManager {

  private final VirusBoard board;
  private final Random random = new Random();

  public PopulationManager(VirusBoard board) {
    this.board = board;
  }

  /**
   * Met à jour la position de la population (PERSON + INFECTED).
   * Chaque individu tente de se déplacer d’une case au hasard.
   */
  public void update() {
    int rows = board.rowCount();
    int cols = board.columnCount();

    VirusElement[][] newGrid = new VirusElement[rows][cols];
    int[][] newInf = new int[rows][cols];
    int[][] newDead = new int[rows][cols];

    // Nouveau plateau initialement vide
    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++) {
        newGrid[r][c] = VirusElement.EMPTY;
        newInf[r][c] = 0;
        newDead[r][c] = board.getDeadDuration(r, c);
      }

    // Déplacement des PERSON et INFECTED
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        VirusElement elem = board.getState(new Position(r, c));

        if (elem == VirusElement.PERSON || elem == VirusElement.INFECTED) {

          int nr = r;
          int nc = c;

          // Direction aléatoire
          switch (random.nextInt(4)) {
            case 0 -> nr--;
            case 1 -> nr++;
            case 2 -> nc--;
            case 3 -> nc++;
          }

          // Si hors limites → reste sur place
          if (!inBounds(nr, nc)) {
            nr = r;
            nc = c;
          }

          // Si la case d'arrivée est vide → déplacement
          if (newGrid[nr][nc] == VirusElement.EMPTY) {
            newGrid[nr][nc] = elem;
            newInf[nr][nc] = board.getInfectionDuration(r, c);
          }
          else {
            // Sinon, rester sur place (si libre)
            if (newGrid[r][c] == VirusElement.EMPTY) {
              newGrid[r][c] = elem;
              newInf[r][c] = board.getInfectionDuration(r, c);
            }
            else {
              // Dernière solution : éviter toute disparition
              newGrid[r][c] = elem;
              newInf[r][c] = board.getInfectionDuration(r, c);
            }
          }
        }
      }
    }

    // Mise à jour du plateau réel
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board.setState(newGrid[r][c], new Position(r, c));
        board.setInfectionDuration(r, c, newInf[r][c]);
        board.setDeadDuration(r, c, newDead[r][c]);
      }
    }
  }

  // Vérifie si une case est dans les limites
  private boolean inBounds(int r, int c) {
    return r >= 0 && r < board.rowCount()
      && c >= 0 && c < board.columnCount();
  }
}
