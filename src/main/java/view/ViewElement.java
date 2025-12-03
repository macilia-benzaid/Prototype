package view;

import javafx.scene.paint.Color;

public enum ViewElement {
  FIREFIGHTER(Color.YELLOW), FIRE(Color.RED), CLOUD(Color.WHITE),
    MOTORIZEDFIREFIGHTER(Color.ORANGE), MOUNTAIN(Color.SADDLEBROWN), ROAD(Color.DARKBLUE),
    ROCK(Color.rgb(50,50,50)), NORMAL(Color.GREEN);
  final Color color;
  ViewElement(Color color) {
    this.color = color;
  }
}
