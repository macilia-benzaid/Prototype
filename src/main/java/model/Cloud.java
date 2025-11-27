package model;

import util.Position;

import java.util.*;

public class Cloud implements Actor {

  private Position position;
  private final Random random = new Random();

  public Cloud(Position position) {
    this.position = position;
  }

  @Override
  public Position getPosition() {
    return position;
  }

  /**
   * Cloud behavior for Task 2:
   * - Moves randomly to one adjacent cell each turn
   * - Extinguishes any fire on its new position
   * - (Optional extension) Extinguishes fires in neighboring cells too — uncomment if desired
   */
  @Override
  public List<Position> update(Set<Position> firePositions,
    Map<Position, List<Position>> neighbors,
    int step) {

    List<Position> modified = new ArrayList<>();

    // --- 1. Determine neighbors ---
    List<Position> adj = neighbors.getOrDefault(position, Collections.emptyList());

    // Save old position for board refresh
    Position oldPos = position;
    modified.add(oldPos);

    // --- 2. Move randomly (if possible) ---
    if (!adj.isEmpty()) {
      position = adj.get(random.nextInt(adj.size()));
    }

    // New position must be refreshed visually
    modified.add(position);

    // --- 3. Extinguish fire on the cloud’s position ---
    if (firePositions.remove(position)) {
      modified.add(position);
    }

    // --- 4. OPTIONAL: Extinguish adjacent fire too ---
        for (Position p : neighbors.getOrDefault(position, Collections.emptyList())) {
            if (firePositions.remove(p)) {
                modified.add(p);
            }
        }


    return modified;
  }

  @Override
  public ModelElement getType() {
    return ModelElement.CLOUD;
  }
}
