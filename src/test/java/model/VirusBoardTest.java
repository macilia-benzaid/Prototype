package model;

import model.virus.*;
import org.junit.jupiter.api.Test;

public class VirusBoardTest {

  @Test
  public void testPopulationStability() {

    VirusBoard board = new VirusBoard(20, 20);

    System.out.println("=== INITIAL STATE ===");
    printCounts(board);

    // Run 30 steps to see how population changes
    for (int step = 1; step <= 30; step++) {
      board.updateToNextGeneration();
      System.out.println("\n--- Step " + step + " ---");
      printCounts(board);
    }
  }

  private void printCounts(VirusBoard board) {

    int rows = board.rowCount();
    int cols = board.columnCount();

    int persons = 0;
    int infected = 0;
    int dead = 0;
    int empty = 0;
    int doctors = 0;

    VirusElement[][] snap = board.getSnapshot();

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        VirusElement e = snap[r][c];

        switch (e) {
          case PERSON -> persons++;
          case INFECTED -> infected++;
          case DEAD -> dead++;
          case EMPTY -> empty++;
          case DOCTOR -> doctors++;
        }
      }
    }

    int totalLiving = persons + infected + doctors;
    int totalCells = rows * cols;

    System.out.println("Persons = " + persons);
    System.out.println("Infected = " + infected);
    System.out.println("Doctors = " + doctors);
    System.out.println("Dead = " + dead);
    System.out.println("Empty = " + empty);
    System.out.println(">>> Total living (P + I + Dr) = " + totalLiving);
    System.out.println(">>> Total cells = " + totalCells);
  }
}
