package model.PFC;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class PFCManager {
    private Rule rule;

    public PFCManager(Rule rule) {
      this.rule = rule;
    }

    public List<Position> updateActor(PFCActor actor, Map<Position, List<Position>> neighbors,
            Map<Position, PFCActor> gridState, Random rand) {
        List<Position> modified = new ArrayList<>();

        Position pos = actor.getPosition();
        PFCElement type = actor.getType();

        // si l'acteur est déja tué, on l'ajoute a modified
        if (!gridState.containsKey(pos)) {
            return modified;
        }

        // sinon on cherche les voisins
        List<Position> voisins = neighbors.getOrDefault(pos, List.of());

        // on élimine les voisins avec la méthode canKill de Rule
        for (Position position : voisins) {
            PFCActor neighbor = gridState.get(position);
            if (neighbor != null  && rule.canKill(type, neighbor.getType())) {
                // si notre acteur peut tuer le voisin
                // alors on supprime l'acteur voisin
                gridState.remove(position);
                modified.add(position);
            }
        }

        // Déplacement aleatoire
        List<Position> free = new ArrayList<>();
        for (Position poss : voisins) {
            if (!gridState.containsKey(poss)) {
                free.add(poss);
            }
        }

        if (!free.isEmpty()) {
            Position newPos = free.get(rand.nextInt(free.size()));

            // déplacer l'acteur
            gridState.remove(pos);
            // on met l'acteur dans newPos
            gridState.put(newPos, actor);
            actor.setPosition(newPos);
            modified.add(pos);
            modified.add(newPos);
        }

        return modified;
    }
}
