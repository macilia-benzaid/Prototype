package model.firefighter;

import util.Position;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Représente un acteur capable d'agir sur le plateau à chaque étape.
 */
public interface Actor {

    /**
     * @return la position actuelle de l'acteur.
     */
    Position getPosition();

    /**
     * Met l'acteur à jour pour l'étape courante.
     *
     * @param firePositions positions où se trouvent des feux
     * @param neighbors voisins accessibles de chaque position
     * @param step numéro de l'étape courante
     * @return la liste des positions modifiées par cet acteur
     */
    List<Position> update(Set<Position> firePositions,
      Map<Position, List<Position>> neighbors,
      int step);

    /**
     * @return le type d'élément représenté par cet acteur.
     */
    ModelElement getType();
}
