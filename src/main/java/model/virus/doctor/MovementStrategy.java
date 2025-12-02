package model.virus.doctor;

import util.Position;

public interface MovementStrategy {
  Position computeNextPosition(Position from, Position target, int maxRows, int maxCols);
}
