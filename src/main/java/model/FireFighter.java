package model;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FireFighter {

    private int initialFirefighterCount;
    private TargetStrategy targetStrategy;
    private List<Position> firefighterPositions;
    private Fire fire;
    private Random rand = new Random();

    // le constructeur
    public FireFighter(int initialFirefighterCount, Fire fire, Map<Position, List<Position>> neighbors) {
        this.initialFirefighterCount = initialFirefighterCount;
        this.targetStrategy = new TargetStrategy();
        this.firefighterPositions = new ArrayList<>();
        this.fire = fire;
        initializeFireFighters(neighbors);
    }

    public void initializeFireFighters(Map<Position, List<Position>> neighbors) {
        List<Position> positions = new ArrayList<>(neighbors.keySet());
        // mélanger les positions
        Collections.shuffle(positions, rand);
        for (int i = 0; i < initialFirefighterCount; i++) {
            firefighterPositions.add(positions.get(i));
        }
    }

    // ajouter un firefighter dans une position donnée
    public void addFireFighter(Position position) {
        firefighterPositions.add(position);
    }

    // supprimer un firefighter dans une position donnée
    public void RemoveFireFighter(Position position) {
        firefighterPositions.remove(position);
    }

    // met a jour de fireFighters
    private List<Position> updateFirefighters(Map<Position, List<Position>> neighbors) {
        List<Position> modifiedPosition = new ArrayList<>();
        List<Position> firefighterNewPositions = new ArrayList<>();
        for (Position firefighterPosition : firefighterPositions) {
            Position newFirefighterPosition =
                    targetStrategy.neighborClosestToFire(firefighterPosition,
                            fire.getFirePositions(), neighbors);
            firefighterNewPositions.add(newFirefighterPosition);
            fire.extinguish(newFirefighterPosition);
            modifiedPosition.add(firefighterPosition);
            modifiedPosition.add(newFirefighterPosition);
            List<Position> neighborFirePositions = neighbors.get(newFirefighterPosition).stream()
                    .filter(fire.getFirePositions()::contains).toList();
            for (Position firePosition : neighborFirePositions)
                fire.extinguish(firePosition);
            modifiedPosition.addAll(neighborFirePositions);
        }
        firefighterPositions = firefighterNewPositions;
        return modifiedPosition;
    }

    // reset
    public void reset(Map<Position, List<Position>> neighbors) {
        firefighterPositions.clear();
        initializeFireFighters(neighbors);
    }

    // le getter
    public Set<Position> getFireFightersPositions() {
        return Set.copyOf(firefighterPositions);
    }
}
