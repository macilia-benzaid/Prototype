package model.virus.doctor;

import model.virus.doctor.MovementStrategy;
import util.Position;

public class StepStrategy implements MovementStrategy {

  @Override
  public Position computeNextPosition(Position from, Position target, int maxRows, int maxCols) {

    if (target == null) return from;

    int dr = Integer.compare(target.row(), from.row());
    int dc = Integer.compare(target.column(), from.column());

    int newR = Math.min(maxRows - 1, Math.max(0, from.row() + dr));
    int newC = Math.min(maxCols - 1, Math.max(0, from.column() + dc));

    return new Position(newR, newC);
  }
}
