package model.virus.population;

import util.Position;
import java.util.Random;

public class RandomMovementStrategy implements PopulationMovementStrategy {

  private final Random random = new Random();

  @Override
  public Position computeNextPosition(Position current, int rows, int cols) {
    int r = current.row();
    int c = current.column();

    int nr = r;
    int nc = c;

    switch (random.nextInt(4)) {
      case 0 -> nr--;
      case 1 -> nr++;
      case 2 -> nc--;
      case 3 -> nc++;
    }

    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols)
      return current;

    return new Position(nr, nc);
  }
}
