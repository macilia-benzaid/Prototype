package model.firefighter;

import util.Position;

public enum ModelElement {

  FIRE {
    @Override
    public void spawn(ElementFactory factory, Position pos, FirefighterBoard board) {
      board.fires.add(factory.createFire(pos));
    }
  },

  FIREFIGHTER {
    @Override
    public void spawn(ElementFactory factory, Position pos, FirefighterBoard board) {
      board.firefighters.add(factory.createFireFighter(pos));
    }
  },

  CLOUD {
    @Override
    public void spawn(ElementFactory factory, Position pos, FirefighterBoard board) {
      board.clouds.add(factory.createCloud(pos));
    }
  },

  MOTORIZEDFIREFIGHTER {
    @Override
    public void spawn(ElementFactory factory, Position pos, FirefighterBoard board) {
      board.motorizedFirefighters.add(factory.createMotorizedFireFighter(pos));
    }
  };

  // --- NEW ABSTRACT METHOD ---
  public abstract void spawn(ElementFactory factory, Position pos, FirefighterBoard board);
}
