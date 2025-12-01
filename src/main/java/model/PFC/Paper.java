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
    public List<Position> update(Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions, Map<Position, List<Position>> neighbors, int step) {
        List<Position> modified = new ArrayList<>();
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        // Élimination des rocks sur la case actuelle
        if(rockPositions.remove(position))
            modified.add(position);

        // et on élimine les rocks dans les voisins
        for(Position pos : adjacent) {
            if(rockPositions.remove(pos))
                modified.add(pos);
        }

        if(!adjacent.isEmpty()) {
            Position newPos = adjacent.get(new Random().nextInt(adjacent.size()));
            if(!newPos.equals(position)) {
                // si la nouvelle position nest differente de la pos
                // on les ajoutent les deux pour les redissiner
                modified.add(position);
                modified.add(newPos);

                paperPositions.remove(position);
                paperPositions.add(newPos);

                position = newPos;
            }
        }
        step++;
        return modified;
    }
}

