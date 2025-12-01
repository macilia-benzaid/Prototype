package model.virus;

import util.Position;

import java.util.ArrayList;
import java.util.List;

public class DoctorManager {

  private final VirusBoard board;
  private final List<Doctor> doctors = new ArrayList<>();
  private int cooldown = 0; // compteur avant respawn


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
    infectDoctors();
    moveDoctors();
    cureInfected();
    respawnDoctors();
  }

  private boolean isDoctorSurrounded(Doctor d) {
    Position p = d.getPosition();
    int r = p.row();
    int c = p.column();

    int infectedCount = 0;

    Position[] neighbors = {
      new Position(r - 1, c),
      new Position(r + 1, c),
      new Position(r, c - 1),
      new Position(r, c + 1)
    };

    for (Position pos : neighbors) {
      if (pos.row() >= 0 && pos.row() < board.rowCount() &&
        pos.column() >= 0 && pos.column() < board.columnCount()) {

        if (board.getState(pos) == VirusElement.INFECTED) {
          infectedCount++;
        }
      }
    }

    return infectedCount >= 2; // règle : entouré par 2 infectés → devient infecté
  }

  private void infectDoctors() {
    List<Doctor> toRemove = new ArrayList<>();

    for (Doctor d : doctors) {
      if (isDoctorSurrounded(d)) {
        Position p = d.getPosition();
        board.setState(VirusElement.INFECTED, p);
        board.setInfectionDuration(p.row(), p.column(), 0);
        toRemove.add(d);
      }
    }

    doctors.removeAll(toRemove);

    // Count deaths for respawn delay
    if (!toRemove.isEmpty())
      cooldown += 2; // 2 tours avant réapparition
  }
  private void respawnDoctors() {
    if (cooldown > 0) {
      cooldown--;
      return;
    }

    // Max 2 doctors at a time
    if (doctors.size() < 2) {
      // respawn à un coin sûr
      doctors.add(new Doctor(new Position(board.rowCount() / 2, board.columnCount() / 2)));
    }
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
