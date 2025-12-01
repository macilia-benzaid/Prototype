package controller;

import app.SimulatorApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import model.virus.VirusBoard;
import model.virus.VirusElement;
import view.VirusGrid;

public class VirusController {

  @FXML
  private StackPane rootPane;

  @FXML
  private Button menuBtn;

  @FXML
  private Button playBtn;

  @FXML
  private Button pauseBtn;

  @FXML
  private Button nextBtn;

  @FXML
  private Button resetBtn;

  private VirusBoard board;
  private VirusGrid grid;

  private Timeline timeline;

  private SimulatorApplication app;

  public void setApplication(SimulatorApplication app) {
    this.app = app;
  }

  @FXML
  public void initialize() {
    board = new VirusBoard(20, 20);

    //grid
    grid = new VirusGrid();
    grid.setDimensions(board.columnCount(), board.rowCount(), 30, 30);
    rootPane.getChildren().add(grid);

    // initial state
    redraw();
    timeline = new Timeline(new KeyFrame(Duration.millis(300), e -> nextStep()));
    timeline.setCycleCount(Timeline.INDEFINITE);

    playBtn.setOnAction(e -> play());
    pauseBtn.setOnAction(e -> pause());
    nextBtn.setOnAction(e -> nextStep());
    resetBtn.setOnAction(e -> reset());

    menuBtn.setOnAction(e -> {
      try {
        app.loadMenuView();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });
  }

  private void play() { timeline.play(); }
  private void pause() { timeline.pause(); }

  // One step
  private void nextStep() {
    board.updateToNextGeneration();
    redraw();
  }

  // Reset
  private void reset() {
    timeline.pause();
    board.reset();
    redraw();
  }

  // Refresh
  private void redraw() {
    VirusElement[][] snapshot = board.getSnapshot();
    grid.repaint(snapshot);
  }
}
