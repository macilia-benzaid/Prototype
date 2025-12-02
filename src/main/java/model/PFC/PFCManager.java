package model.PFC;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PFCManager {
    private final List<PFCActor> actors;
    private final Map<Position, List<Position>> neighbors;

    public PFCManager(List<PFCActor> actors, Map<Position, List<Position>> neighbors) {
        this.actors = actors;
        this.neighbors = neighbors;
    }

    public List<Position> update(int step, Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions) {
        // maintenant on fais la mise a jour de tous les rock, paper, scissors dans la grid
        List<Position> modified = new ArrayList<>();

        for(PFCActor actor : actors) {
            modified.addAll(actor.update(rockPositions, paperPositions, scissorsPositions, neighbors, step));
        }
        return modified;
    }
}

