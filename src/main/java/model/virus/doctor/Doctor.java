package model.virus.doctor;

import util.Position;

public class Doctor {

  // Position du médecin sur le tableau
  private Position position;

  // Constructeur qui initialise la position du médecin
  public Doctor(Position position) {
    this.position = position;
  }

  // Méthode pour obtenir la position du médecin
  public Position getPosition() {
    return position;
  }

  // Méthode pour changer la position du médecin
  public void setPosition(Position newPos) {
    this.position = newPos;
  }
}
