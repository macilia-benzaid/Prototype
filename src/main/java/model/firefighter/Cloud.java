package model.firefighter;

import util.Position;
import java.util.*;

public class Cloud implements Actor {

  private Position position;
  private final Random random = new Random();

  // Permet d'activer ou non l'extinction des feux adjacents
  private static final boolean EXTINGUISH_AROUND = true;

  public Cloud(Position position) {
    this.position = position;
  }

  @Override
  public Position getPosition() {
    return position;
  }

  @Override
  public List<Position> update(Set<Position> firePositions,
    Map<Position, List<Position>> neighbors,
    int step) {

    List<Position> modified = new ArrayList<>();
    List<Position> adj = neighbors.getOrDefault(position, Collections.emptyList());

    Position oldPos = position;

    // --- Déplacement aléatoire ---
    if (!adj.isEmpty()) {
      position = adj.get(random.nextInt(adj.size()));
    }

    // On rafraîchit l’ancienne et la nouvelle position uniquement si elles diffèrent
    if (!position.equals(oldPos)) {
      modified.add(oldPos);
      modified.add(position);
    } else {
      modified.add(position); // si pas de mouvement, une seule maj
    }

    // --- Extinction du feu sur la position du nuage ---
    if (firePositions.remove(position)) {
      modified.add(position);
    }

    // --- Extinction adjacente optionnelle ---
    if (EXTINGUISH_AROUND) {
      for (Position p : neighbors.getOrDefault(position, Collections.emptyList())) {
        if (firePositions.remove(p)) {
          modified.add(p);
        }
      }
    }

    return modified;
  }

  @Override
  public ModelElement getType() {
    return ModelElement.CLOUD;
  }
}
