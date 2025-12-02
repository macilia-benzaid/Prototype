package model.virus.doctor;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import util.Position;

public class Healing implements DoctorHealingRule {
  @Override
  public boolean shouldHeal(Position pos, VirusBoard board) {
    return board.getState(pos) == VirusElement.INFECTED;
  }
}
