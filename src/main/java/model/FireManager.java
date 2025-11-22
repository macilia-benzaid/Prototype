package model;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FireManager implements Manager {
    List<Fire> fires = new ArrayList<>();
    private Map<Position, List<Position>> neighbors;
    private FireSpread fireSpread;
    int step;

    public FireManager(List<Fire> fires, FireSpread fireSpread, Map<Position, List<Position>> neighbors) {
        this.fires = fires;
        this.fireSpread = fireSpread;
        this.neighbors = neighbors;
    }

    @Override
    public List<Position> update() {
        List<Position> modifiedPositions = new ArrayList<>();

        List<Position> newFirePositions = fireSpread.modifiedPositions(fires, neighbors, step);

        for(Position pos : newFirePositions) {
            if(! fires.stream().anyMatch(f -> f.getPosition().equals(pos))) {
                fires.add(new Fire(pos, fireSpread));
                modifiedPositions.add(pos);
        }}

        step++;
        return modifiedPositions;
    }

    public List<Fire> getFires() {
        return fires;
    }
}
