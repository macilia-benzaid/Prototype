package model;

import util.Position;
import util.TargetStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FireFighter {

    private int initialFirefighterCount;
    private TargetStrategy targetStrategy;
    private List<Position> firefighterPositions;
    private Fire fire;

    // le constructeur
    public FireFighter(int initialFirefighterCount, Fire fire) {
        this.initialFirefighterCount = initialFirefighterCount;
        this.targetStrategy = new TargetStrategy();
        this.firefighterPositions = new ArrayList<>();
        this.fire = fire;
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
    private List<Position> updateFirefighters() {
        List<Position> modifiedPosition = new ArrayList<>();
        List<Position> firefighterNewPositions = new ArrayList<>();
        for (Position firefighterPosition : firefighterPositions) {
            Position newFirefighterPosition =
                    targetStrategy.neighborClosestToFire(firefighterPosition,
                            fire.getFirePositions(), fire.neighbors);
            firefighterNewPositions.add(newFirefighterPosition);
            fire.extinguish(newFirefighterPosition);
            modifiedPosition.add(firefighterPosition);
            modifiedPosition.add(newFirefighterPosition);
            List<Position> neighborFirePositions = fire.neighbors.get(newFirefighterPosition).stream()
                    .filter(fire.getFirePositions()::contains).toList();
            for (Position firePosition : neighborFirePositions)
                fire.extinguish(firePosition);
            modifiedPosition.addAll(neighborFirePositions);
        }
        firefighterPositions = firefighterNewPositions;
        return modifiedPosition;
    }

    // reset
    public void reset() {
        firefighterPositions.clear();
    }

    // le getter
    public Set<Position> getFireFightersPositions() {
        return Set.copyOf(firefighterPositions);
    }
}
