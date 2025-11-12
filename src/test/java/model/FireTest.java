package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;
import static org.assertj.core.api.Assertions.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FireTest {

    private Fire fire;
    private Map<Position, List<Position>> neighbors;
    private Position[][] positions;

    @BeforeEach
    void position() {
        int rows = 3;
        int cols = 3;
        positions = new Position[rows][cols];
        neighbors = new HashMap<>();

        // la meme chose que dans FirefighterBoard
        for (int column = 0; column < cols; column++)
            for (int row = 0; row < rows; row++)
                positions[row][column] = new Position(row, column);

        for (int column = 0; column < cols; column++)
            for (int row = 0; row < rows; row++) {
                List<Position> list = new ArrayList<>();
                if (row > 0) list.add(positions[row - 1][column]);
                if (column > 0) list.add(positions[row][column - 1]);
                if (row < rows - 1) list.add(positions[row + 1][column]);
                if (column < cols - 1) list.add(positions[row][column + 1]);
                neighbors.put(positions[row][column], list);
            }
        fire = new Fire(neighbors, 0);
    }

    @Test
    void testAddExtinguishOnFire() {
        Position pos = positions[1][1];
        Position pos1 = positions[2][2];
        assertThat(fire.isOnFire(pos)).isFalse();
        fire.addFire(pos);
        assertThat(fire.isOnFire(pos)).isTrue();
        assertThat(fire.getFirePositions()).containsExactly(pos);
        fire.addFire(pos1);
        assertThat(fire.isOnFire(pos1)).isTrue();
        fire.extinguish(pos);
        assertThat(fire.isOnFire(pos)).isFalse();
        assertThat(fire.getFirePositions()).containsExactly(pos1);
        fire.extinguish(pos1);
        assertThat(fire.getFirePositions()).isEmpty();
    }

    @Test
    void ResetTest() {
        Position pos = positions[0][0];
        fire.addFire(pos);
        assertThat(fire.getFirePositions()).isNotEmpty();
        fire.reset();
        assertThat(fire.getFirePositions()).isEmpty();
        assertThat(fire.getStep()).isEqualTo(0);
    }

    @Test
    void updateFiresTest() {
        // Tour 0
        Position pos = positions[1][1];
        fire.addFire(pos);
        List<Position> newFires = fire.updateFires();
        assertThat(newFires).containsExactlyInAnyOrder(positions[0][1], positions[1][0],
                positions[1][2], positions[2][1]);
        assertThat(fire.getFirePositions()).containsExactlyInAnyOrder(pos, positions[0][1], positions[1][0],
                positions[1][2], positions[2][1]);

        // Tour 1 y aura pas de nouveaux feux
        newFires = fire.updateFires();
        assertThat(newFires).isEmpty();

        // Tour 2
        newFires = fire.updateFires();
        assertThat(newFires).containsExactlyInAnyOrder(positions[0][0], positions[2][0],
                positions[0][2], positions[2][2]);
        assertThat(fire.getFirePositions()).containsExactlyInAnyOrder(pos, positions[0][1], positions[1][0],
                positions[1][2], positions[2][1], positions[0][0], positions[2][0],
                positions[0][2], positions[2][2]);
    }

    @Test
    void testInitialFires() {
        // au début y a 3 feux
        Fire fire = new Fire(neighbors, 3);
        assertThat(fire.getFirePositions()).hasSize(3);
    }
}
