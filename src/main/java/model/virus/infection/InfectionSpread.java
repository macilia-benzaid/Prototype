package model.virus.infection;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class InfectionSpread implements InfectionSpreadRule {

  private final double probability;
  private final Random random = new Random();

  public InfectionSpread(double probability) {
    this.probability = probability;
  }

  @Override
  public void spread(VirusBoard board) {
    List<Position> toInfect = new ArrayList<>();

    int rows = board.rowCount();
    int cols = board.columnCount();

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          tryInfect(board, r - 1, c, toInfect);
          tryInfect(board, r + 1, c, toInfect);
          tryInfect(board, r, c - 1, toInfect);
          tryInfect(board, r, c + 1, toInfect);
        }
      }
    }

    for (Position p : toInfect) {
      board.setState(VirusElement.INFECTED, p);
      board.setInfectionDuration(p.row(), p.column(), 0);
    }
  }

  private void tryInfect(VirusBoard board, int r, int c, List<Position> list) {
    if (r < 0 || r >= board.rowCount() || c < 0 || c >= board.columnCount())
      return;

    Position pos = new Position(r, c);

    if (board.getState(pos) == VirusElement.PERSON && random.nextDouble() < probability) {
      list.add(pos);
    }
  }
}
