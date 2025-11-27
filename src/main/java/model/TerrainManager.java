package model;

import util.Position;
import java.util.*;

public class TerrainManager {

  private final int rows;
  private final int cols;
  private final Position[][] positions;
  private final Map<Position, TerrainType> terrainMap = new HashMap<>();

  private final Random rand = new Random();

  public TerrainManager(int rows, int cols, Position[][] positions) {
    this.rows = rows;
    this.cols = cols;
    this.positions = positions;
    generateRandomTerrain();
  }

  /** Génère un terrain aléatoire */
  private void generateRandomTerrain() {

    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {

        Position pos = positions[r][c];
        int roll = rand.nextInt(100);

        TerrainType type =
          (roll < 10) ? TerrainType.MOUNTAIN :
          (roll < 20) ? TerrainType.ROAD :
          (roll < 30) ? TerrainType.ROCK :
          TerrainType.NORMAL;

        terrainMap.put(pos, type);
      }
    }
  }

  /** Retourne le type de terrain à la position donnée */
  public TerrainType getTerrainAt(Position pos) {
    return terrainMap.getOrDefault(pos, TerrainType.NORMAL);
  }

  /** Le feu peut se propager ici ? */
  public boolean isFireAllowed(Position pos) {
    TerrainType t = getTerrainAt(pos);
    return t == TerrainType.NORMAL || t == TerrainType.ROCK;
  }

  /** Un pompier peut entrer ici ? */
  public boolean isFirefighterAllowed(Position pos) {
    return getTerrainAt(pos) != TerrainType.MOUNTAIN;
  }

  /** Les nuages peuvent entrer ici ? */
  public boolean isCloudAllowed(Position pos) {
    return getTerrainAt(pos) != TerrainType.MOUNTAIN;
  }

  /** Case rocaille → propagation lente */
  public boolean isRockCell(Position pos) {
    return getTerrainAt(pos) == TerrainType.ROCK;
  }
}
