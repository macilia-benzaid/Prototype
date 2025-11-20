package model;

import util.Position;

import java.util.List;
import java.util.Map;

// Pour que la classe FireFighterBoard ne manipule pas aussi comment le feu se propage (violation SRP)
// et pour éviter la violation de OCP si on a plusieurs manieres de propagation du feu
public interface FireSpread {
    public List<Position> modifiedPositions(List<Fire> fires, Map<Position, List<Position>> neighbors, int step);
}
