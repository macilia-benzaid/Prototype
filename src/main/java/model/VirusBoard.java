package model;

import util.Position;
import java.util.ArrayList;
import java.util.List;

public class VirusBoard implements Board<VirusElement> {

  private final int rows;
  private final int cols;
  private int step = 0;

  private final VirusElement[][] grid;
  private final List<Virus> viruses = new ArrayList<>();
  private final VirusManager manager;

  public VirusBoard(int cols, int rows) {
    this.cols = cols;
    this.rows = rows;

    grid = new VirusElement[rows][cols];
    reset();

    manager = new VirusManager(viruses);
  }

  @Override
  public VirusElement getState(Position position) {
    return grid[position.row()][position.column()];
  }

  @Override
  public void setState(VirusElement state, Position position) {
    grid[position.row()][position.column()] = state;
  }

  @Override
  public int rowCount() {
    return rows;
  }

  @Override
  public int columnCount() {
    return cols;
  }

  @Override
  public List<Position> updateToNextGeneration() {
    step++;
    return manager.update();
  }

  @Override
  public void reset() {
    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        grid[r][c] = VirusElement.EMPTY;
  }

  @Override
  public int stepNumber() {
    return step;
  }

  public VirusElement[][] getGridSnapshot() {
    return grid;
  }

  // SIMPLE
  public void spreadVirusOneStep() {

    List<Position> newInfections = new ArrayList<>();

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        if (grid[r][c] == VirusElement.VIRUS) {
          if (r > 0)
            newInfections.add(new Position(r - 1, c));

          if (r < rows - 1)
            newInfections.add(new Position(r + 1, c));

          if (c > 0)
            newInfections.add(new Position(r, c - 1));

          if (c < cols - 1)
            newInfections.add(new Position(r, c + 1));
        }
      }
    }
    for (Position p : newInfections) {
      grid[p.row()][p.column()] = VirusElement.VIRUS;
    }
  }
}
