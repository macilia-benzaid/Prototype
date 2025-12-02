package model.virus.infection;

import model.virus.VirusBoard;

public interface InfectionProgressionRule {
  void updateInfections(VirusBoard board);
}
