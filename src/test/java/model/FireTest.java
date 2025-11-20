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
}
