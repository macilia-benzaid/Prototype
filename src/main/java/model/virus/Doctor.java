package model.virus;

import util.Position;

public class Doctor {

  private Position position;

  public Doctor(Position start) {
    this.position = start;
  }

  public Position getPosition() {
    return position;
  }

  /**
   * Déplace le docteur d'une case vers la cible.
   * Si pas d'infecté (target = null), le docteur ne bouge pas.
   */
  public void moveToward(Position target, int maxRows, int maxCols) {

    if (target == null) return;

    // Direction vers la cible
    int dr = Integer.compare(target.row(), position.row());
    int dc = Integer.compare(target.column(), position.column());

    int newR = position.row() + dr;
    int newC = position.column() + dc;

    // Limites du plateau
    if (newR < 0) newR = 0;
    if (newR >= maxRows) newR = maxRows - 1;
    if (newC < 0) newC = 0;
    if (newC >= maxCols) newC = maxCols - 1;

    position = new Position(newR, newC);
  }
}
