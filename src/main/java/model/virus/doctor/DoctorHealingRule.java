package model.virus.doctor;

import model.virus.VirusBoard;
import util.Position;

public interface DoctorHealingRule {
  boolean shouldHeal(Position pos, VirusBoard board);
}
