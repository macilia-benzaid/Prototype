package model;

import util.Position;
import util.TargetStrategy;
import java.util.*;
import java.util.stream.Collectors;


public class FirefighterBoard implements Board<List<ModelElement>> {
  private final int columnCount;
  private final int rowCount;
  private final int initialFireCount;
  private final int initialFirefighterCount;

  private Map<Position, List<Position>> neighbors = new HashMap();
  private final Position[][] positions;

  private List<Fire> fires;
  private List<FireFighter> firefighters;

  // ADDED : list of motorized firefighters
  private List<MotorizedFireFighter> motorizedFirefighters;

  // ADDED : list of clouds
  private List<Cloud> clouds;

  private final TargetStrategy targetStrategy = new TargetStrategy();

  private FireManager fireManager;
  private FireFighterManager firefighterManager;
    private int step = 0;
  private final Random randomGenerator = new Random();

  // ADDED : initial number of clouds
  private int initialCloudCount = 3;

  // ADDED : initial number of motorized firefighters
  private int initialMotorizedCount = 2;

  public FirefighterBoard(int columnCount, int rowCount, int initialFireCount, int initialFirefighterCount, int initialCloudCount, int initialMotorizedCount) {
    this.columnCount = columnCount;
    this.rowCount = rowCount;
      this.positions = new Position[rowCount][columnCount];
    for (int column = 0; column < columnCount; column++)
      for (int row = 0; row < rowCount; row++)
        positions[row][column] = new Position(row, column);
    for (int column = 0; column < columnCount; column++)
      for (int row = 0; row < rowCount; row++) {
        List<Position> list = new ArrayList<>();
        if (row > 0) list.add(positions[row - 1][column]);
        if (column > 0) list.add(positions[row][column - 1]);
        if (row < rowCount - 1) list.add(positions[row + 1][column]);
        if (column < columnCount - 1) list.add(positions[row][column + 1]);
        neighbors.put(positions[row][column], list);
      }
    this.initialFireCount = initialFireCount;
    this.initialFirefighterCount = initialFirefighterCount;
    this.initialMotorizedCount = initialMotorizedCount;
    this.initialCloudCount = initialCloudCount;
    initializeElements();
  }

  public void initializeElements() {
    firefighters = new ArrayList<>();
    fires = new ArrayList<>();
    // ADDED
    motorizedFirefighters = new ArrayList<>();

    // ADDED
    clouds = new ArrayList<>();
    for (int index = 0; index < initialFireCount; index++)
      fires.add(new Fire(randomPosition()));
    for (int index = 0; index < initialFirefighterCount; index++)
      firefighters.add(new FireFighter(targetStrategy, randomPosition()));
    // ADDED : create motorized firefighters
    for (int i = 0; i < initialMotorizedCount; i++)
      motorizedFirefighters.add(new MotorizedFireFighter(targetStrategy, randomPosition()));

    // ADDED : create clouds
    for (int i = 0; i < initialCloudCount; i++)
      clouds.add(new Cloud(randomPosition()));

    fireManager = new FireManager(fires, neighbors);
    firefighterManager = new FireFighterManager(firefighters, neighbors);
  }

  private Position randomPosition() {
    return new Position(randomGenerator.nextInt(rowCount), randomGenerator.nextInt(columnCount));
  }

  @Override
  public List<ModelElement> getState(Position position) {
    List<ModelElement> result = new ArrayList<>();

    for (FireFighter firefighter : firefighters)
      if (firefighter.getPosition().equals(position))
        result.add(ModelElement.FIREFIGHTER);

    // ADDED : motorized firefighters (same icon)
    for (MotorizedFireFighter mff : motorizedFirefighters)
      if (mff.getPosition().equals(position))
        result.add(ModelElement.MOTORIZED_FIREFIGHTER);

    if(fires.stream().anyMatch(f -> f.getPosition().equals(position))) {
        result.add(ModelElement.FIRE);
    }
    // ADDED : clouds
    if (clouds.stream().anyMatch(c -> c.getPosition().equals(position))) {
      result.add(ModelElement.CLOUD);
    }
    return result;
  }

  @Override
  public int rowCount() {
    return rowCount;
  }

  @Override
  public int columnCount() {
    return columnCount;
  }

    @Override
    public int stepNumber() {
        return step;
    }

  public List<Position> updateToNextGeneration() {
      step++;
      List<Position> modified = new ArrayList<>();

      // les feux actuels
      Set<Position> firePositions = fires.stream().map(Fire::getPosition).collect(Collectors.toSet());

      // firefighter update
      modified.addAll(firefighterManager.update(step,  firePositions));
      // ADDED : motorized firefighters act
      for (MotorizedFireFighter mff : motorizedFirefighters)
        modified.addAll(mff.update(firePositions, neighbors, step));

      // ADDED : clouds act
      for (Cloud cloud : clouds)
        modified.addAll(cloud.update(firePositions, neighbors, step));

      // retirer les feux eteints
      fireManager.removeExtinguishedFires(firePositions);

      // propagation du feu
      modified.addAll(fireManager.update(step));

     return modified;
  }

  @Override
  public void reset() {
    step = 0;
    initializeElements();
  }

  @Override
  public void setState(List<ModelElement> state, Position position) {
      // supprmier les fireghters et fires a cette position
      fires.removeIf(f -> f.getPosition().equals(position));
      firefighters.removeIf(ff -> ff.getPosition().equals(position));
      // ADDED
      motorizedFirefighters.removeIf(mff -> mff.getPosition().equals(position));

      // ADDED
      clouds.removeIf(c -> c.getPosition().equals(position));

      for (ModelElement element : state) {
        switch (element) {
            case FIRE -> fires.add(new Fire(position));
            case FIREFIGHTER -> firefighters.add(new FireFighter(targetStrategy, position));
            case CLOUD -> clouds.add(new Cloud(position));   // ADDED
            case MOTORIZED_FIREFIGHTER ->  motorizedFirefighters.add(new MotorizedFireFighter(targetStrategy, position));
        }
    }
  }
}