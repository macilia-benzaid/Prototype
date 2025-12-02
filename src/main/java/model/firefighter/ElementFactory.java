package model.firefighter;

import util.Position;
import util.TargetStrategy;

/**
 * Fabrique d’éléments :
 * - feu
 * - pompier
 * - pompier motorisé
 * - nuage
 */
public class ElementFactory {

  private final TargetStrategy targetStrategy;
  private final TerrainManager terrainManager;

  public ElementFactory(TargetStrategy targetStrategy, TerrainManager terrainManager) {
    this.targetStrategy = targetStrategy;
    this.terrainManager = terrainManager;
  }

  /** Crée un feu avec injection terrain */
  public Fire createFire(Position pos) {
    Fire f = new Fire(pos);
    if (terrainManager != null)
      f.setTerrainManager(terrainManager);
    return f;
  }

  /** Crée un pompier normal */
  public FireFighter createFireFighter(Position pos) {
    FireFighter ff = new FireFighter(targetStrategy, pos);
    if (terrainManager != null)
      ff.setTerrainManager(terrainManager);
    return ff;
  }

  /** Crée un pompier motorisé */
  public MotorizedFireFighter createMotorizedFireFighter(Position pos) {
    MotorizedFireFighter mf = new MotorizedFireFighter(targetStrategy, pos);
    if (terrainManager != null)
      mf.setTerrainManager(terrainManager);
    return mf;
  }

  /** Crée un nuage */
  public Cloud createCloud(Position pos) {
    return new Cloud(pos);
  }
}
