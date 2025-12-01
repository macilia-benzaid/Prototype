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
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions, Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        // Élimination des scissors sur la case actuelle
        if(paperPositions.remove(position))
            modified.add(position);

        // et on élimine les scissors dans les voisins
        for(Position pos : adjacent) {
            if(paperPositions.remove(pos))
                modified.add(pos);
        }

        if(!adjacent.isEmpty()) {
            Position newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            if(!newPos.equals(position)) {
                modified.add(position);
                modified.add(newPos);

                // si la nouvelle position nest differente de la pos
                // on les ajoutent les deux pour les redissiner
                scissorsPositions.remove(position);
                scissorsPositions.add(newPos);

                position = newPos;
            }
        }
        return modified;
    }
}
