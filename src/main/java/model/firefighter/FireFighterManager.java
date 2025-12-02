package model.firefighter;

import util.Position;
import java.util.*;

public class FireFighterManager implements ManagerFF {

    private final List<FireFighter> firefighters;
    private final Map<Position, List<Position>> neighbors;
    private TerrainManager terrainManager;

    public FireFighterManager(List<FireFighter> firefighters,
      Map<Position, List<Position>> neighbors) {
        this.firefighters = (firefighters != null) ? firefighters : new ArrayList<>();
        this.neighbors = neighbors;
    }

    @Override
    public List<Position> update(int step, Set<Position> firePositions) {

        List<Position> modified = new ArrayList<>();

        for (FireFighter ff : firefighters) {
            modified.addAll(ff.update(firePositions, neighbors, step));
        }

        return modified;
    }

    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
        for (FireFighter ff : firefighters) {
            ff.setTerrainManager(terrainManager);
        }
    }
    
}
