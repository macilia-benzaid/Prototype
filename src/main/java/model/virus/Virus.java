package model.virus;

import util.Position;

public class Virus {

  private Position position;

  public Virus(Position position) {
    this.position = position;
  }

  public Position getPosition() {
    return position;
  }

  public void setPosition(Position position) {
    this.position = position;
  }
}
