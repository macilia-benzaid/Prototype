package model;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SimpleFireSpread implements FireSpread {
    @Override
    public List<Position> modifiedPositions(List<Fire> fires, Map<Position, List<Position>> neighbors, int step) {
        List<Position> newFirePositions = new ArrayList<>();
        if (step % 2 != 0) {
            return newFirePositions;
        }
        else {
            for (Fire fire : fires) {
                for (Position pos : neighbors.get(fire.getPosition())) {
                    if (fires.stream().noneMatch(f -> f.getPosition().equals(pos))) {
                        newFirePositions.add(pos);
                    }
                }
            }
        }
        return newFirePositions;
}}
