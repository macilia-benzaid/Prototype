package model.firefighter;

import util.Position;
import util.TargetStrategy;
import java.util.*;

public class MotorizedFireFighter extends FireFighter {

  public MotorizedFireFighter(TargetStrategy targetStrategy, Position position) {
    super(targetStrategy, position);
  }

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

  @Override
  public ModelElement getType() {
    return ModelElement.MOTORIZEDFIREFIGHTER;
  }

  @Override
  public void setTerrainManager(TerrainManager terrainManager) {
    super.setTerrainManager(terrainManager);
  }
}
