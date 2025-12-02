package model.firefighter;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FirefighterBoard implements Board<List<ModelElement>> {

  // -----------------------------------------------------
  // FIELDS — PURE DATA, NO LOGIC
  // -----------------------------------------------------

  private final int columnCount;
  private final int rowCount;

  private final int initialFireCount;
  private final int initialFirefighterCount;
  private final int initialMotorizedCount = 2;
  private final int initialCloudCount = 3;

  private final int initialMountainCount;
  private final int initialRoadCount;
  private final int initialRockCount;

  private final Map<Position, List<Position>> neighbors = new HashMap<>();
  private final Position[][] positions;

  protected final List<Fire> fires = new ArrayList<>();
  protected final List<FireFighter> firefighters = new ArrayList<>();
  protected final List<MotorizedFireFighter> motorizedFirefighters = new ArrayList<>();
  protected final List<Cloud> clouds = new ArrayList<>();

  private final Random random = new Random();
  private int step = 0;

  // -----------------------------------------------------
  // DEPENDENCIES — CLEAN DIP
  // -----------------------------------------------------

  private final TerrainManager terrainManager;
  private final ElementFactory elementFactory;
  private final FireManager fireManager;
  private final FireFighterManager firefighterManager;
  private final SimulationEngine simulationEngine;
  private final BoardInitializer initializer;

  private final TargetStrategy targetStrategy = new TargetStrategy();


  // -----------------------------------------------------
  // CONSTRUCTOR — PURE WIRING, NO HEAVY LOGIC
  // -----------------------------------------------------

  public FirefighterBoard(int columnCount,
    int rowCount,
    int initialFireCount,
    int initialFirefighterCount,
    int initialMountainCount,
    int initialRoadCount,
    int initialRockCount,
    BoardInitializer initializer) {

    this.columnCount = columnCount;
    this.rowCount = rowCount;

    this.initialFireCount = initialFireCount;
    this.initialFirefighterCount = initialFirefighterCount;
    this.initialMountainCount = initialMountainCount;
    this.initialRoadCount = initialRoadCount;
    this.initialRockCount = initialRockCount;

    this.initializer = initializer;

    // geometry
    positions = new Position[rowCount][columnCount];
    initPositions();
    initNeighbors();

    // terrain
    terrainManager = new TerrainManager(rowCount, columnCount, positions);

    // factories + managers
    elementFactory = new ElementFactory(targetStrategy, terrainManager);

    fireManager = new FireManager(fires, neighbors);
    firefighterManager = new FireFighterManager(firefighters, neighbors);

    fireManager.setTerrainManager(terrainManager);
    firefighterManager.setTerrainManager(terrainManager);

    // engine
    simulationEngine = new SimulationEngine(
      fireManager,
      firefighterManager,
      motorizedFirefighters,
      clouds,
      neighbors
    );

    initializeElements();
  }


  // -----------------------------------------------------
  // INITIALIZATION
  // -----------------------------------------------------

  private void initPositions() {
    for (int r = 0; r < rowCount; r++)
      for (int c = 0; c < columnCount; c++)
        positions[r][c] = new Position(r, c);
  }

  private void initNeighbors() {
    for (int r = 0; r < rowCount; r++) {
      for (int c = 0; c < columnCount; c++) {

        Position p = positions[r][c];
        List<Position> list = new ArrayList<>();

        if (r > 0) list.add(positions[r - 1][c]);
        if (c > 0) list.add(positions[r][c - 1]);
        if (r < rowCount - 1) list.add(positions[r + 1][c]);
        if (c < columnCount - 1) list.add(positions[r][c + 1]);

        neighbors.put(p, list);
      }
    }
  }


  // -----------------------------------------------------
  // CREATE ENTITIES — Delegated to initializer
  // -----------------------------------------------------

  public void initializeElements() {

    fires.clear();
    firefighters.clear();
    motorizedFirefighters.clear();
    clouds.clear();

    initializer.initEntities(
      this,
      elementFactory,
      initialFireCount,
      initialFirefighterCount,
      initialMotorizedCount,
      initialCloudCount
    );
  }


  // -----------------------------------------------------
  // QUERIES
  // -----------------------------------------------------

  @Override
  public List<ModelElement> getState(Position p) {

    List<ModelElement> result = new ArrayList<>();

    for (Fire f : fires)
      if (f.getPosition().equals(p)) result.add(ModelElement.FIRE);

    for (FireFighter ff : firefighters)
      if (ff.getPosition().equals(p)) result.add(ModelElement.FIREFIGHTER);

    for (MotorizedFireFighter mf : motorizedFirefighters)
      if (mf.getPosition().equals(p)) result.add(ModelElement.MOTORIZEDFIREFIGHTER);

    for (Cloud c : clouds)
      if (c.getPosition().equals(p)) result.add(ModelElement.CLOUD);

    return result;
  }


  @Override public int rowCount() { return rowCount; }
  @Override public int columnCount() { return columnCount; }
  @Override public int stepNumber() { return step; }


  // -----------------------------------------------------
  // SIMULATION — Delegated to SimulationEngine
  // -----------------------------------------------------

  @Override
  public List<Position> updateToNextGeneration() {
    step++;
    return simulationEngine.updateStep(step);
  }


  // -----------------------------------------------------
  // RESET
  // -----------------------------------------------------

  @Override
  public void reset() {
    step = 0;
    initializeElements();
  }


  // -----------------------------------------------------
  // SET STATE — OCP-compliant, uses polymorphism
  // -----------------------------------------------------

  @Override
  public void setState(List<ModelElement> state, Position pos) {

    fires.removeIf(f -> f.getPosition().equals(pos));
    firefighters.removeIf(f -> f.getPosition().equals(pos));
    motorizedFirefighters.removeIf(f -> f.getPosition().equals(pos));
    clouds.removeIf(c -> c.getPosition().equals(pos));

    for (ModelElement e : state)
      e.spawn(elementFactory, pos, this);
  }


  // -----------------------------------------------------
  // TERRAIN
  // -----------------------------------------------------

  public TerrainType getTerrain(Position p) {
    return terrainManager.getTerrainAt(p);
  }
}
