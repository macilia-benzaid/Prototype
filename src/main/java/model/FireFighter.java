package model;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FireFighter {

    private TargetStrategy targetStrategy;
    private Position position;

    // le constructeur
    public FireFighter(TargetStrategy targetStrategy, Position position) {
        this.targetStrategy = targetStrategy;
        this.position = position;
    }

    // le getter
    public Position getPosition() {
        return position;
    }

    public TargetStrategy getTargetStrategy() {
        return targetStrategy;
    }

    public Position moveTowardsFire(List<Fire> fires, Map<Position, List<Position>> neighbors) {
        List<Position> positions = new ArrayList<>();
        for(Fire fire : fires) {
            positions = Collections.singletonList(fire.getPosition());
        }
        position = targetStrategy.neighborClosestToFire(position, positions, neighbors);
        return position;
    }
}
