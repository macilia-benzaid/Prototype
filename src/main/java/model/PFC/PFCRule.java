package model.PFC;

public class PFCRule implements  Rule {
    @Override
    // rock élimine ciseau
    // feuille élimine pierre
    // ciseau élimine feuille
    public boolean canKill(PFCElement attacker, PFCElement victim) {
        return switch (attacker) {
            case ROCK -> victim == PFCElement.SCISSORS;
            case PAPER -> victim == PFCElement.ROCK;
            case SCISSORS -> victim == PFCElement.PAPER;
            case EMPTY -> false;
        };
    }
}
