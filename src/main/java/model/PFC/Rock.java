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
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions, Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        // Élimination des scissors sur la case actuelle
        if(scissorsPositions.remove(position))
            modified.add(position);

        // et on élimine les scissors dans les voisins
        for(Position pos : adjacent) {
            if(scissorsPositions.remove(pos))
                modified.add(pos);
        }

        if(!adjacent.isEmpty()) {
            Position newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            if(!newPos.equals(position)) {
                modified.add(position);
                modified.add(newPos);

                // si la nouvelle position nest differente de la pos
                // on les ajoutent les deux pour les redissiner
                rockPositions.remove(position);
                rockPositions.add(newPos);

                position = newPos;
            }
        }
        return modified;
    }
}

