package model.PFC;

import util.Position;

public class Paper extends PFCActor {
    public Paper(Position position) {
        super(position, PFCElement.PAPER);
    }

    @Override
    public Position getPosition() {
         return super.getPosition() ;
    }

    @Override
    public PFCElement getType() {
        return PFCElement.PAPER;
    }

    @Override
    public void setPosition(Position position) {
        super.setPosition(position);
    }
}

