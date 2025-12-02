package model.firefighter;

import util.Position;
import java.util.*;

/**
 * Représente un feu actif sur le plateau.
 * Le feu peut se propager selon le type de terrain et le numéro du tour.
 */
public class Fire implements Actor {

    private Position position;
    private TerrainManager terrainManager;

    public Fire(Position position) {
        this.position = position;
    }

    /** Getter nécessaire pour FireManager */
    public TerrainManager getTerrainManager() {
        return terrainManager;
    }

    /** Setter DI */
    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
    }

    @Override
    public ModelElement getType() {
        return ModelElement.FIRE;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    /**
     * Met à jour le feu :
     * - propagation uniquement aux tours pairs
     * - propagation différente selon le terrain :
     *   - MOUNTAIN/ROAD → jamais
     *   - ROCK → propagation lente (1 tour sur 4)
     */
    @Override
    public List<Position> update(Set<Position> firePositions,
      Map<Position, List<Position>> neighbors,
      int step) {

        List<Position> modified = new ArrayList<>();

        // Le feu ne se propage que les tours pairs
        if (step % 2 != 0) return modified;

        // Voisins de la case actuelle
        List<Position> adjacent = neighbors.getOrDefault(position, Collections.emptyList());

        for (Position p : adjacent) {

            // --- RÈGLES TERRAIN ---
            if (terrainManager != null) {
                TerrainType type = terrainManager.getTerrainAt(p);

                // Montagne ou route → jamais
                if (type == TerrainType.MOUNTAIN || type == TerrainType.ROAD)
                    continue;

                // Rocaille → feu lent (1/4 tours)
                if (type == TerrainType.ROCK && step % 4 != 0)
                    continue;
            }

            // --- PROPAGATION ---
            if (firePositions.add(p)) {
                modified.add(p);
            }
        }

        return modified;
    }
}
