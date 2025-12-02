package model.virus.doctor;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class NearestInfected implements TargetingStrategy {

  @Override
  public Position findTarget(Position from, VirusBoard board) {

    Position best = null;
    int bestDist = Integer.MAX_VALUE;

    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          int dist = Math.abs(r - from.row()) + Math.abs(c - from.column());

          if (dist < bestDist) {
            bestDist = dist;
            best = pos;
          }
        }
      }
    }

    return best;
  }
}
