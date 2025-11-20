package model;

import util.Position;

import java.util.List;
import java.util.Map;

public interface ExtinguishPolicy {
    public List<Position> extinguishPositions(FireFighter fireFighter, Map<Position, List<Position>> neighbors);
}
