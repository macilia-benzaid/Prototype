package model;

import util.Position;
public interface Actor {
    Position getPosition();
    ActionResult act(FirefighterBoard board);
}
