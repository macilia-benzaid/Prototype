package model.virus.population;

import util.Position;

public interface PopulationMovementStrategy {
  Position computeNextPosition(Position current, int rows, int cols);
}
