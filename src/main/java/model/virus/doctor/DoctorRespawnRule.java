package model.virus.doctor;

import model.virus.VirusBoard;
import util.Position;

public interface DoctorRespawnRule {
  boolean canRespawn(int cooldown, int doctorCount);
  int respawnDelay();
  Position respawnPosition(VirusBoard board);
}
