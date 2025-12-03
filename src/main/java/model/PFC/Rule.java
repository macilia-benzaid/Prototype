package model.PFC;

public interface Rule {
    boolean canKill(PFCElement attacker, PFCElement victim);
}
