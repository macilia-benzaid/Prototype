package model.virus;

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

  // Managers (déplacements, virus, docteurs)
  private final PopulationManager populationManager;
  private final VirusManager virusManager;
  private final DoctorManager doctorManager;

  public VirusBoard(int cols, int rows) {
    this.rows = rows;
    this.cols = cols;

    grid = new VirusElement[rows][cols];
    infectionDuration = new int[rows][cols];
    deadDuration = new int[rows][cols];

    populationManager = new PopulationManager(this);
    virusManager = new VirusManager(this);
    doctorManager = new DoctorManager(this);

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

    // Un tour = mouvement + propagation + docteurs
    populationManager.update();
    virusManager.update();
    doctorManager.update();

    // Pas besoin de renvoyer les cases modifiées
    return List.of();
  }

  @Override
  public void reset() {
    step = 0;

    // Remplir la grille : 70% PERSON, 30% EMPTY
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        grid[r][c] = (Math.random() < 0.7)
                     ? VirusElement.PERSON
                     : VirusElement.EMPTY;

        infectionDuration[r][c] = 0;
        deadDuration[r][c] = 0;
      }
    }

    // 3 infectés à des positions aléatoires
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


  // Accès aux durées d’infection / mort (utilisé par les managers)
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

  // Snapshot pour la grille (état complet + docteurs visibles)
  public VirusElement[][] getSnapshot() {
    VirusElement[][] snap = new VirusElement[rows][cols];

    // Copier l’état du plateau
    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        snap[r][c] = grid[r][c];

    // Ajouter les docteurs (ils apparaissent en bleu)
    for (Doctor d : doctorManager.getDoctors()) {
      Position p = d.getPosition();
      if (inBounds(p.row(), p.column())) {
        snap[p.row()][p.column()] = VirusElement.DOCTOR;
      }
    }

    return snap;
  }

  // Utilitaire : vérifie les limites de la grille
  private boolean inBounds(int r, int c) {
    return r >= 0 && r < rows && c >= 0 && c < cols;
  }
}
