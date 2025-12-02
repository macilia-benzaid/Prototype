package model.virus.doctor;

import util.Position;

public class Doctor {

  private Position position;

  public Doctor(Position position) {
    this.position = position;
  }

  public Position getPosition() {
    return position;
  }

  public void setPosition(Position newPos) {
    this.position = newPos;
  }
}
