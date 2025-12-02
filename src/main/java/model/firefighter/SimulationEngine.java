package model.firefighter;

import util.Position;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Orchestration générale de la simulation.
 *
 * Rôles :
 * - mise à jour des pompiers normaux et motorisés
 * - déplacement des nuages
 * - suppression des feux éteints
 * - propagation du feu
 *
 */
public class SimulationEngine {

  private final FireManager fireManager;
  private final FireFighterManager firefighterManager;
  private List<MotorizedFireFighter> motorizedFirefighters;
  private List<Cloud> clouds;
  private final Map<Position, List<Position>> neighbors;

  public SimulationEngine(
    FireManager fireManager,
    FireFighterManager firefighterManager,
    List<MotorizedFireFighter> motorizedFirefighters,
    List<Cloud> clouds,
    Map<Position, List<Position>> neighbors
  ) {
    this.fireManager = fireManager;
    this.firefighterManager = firefighterManager;
    this.motorizedFirefighters = motorizedFirefighters != null ? motorizedFirefighters : new ArrayList<>();
    this.clouds = clouds != null ? clouds : new ArrayList<>();
    this.neighbors = neighbors;
  }

  /** Injection propre de la liste des pompiers motorisés */
  public void setMotorized(List<MotorizedFireFighter> motorized) {
    this.motorizedFirefighters = motorized;
  }

  /** Injection propre de la liste des nuages */
  public void setClouds(List<Cloud> clouds) {
    this.clouds = clouds;
  }

  /**
   * Exécute un tour complet :
   * 1. pompiers normaux
   * 2. pompiers motorisés
   * 3. nuages
   * 4. suppression des feux éteints
   * 5. propagation du feu
   */
  public List<Position> updateStep(int step) {

    List<Position> modified = new ArrayList<>();

    // positions actuelles des feux
    Set<Position> firePositions = fireManager.getFires().stream()
                                             .map(Fire::getPosition)
                                             .collect(Collectors.toSet());

    // 1. Pompiers normaux
    modified.addAll(firefighterManager.update(step,firePositions));

    // 2. Motorisés
    for (MotorizedFireFighter m : motorizedFirefighters)
      modified.addAll(m.update(firePositions, neighbors, step));

    // 3. Nuages
    for (Cloud c : clouds)
      modified.addAll(c.update(firePositions, neighbors, step));

    // 4. Suppression des feux éteints
    fireManager.removeExtinguishedFires(firePositions);

    // 5. Propagation du feu
    modified.addAll(fireManager.update(step));

    return modified;
  }
}
