package model.firefighter;

import util.Position;
import util.TargetStrategy;

import java.util.*;

/**
 * Représente un pompier classique.
 * Son objectif principal est de se déplacer vers le feu et de l'éteindre.
 */
public class FireFighter implements Actor {

    private Position position;
    private TerrainManager terrainManager;
    private final TargetStrategy targetStrategy;

    public FireFighter(TargetStrategy targetStrategy, Position position) {
        this.targetStrategy = targetStrategy;
        this.position = position;
    }

    /** DI : le plateau ou le manager injecte le terrain */
    public void setTerrainManager(TerrainManager terrainManager) {
        this.terrainManager = terrainManager;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public ModelElement getType() {
        return ModelElement.FIREFIGHTER;
    }

    /**
     * Étapes du déplacement :
     * 1. Déterminer la meilleure case voisine vers le feu
     * 2. Vérifier si le terrain permet le déplacement
     * 3. Mettre à jour l'ancien et le nouveau positionnement pour la vue
     * 4. Éteindre le feu sur la case du pompier
     * 5. Éteindre le feu dans les cases adjacentes
     */
    @Override
    public List<Position> update(Set<Position> firePositions,
      Map<Position, List<Position>> neighbors,
      int step) {

        List<Position> modified = new ArrayList<>();

        // --- 1. Détermination de la cible ---
        Position newPos = targetStrategy.neighborClosestToFire(position, firePositions, neighbors);

        // Si aucune cible n'est trouvée, le pompier ne bouge pas
        if (newPos == null) {
            modified.add(position);
            return modified;
        }

        // --- 2. Terrain : les pompiers ne franchissent pas les montagnes ---
        if (terrainManager != null && !terrainManager.isFirefighterAllowed(newPos)) {
            newPos = position; // on reste en place
        }

        // --- 3. Mise à jour du visuel ---
        if (!newPos.equals(position)) {
            modified.add(position);   // ancienne case
            modified.add(newPos);     // nouvelle case
        } else {
            modified.add(position);    // pompier immobile
        }

        // --- 4. Extinction du feu sur la position du pompier ---
        if (firePositions.remove(newPos)) {
            modified.add(newPos);
        }

        // --- 5. Extinction autour du pompier ---
        for (Position p : neighbors.getOrDefault(newPos, Collections.emptyList())) {
            if (firePositions.remove(p)) {
                modified.add(p);
            }
        }

        // --- 6. Mise à jour position pompier ---
        this.position = newPos;

        return modified;
    }
}
