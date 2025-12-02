package model.firefighter;

import util.Position;
import java.util.*;

/**
 * Gère la liste des pompiers classiques :
 * - met à jour leur comportement
 * - gère les extinctions
 */
public class FireFighterManager implements ManagerFF {

    private List<FireFighter> firefighters;
    private final Map<Position, List<Position>> neighbors;
    private TerrainManager terrainManager;

    public FireFighterManager(List<FireFighter> firefighters,
      Map<Position, List<Position>> neighbors) {
        this.firefighters = (firefighters != null) ? firefighters : new ArrayList<>();
        this.neighbors = neighbors;
    }

    /**
     * Met à jour tous les pompiers normaux
     */
    @Override
    public List<Position> update(int step, Set<Position> firePositions) {

        List<Position> modified = new ArrayList<>();

        for (FireFighter ff : firefighters) {
            modified.addAll(ff.update(firePositions, neighbors, step));
        }

        return modified;
    }

    /** Injection du terrain dans tous les pompiers */
    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
        for (FireFighter ff : firefighters) {
            ff.setTerrainManager(terrainManager);
        }
    }

    /** Injection propre de la liste des pompiers (fixe le DIP/SRP) */
    public void setFirefighters(List<FireFighter> firefighters) {
        this.firefighters = firefighters;
        if (terrainManager != null) {
            for (FireFighter ff : firefighters) {
                ff.setTerrainManager(terrainManager);
            }
        }
    }
}
