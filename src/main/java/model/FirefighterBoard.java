package model;

import util.Position;
import util.TargetStrategy;
import view.ViewElement;

import java.util.*;
import java.util.stream.Collectors;

public class FirefighterBoard implements Board<List<ModelElement>> {

  private final int columnCount;
  private final int rowCount;
  private final int initialFireCount;
  private final int initialFirefighterCount;

  private final Map<Position, List<Position>> neighbors = new HashMap<>();
  private final Position[][] positions;

  private TerrainType[][] terrain;

  private List<Fire> fires;
  private List<FireFighter> firefighters;
  private List<MotorizedFireFighter> motorizedFirefighters;
  private List<Cloud> clouds;

  private final TargetStrategy targetStrategy = new TargetStrategy();
  private FireManager fireManager;
  private FireFighterManager firefighterManager;

  private TerrainManager terrainManager;

  private ElementFactory elementFactory;
  private SimulationEngine simulationEngine;

  private int step = 0;
  private final Random random = new Random();

  private final int initialCloudCount = 3;
  private final int initialMotorizedCount = 2;
  private final int initialMountainCount;
  private final int initialRoadCount;
  private final int initialRockCount;

  public FirefighterBoard(int columnCount, int rowCount, int initialFireCount, int initialFirefighterCount, int initialMountainCount, int initialRoadCount, int initialRockCount) {

    this.columnCount = columnCount;
    this.rowCount = rowCount;
    this.initialFireCount = initialFireCount;
    this.initialFirefighterCount = initialFirefighterCount;
    this.initialMountainCount = initialMountainCount;
    this.initialRoadCount = initialRoadCount;
    this.initialRockCount = initialRockCount;

      positions = new Position[rowCount][columnCount];
    initPositions();
    initNeighbors();

    // création du terrain manager
    terrainManager = new TerrainManager(rowCount, columnCount, positions);

      // factory temporaire (terrain ajouté plus tard)
    this.elementFactory = new ElementFactory(targetStrategy, null);

    initializeElements();
  }

  // -----------------------------------------------------
  // TERRAIN MANAGER
  // -----------------------------------------------------
  public void setTerrainManager(TerrainManager tm) {
    this.terrainManager = tm;
    this.elementFactory = new ElementFactory(targetStrategy, tm);
  }

  // -----------------------------------------------------
  // INITIALISATION
  // -----------------------------------------------------

  private void initPositions() {
    for (int r = 0; r < rowCount; r++)
      for (int c = 0; c < columnCount; c++)
        positions[r][c] = new Position(r, c);
  }

  private void initNeighbors() {
    for (int r = 0; r < rowCount; r++) {
      for (int c = 0; c < columnCount; c++) {
        List<Position> list = new ArrayList<>();
        if (r > 0) list.add(positions[r - 1][c]);
        if (c > 0) list.add(positions[r][c - 1]);
        if (r < rowCount - 1) list.add(positions[r + 1][c]);
        if (c < columnCount - 1) list.add(positions[r][c + 1]);
        neighbors.put(positions[r][c], list);
      }
    }
  }

  private Position randomPosition() {
    return new Position(random.nextInt(rowCount), random.nextInt(columnCount));
  }

  public void initializeElements() {

    fires = new ArrayList<>();
    firefighters = new ArrayList<>();
    motorizedFirefighters = new ArrayList<>();
    clouds = new ArrayList<>();

    // FEUX
    for (int i = 0; i < initialFireCount; i++)
      fires.add(elementFactory.createFire(randomPosition()));

    // POMPIERS
    for (int i = 0; i < initialFirefighterCount; i++)
      firefighters.add(elementFactory.createFireFighter(randomPosition()));

    // MOTORISÉS
    for (int i = 0; i < initialMotorizedCount; i++)
      motorizedFirefighters.add(elementFactory.createMotorizedFireFighter(randomPosition()));

    // NUAGES
    for (int i = 0; i < initialCloudCount; i++)
      clouds.add(elementFactory.createCloud(randomPosition()));

    fireManager = new FireManager(fires, neighbors);
    firefighterManager = new FireFighterManager(firefighters, neighbors);

    // on doit relié fireManager a terrainManager pour que les contraintes marchent
    fireManager.setTerrainManager(terrainManager);
    // on doit relié firefightermanager a terrainManager pour que les contraintes marchent
      firefighterManager.setTerrainManager(terrainManager);

    // et aussi dans chaque feu
      for (Fire f : fires)
          f.setTerrainManager(terrainManager);

      // et aussi dans chaque firefighter
      for(FireFighter ff : firefighters)
          ff.setTerrainManager(terrainManager);

      for(MotorizedFireFighter ffM : motorizedFirefighters)
          ffM.setTerrainManager(terrainManager);

    simulationEngine = new SimulationEngine(
      fireManager,
      firefighterManager,
      motorizedFirefighters,
      clouds,
      neighbors
    );
  }

    public TerrainType getTerrain(Position p) {
        return terrainManager.getTerrainAt(p);
    }

    // -----------------------------------------------------
  // GETTERS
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
  // SIMULATION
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
  // SETSTATE
  // -----------------------------------------------------

  @Override
  public void setState(List<ModelElement> state, Position pos) {

    fires.removeIf(f -> f.getPosition().equals(pos));
    firefighters.removeIf(f -> f.getPosition().equals(pos));
    motorizedFirefighters.removeIf(f -> f.getPosition().equals(pos));
    clouds.removeIf(c -> c.getPosition().equals(pos));

    for (ModelElement e : state) {
      switch (e) {
        case FIRE -> fires.add(elementFactory.createFire(pos));
        case FIREFIGHTER -> firefighters.add(elementFactory.createFireFighter(pos));
        case MOTORIZEDFIREFIGHTER -> motorizedFirefighters.add(elementFactory.createMotorizedFireFighter(pos));
        case CLOUD -> clouds.add(elementFactory.createCloud(pos));
      }
    }
  }
}
