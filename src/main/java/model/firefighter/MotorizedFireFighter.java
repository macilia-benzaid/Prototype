package model.firefighter;

import util.Position;
import util.TargetStrategy;
import java.util.*;

/**
 * Pompier motorisé : se déplace deux fois par tour.
 * Même comportement qu'un pompier classique mais répété 2 fois.
 */
public class MotorizedFireFighter extends FireFighter {

  public MotorizedFireFighter(TargetStrategy targetStrategy, Position position) {
    super(targetStrategy, position);
  }

  @Override
  public ModelElement getType() {
    return ModelElement.MOTORIZEDFIREFIGHTER;
  }

  /**
   * Double déplacement -> double efficacité.
   */
  @Override
  public List<Position> update(Set<Position> firePositions,
    Map<Position, List<Position>> neighbors,
    int step) {

    List<Position> modified = new ArrayList<>();

    // 1er déplacement
    modified.addAll(super.update(firePositions, neighbors, step));

    // 2ème déplacement
    modified.addAll(super.update(firePositions, neighbors, step));

    return modified;
  }
}
