package model.virus.population;

import model.virus.VirusElement;

public class PopulationCollisionStrategy implements CollisionStrategy {

  @Override
  public VirusElement resolve(VirusElement current, VirusElement incoming) {

    if (current == VirusElement.EMPTY)
      return incoming;

    return current;
  }
}
