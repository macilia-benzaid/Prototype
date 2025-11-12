package model;

import util.Position;
import java.util.*;

public class Fire {
    // la positions des feux
    private Set<Position> firePositions;
    // les voisins de chaeque position
    private Map<Position, List<Position>> neighbors;
    // cmpt de tours
    private int step;

    // Le constructeur
    public Fire(Map<Position, List<Position>> neighbors) {
        this.firePositions = new HashSet<>();
        this.neighbors = neighbors;
        this.step = 0;
    }

    // eteint un feu a une position donnée
    public void extinguish(Position position) {
        firePositions.remove(position);
    }

    // verifier s'il y a un feu a une position donnée
    public boolean isOnFire(Position position) {
        return firePositions.contains(position);
    }

    // ajouter un feu a une position
    public void addFire(Position position) {
        firePositions.add(position);
    }

    // met a jour de la propagation du feux chaque deux tours
    public List<Position> updateFires() {
        List<Position> modifiedPositions = new ArrayList<>();
        if (step % 2 == 0) {
            Set<Position> newFirePositions = new HashSet<>();
            // pour chaque feu, on ajoute les voisins dans newFirePositions
            // on utilise un Set pour éviter les doublons
            for (Position fire : firePositions) {
                newFirePositions.addAll(neighbors.get(fire));
            }
            // on va retirer les positions déja existentes
            // parce que on ajoute juste les nouveaux feux
            newFirePositions.removeAll(firePositions);

            firePositions.addAll(newFirePositions);
            modifiedPositions.addAll(newFirePositions);
        }
        // incremente le tour
        step++;
        return modifiedPositions;
    }

    // reset
    public void reset() {
        firePositions.clear();
        step = 0;
    }

    // le getter
    public Set<Position> getFirePositions() {
        return Set.copyOf(firePositions);
    }

    // le getter de step
    public int getStep() {
        return step;
    }
}
