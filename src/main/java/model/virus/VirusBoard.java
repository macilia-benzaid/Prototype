package model.virus;

import model.virus.doctor.Doctor;
import model.virus.doctor.DoctorManager;
import model.virus.infection.InfectionManager;
import model.virus.population.PopulationManager;
import util.Position;
import model.firefighter.Board;

import java.util.List;

public class VirusBoard implements Board<VirusElement> {

  private final int rows;
  private final int cols;

  private final VirusElement[][] grid;
  private final int[][] infectionDuration;
  private final int[][] deadDuration;

  private int step = 0;

  private final PopulationManager populationManager;
  private final InfectionManager infectionManager;
  private final DoctorManager doctorManager;

  public VirusBoard(
    int cols,
    int rows,
    PopulationManager populationManager,
    InfectionManager infectionManager,
    DoctorManager doctorManager
  ) {
    this.rows = rows;
    this.cols = cols;

    this.populationManager = populationManager;
    this.infectionManager = infectionManager;
    this.doctorManager = doctorManager;

    this.grid = new VirusElement[rows][cols];
    this.infectionDuration = new int[rows][cols];
    this.deadDuration = new int[rows][cols];

    // bind board to all managers
    populationManager.bindBoard(this);
    infectionManager.bindBoard(this);
    doctorManager.bindBoard(this);

    reset();
  }

  @Override
  public VirusElement getState(Position pos) {
    return grid[pos.row()][pos.column()];
  }

  @Override
  public void setState(VirusElement val, Position pos) {
    grid[pos.row()][pos.column()] = val;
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

    populationManager.update();
    infectionManager.update();
    doctorManager.update();

    return List.of();
  }

  @Override
  public void reset() {
    step = 0;

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        grid[r][c] = (Math.random() < 0.7)
                     ? VirusElement.PERSON
                     : VirusElement.EMPTY;
        infectionDuration[r][c] = 0;
        deadDuration[r][c] = 0;
      }
    }

    for (int i = 0; i < 3; i++) {
      int r = (int) (Math.random() * rows);
      int c = (int) (Math.random() * cols);

      grid[r][c] = VirusElement.INFECTED;
      infectionDuration[r][c] = 0;
    }
  }

  @Override
  public int stepNumber() {
    return step;
  }

  public int getInfectionDuration(int r, int c) {
    return infectionDuration[r][c];
  }

  public void setInfectionDuration(int r, int c, int val) {
    infectionDuration[r][c] = val;
  }

  public int getDeadDuration(int r, int c) {
    return deadDuration[r][c];
  }

  public void setDeadDuration(int r, int c, int val) {
    deadDuration[r][c] = val;
  }

  public VirusElement[][] getSnapshot() {
    VirusElement[][] snap = new VirusElement[rows][cols];

    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        snap[r][c] = grid[r][c];

    for (Doctor d : doctorManager.getDoctors()) {
      Position p = d.getPosition();
      if (p.row() >= 0 && p.row() < rows && p.column() >= 0 && p.column() < cols) {
        snap[p.row()][p.column()] = VirusElement.DOCTOR;
      }
    }

    return snap;
  }
}
