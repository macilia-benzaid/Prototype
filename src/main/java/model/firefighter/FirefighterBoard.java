package model.firefighter;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FirefighterBoard implements Board<List<ModelElement>> {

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

  private int step = 0;

  private final TerrainManager terrainManager;
  private final ElementFactory elementFactory;
  private final FireManager fireManager;
  private final FireFighterManager firefighterManager;
  private final SimulationEngine simulationEngine;
  private final BoardInitializer initializer;

  private final TargetStrategy targetStrategy = new TargetStrategy();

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

    positions = new Position[rowCount][columnCount];
    initPositions();
    initNeighbors();

    // Initialisation des gestionnaires
    terrainManager = new TerrainManager(rowCount, columnCount, positions);
    elementFactory = new ElementFactory(targetStrategy, terrainManager);

    fireManager = new FireManager(fires, neighbors);
    firefighterManager = new FireFighterManager(firefighters, neighbors);

    fireManager.setTerrainManager(terrainManager);
    firefighterManager.setTerrainManager(terrainManager);

    // Initialisation du moteur de simulation
    simulationEngine = new SimulationEngine(
      fireManager,
      firefighterManager,
      motorizedFirefighters,
      clouds,
      neighbors
    );

    initializeElements();
  }

  // INITIALISATION DES POSITIONS
  private void initPositions() {
    for (int r = 0; r < rowCount; r++) {
      for (int c = 0; c < columnCount; c++) {
        positions[r][c] = new Position(r, c);
      }
    }
  }
  // INITIALISATION DES VOISINS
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


  // CRÉATION DES ENTITÉS
  public void initializeElements() {
    // Réinitialisation des listes d'acteurs
    fires.clear();
    firefighters.clear();
    motorizedFirefighters.clear();
    clouds.clear();

    // Initialisation des entités (feu, pompier, etc.)
    initializer.initEntities(
      this,
      elementFactory,
      initialFireCount,
      initialFirefighterCount,
      initialMotorizedCount,
      initialCloudCount
    );
  }

  // REQUÊTES DU TABLEAU
  @Override
  public List<ModelElement> getState(Position p) {
    List<ModelElement> result = new ArrayList<>();

    // Ajout des éléments présents à la position spécifiée
    for (Fire f : fires) if (f.getPosition().equals(p)) result.add(ModelElement.FIRE);
    for (FireFighter ff : firefighters) if (ff.getPosition().equals(p)) result.add(ModelElement.FIREFIGHTER);
    for (MotorizedFireFighter mf : motorizedFirefighters) if (mf.getPosition().equals(p)) result.add(ModelElement.MOTORIZEDFIREFIGHTER);
    for (Cloud c : clouds) if (c.getPosition().equals(p)) result.add(ModelElement.CLOUD);

    return result; // Retourne les éléments présents à cette position
  }

  @Override public int rowCount() { return rowCount; }
  @Override public int columnCount() { return columnCount; }
  @Override public int stepNumber() { return step; }

  // ÉTAPE DE SIMULATION
  @Override
  public List<Position> updateToNextGeneration() {
    step++;
    return simulationEngine.updateStep(step);
  }
  // RÉINITIALISATION
  @Override
  public void reset() {
    step = 0;
    initializeElements();
  }

  // DÉFINITION DE L'ÉTAT D'UNE POSITION
  @Override
  public void setState(List<ModelElement> state, Position pos) {

    // Suppression des éléments existants à la position donnée
    fires.removeIf(f -> f.getPosition().equals(pos));
    firefighters.removeIf(f -> f.getPosition().equals(pos));
    motorizedFirefighters.removeIf(f -> f.getPosition().equals(pos));
    clouds.removeIf(c -> c.getPosition().equals(pos));

    // Création des nouveaux éléments à la position
    for (ModelElement element : state) {
      Actor actor = element.create(elementFactory, pos);

      // Ajout des acteurs créés dans les listes correspondantes
      if (actor instanceof Fire f) fires.add(f);
      else if (actor instanceof FireFighter ff) firefighters.add(ff);
      else if (actor instanceof MotorizedFireFighter mf) motorizedFirefighters.add(mf);
      else if (actor instanceof Cloud c) clouds.add(c);
    }
  }

  // GESTION DU TERRAIN
  public TerrainType getTerrain(Position p) {
    return terrainManager.getTerrainAt(p);
  }
}
