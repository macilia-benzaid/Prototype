package model.firefighter;

import util.Position;
import java.util.*;
import java.util.stream.Collectors;

public class SimulationEngine {

  private final FireManager fireManager;
  private final FireFighterManager firefighterManager;
  private final List<MotorizedFireFighter> motorizedFirefighters;
  private final List<Cloud> clouds;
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
    this.motorizedFirefighters = motorizedFirefighters;
    this.clouds = clouds;
    this.neighbors = neighbors;
  }

  /** Exécute un tour complet */
  public List<Position> updateStep(int step) {

    List<Position> modified = new ArrayList<>();

    // positions actuelles des feux
    Set<Position> firePositions = fireManager.getFires().stream()
                                             .map(Fire::getPosition)
                                             .collect(Collectors.toSet());

    // 1. Pompiers normaux
    modified.addAll(firefighterManager.update(step, firePositions));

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
