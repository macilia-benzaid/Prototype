package model.virus.doctor;

import model.virus.VirusBoard;
import model.virus.doctor.DoctorRespawnRule;
import util.Position;

public class Respawn implements DoctorRespawnRule {

  private final int maxDoctors;
  private final int delay;

  public Respawn(int maxDoctors, int delay) {
    this.maxDoctors = maxDoctors;
    this.delay = delay;
  }

  @Override
  public boolean canRespawn(int cooldown, int doctorCount) {
    return cooldown == 0 && doctorCount < maxDoctors;
  }

  @Override
  public int respawnDelay() {
    return delay;
  }

  @Override
  public Position respawnPosition(VirusBoard board) {
    return new Position(board.rowCount()/2, board.columnCount()/2);
  }
}
