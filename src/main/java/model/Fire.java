package model;

import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Fire implements Actor {

    private Position position;
    private FireSpread fireSpread;

    // Le constructeur
    public Fire(Position position, FireSpread fireSpread) {
        this.position = position;
        this.fireSpread = fireSpread;
    }

    @Override
    public Position getPosition() {
        return position;
    }
}
