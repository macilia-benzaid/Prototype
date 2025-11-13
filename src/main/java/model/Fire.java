package model;

import util.Position;
import java.util.List;

public class Fire implements Actor {

    private Position position;
    private int timer = 0;

    public Fire(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public ActionResult act(FirefighterBoard board) {

        ActionResult result = new ActionResult();

        timer++;

        // Spread every two steps
//        if (timer % 2 == 0) {
//            List<Position> neigh = board.getNeighbors(position);
//
//            for (Position p : neigh) {
//                // Only create new fire where there is no fire
//                if (!board.hasActorAt(p, Fire.class)) {
//                    result.addActor(new Fire(p));
//                }
//            }
//        }

        return result;
    }
}
