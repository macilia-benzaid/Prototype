package model.PFC;

import util.Position;

import java.util.*;

public class PFCBoard {

    private final int rows;
    private final int cols;

    private final Map<Position, List<Position>> neighbors;
    private final Map<Position, PFCActor> gridState;

    private final List<PFCActor> actors;
    private final PFCManager actorManager;

    private final Random rand = new Random();

    public PFCBoard(int rows, int cols, int rockCount, int paperCount, int scissorsCount) {
        this.rows = rows;
        this.cols = cols;

        this.neighbors = initNeighbors(rows, cols);
        this.gridState = new HashMap<>();
        this.actors = new ArrayList<>();

        initActors(rockCount, paperCount, scissorsCount);

        this.actorManager = new PFCManager(new PFCRule());
    }

    // initialiser les voisins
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

    // initialisation des acteurs
    private void initActors(int rocks, int papers, int scissors) {
        Random rand = new Random();

        while (rocks > 0) {
            Position p = randomFreePosition(rand);
            addActor(p, PFCElement.ROCK);
            rocks--;
        }

        while (papers > 0) {
            Position p = randomFreePosition(rand);
            addActor(p, PFCElement.PAPER);
            papers--;
        }

        while (scissors > 0) {
            Position p = randomFreePosition(rand);
            addActor(p, PFCElement.SCISSORS);
            scissors--;
        }
    }

    private void addActor(Position p, PFCElement type) {
        PFCActor actor = new PFCActor(p, type);
        actors.add(actor);
        gridState.put(p, actor);
    }

    private Position randomFreePosition(Random rand) {
        Position p;
        do {
            p = new Position(rand.nextInt(rows), rand.nextInt(cols));
        } while (gridState.containsKey(p));
        return p;
    }


    public List<Position> updateToNextGeneration() {
        List<Position> modified = new ArrayList<>();
        List<PFCActor> acteurs = new ArrayList<>(actors);
        for (PFCActor actor : acteurs) {
            // Si l'acteur n'est plus sur la grid, ignorer
            if (!gridState.containsValue(actor)) continue;
            // on fais le update de chaque acteur
            modified.addAll(actorManager.updateActor(actor, neighbors, gridState, rand));
        }

       // on supprime les acteurs morts
        actors.removeIf(ac -> !gridState.containsValue(ac));

        return modified;
    }

    // getter
    public PFCElement getElementAt(Position p) {
        PFCActor actor = gridState.get(p);
        // si l'acteur n'est pas neul, l'acteur est soit PAPER, SCISSORS, ROCK
        // sinon c'est EMPTY
        return actor != null ? actor.getType() : PFCElement.EMPTY;
    }

    public int rowCount() {
        return rows;
    }

    public int columnCount() {
        return cols;
    }

    // vérification de winner
    public PFCElement checkWinner() {
        boolean hasRock = actors.stream().anyMatch(a -> a.getType() == PFCElement.ROCK);
        boolean hasPaper = actors.stream().anyMatch(a -> a.getType() == PFCElement.PAPER);
        boolean hasScissors = actors.stream().anyMatch(a -> a.getType() == PFCElement.SCISSORS);

        if (hasRock && !hasPaper && !hasScissors) return PFCElement.ROCK;
        if (!hasRock && hasPaper && !hasScissors) return PFCElement.PAPER;
        if (!hasRock && !hasPaper && hasScissors) return PFCElement.SCISSORS;

        // pas de gagnant
        return PFCElement.EMPTY;
    }
}
