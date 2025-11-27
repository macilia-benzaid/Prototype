package model;

import util.Position;

import java.util.*;

public class Fire implements Actor {

    private Position position;

    // Le constructeur
    public Fire(Position position) {
        this.position = position;
    }

    @Override
    public ModelElement getType() {
        return ModelElement.FIRE;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public List<Position> update(Set<Position> firePositions, Map<Position, List<Position>> neighbors, int step) {
        List<Position> modifiedPositions = new ArrayList<>();
        if (step % 2 == 0) {
            List<Position> list = neighbors.get(position);
            // le cas la liste des voisins est vide
            if (list == null) {
                list = Collections.emptyList();
            }
            List<Position> newFirePositions = list;
            for (Position position1 : newFirePositions) {
                if (firePositions.add(position1)) {
                    modifiedPositions.add(position1);
                }
            }
        }
        return modifiedPositions;
    }
}
