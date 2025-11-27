package model;

import util.Position;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface Actor {

    Position getPosition();
    List<Position> update(Set<Position> firePositions,
                          Map<Position, List<Position>> neighbors,
                          int step);
    ModelElement getType();
}