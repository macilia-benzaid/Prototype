package model;

import util.Position;

import java.util.*;
import java.util.stream.Collectors;

public class FireManager implements  Manager {
    private final List<Fire> fires;
    private final Map<Position, List<Position>> neighbors;

    public FireManager(List<Fire> fires, Map<Position, List<Position>> neighbors) {
        this.fires = fires;
        this.neighbors = neighbors;
    }

    @Override
    public List<Position> update(int step) {
        List<Position> modifiedPositions = new ArrayList<>();

        if (step % 2 == 0) {
            // récuperer les positions des feux
            Set<Position> FirePositions = fires.stream().map(Fire::getPosition).collect(Collectors.toSet());
            List<Fire> newFires = new ArrayList<>();

            for (Fire fire : fires) {
                // Pour chaque fire, on fais un update et on ajoute les positions
                List<Position> Positions = fire.update(FirePositions, neighbors, step);
                modifiedPositions.addAll(Positions);

                // cette boucle c'est pour éviter les doublons
                for (Position pos : Positions) {
                    if (fires.stream().noneMatch(f -> f.getPosition().equals(pos))) {
                        newFires.add(new Fire(pos));
                    }
                }
            }

            fires.addAll(newFires);
        }
        return modifiedPositions;
    }

    public void removeExtinguishedFires(Set<Position> Positions) {
        fires.removeIf(f -> !Positions.contains(f.getPosition()));
    }
}
