package model.PFC;

import util.Position;

public class Rock extends PFCActor {

    public Rock(Position position) {
        super(position, PFCElement.ROCK);
    }

    @Override
    public PFCElement getType() {
        return PFCElement.ROCK;
    }

    @Override
    public Position getPosition() {
        return super.getPosition();
    }

    @Override
    public void setPosition(Position position) {
        super.setPosition(position);
    }
}

