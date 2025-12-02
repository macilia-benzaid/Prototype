package model.firefighter;

import util.Position;
import java.util.*;

/**
 * Gère les types de terrains de la grille :
 * - NORMAL
 * - MOUNTAIN
 * - ROAD
 * - ROCK
 *
 * Contrôle également les règles :
 * - qui peut entrer où
 * - où le feu peut se propager
 */
public class TerrainManager {

  private final int rows;
  private final int cols;
  private final Position[][] positions;

  private final Map<Position, TerrainType> terrainMap = new HashMap<>();

  // je vais controller le nombre de montagnes, rocailles et routes
  int mountainCount = 20;
  int roadCount = 2;
  int rockCount = 2;

  private final Random rand = new Random();

  public TerrainManager(int rows, int cols, Position[][] positions) {
    this.rows = rows;
    this.cols = cols;
    this.positions = positions;
    generateRandomTerrain(mountainCount, roadCount, rockCount);
  }

  /** Génère un terrain aléatoire */
  private void generateRandomTerrain(int mountainCount, int roadCount, int rockCount) {

    List<Position> allPositions = new ArrayList<>();

    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        allPositions.add(positions[r][c]);

    Collections.shuffle(allPositions);

    for (int i = 0; i < mountainCount; i++)
      terrainMap.put(allPositions.get(i), TerrainType.MOUNTAIN);
    for (int i = 0; i < roadCount; i++)
      terrainMap.put(allPositions.get(mountainCount + i), TerrainType.ROAD);
    for (int i = 0; i < rockCount; i++)
      terrainMap.put(allPositions.get(mountainCount + roadCount + i), TerrainType.ROCK);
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
