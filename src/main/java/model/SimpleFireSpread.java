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

        for (Fire fire : fires) {
            newFirePositions.addAll(neighbors.get(fire.getPosition()));
        }
        return newFirePositions;
}}
