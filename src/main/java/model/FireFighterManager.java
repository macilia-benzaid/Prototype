package model;

import util.Position;

import java.util.*;

public class FireFighterManager implements  ManagerFF {
    private final List<FireFighter> firefighters;
    private final Map<Position, List<Position>> neighbors;

    public FireFighterManager(List<FireFighter> firefighters, Map<Position, List<Position>> neighbors) {
        this.firefighters = firefighters;
        this.neighbors = neighbors;
    }

    @Override
    public List<Position> update(int step, Set<Position> firePositions) {
        List<Position> modifiedPositions = new ArrayList<>();

        // on va ajouter tous les positions de update de chaque firefighter
        for (FireFighter ff : firefighters) {
            modifiedPositions.addAll(
                    ff.update(firePositions, neighbors, step)
            );
        }

        return modifiedPositions;
    }
}