package model.virus.population;

import model.virus.VirusElement;

public class PopulationCollisionStrategy implements CollisionStrategy {

  @Override
  public VirusElement resolve(VirusElement current, VirusElement incoming) {

    // Empty cell → allow movement
    if (current == VirusElement.EMPTY)
      return incoming;

    // Otherwise keep current occupant
    return current;
  }
}
