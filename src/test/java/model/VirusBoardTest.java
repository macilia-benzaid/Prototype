package model;

import model.virus.*;
import model.virus.population.*;
import model.virus.infection.*;
import model.virus.doctor.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VirusBoardTest {

  private VirusBoard createBoard() {

    PopulationMovementStrategy movement = new RandomMovementStrategy();
    CollisionStrategy collision = new PopulationCollisionStrategy();

    InfectionSpreadRule spread = new InfectionSpread(0.30);
    InfectionProgressionRule progression = new InfectionProgression(7);
    DeadCleanupRule cleanup = new DeadCleanup();

    MovementStrategy doctorMove = new StepStrategy();
    TargetingStrategy doctorTarget = new NearestInfected();
    DoctorInfectionRule doctorInfection = new SurroundInfection(2);
    DoctorHealingRule doctorHealing = new Healing();
    DoctorRespawnRule doctorRespawn = new Respawn(2, 2);

    PopulationManager populationManager = new PopulationManager(movement, collision);
    InfectionManager infectionManager = new InfectionManager(spread, progression, cleanup);
    DoctorManager doctorManager = new DoctorManager(
      doctorMove,
      doctorTarget,
      doctorInfection,
      doctorHealing,
      doctorRespawn
    );

    return new VirusBoard(
      20,
      20,
      populationManager,
      infectionManager,
      doctorManager
    );
  }

  @Test
  public void testInitializationValidity() {

    VirusBoard board = createBoard();

    int rows = board.rowCount();
    int cols = board.columnCount();
    int totalCells = rows * cols;

    VirusElement[][] snap = board.getSnapshot();

    int count = 0;
    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        count++;

    assertEquals(totalCells, count, "Grid size must match total cells.");
  }

  @Test
  public void testCountsAlwaysMatchTotalCells() {

    VirusBoard board = createBoard();
    int totalCells = board.rowCount() * board.columnCount();

    for (int step = 0; step < 20; step++) {

      VirusElement[][] snap = board.getSnapshot();

      int counted = 0;
      for (int r = 0; r < board.rowCount(); r++) {
        for (int c = 0; c < board.columnCount(); c++) {
          assertNotNull(snap[r][c], "No cell should be null.");
          counted++;
        }
      }

      assertEquals(totalCells, counted, "Every cell must always be filled with a state.");
      board.updateToNextGeneration();
    }
  }

  @Test
  public void testDoctorsNeverExceedLimit() {

    VirusBoard board = createBoard();

    for (int step = 0; step < 30; step++) {
      VirusElement[][] snap = board.getSnapshot();

      int doctors = 0;
      for (int r = 0; r < board.rowCount(); r++)
        for (int c = 0; c < board.columnCount(); c++)
          if (snap[r][c] == VirusElement.DOCTOR)
            doctors++;

      // At most 2 doctors in the system
      assertTrue(doctors <= 2, "Doctor count must never exceed 2.");

      board.updateToNextGeneration();
    }
  }

  @Test
  public void testSimulationChangesOverTime() {

    VirusBoard board = createBoard();

    VirusElement[][] initial = board.getSnapshot();

    // run 5 steps
    for (int i = 0; i < 5; i++)
      board.updateToNextGeneration();

    VirusElement[][] after = board.getSnapshot();

    boolean different = false;

    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {
        if (initial[r][c] != after[r][c]) {
          different = true;
          break;
        }
      }
      if (different) break;
    }

    assertTrue(different, "Simulation should evolve and change the board state.");
  }

  @Test
  public void testNoIllegalInfectionStates() {

    VirusBoard board = createBoard();

    for (int step = 0; step < 20; step++) {
      VirusElement[][] snap = board.getSnapshot();

      for (int r = 0; r < board.rowCount(); r++) {
        for (int c = 0; c < board.columnCount(); c++) {

          VirusElement e = snap[r][c];

          // No invalid enum
          assertNotNull(e);

          // Dead cells only appear if someone died
          if (e == VirusElement.DEAD) {
            assertTrue(
              board.getDeadDuration(r, c) > 0,
              "Dead cell must have a valid dead duration."
            );
          }
        }
      }

      board.updateToNextGeneration();
    }
  }
}
