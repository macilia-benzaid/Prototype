package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the result of an actor's action during one simulation step.
 * It contains a list of actors to add and a list of actors to remove.
 */
public class ActionResult {

    private final List<Actor> toAdd = new ArrayList<>();
    private final List<Actor> toRemove = new ArrayList<>();

    /**
     * Add an actor to be added to the board after the step.
     */
    public void addActor(Actor a) {
        toAdd.add(a);
    }

    /**
     * Add an actor to be removed from the board after the step.
     */
    public void removeActor(Actor a) {
        toRemove.add(a);
    }

    /**
     * List of actors to add.
     */
    public List<Actor> getToAdd() {
        return toAdd;
    }

    /**
     * List of actors to remove.
     */
    public List<Actor> getToRemove() {
        return toRemove;
    }
}

