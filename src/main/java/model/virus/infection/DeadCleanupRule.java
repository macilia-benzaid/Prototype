package model.virus.infection;

import model.virus.VirusBoard;

public interface DeadCleanupRule {
  void cleanDead(VirusBoard board);
}
