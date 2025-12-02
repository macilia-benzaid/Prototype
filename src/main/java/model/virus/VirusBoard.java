package model.virus;

import model.virus.doctor.Doctor;
import model.virus.doctor.DoctorManager;
import model.virus.infection.InfectionManager;
import model.virus.population.PopulationManager;
import util.Position;
import model.firefighter.Board;

import java.util.List;

public class VirusBoard implements Board<VirusElement> {

  private final int rows; // Nombre de lignes dans le tableau
  private final int cols; // Nombre de colonnes dans le tableau

  // Grille des éléments du virus, durée d'infection et durée de mort
  private final VirusElement[][] grid;
  private final int[][] infectionDuration;
  private final int[][] deadDuration;

  private int step = 0; // Numéro de l'étape de la simulation

  // Gestionnaires pour la population, l'infection et les médecins
  private final PopulationManager populationManager;
  private final InfectionManager infectionManager;
  private final DoctorManager doctorManager;

  // Constructeur pour initialiser la grille et les gestionnaires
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

    // Lier le tableau à tous les gestionnaires
    populationManager.bindBoard(this);
    infectionManager.bindBoard(this);
    doctorManager.bindBoard(this);

    reset(); // Réinitialiser l'état du tableau
  }

  // Récupérer l'état d'une position spécifique sur le tableau
  @Override
  public VirusElement getState(Position pos) {
    return grid[pos.row()][pos.column()];
  }

  // Définir l'état d'une position spécifique sur le tableau
  @Override
  public void setState(VirusElement val, Position pos) {
    grid[pos.row()][pos.column()] = val;
  }

  // Retourne le nombre de lignes du tableau
  @Override
  public int rowCount() {
    return rows;
  }

  // Retourne le nombre de colonnes du tableau
  @Override
  public int columnCount() {
    return cols;
  }

  // Met à jour l'état du tableau pour la prochaine génération
  @Override
  public List<Position> updateToNextGeneration() {
    step++;

    // Mettre à jour la population, l'infection et les médecins
    populationManager.update();
    infectionManager.update();
    doctorManager.update();

    return List.of(); // Retourne une liste vide après la mise à jour
  }

  // Réinitialiser l'état du tableau (réinitialise les cellules)
  @Override
  public void reset() {
    step = 0; // Réinitialise le numéro de l'étape

    // Remplir la grille avec des personnes ou des cellules vides
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        grid[r][c] = (Math.random() < 0.7)
                     ? VirusElement.PERSON // 70% de chance d'avoir une personne
                     : VirusElement.EMPTY; // Sinon, cellule vide
        infectionDuration[r][c] = 0; // Durée d'infection initiale à 0
        deadDuration[r][c] = 0; // Durée de mort initiale à 0
      }
    }

    // Initialiser 3 positions infectées aléatoires
    for (int i = 0; i < 3; i++) {
      int r = (int) (Math.random() * rows);
      int c = (int) (Math.random() * cols);

      grid[r][c] = VirusElement.INFECTED; // Marquer comme infecté
      infectionDuration[r][c] = 0; // Durée d'infection à 0
    }
  }

  // Retourne le numéro de l'étape actuelle
  @Override
  public int stepNumber() {
    return step;
  }

  // Récupère la durée d'infection à une position spécifique
  public int getInfectionDuration(int r, int c) {
    return infectionDuration[r][c];
  }

  // Définit la durée d'infection à une position spécifique
  public void setInfectionDuration(int r, int c, int val) {
    infectionDuration[r][c] = val;
  }

  // Récupère la durée de mort à une position spécifique
  public int getDeadDuration(int r, int c) {
    return deadDuration[r][c];
  }

  // Définit la durée de mort à une position spécifique
  public void setDeadDuration(int r, int c, int val) {
    deadDuration[r][c] = val;
  }

  // Récupère un instantané (snapshot) de l'état du tableau
  public VirusElement[][] getSnapshot() {
    VirusElement[][] snap = new VirusElement[rows][cols];

    // Copier l'état actuel de la grille dans un nouvel instantané
    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        snap[r][c] = grid[r][c];

    // Ajouter les médecins dans l'instantané
    for (Doctor d : doctorManager.getDoctors()) {
      Position p = d.getPosition();
      if (p.row() >= 0 && p.row() < rows && p.column() >= 0 && p.column() < cols) {
        snap[p.row()][p.column()] = VirusElement.DOCTOR;
      }
    }

    return snap; // Retourner l'instantané
  }
}
