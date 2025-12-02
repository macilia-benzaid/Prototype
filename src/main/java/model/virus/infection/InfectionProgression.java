package model.virus.infection;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class InfectionProgression implements InfectionProgressionRule {

  private final int deathThreshold;

  public InfectionProgression(int threshold) {
    this.deathThreshold = threshold;
  }

  @Override
  public void updateInfections(VirusBoard board) {
    int rows = board.rowCount();
    int cols = board.columnCount();

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          int duration = board.getInfectionDuration(r, c) + 1;
          board.setInfectionDuration(r, c, duration);

          if (duration > deathThreshold) {
            board.setState(VirusElement.DEAD, pos);
            board.setInfectionDuration(r, c, 0);
            board.setDeadDuration(r, c, 0);
          }
        }
      }
    }
  }
}
