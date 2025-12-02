package model.PFC;

import util.Position;

import java.util.*;

public class Rock implements PFCActor {
    private Position position;

    public Rock(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public PFCElement getType() {
        return PFCElement.ROCK;
    }

    @Override
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions,
                                 Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        if(!rockPositions.contains(position)) return modified;

        Set<Position> toRemove = new HashSet<>();
        // élimination des scissors autour
        if(scissorsPositions.contains(position)) toRemove.add(position);
        for(Position pos : adjacent) {
            if(scissorsPositions.contains(pos)) toRemove.add(pos);
        }

        modified.addAll(toRemove);
        scissorsPositions.removeAll(toRemove);

        // déplacement aléatoire
        if(!adjacent.isEmpty()) {
            Position newPos;
            do {
                newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            } while(newPos.equals(position) || rockPositions.contains(newPos));

            if(!newPos.equals(position)) {
                modified.add(position);
                modified.add(newPos);
                rockPositions.remove(position);
                rockPositions.add(newPos);
                position = newPos;
            }
        }

        return modified;
    }

}

