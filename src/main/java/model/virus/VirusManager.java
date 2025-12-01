package model.virus;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VirusManager {

  private final VirusBoard board;
  private final Random random = new Random();

  // Nombre de tours avant qu'un infecté meure
  private static final int DEATH_THRESHOLD = 7;

  public VirusManager(VirusBoard board) {
    this.board = board;
  }

  /**
   * Met à jour la partie "virus" : propagation + durée + morts.
   */
  public void update() {
    spread();
    updateInfectionTimers();
    updateDeadCells();
  }

  // -------------------------------------------------------------
  // 1. Propagation : un INFECTED peut contaminer ses voisins PERSON
  // -------------------------------------------------------------
  private void spread() {
    double P = 0.30; // probabilité d’infection

    List<Position> toInfect = new ArrayList<>();

    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          // Essayer d'infecter les 4 voisins
          tryInfect(r - 1, c, P, toInfect);
          tryInfect(r + 1, c, P, toInfect);
          tryInfect(r, c - 1, P, toInfect);
          tryInfect(r, c + 1, P, toInfect);
        }
      }
    }

    // Transformation des PERSON → INFECTED
    for (Position p : toInfect) {
      board.setState(VirusElement.INFECTED, p);
      board.setInfectionDuration(p.row(), p.column(), 0);
    }
  }

  // Tentative d'infection d'une case
  private void tryInfect(int r, int c, double P, List<Position> list) {
    if (!inBounds(r, c)) return;

    Position pos = new Position(r, c);

    if (board.getState(pos) != VirusElement.PERSON) return;

    if (random.nextDouble() < P) {
      list.add(pos);
    }
  }

  // -------------------------------------------------------------
  // 2. Augmente la durée d'infection et tue l'infecté si besoin
  // -------------------------------------------------------------
  private void updateInfectionTimers() {
    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          int duration = board.getInfectionDuration(r, c) + 1;
          board.setInfectionDuration(r, c, duration);

          // Infecté trop longtemps → mort
          if (duration > DEATH_THRESHOLD) {
            board.setState(VirusElement.DEAD, pos);
            board.setInfectionDuration(r, c, 0);
            board.setDeadDuration(r, c, 0);
          }
        }
      }
    }
  }

  // -------------------------------------------------------------
  // 3. Les morts restent 1 tour puis disparaissent (EMPTY)
  // -------------------------------------------------------------
  private void updateDeadCells() {
    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.DEAD) {

          int d = board.getDeadDuration(r, c) + 1;
          board.setDeadDuration(r, c, d);

          if (d > 1) {
            board.setState(VirusElement.EMPTY, pos);
            board.setDeadDuration(r, c, 0);
          }
        }
      }
    }
  }

  // Vérifie les limites du plateau
  private boolean inBounds(int r, int c) {
    return r >= 0 && r < board.rowCount()
      && c >= 0 && c < board.columnCount();
  }
}
