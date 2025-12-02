package model.virus.infection;

import model.virus.VirusBoard;

public class InfectionManager {

  private VirusBoard board;

  private final InfectionSpreadRule spreadRule;
  private final InfectionProgressionRule progressionRule;
  private final DeadCleanupRule cleanupRule;

  public InfectionManager(
    InfectionSpreadRule spreadRule,
    InfectionProgressionRule progressionRule,
    DeadCleanupRule cleanupRule
  ) {
    this.spreadRule = spreadRule;
    this.progressionRule = progressionRule;
    this.cleanupRule = cleanupRule;
  }

  public void bindBoard(VirusBoard board) {
    this.board = board;
  }

  public void update() {
    spreadRule.spread(board);
    progressionRule.updateInfections(board);
    cleanupRule.cleanDead(board);
  }
}
