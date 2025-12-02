package model.virus.doctor;

import model.virus.VirusBoard;
import model.virus.VirusElement;
import model.virus.doctor.Doctor;
import model.virus.doctor.DoctorInfectionRule;
import util.Position;

public class SurroundInfection implements DoctorInfectionRule {

  private final int threshold;

  public SurroundInfection(int threshold) {
    this.threshold = threshold;
  }

  @Override
  public boolean shouldInfect(Doctor doctor, VirusBoard board) {
    Position p = doctor.getPosition();
    int r = p.row();
    int c = p.column();

    int count = 0;

    Position[] neighbors = {
      new Position(r-1,c),
      new Position(r+1,c),
      new Position(r,c-1),
      new Position(r,c+1)
    };

    for (Position pos : neighbors) {
      if (pos.row() >= 0 && pos.row() < board.rowCount() &&
        pos.column() >= 0 && pos.column() < board.columnCount() &&
        board.getState(pos) == VirusElement.INFECTED) {
        count++;
      }
    }

    return count >= threshold;
  }
}
