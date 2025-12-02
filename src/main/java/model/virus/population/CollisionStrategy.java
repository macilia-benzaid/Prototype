package model.virus.population;

import model.virus.VirusElement;

public interface CollisionStrategy {
  VirusElement resolve(VirusElement current, VirusElement incoming);
}