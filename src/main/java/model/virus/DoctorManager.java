package model.virus;

import util.Position;

import java.util.ArrayList;
import java.util.List;

public class DoctorManager {

  private final VirusBoard board;
  private final List<Doctor> doctors = new ArrayList<>();

  public DoctorManager(VirusBoard board) {
    this.board = board;

    // Ajout de deux docteurs à des positions fixes
    doctors.add(new Doctor(new Position(board.rowCount() - 2, 2)));
    doctors.add(new Doctor(new Position(2, board.columnCount() - 2)));
  }

  public List<Doctor> getDoctors() {
    return doctors;
  }

  public void update() {
    moveDoctors();
    cureInfected();
  }

  /**
   * Déplace chaque docteur vers l'infecté le plus proche.
   */
  private void moveDoctors() {
    for (Doctor doctor : doctors) {
      Position target = findNearestInfected(doctor.getPosition());
      doctor.moveToward(target, board.rowCount(), board.columnCount());
    }
  }

  /**
   * Cherche l'infecté le plus proche d'une position donnée.
   */
  private Position findNearestInfected(Position from) {
    Position best = null;
    int bestDist = Integer.MAX_VALUE;

    for (int r = 0; r < board.rowCount(); r++) {
      for (int c = 0; c < board.columnCount(); c++) {

        Position pos = new Position(r, c);

        if (board.getState(pos) == VirusElement.INFECTED) {

          int dist = Math.abs(r - from.row()) + Math.abs(c - from.column());

          if (dist < bestDist) {
            bestDist = dist;
            best = pos;
          }
        }
      }
    }

    return best;
  }

  /**
   * Si un docteur se trouve sur une case infectée,
   * il soigne la personne (devient PERSON).
   */
  private void cureInfected() {
    for (Doctor doctor : doctors) {
      Position p = doctor.getPosition();

      if (board.getState(p) == VirusElement.INFECTED) {
        board.setState(VirusElement.PERSON, p);
        board.setInfectionDuration(p.row(), p.column(), 0);
      }
    }
  }
}
