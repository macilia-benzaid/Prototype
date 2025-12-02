package model.virus.infection;

import model.virus.VirusBoard;
import util.Position;

public interface InfectionSpreadRule {
  void spread(VirusBoard board);
}
