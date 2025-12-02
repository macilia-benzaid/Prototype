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

  public void bindBoard(VirusBoard board) {
    this.board = board;

    // initial doctor placement (needs board dimensions)
    doctors.add(new Doctor(new Position(board.rowCount() - 2, 2)));
    doctors.add(new Doctor(new Position(2, board.columnCount() - 2)));
  }

  public List<Doctor> getDoctors() {
    return doctors;
  }

  public void update() {
    handleInfections();
    moveDoctors();
    handleHealing();
    handleRespawn();
  }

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

  private void handleHealing() {
    for (Doctor d : doctors) {

      Position p = d.getPosition();

      if (healingRule.shouldHeal(p, board)) {
        board.setState(VirusElement.PERSON, p);
        board.setInfectionDuration(p.row(), p.column(), 0);
      }
    }
  }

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
