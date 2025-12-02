package model.virus.infection;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class DeadCleanup implements DeadCleanupRule {

  @Override
  public void cleanDead(VirusBoard board) {
    int rows = board.rowCount();
    int cols = board.columnCount();

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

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
}
