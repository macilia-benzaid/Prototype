package model.firefighter;

import util.Position;
import java.util.*;
import java.util.stream.Collectors;

public class FireManager implements Manager {

    private final List<Fire> fires;
    private final Map<Position, List<Position>> neighbors;
    private TerrainManager terrainManager;

    public FireManager(List<Fire> fires, Map<Position, List<Position>> neighbors) {
        this.fires = fires;
        this.neighbors = neighbors;
    }

    /** Getter nécessaire pour SimulationEngine */
    // on doit appeler a isFireAllowed de TerrainManger
    public List<Fire> getFires() {
        return fires;
    }

    @Override
    public List<Position> update(int step) {

        List<Position> modified = new ArrayList<>();

        // propagation un tour sur deux
        if (step % 2 != 0) {
            return modified;
        }

        // positions actuelles des feux
        Set<Position> firePositions =
          fires.stream().map(Fire::getPosition).collect(Collectors.toSet());

        List<Fire> newFires = new ArrayList<>();

        for (Fire fire : fires) {

            // update du feu
            List<Position> newPosList = fire.update(firePositions, neighbors, step);
            modified.addAll(newPosList);

            // création des nouveaux feux
            for (Position pos : newPosList) {
                // vérifier les contraintes pas juste dans Fire
                if (terrainManager != null && !terrainManager.isFireAllowed(pos) && !terrainManager.isRockCell(pos)) {
                    continue;
                }

                Fire f = new Fire(pos);
                if (fire.getTerrainManager() != null) {
                    f.setTerrainManager(fire.getTerrainManager());
                }

                newFires.add(f);
                }
            }

        fires.addAll(newFires);
        return modified;
    }

    public void removeExtinguishedFires(Set<Position> firePositions) {
        fires.removeIf(f -> !firePositions.contains(f.getPosition()));
    }

    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
    }
}
