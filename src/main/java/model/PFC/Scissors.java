package model.PFC;

import util.Position;

import java.util.*;

public class Scissors implements PFCActor {
    private Position position;

    public Scissors(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public PFCElement getType() {
        return PFCElement.SCISSORS;
    }

    @Override
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions,
                                 Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        if(!scissorsPositions.contains(position)) return modified;

        // élimination des papers autour
        Set<Position> toRemove = new HashSet<>();
        if(paperPositions.contains(position)) toRemove.add(position);
        for(Position pos : adjacent) {
            if(paperPositions.contains(pos)) toRemove.add(pos);
        }

        paperPositions.removeAll(toRemove);
        modified.addAll(toRemove);

        // déplacement aléatoire
        if(!adjacent.isEmpty()) {
            Position newPos;
            do {
                newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            } while(newPos.equals(position) || scissorsPositions.contains(newPos));

            if(!newPos.equals(position)) {
                modified.add(position);
                modified.add(newPos);
                scissorsPositions.remove(position);
                scissorsPositions.add(newPos);
                position = newPos;
            }
        }

        return modified;
    }

}
