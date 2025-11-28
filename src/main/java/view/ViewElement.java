package view;

import javafx.scene.paint.Color;

public enum ViewElement {
  FIREFIGHTER(Color.YELLOW), FIRE(Color.RED), CLOUD(Color.WHITE),
    MOTORIZEDFIREFIGHTER(Color.ORANGE), MOUNTAIN(Color.BROWN), ROAD(Color.DARKBLUE),
    ROCK(Color.LIGHTGRAY), NORMAL(Color.GREEN);
  final Color color;
  ViewElement(Color color) {
    this.color = color;
  }
}
