package model.firefighter;

import util.Position;

import java.util.List;

/**
 * Cette interface représente un tableau générique pour modéliser divers systèmes basés sur des états.
 *
 * @param <S> Le type d'état représenté sur le tableau.
 */
public interface Board<S> {

  /**
   * Récupère l'état du tableau à une position spécifique.
   *
   * @param position La position sur le tableau pour laquelle récupérer l'état.
   * @return L'état à la position spécifiée.
   */
  S getState(Position position);

  /**
   * Définit l'état d'une position spécifique sur le tableau à l'état spécifié.
   *
   * @param state L'état à définir pour la position donnée.
   * @param position La position sur le tableau pour laquelle définir l'état.
   */
  void setState(S state, Position position);

  /**
   * Récupère le nombre de lignes dans le tableau.
   *
   * @return Le nombre de lignes dans le tableau.
   */
  int rowCount();

  /**
   * Récupère le nombre de colonnes dans le tableau.
   *
   * @return Le nombre de colonnes dans le tableau.
   */
  int columnCount();

  /**
   * Met à jour le tableau vers sa prochaine génération ou état. Cette méthode peut modifier l'état interne
   * du tableau et retourner une liste des positions qui ont changé pendant la mise à jour.
   *
   * @return Une liste des positions qui ont changé pendant la mise à jour.
   */
  List<Position> updateToNextGeneration();

  /**
   * Réinitialise le tableau à son état initial.
   */
  void reset();

  /**
   * Récupère le numéro actuel de l'étape ou de la génération du tableau.
   *
   * @return Le numéro actuel de l'étape ou de la génération.
   */
  int stepNumber();
}
