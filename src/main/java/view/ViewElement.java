package view;

import javafx.scene.paint.Color;

public enum ViewElement {
  FIREFIGHTER(Color.YELLOW), FIRE(Color.RED), EMPTY(Color.GREEN), CLOUD(Color.WHITE), MOTORIZEDFIREFIGHTER(Color.ORANGE);
  final Color color;
  ViewElement(Color color) {
    this.color = color;
  }
}
