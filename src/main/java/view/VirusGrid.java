package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.util.Pair;
import model.virus.VirusElement;
import util.Position;

import java.util.List;

public class VirusGrid extends Canvas implements Grid<VirusElement> {

  private int cols;
  private int rows;
  private int boxWidth;
  private int boxHeight;

  public VirusGrid() {
    super();
  }

  @Override
  public void repaint(List<Pair<Position, VirusElement>> elements) {
    getGraphicsContext2D().clearRect(0, 0, getWidth(), getHeight());

    for (var p : elements) {
      drawElement(p.getValue(), p.getKey());
    }

    drawLines();
  }

  @Override
  public void repaint(VirusElement[][] elements) {
    getGraphicsContext2D().clearRect(0, 0, getWidth(), getHeight());

    for (int r = 0; r < rows; r++)
      for (int c = 0; c < cols; c++)
        drawElement(elements[r][c], new Position(r, c));

    drawLines();
  }

  private void drawElement(VirusElement elem, Position pos) {
    Color color = switch (elem) {
      case EMPTY -> Color.WHITE;
      case PERSON -> Color.LIGHTGREEN;
      case INFECTED -> Color.PURPLE;
      case DOCTOR -> Color.BLUE;
      case DEAD -> Color.GRAY;

    };

    getGraphicsContext2D().setFill(color);
    getGraphicsContext2D().fillRect(
      pos.column() * boxWidth,
      pos.row() * boxHeight,
      boxWidth,
      boxHeight
    );
  }

  private void drawLines() {
    getGraphicsContext2D().setStroke(Color.LIGHTGRAY);

    for (int r = 0; r <= rows; r++)
      getGraphicsContext2D().strokeLine(0, r * boxHeight, getWidth(), r * boxHeight);

    for (int c = 0; c <= cols; c++)
      getGraphicsContext2D().strokeLine(c * boxWidth, 0, c * boxWidth, getHeight());
  }

  @Override
  public void setDimensions(int columnCount, int rowCount, int squareWidth, int squareHeight) {
    this.cols = columnCount;
    this.rows = rowCount;
    this.boxWidth = squareWidth;
    this.boxHeight = squareHeight;

    setWidth(columnCount * squareWidth);
    setHeight(rowCount * squareHeight);
  }

  @Override
  public int columnCount() { return cols; }

  @Override
  public int rowCount() { return rows; }
}
