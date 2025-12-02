package model.PFC;

import util.Position;
import java.util.*;

public class PFCBoard {

    private final int rows;
    private final int cols;
    private int step;

    private final Map<Position, List<Position>> neighbors;
    private final List<PFCActor> actors;

    private final Set<Position> rockPositions = new HashSet<>();
    private final Set<Position> paperPositions = new HashSet<>();
    private final Set<Position> scissorsPositions = new HashSet<>();

    private final PFCManager manager;

    public PFCBoard(int rows, int cols, int rockCount, int paperCount, int scissorsCount) {
        this.rows = rows;
        this.cols = cols;
        this.neighbors = initNeighbors(rows, cols);
        this.actors = new ArrayList<>();
        initActors(rockCount, paperCount, scissorsCount);
        this.manager = new PFCManager(actors, neighbors);
    }


    // initialisation des voisins
    private Map<Position, List<Position>> initNeighbors(int rows, int cols) {
        Map<Position, List<Position>> map = new HashMap<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                Position p = new Position(r, c);
                List<Position> adj = new ArrayList<>();

                if (r > 0) adj.add(new Position(r - 1, c));
                if (r < rows - 1) adj.add(new Position(r + 1, c));
                if (c > 0) adj.add(new Position(r, c - 1));
                if (c < cols - 1) adj.add(new Position(r, c + 1));

                map.put(p, adj);
            }
        }
        return map;
    }


    // initialisiation des acteurs
    private void initActors(int rocks, int papers, int scissors) {
        Random rand = new Random();

        // donc on ajoute aleatoirement les papers, rocks et scissors
        while (rocks > 0) {
            Position p = randomFreePosition(rand);
            actors.add(new Rock(p));
            rockPositions.add(p);
            rocks--;
        }

        while (papers > 0) {
            Position p = randomFreePosition(rand);
            actors.add(new Paper(p));
            paperPositions.add(p);
            papers--;
        }

        while (scissors > 0) {
            Position p = randomFreePosition(rand);
            actors.add(new Scissors(p));
            scissorsPositions.add(p);
            scissors--;
        }
    }

    private Position randomFreePosition(Random rand) {
        Position p;
        do {
            p = new Position(rand.nextInt(rows), rand.nextInt(cols));
        } while (rockPositions.contains(p) || paperPositions.contains(p) || scissorsPositions.contains(p));
        return p;
    }

    // update
    public List<Position> updateToNextGeneration(int step) {
        return manager.update(step, rockPositions, paperPositions, scissorsPositions);
    }

    // Un getter
    public PFCElement getElementAt(Position p) {
        if (rockPositions.contains(p)) return PFCElement.ROCK;
        if (paperPositions.contains(p)) return PFCElement.PAPER;
        if (scissorsPositions.contains(p)) return PFCElement.SCISSORS;
        return PFCElement.EMPTY;
    }

    public int rowCount() { return rows; }

    public int columnCount() { return cols; }

    public PFCElement checkWinner() {
        boolean hasRock = !rockPositions.isEmpty();
        boolean hasPaper = !paperPositions.isEmpty();
        boolean hasScissors = !scissorsPositions.isEmpty();

        // S’il ne reste qu’un seul type
        if(hasRock && !hasPaper && !hasScissors) return PFCElement.ROCK;
        if(!hasRock && hasPaper && !hasScissors) return PFCElement.PAPER;
        if(!hasRock && !hasPaper && hasScissors) return PFCElement.SCISSORS;

        // Si le plateau est vide ou plusieurs types encore présents, pas de gagnant
        return PFCElement.EMPTY;
    }

}