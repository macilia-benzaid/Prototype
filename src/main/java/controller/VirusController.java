package controller;

import app.SimulatorApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import model.VirusBoard;
import model.VirusElement;
import util.Position;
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

    // virus board
    board = new VirusBoard(20, 20);

    // Infecter le center
    int midRow = board.rowCount() / 2;
    int midCol = board.columnCount() / 2;
    board.setState(VirusElement.VIRUS, new Position(midRow, midCol));

    grid = new VirusGrid();
    grid.setDimensions(board.columnCount(), board.rowCount(), 30, 30);

    rootPane.getChildren().add(grid);
    redraw();

    timeline = new Timeline(new KeyFrame(Duration.millis(300), e -> nextStep()));
    timeline.setCycleCount(Timeline.INDEFINITE);

    playBtn.setOnAction(e -> play());
    pauseBtn.setOnAction(e -> pause());
    nextBtn.setOnAction(e -> nextStep());
    resetBtn.setOnAction(e -> reset());

    // Revenir au MENU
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

  private void nextStep() {
    board.spreadVirusOneStep();
    redraw();
  }

  private void reset() {
    timeline.pause();
    board.reset();
    int midRow = board.rowCount() / 2;
    int midCol = board.columnCount() / 2;
    board.setState(VirusElement.VIRUS, new Position(midRow, midCol));
    redraw();
  }

  private void redraw() {
    VirusElement[][] snapshot = board.getGridSnapshot();
    grid.repaint(snapshot);
  }
}
