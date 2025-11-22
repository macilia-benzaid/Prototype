package model;

import util.Position;
import util.TargetStrategy;
import java.util.*;


public class FirefighterBoard implements Board<List<ModelElement>> {
  private final int columnCount;
  private final int rowCount;
  private final int initialFireCount;
  private final int initialFirefighterCount;

  private List<Fire> fires;
  private List<FireFighter> firefighters;

  private Map<Position, List<Position>> neighbors = new HashMap();
  private final Position[][] positions;

  private FireSpread fireSpread = new SimpleFireSpread();
  private ExtinguishPolicy extinguishPolicy = new SimpleExtinguish();
  private final TargetStrategy targetStrategy = new TargetStrategy();
  private Manager fireManager;

  private int step = 0;
  private final Random randomGenerator = new Random();

  public FirefighterBoard(int columnCount, int rowCount, int initialFireCount, int initialFirefighterCount) {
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
    initializeElements();
    this.fireManager = new FireManager(fires, fireSpread, neighbors);
  }

  public void initializeElements() {
    firefighters = new ArrayList<>();
    fires = new ArrayList<>();

    for (int index = 0; index < initialFireCount; index++)
      fires.add(new Fire(randomPosition(), fireSpread));
    for (int index = 0; index < initialFirefighterCount; index++)
      firefighters.add(new FireFighter(targetStrategy, randomPosition()));
  }

  private Position randomPosition() {
    return new Position(randomGenerator.nextInt(rowCount), randomGenerator.nextInt(columnCount));
  }

  // Ajout de la méthode set FireSpread
    public void setFireSpread(FireSpread policy) {
      this.fireSpread = policy;
    }

   // Ajout de la méthode set ExtinguishPolicy
   public void setExtinguishPolicy(ExtinguishPolicy policy) {
      this.extinguishPolicy = policy;
   }

  @Override
  public List<ModelElement> getState(Position position) {
    List<ModelElement> result = new ArrayList<>();

    for (FireFighter firefighter : firefighters)
      if (firefighter.getPosition().equals(position))
        result.add(ModelElement.FIREFIGHTER);

    if(fires.stream().anyMatch(f -> f.getPosition().equals(position))) {
        result.add(ModelElement.FIRE);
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
    List<Position> modifiedPositions = updateFirefighters();
    modifiedPositions.addAll(fireManager.update());
    step++;
    return modifiedPositions;
  }

 /*  private List<Position> updateFires() {
    List<Position> modifiedPositions = new ArrayList<>();

    List<Position> newFirePositions = fireSpread.modifiedPositions(fires, neighbors, step);

    for(Position position : newFirePositions) {
          fires.add(new Fire(position));
      }

    modifiedPositions.addAll(newFirePositions);
    return modifiedPositions;
  }
  */


    private List<Position> updateFirefighters() {
    List<Position> modifiedPosition = new ArrayList<>();
    List<FireFighter> newfirefighters = new ArrayList<>();

    for (FireFighter firefighter : firefighters) {
        Position newFirefighterPosition =
              targetStrategy.neighborClosestToFire(firefighter.getPosition(),
                      fires.stream().map(f -> f.getPosition()).toList(), neighbors);

        newfirefighters.add(new FireFighter(targetStrategy, newFirefighterPosition));
        extinguish(newFirefighterPosition);
        modifiedPosition.add(firefighter.getPosition());
        modifiedPosition.add(newFirefighterPosition);

        List<Position> neighborFirePositions = neighbors.get(newFirefighterPosition).stream()
                .filter(pos -> fires.stream().anyMatch(f -> f.getPosition().equals(pos))).toList();
        for (Position firePosition :neighborFirePositions) {
            extinguish(firePosition);
            modifiedPosition.addAll(neighborFirePositions);
    }}
    firefighters = newfirefighters;
    return modifiedPosition;
  }

  @Override
  public void reset() {
    step = 0;
    initializeElements();
  }

  private void extinguish(Position position) {
      fires.removeIf(f -> f.getPosition().equals(position));
  }


  @Override
  public void setState(List<ModelElement> state, Position position) {
    extinguish(position);
    for (; ; ) {
      if (!firefighters.removeIf(ff -> ff.getPosition().equals(position))) break;
    }
    for (ModelElement element : state) {
      switch (element) {
        case FIRE -> fires.add(new Fire(position, fireSpread));
        case FIREFIGHTER -> firefighters.add(new FireFighter(targetStrategy, position));
      }
    }
  }
}