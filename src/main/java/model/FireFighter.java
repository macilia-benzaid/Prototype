package model;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FireFighter implements Actor {

    private TargetStrategy targetStrategy;
    private Position position;

    // le constructeur
    public FireFighter(TargetStrategy targetStrategy, Position position) {
        this.targetStrategy = targetStrategy;
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public ModelElement getType() {
        return ModelElement.FIREFIGHTER;
    }

    public TargetStrategy getTargetStrategy() {
        return targetStrategy;
    }

    @Override
    public List<Position> update(Set<Position> firePositions, Map<Position, List<Position>> neighbors, int step) {
        List<Position> modifiedPosition = new ArrayList<>();

        Position pos = targetStrategy.neighborClosestToFire(position, firePositions, neighbors);

        modifiedPosition.add(position);
        modifiedPosition.add(pos);

        // extinction de feu sur la nouvelle position
        firePositions.remove(pos);

        // et aussi l'extinction des feux voisins a la nouvelle position
        List<Position> neighborFirePositions =  neighbors.get(pos).stream()
                .filter(firePositions::contains).toList();
        for(Position firePos : neighborFirePositions) {
            firePositions.remove(firePos);
        }

        modifiedPosition.addAll(neighborFirePositions);

        // mise a jour de la position de FireFighter
        this.position = pos;
        return modifiedPosition;
    }

}
