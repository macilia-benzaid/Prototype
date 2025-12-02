package model.firefighter;

import util.Position;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Gère l’ensemble des feux :
 * - propagation
 * - création des nouveaux feux
 * - suppression des feux éteints
 */
public class FireManager implements Manager {

    private List<Fire> fires;
    private final Map<Position, List<Position>> neighbors;
    private TerrainManager terrainManager;

    public FireManager(List<Fire> fires, Map<Position, List<Position>> neighbors) {
        this.fires = fires != null ? fires : new ArrayList<>();
        this.neighbors = neighbors;
    }

    /** Getter nécessaire pour SimulationEngine */
    // on doit appeler à isFireAllowed de TerrainManager
    public List<Fire> getFires() {
        return fires;
    }

    /** Injection propre de la liste des feux */
    public void setFires(List<Fire> fires) {
        this.fires = fires;
        // injection terrain dans chaque feu existant si nécessaire
        if (terrainManager != null) {
            for (Fire f : fires) {
                f.setTerrainManager(terrainManager);
            }
        }
    }

    /** Injection du terrain */
    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
        // injection terrain dans tous les feux existants
        for (Fire f : fires) {
            f.setTerrainManager(terrainManager);
        }
    }

    /**
     * Met à jour les feux :
     * - propagation un tour sur deux
     * - respecte les règles du terrain
     * - crée les nouveaux feux
     */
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

                // vérifier les contraintes du terrain
                if (terrainManager != null &&
                  !terrainManager.isFireAllowed(pos) &&
                  !terrainManager.isRockCell(pos)) {
                    continue;
                }

                // création du nouveau feu
                Fire f = new Fire(pos);

                // injection terrain
                if (terrainManager != null)
                    f.setTerrainManager(terrainManager);

                newFires.add(f);
            }
        }

        fires.addAll(newFires);
        return modified;
    }

    /**
     * Supprime tous les feux qui ne sont plus présents dans firePositions
     */
    public void removeExtinguishedFires(Set<Position> firePositions) {
        fires.removeIf(f -> !firePositions.contains(f.getPosition()));
    }
}
