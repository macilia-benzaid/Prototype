package model.firefighter;
import util.Position;
public enum ModelElement {

  FIRE {
    @Override
    public Actor create(ElementFactory factory, Position pos) {
      return factory.createFire(pos);
    }
  },
  FIREFIGHTER {
    @Override
    public Actor create(ElementFactory factory, Position pos) {
      return factory.createFireFighter(pos);
    }
  },

  CLOUD {
    @Override
    public Actor create(ElementFactory factory, Position pos) {
      return factory.createCloud(pos);
    }
  },

  MOTORIZEDFIREFIGHTER {
    @Override
    public Actor create(ElementFactory factory, Position pos) {
      return factory.createMotorizedFireFighter(pos);
    }
  };

  public abstract Actor create(ElementFactory factory, Position pos);
}
