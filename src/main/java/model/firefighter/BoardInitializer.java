package model.firefighter;

import util.Position;
import util.TargetStrategy;

import java.util.List;
import java.util.Random;

/**
 * Initialise tous les éléments de la simulation :
 * - feux
 * - pompiers
 * - motorisés
 * - nuages
 *
 */
public class BoardInitializer {

  private final Random random = new Random();

  public Position randomPos(int rows, int cols) {
    return new Position(random.nextInt(rows), random.nextInt(cols));
  }

  /**
   * Initialise tous les acteurs sur le plateau :
   * - efface les anciennes listes
   * - crée les nouveaux éléments
   */
  public void initEntities(FirefighterBoard board,
    ElementFactory factory,
    int fireCount,
    int ffCount,
    int motorizedCount,
    int cloudCount) {

    board.fires.clear();
    board.firefighters.clear();
    board.motorizedFirefighters.clear();
    board.clouds.clear();

    for (int i = 0; i < fireCount; i++)
      board.fires.add(factory.createFire(randomPos(board.rowCount(), board.columnCount())));

    for (int i = 0; i < ffCount; i++)
      board.firefighters.add(factory.createFireFighter(randomPos(board.rowCount(), board.columnCount())));

    for (int i = 0; i < motorizedCount; i++)
      board.motorizedFirefighters.add(factory.createMotorizedFireFighter(randomPos(board.rowCount(), board.columnCount())));

    for (int i = 0; i < cloudCount; i++)
      board.clouds.add(factory.createCloud(randomPos(board.rowCount(), board.columnCount())));
  }
}
