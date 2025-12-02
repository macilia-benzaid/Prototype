package model.PFC;

import util.Position;

import java.util.*;

public class Paper implements PFCActor {
    private Position position;

    public Paper(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public PFCElement getType() {
        return PFCElement.PAPER;
    }

    @Override
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions,
                                 Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        if(!paperPositions.contains(position)) return modified;

        // élimination des rocks autour
        Set<Position> toRemove = new HashSet<>();
        if(rockPositions.contains(position)) toRemove.add(position);
        for(Position pos : adjacent) {
            if(rockPositions.contains(pos)) toRemove.add(pos);
        }

        rockPositions.removeAll(toRemove);
        modified.addAll(toRemove);

        // déplacement aléatoire
        if(!adjacent.isEmpty()) {
            Position newPos;
            do {
                newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            } while(newPos.equals(position) || paperPositions.contains(newPos));

            if(!newPos.equals(position)) {
                modified.add(position);
                modified.add(newPos);
                paperPositions.remove(position);
                paperPositions.add(newPos);
                position = newPos;
            }
        }

        return modified;
    }

}

