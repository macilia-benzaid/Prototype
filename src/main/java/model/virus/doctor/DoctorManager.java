package model.virus.doctor;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

import java.util.ArrayList;
import java.util.List;

public class DoctorManager {

  private VirusBoard board;

  private final MovementStrategy movementStrategy;
  private final TargetingStrategy targetingStrategy;
  private final DoctorInfectionRule infectionRule;
  private final DoctorHealingRule healingRule;
  private final DoctorRespawnRule respawnRule;

  private final List<Doctor> doctors = new ArrayList<>();
  private int cooldown = 0;

  // Constructeur qui initialise les stratégies et règles
  public DoctorManager(
    MovementStrategy movementStrategy,
    TargetingStrategy targetingStrategy,
    DoctorInfectionRule infectionRule,
    DoctorHealingRule healingRule,
    DoctorRespawnRule respawnRule
  ) {
    this.movementStrategy = movementStrategy;
    this.targetingStrategy = targetingStrategy;
    this.infectionRule = infectionRule;
    this.healingRule = healingRule;
    this.respawnRule = respawnRule;
  }

  // Associe le tableau du virus au gestionnaire de médecins
  public void bindBoard(VirusBoard board) {
    this.board = board;
    doctors.add(new Doctor(new Position(board.rowCount() - 2, 2)));
    doctors.add(new Doctor(new Position(2, board.columnCount() - 2)));
  }

  // Récupère la liste des médecins
  public List<Doctor> getDoctors() {
    return doctors;
  }

  // Met à jour l'état des médecins
  public void update() {
    handleInfections();
    moveDoctors();
    handleHealing();
    handleRespawn();
  }

  // Gère les infections des médecins
  private void handleInfections() {
    List<Doctor> toRemove = new ArrayList<>();
    for (Doctor d : doctors) {
      if (infectionRule.shouldInfect(d, board)) {

        Position p = d.getPosition();
        board.setState(VirusElement.INFECTED, p);
        board.setInfectionDuration(p.row(), p.column(), 0);

        toRemove.add(d);
      }
    }
    if (!toRemove.isEmpty()) {
      cooldown += respawnRule.respawnDelay();
    }
    doctors.removeAll(toRemove);
  }

  // Déplace les médecins en fonction de la stratégie de mouvement
  private void moveDoctors() {
    for (Doctor d : doctors) {

      Position target = targetingStrategy.findTarget(d.getPosition(), board);

      Position next = movementStrategy.computeNextPosition(
        d.getPosition(),
        target,
        board.rowCount(),
        board.columnCount()
      );

      d.setPosition(next);
    }
  }

  // Gère la guérison des personnes à la position des médecins
  private void handleHealing() {
    for (Doctor d : doctors) {

      Position p = d.getPosition();

      if (healingRule.shouldHeal(p, board)) {
        board.setState(VirusElement.PERSON, p);
        board.setInfectionDuration(p.row(), p.column(), 0);
      }
    }
  }

  // Gère le réapparition des médecins après le délai de refroidissement
  private void handleRespawn() {
    if (cooldown > 0) {
      cooldown--;
      return;
    }
    if (respawnRule.canRespawn(cooldown, doctors.size())) {
      doctors.add(new Doctor(respawnRule.respawnPosition(board)));
    }
  }
}
