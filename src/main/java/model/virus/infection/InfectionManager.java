package model.virus.infection;

import model.virus.VirusBoard;

public class InfectionManager {

  private VirusBoard board;

  // Règles pour la propagation, la progression, et le nettoyage des infections
  private final InfectionSpreadRule spreadRule;
  private final InfectionProgressionRule progressionRule;
  private final DeadCleanupRule cleanupRule;

  // Constructeur pour initialiser les règles de l'infection
  public InfectionManager(
    InfectionSpreadRule spreadRule,
    InfectionProgressionRule progressionRule,
    DeadCleanupRule cleanupRule
  ) {
    this.spreadRule = spreadRule;
    this.progressionRule = progressionRule;
    this.cleanupRule = cleanupRule;
  }

  // Associe le tableau du virus au gestionnaire des infections
  public void bindBoard(VirusBoard board) {
    this.board = board;
  }

  // Met à jour l'état des infections en appliquant les règles de propagation, progression, et nettoyage
  public void update() {
    spreadRule.spread(board);         // Propage l'infection
    progressionRule.updateInfections(board);  // Met à jour la progression des infections
    cleanupRule.cleanDead(board);     // Nettoie les entités mortes
  }
}
