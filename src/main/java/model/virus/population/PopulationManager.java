package model.virus.population;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class PopulationManager {

  private VirusBoard board;

  private final PopulationMovementStrategy movementStrategy;
  private final CollisionStrategy collisionStrategy;

  public PopulationManager(
    PopulationMovementStrategy movementStrategy,
    CollisionStrategy collisionStrategy
  ) {
    this.movementStrategy = movementStrategy;
    this.collisionStrategy = collisionStrategy;
  }

  public void bindBoard(VirusBoard board) {
    this.board = board;
  }

  public void update() {
    int rows = board.rowCount();
    int cols = board.columnCount();

    VirusElement[][] newGrid = new VirusElement[rows][cols];
    int[][] newInf = new int[rows][cols];
    int[][] newDead = new int[rows][cols];

    // init empty grid
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        newGrid[r][c] = VirusElement.EMPTY;
        newInf[r][c] = 0;
        newDead[r][c] = board.getDeadDuration(r, c);
      }
    }

    // movement
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        Position pos = new Position(r, c);
        VirusElement elem = board.getState(pos);

        if (elem == VirusElement.PERSON || elem == VirusElement.INFECTED) {

          Position next = movementStrategy.computeNextPosition(pos, rows, cols);

          VirusElement occupant = newGrid[next.row()][next.column()];
          VirusElement result = collisionStrategy.resolve(occupant, elem);

          newGrid[next.row()][next.column()] = result;

          newInf[next.row()][next.column()] =
            board.getInfectionDuration(r, c);
        }
      }
    }

    // apply new state
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board.setState(newGrid[r][c], new Position(r, c));
        board.setInfectionDuration(r, c, newInf[r][c]);
        board.setDeadDuration(r, c, newDead[r][c]);
      }
    }
  }
}
