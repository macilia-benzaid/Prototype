package model.virus.doctor;

import model.virus.VirusBoard;
import util.Position;

public interface TargetingStrategy {
  Position findTarget(Position from, VirusBoard board);
}
