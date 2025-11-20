package model;

import util.Position;
import util.TargetStrategy;

import java.util.*;

public class FireFighter {

    private TargetStrategy targetStrategy;
    private Position position;

    // le constructeur
    public FireFighter(TargetStrategy targetStrategy, Position position) {
        this.targetStrategy = targetStrategy;
        this.position = position;
    }

    // le getter
    public Position getPosition() {
        return position;
    }

    public void move(Position newPosition) {
        this.position = newPosition;
    }


}
