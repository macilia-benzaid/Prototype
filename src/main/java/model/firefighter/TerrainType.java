package model.firefighter;

/**
 * Types de terrain pour la grille du simulateur.
 * Non-acteurs, statiques.
 */
public enum TerrainType {

  /** Terrain normal : accessible à tous, feu normal. */
  NORMAL,

  /** Montagne : infranchissable par tout le monde (feu, pompiers, nuages). */
  MOUNTAIN,

  /** Route : seuls les pompiers (motorisés inclus) peuvent la traverser. */
  ROAD,

  /** Rocaille : feu lent (1 propagation tous les 4 tours). Accessible à tous. */
  ROCK
}
