package model.PFC;

import util.Position;

public class Scissors extends PFCActor {

    public Scissors(Position position) {
        super(position, PFCElement.SCISSORS);
    }

    @Override
    public PFCElement getType() {
        return PFCElement.SCISSORS;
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
