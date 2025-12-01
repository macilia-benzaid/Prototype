package model.PFC;

import util.Position;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface PFCActor {
    Position getPosition();
    PFCElement getType();
    List<Position> update (Set<Position> rockPositions, Set<Position> paperPositions, Set<Position> scissorsPositions, Map<Position, List<Position>> neighbors, int step);
}
