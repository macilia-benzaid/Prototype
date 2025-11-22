package model;

import util.Position;

import java.util.List;
import java.util.Map;

public class SimpleExtinguish implements  ExtinguishPolicy {
    @Override
    public List<Position> extinguishPositions(FireFighter fireFighter, Map<Position, List<Position>> neighbors) {
        return neighbors.getOrDefault(fireFighter.getPosition(), List.of());
    }
}
