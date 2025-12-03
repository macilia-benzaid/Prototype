package model.PFC;

import util.Position;

public class PFCActor {
        private Position position;
        private final PFCElement type;

        public PFCActor(Position position, PFCElement type) {
            this.position = position;
            this.type = type;
        }

        public Position getPosition() { return position; }
        public void setPosition(Position p) { position = p; }
        public PFCElement getType() { return type; }

}
