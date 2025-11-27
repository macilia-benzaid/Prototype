package model;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class MotorizedFireFighter extends FireFighter {

  public MotorizedFireFighter(TargetStrategy targetStrategy, Position position) {
    super(targetStrategy, position);
  }

  /**
   * A motorized firefighter moves like a normal firefighter,
   * but performs TWO moves (and extinguishes twice) per turn.
   */
  @Override
  public List<Position> update(Set<Position> firePositions,
    Map<Position, List<Position>> neighbors,
    int step) {

    List<Position> modified = new ArrayList<>();

    // First move & extinguish (normal behavior)
    modified.addAll(
      super.update(firePositions, neighbors, step)
    );

    // Second move & extinguish (again normal behavior)
    modified.addAll(
      super.update(firePositions, neighbors, step)
    );

    return modified;
  }

  @Override
  public ModelElement getType() {
    return ModelElement.MOTORIZED_FIREFIGHTER;
  }
}
