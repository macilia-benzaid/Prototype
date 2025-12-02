package model.firefighter;

import util.Position;
import java.util.List;
import java.util.Set;

public interface ManagerFF {
    List<Position> update(int step, Set<Position> firePositions);
}
